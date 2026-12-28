package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class IK20 {
	/**
	 * IK20_CALCULATE_PAYMENT_AMOUNT
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.IK20_CALCULATE_PAYMENT_AMOUNT)
	public static SP process_IK20_ODEME_TUTARI_HESAPLA(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String updateSql = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(? * ISIN_NOMINAL_AMT,2) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";
		String updateSqlDoviz = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(? * ISIN_NOMINAL_AMT * ?,2) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";
		String updateSqlPlus = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(ISIN_NOMINAL_AMT + (? * ISIN_NOMINAL_AMT),2) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";
		String updateSqlDovizPlus = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(ISIN_NOMINAL_AMT + ( ? * ISIN_NOMINAL_AMT * ?),2) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";

		Connection conn = null;
		PreparedStatement stat = null;
		BigDecimal faizOrani = BigDecimal.valueOf(0);
		BigDecimal itfaKuru = BigDecimal.valueOf(0);
		BigDecimal faizOraniCP = BigDecimal.valueOf(0);
		BigDecimal itfaKuruCP = BigDecimal.valueOf(0);
		BigDecimal itfaOdemeKatsayisi = BigDecimal.valueOf(0);

		try {
			session = HibernateUtil.getSession();
			String odemeYapilacakKiymetOid = spin.getAsString("ODEME_YAPILACAK_KIYMET_OID");
			OdemeYapilacakKiymet oyk = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			String isinMicOid = oyk.getIsinMicOid();
			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			String detClassCode = isinMic.getIsin().getDetClassCode();

			SP temp = new SP();
			temp.put("ISIN_MIC_OID", oyk.getIsinMicOid());
			temp = RedemptionUtil.call_GET_DEFINED_ISINMIC(temp);

			String secClassCode = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
					.put("ISIN_OID", temp.getAsString("ISIN_OID")))
					.getAsString("SEC_CLASS_CODE");

			SP dibsDescSp = new SP();
			SP vdkDescSp = new SP();
			SP gmsDescSp = new SP();
			SP fonDescSp = new SP();
			SP ddbsDescSp = new SP();
			SP taksitliItfaSp = new SP();
			SP fonCPDescSp;
			BigDecimal vrntMult = new BigDecimal(0);

			if (!RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())
					&& (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
							|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))) {
				dibsDescSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
				dibsDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
				dibsDescSp = ServiceExecuter.execute(dibsDescSp);
				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))
					faizOrani = BigDecimal.valueOf(0).compareTo(dibsDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal()) == 0 ? BigDecimal.valueOf(1)
							: dibsDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal().multiply(new BigDecimal(100));
				else
					faizOrani = dibsDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
				if (dibsDescSp.get("ITFA_KURU").toString().equals(""))
					throw new KSPException(ErrorConstants.IK11_errorCode,
							"DIBS Kupon Bilgileri listesinde itfa kuru ve faiz oranı bilgileri girilmiş olmalıdır.");
				itfaKuru = dibsDescSp.get("ITFA_KURU").toBigDecimal();
			}
			if (!RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())
					&& secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
				ddbsDescSp.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID);
				ddbsDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
				ddbsDescSp = ServiceExecuter.execute(ddbsDescSp);
				faizOrani = BigDecimal.valueOf(0).compareTo(ddbsDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal()) == 0 ? BigDecimal.valueOf(1)
						: ddbsDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal().multiply(new BigDecimal(100));
				if (ddbsDescSp.get("ITFA_KURU").toString().equals(""))
					itfaKuru = new BigDecimal(1);
				else
					itfaKuru = ddbsDescSp.get("ITFA_KURU").toBigDecimal();
			}

			if (!RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())
					&& secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
				if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
					vdkDescSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID);
					vdkDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
					vdkDescSp = ServiceExecuter.execute(vdkDescSp);
					faizOrani = BigDecimal.valueOf(0).compareTo(vdkDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal()) == 0 ? BigDecimal.valueOf(1)
							: vdkDescSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal().multiply(new BigDecimal(100));
					if (vdkDescSp.get("ITFA_KURU").toString().equals(""))
						throw new KSPException(ErrorConstants.IK11_errorCode,
								"DIBS Kupon Bilgileri listesinde itfa kuru ve faiz oranı bilgileri girilmiş olmalıdır.");
					itfaKuru = vdkDescSp.get("ITFA_KURU").toBigDecimal();
				}
				else {
					gmsDescSp.setServiceName(MksServiceEnum.GET_GMSDESC_BY_ISINOID);
					gmsDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
					gmsDescSp = ServiceExecuter.execute(gmsDescSp);

					if (gmsDescSp.get("ITFA_KURU").toString().equals(""))
						throw new KSPException(ErrorConstants.IK76_errorCode,
								"GMS Proje Bilgileri listesinde itfa kuru bilgisi girilmiş olmalıdır.");
					itfaKuru = gmsDescSp.get("ITFA_KURU").toBigDecimal();
					itfaOdemeKatsayisi = gmsDescSp.get("ITFA_ODM_KATSAYI").toBigDecimal();

				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
				SP varant = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.SECURITIES_GET_VARANTDESC_BY_ISINOID)
						.put("ISIN_OID", temp.getAsString("ISIN_OID")));
				if (RedemptionConstants.ISLEM_TURU_DAGITIM.equals(oyk.getIslemTuru())) {
					String vdOid = varant.getAsString("VARANT_DESC_OBJID");
					varant.clear();
					varant = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.SECURITIES_GET_VARANTDESC_DETAIL)
							.put("VARANT_DESC_OID", vdOid));
					vrntMult = varant.get("LIST", 0, "KIYMET_DEGISIM_ORANI").toBigDecimal();
				}
				else {
					if (varant.existsAndNotBlank("YATIRIM_ARACI_KIYMET_DEGISIM_ORANI"))
						vrntMult = varant.get("YATIRIM_ARACI_KIYMET_DEGISIM_ORANI").toBigDecimal();
					else
						throw new KSPException(ErrorConstants.IK17_errorCode,
								"Varant Kıymet için Yatırım Aracı / Kıymet Değişim Oranı alımında hata...");
				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
				fonDescSp = RedemptionUtil.getFonDescByIsinOid(temp.getAsString("ISIN_OID"));
				faizOrani = fonDescSp.get("FAIZ_ORANI").toBigDecimal();
				itfaKuru = fonDescSp.get("ITFA_KURU").toBigDecimal();
				fonCPDescSp = RedemptionUtil.getFonCouponDescByIsinAndVade(temp.getAsString("ISIN_OID"), new MKKDateTime(true).toDateString());
				faizOraniCP = fonCPDescSp.existsKey("FAIZ_ORANI") ? fonCPDescSp.get("FAIZ_ORANI").toBigDecimal() : new BigDecimal(0);
				itfaKuruCP = fonCPDescSp.existsKey("ITFA_KURU") ? fonCPDescSp.get("ITFA_KURU").toBigDecimal() : new BigDecimal(0);
			}
			else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {

				taksitliItfaSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA_BY_ISINOID);
				taksitliItfaSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
				taksitliItfaSp.put("ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
				taksitliItfaSp = ServiceExecuter.execute(taksitliItfaSp);
				faizOrani = taksitliItfaSp.get("HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
				if (taksitliItfaSp.get("ITFA_KURU").toString().equals(""))
					throw new KSPException(ErrorConstants.IK11_errorCode,
							"DIBS Kupon Bilgileri listesinde itfa kuru ve faiz oranı bilgileri girilmiş olmalıdır.");
				itfaKuru = taksitliItfaSp.get("ITFA_KURU").toBigDecimal();
			}

			Query<?> query = session.createQuery("select oy from OdemeBilgileri ob, OdemeYapilmayacaklar oy " +
					"where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid  and ob.opStat !=:opStat " +
					"and ob.refNo = oy.odemeBilgileriRefNo and oy.opStat IN ('GR','IG') and oy.apFlag = 'A' ");
			query.setParameter("odemeYapilacakKiymetOid", odemeYapilacakKiymetOid);
			query.setParameter("opStat", "ON");
			List<?> list2 = query.list();

			if (list2.size() > 0)
				throw new KSPException(ErrorConstants.IK63_errorCode, "");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {

				if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_ITFA)) {
					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {

						if (!KSPConstants.DIBS_KIYMET_NEVI_KUPON.equals(dibsDescSp.getAsString("KIYMET_NEVI"))) {

							if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
								if (null == dibsDescSp.get("FAIZ_ORANI") || null == dibsDescSp.get("ITFA_KURU")) {
									throw new KSPException(ErrorConstants.IK06_errorCode, "");
								}
								stat = conn.prepareStatement(updateSqlDovizPlus);
								stat.setBigDecimal(1, faizOrani);
								stat.setBigDecimal(2, itfaKuru);
								stat.setString(3, oyk.getObjid());
							}
							else {
								if (null == dibsDescSp.get("FAIZ_ORANI")) {
									throw new KSPException(ErrorConstants.IK07_errorCode, "");
								}
								stat = conn.prepareStatement(updateSqlPlus);
								stat.setBigDecimal(1, faizOrani);
								stat.setString(2, oyk.getObjid());
							}
						}
						else {
							if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
								if (null == dibsDescSp.get("FAIZ_ORANI") || null == dibsDescSp.get("ITFA_KURU")) {
									throw new KSPException(ErrorConstants.IK06_errorCode, "");
								}
								stat = conn.prepareStatement(updateSqlDoviz);
								stat.setBigDecimal(1, faizOrani);
								stat.setBigDecimal(2, itfaKuru);
								stat.setString(3, oyk.getObjid());
							}
							else {
								if (null == dibsDescSp.get("FAIZ_ORANI")) {
									throw new KSPException(ErrorConstants.IK07_errorCode, "");
								}
								stat = conn.prepareStatement(updateSql);
								stat.setBigDecimal(1, faizOrani);
								stat.setString(2, oyk.getObjid());
							}
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {

						if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
							if (null == dibsDescSp.get("FAIZ_ORANI") || null == dibsDescSp.get("ITFA_KURU")) {
								throw new KSPException(ErrorConstants.IK06_errorCode, "");
							}
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, faizOrani);
							stat.setBigDecimal(2, itfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							if (null == dibsDescSp.get("FAIZ_ORANI")) {
								throw new KSPException(ErrorConstants.IK07_errorCode, "");
							}
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, faizOrani);
							stat.setString(2, oyk.getObjid());
						}

					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {

						stat = conn.prepareStatement(updateSql);
						stat.setBigDecimal(1, faizOrani);
						stat.setString(2, oyk.getObjid());
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

						if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
							if (vdkDescSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
								if (null == vdkDescSp.get("FAIZ_ORANI") || null == vdkDescSp.get("ITFA_KURU")) {
									throw new KSPException(ErrorConstants.IK50_errorCode, "");
								}
								stat = conn.prepareStatement(updateSqlDoviz);
								stat.setBigDecimal(1, faizOrani);
								stat.setBigDecimal(2, itfaKuru);
								stat.setString(3, oyk.getObjid());
							}
							else {
								if (null == vdkDescSp.get("FAIZ_ORANI")) {
									throw new KSPException(ErrorConstants.IK51_errorCode, "");
								}
								stat = conn.prepareStatement(updateSql);
								stat.setBigDecimal(1, faizOrani);
								stat.setString(2, oyk.getObjid());
							}
						}
						else {
							if (!gmsDescSp.get("KIYMET_NEVI").toString().equals(KSPConstants.GMS_KIYMET_NEVI_KUPON)) {
								if (gmsDescSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
									if (null == gmsDescSp.get("ITFA_ODM_KATSAYI") || null == gmsDescSp.get("ITFA_KURU")) {
										throw new KSPException(ErrorConstants.IK76_errorCode, "GMS Proje Bilgileri listesinde itfa kuru ve itfa ödeme katsayısı bilgisi girilmiş olmalıdır.");
									}
									stat = conn.prepareStatement(updateSqlDoviz);
									stat.setBigDecimal(1, itfaOdemeKatsayisi);
									stat.setBigDecimal(2, itfaKuru);
									stat.setString(3, oyk.getObjid());
								}
								else {
									if (null == gmsDescSp.get("ITFA_ODM_KATSAYI")) {
										throw new KSPException(ErrorConstants.IK77_errorCode, "GMS Proje Bilgileri listesinde itfa ödeme katsayısı bilgisi girilmiş olmalıdır.");
									}
									stat = conn.prepareStatement(updateSql);
									stat.setBigDecimal(1, itfaOdemeKatsayisi);
									stat.setString(2, oyk.getObjid());

								}
							}
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
						if (StringUtils.equals(RedemptionConstants.PAYMENT_TYPE_EXCHANGE_INDEXED, fonDescSp.getAsString("PAYMENT_TYPE"))) {
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, faizOrani);
							stat.setBigDecimal(2, itfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, faizOrani);
							stat.setString(2, oyk.getObjid());
						}
					}
				}
				else if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_KUPON)) {
					if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) && !secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)
							&& !secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {

						SP dibsCpSp = new SP();
						dibsCpSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID);
						dibsCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						dibsCpSp = ServiceExecuter.execute(dibsCpSp);

						BigDecimal cpFaizOrani = null;
						BigDecimal cpItfaKuru = null;

						for (int i = 0; i < dibsCpSp.getSize("DIBS_CP_LIST"); i++) {
							if (dibsCpSp.getAsString("DIBS_CP_LIST", i, "FAIZ_ODEME_TARIHI")
									.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
								if (null != dibsCpSp.get("DIBS_CP_LIST", i, "FAIZ_ORANI"))
									cpFaizOrani = dibsCpSp.get("DIBS_CP_LIST", i, "HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
								if (null != dibsCpSp.get("DIBS_CP_LIST", i, "ITFA_KURU"))
									cpItfaKuru = dibsCpSp.get("DIBS_CP_LIST", i, "ITFA_KURU").toBigDecimal();
								break;
							}
						}

						if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
							if (null == cpFaizOrani || null == cpItfaKuru) {
								throw new KSPException(ErrorConstants.IK11_errorCode, "");
							}
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, cpFaizOrani);
							stat.setBigDecimal(2, cpItfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							if (null == cpFaizOrani) {
								throw new KSPException(ErrorConstants.IK12_errorCode, "");
							}
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, cpFaizOrani);
							stat.setString(2, oyk.getObjid());
						}

					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
						SP ddbsCpSp = new SP();
						ddbsCpSp.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSCOUPON_BY_ISINOID);
						ddbsCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						ddbsCpSp = ServiceExecuter.execute(ddbsCpSp);

						BigDecimal cpFaizOrani = null;

						for (int i = 0; i < ddbsCpSp.getSize("DDBS_CP_LIST"); i++) {
							if (ddbsCpSp.getAsString("DDBS_CP_LIST", i, "HAK_SAHIPLIGI_TARIHI")
									.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
								if (null != ddbsCpSp.get("DDBS_CP_LIST", i, "FAIZ_ORANI"))
									cpFaizOrani = ddbsCpSp.get("DDBS_CP_LIST", i, "HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
								break;
							}
						}

						if (null == cpFaizOrani) {
							throw new KSPException(ErrorConstants.IK74_errorCode, "");
						}
						stat = conn.prepareStatement(updateSql);
						stat.setBigDecimal(1, cpFaizOrani);
						stat.setString(2, oyk.getObjid());

					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

						BigDecimal cpFaizOrani = null;
						BigDecimal cpItfaKuru = null;

						if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {

							SP vdmkCpSp = new SP();
							vdmkCpSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKCOUPON_BY_ISINOID);
							vdmkCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
							vdmkCpSp = ServiceExecuter.execute(vdmkCpSp);

							for (int i = 0; i < vdmkCpSp.getSize("VDMK_CP_LIST"); i++) {
								if (vdmkCpSp.getAsString("VDMK_CP_LIST", i, "FAIZ_ODEME_TARIHI")
										.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
									if (null != vdmkCpSp.get("VDMK_CP_LIST", i, "FAIZ_ORANI"))
										cpFaizOrani = vdmkCpSp.get("VDMK_CP_LIST", i, "HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
									if (null != vdmkCpSp.get("VDMK_CP_LIST", i, "ITFA_KURU"))
										cpItfaKuru = vdmkCpSp.get("VDMK_CP_LIST", i, "ITFA_KURU").toBigDecimal();
									break;
								}
							}

							if (vdkDescSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
								if (null == cpFaizOrani || null == cpItfaKuru) {
									throw new KSPException(ErrorConstants.IK52_errorCode, "");
								}
								stat = conn.prepareStatement(updateSqlDoviz);
								stat.setBigDecimal(1, cpFaizOrani);
								stat.setBigDecimal(2, cpItfaKuru);
								stat.setString(3, oyk.getObjid());
							}
							else {
								if (null == cpFaizOrani) {
									throw new KSPException(ErrorConstants.IK53_errorCode, "");
								}
								stat = conn.prepareStatement(updateSql);
								stat.setBigDecimal(1, cpFaizOrani);
								stat.setString(2, oyk.getObjid());
							}
						}
						else {
							SP gmsCpSp = new SP();
							gmsCpSp.setServiceName(MksServiceEnum.GET_GMSCOUPON_BY_ISINOID);
							gmsCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
							gmsCpSp = ServiceExecuter.execute(gmsCpSp);
							for (int i = 0; i < gmsCpSp.getSize("GMS_CP_LIST"); i++) {
								if (gmsCpSp.getAsString("GMS_CP_LIST", i, "FAIZ_ODEME_TARIHI")
										.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
									if (null != gmsCpSp.get("GMS_CP_LIST", i, "FAIZ_ORANI"))
										cpFaizOrani = gmsCpSp.get("GMS_CP_LIST", i, "HESAPLANMIS_FAIZ_ORANI").toBigDecimal();
									if (null != gmsCpSp.get("GMS_CP_LIST", i, "ITFA_KURU"))
										cpItfaKuru = gmsCpSp.get("GMS_CP_LIST", i, "ITFA_KURU").toBigDecimal();
									break;
								}
							}

							if (gmsDescSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
								if (null == cpFaizOrani || null == cpItfaKuru) {
									throw new KSPException(ErrorConstants.IK78_errorCode, "GMS Kupon Bilgileri listesinde itfa kuru ve Faiz Oranı bilgisi girilmiş olmalıdır.");
								}
								stat = conn.prepareStatement(updateSqlDoviz);
								stat.setBigDecimal(1, cpFaizOrani);
								stat.setBigDecimal(2, cpItfaKuru);
								stat.setString(3, oyk.getObjid());
							}
							else {
								if (null == cpFaizOrani) {
									throw new KSPException(ErrorConstants.IK79_errorCode, "GMS Kupon Bilgileri listesinde Faiz Oranı bilgisi girilmiş olmalıdır.");
								}
								stat = conn.prepareStatement(updateSql);
								stat.setBigDecimal(1, cpFaizOrani);
								stat.setString(2, oyk.getObjid());
							}

						}

					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {

						if (StringUtils.equals(RedemptionConstants.PAYMENT_TYPE_EXCHANGE_INDEXED, fonDescSp.getAsString("PAYMENT_TYPE"))) {
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, faizOraniCP);
							stat.setBigDecimal(2, itfaKuruCP);
							stat.setString(3, oyk.getObjid());
						}
						else {
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, faizOraniCP);
							stat.setString(2, oyk.getObjid());
						}
					}
				}
				else if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_EK_ODEME)) {
					BigDecimal cpEkOdemeOrani = null;
					BigDecimal cpItfaKuru = null;
					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
						vdkDescSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID);
						vdkDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						vdkDescSp = ServiceExecuter.execute(vdkDescSp);

						SP vdmkCpSp = new SP();
						vdmkCpSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKCOUPON_BY_ISINOID);
						vdmkCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						vdmkCpSp = ServiceExecuter.execute(vdmkCpSp);

						for (int i = 0; i < vdmkCpSp.getSize("VDMK_CP_LIST"); i++) {
							if (vdmkCpSp.getAsString("VDMK_CP_LIST", i, "EK_ODEME_TARIH")
									.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
								if (null != vdmkCpSp.get("VDMK_CP_LIST", i, "ITFA_KURU"))
									cpItfaKuru = vdmkCpSp.get("VDMK_CP_LIST", i, "ITFA_KURU").toBigDecimal();
								if (null != vdmkCpSp.get("VDMK_CP_LIST", i, "HESAPLANMIS_EK_ODEME_ORAN"))
									cpEkOdemeOrani = vdmkCpSp.get("VDMK_CP_LIST", i, "HESAPLANMIS_EK_ODEME_ORAN").toBigDecimal();
								break;
							}
						}
						if (vdkDescSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
							if (null == cpEkOdemeOrani || null == cpItfaKuru) {
								throw new KSPException(ErrorConstants.IK52_errorCode, "");
							}
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, cpEkOdemeOrani);
							stat.setBigDecimal(2, cpItfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							if (null == cpEkOdemeOrani) {
								throw new KSPException(ErrorConstants.IK53_errorCode, "");
							}
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, cpEkOdemeOrani);
							stat.setString(2, oyk.getObjid());
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
						dibsDescSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
						dibsDescSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						dibsDescSp = ServiceExecuter.execute(dibsDescSp);

						SP dibsCpSp = new SP();
						dibsCpSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID);
						dibsCpSp.put("ISIN_OID", temp.getAsString("ISIN_OID"));
						dibsCpSp = ServiceExecuter.execute(dibsCpSp);

						for (int i = 0; i < dibsCpSp.getSize("DIBS_CP_LIST"); i++) {
							if (dibsCpSp.getAsString("DIBS_CP_LIST", i, "EK_ODEME_TARIH")
									.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
								if (null != dibsCpSp.get("DIBS_CP_LIST", i, "ITFA_KURU"))
									cpItfaKuru = dibsCpSp.get("DIBS_CP_LIST", i, "ITFA_KURU").toBigDecimal();
								if (null != dibsCpSp.get("DIBS_CP_LIST", i, "HESAPLANMIS_EK_ODEME_ORAN"))
									cpEkOdemeOrani = dibsCpSp.get("DIBS_CP_LIST", i, "HESAPLANMIS_EK_ODEME_ORAN").toBigDecimal();
								break;
							}
						}
						if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
							if (null == cpEkOdemeOrani || null == cpItfaKuru) {
								throw new KSPException(ErrorConstants.IK52_errorCode, "");
							}
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, cpEkOdemeOrani);
							stat.setBigDecimal(2, cpItfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							if (null == cpEkOdemeOrani) {
								throw new KSPException(ErrorConstants.IK53_errorCode, "");
							}
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, cpEkOdemeOrani);
							stat.setString(2, oyk.getObjid());
						}
					}

				}

				else if (RedemptionConstants.ISLEM_TURU_ERKEN_ITFA.equals(oyk.getIslemTuru())) {
					SP ostSP = new SP();
					ostSP.put("ISIN_OID", temp.getAsString("ISIN_OID"));
					OSTDesc ostDesc = null == RedemptionUtil.getOSTDescByIsin(ostSP) ? new OSTDesc() : RedemptionUtil.getOSTDescByIsin(ostSP);
					stat = conn.prepareStatement(updateSql);
					stat.setBigDecimal(1, null == ostDesc.getErkenItfaOrani() ? new BigDecimal(0) : ostDesc.getErkenItfaOrani());
					stat.setString(2, oyk.getObjid());
				}
				else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {

					String updateSqlTaksitliItfa = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(? * ISIN_NOMINAL_AMT) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";
					String updateSqlDovizTaksitliItfa = "update dibs_odeme_bilgileri set ODEME_TUTARI = trunc(? * ISIN_NOMINAL_AMT * ?) where record_status = 'A' and odeme_yap_kiymet_oid = ? and op_Stat != 'ON' ";

					if (taksitliItfaSp.get("ODEME_TURU_DOVIZ_ENDEKS").toBoolean()) {
						if (null == taksitliItfaSp.get("FAIZ_ORANI") || null == taksitliItfaSp.get("ITFA_KURU")) {
							throw new KSPException(ErrorConstants.IK06_errorCode, "");
						}

						stat = conn.prepareStatement(updateSqlDovizTaksitliItfa);
						stat.setBigDecimal(1, faizOrani);
						stat.setBigDecimal(2, itfaKuru);
						stat.setString(3, oyk.getObjid());
					}
					else {
						if (null == taksitliItfaSp.get("FAIZ_ORANI")) {
							throw new KSPException(ErrorConstants.IK07_errorCode, "");
						}
						stat = conn.prepareStatement(updateSqlTaksitliItfa);
						stat.setBigDecimal(1, faizOrani);
						stat.setString(2, oyk.getObjid());
					}
				}
				else if (RedemptionConstants.ISLEM_TURU_ANAPARA.equals(oyk.getIslemTuru())) {
					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) { // Anüite

						DIBSAnuiteDesc ad = RedemptionUtil.getDibsAnbyIsinOid(temp.getAsString("ISIN_OID"), MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));

						BigDecimal cpFaizOrani = ad.getPaymentRate() != null ? ad.getPaymentRate().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0);
						BigDecimal cpItfaKuru = ad.getCurrencyRate();

						if (dibsDescSp.get("DIBS_TURU_DOVIZ_ENDEKS").toBoolean()) {
							if (null == cpFaizOrani || null == cpItfaKuru) {
								throw new KSPException(ErrorConstants.IK74_errorCode, "");
							}
							stat = conn.prepareStatement(updateSqlDoviz);
							stat.setBigDecimal(1, cpFaizOrani);
							stat.setBigDecimal(2, cpItfaKuru);
							stat.setString(3, oyk.getObjid());
						}
						else {
							if (null == cpFaizOrani) {
								throw new KSPException(ErrorConstants.IK75_errorCode, "");
							}
							stat = conn.prepareStatement(updateSql);
							stat.setBigDecimal(1, cpFaizOrani);
							stat.setString(2, oyk.getObjid());
						}
					}
				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
				stat = conn.prepareStatement(updateSql);
				stat.setBigDecimal(1, vrntMult);
				stat.setString(2, oyk.getObjid());
			}

			if (stat != null) {
				stat.execute();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.IK20_BATCH_PROCESS)
	public SP process(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP notifSP = new SP();
		int orderSum = 0;

		try {
			notifSP.putAll(spin);
			session = HibernateUtil.getSession();
			String sorguStr = "select oyk from OdemeYapilacakKiymet oyk " +
					"where oyk.islemTuru in (:islemTuru1 ,:islemTuru2, :islemTuru3, :islemTuru4, :islemTuru5 ) and oyk.vadeTarihi= :today ";
			Query<?> query = session.createQuery(sorguStr);
			query.setParameter("islemTuru1", RedemptionConstants.ISLEM_TURU_ITFA);
			query.setParameter("islemTuru2", RedemptionConstants.ISLEM_TURU_KUPON);
			query.setParameter("islemTuru3", RedemptionConstants.ISLEM_TURU_ERKEN_ITFA);
			query.setParameter("islemTuru4", RedemptionConstants.ISLEM_TURU_DAGITIM);
			query.setParameter("islemTuru5", RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA);
			query.setParameter("today", new MKKDateTime().getTime());
			Iterator<?> iti = query.iterate();
			while (iti.hasNext()) {
				orderSum++;
				OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) iti.next();
				spin.setServiceName(MksServiceEnum.IK20_CALCULATE_PAYMENT_AMOUNT);
				spin.put("ODEME_YAPILACAK_KIYMET_OID", oyk.getObjid());

				try {
					MkkLogger.log(MkkLevel.INFO,
							"OdemeYapilacakKiymet Objid: " + oyk.getObjid() + " IK20_CALCULATE_PAYMENT_AMOUNT servisi çağrılmaktadır.");
					ServiceExecuter.executeInNewTx(spin);
				}
				catch (KSPException k_ex) {
					SP temp = new SP();
					temp.put("ISIN_MIC_OID", oyk.getIsinMicOid());
					temp = RedemptionUtil.call_GET_DEFINED_ISINMIC(temp);
					notifSP.put("ISIN", temp.getAsString("ISIN"));
					temp = RedemptionUtil.call_GET_DEFINED_ISIN(temp.getAsString("ISIN_OID"), "");
					
					String memberIdFromOid = null;
					SP sdrMbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", temp.getAsString("MBR_ID_OID"));
					if (sdrMbrIdOidSP.existsKey("MBR_ID"))
						memberIdFromOid = sdrMbrIdOidSP.getAsString("MBR_ID");
					notifSP.put("MEMBER", memberIdFromOid);
					
					notifSP.put("ODEME_TARIHI", oyk.getVadeTarihi().toString());
					RedemptionUtil.call_NOTIFICATION(notifSP, "1", k_ex.getCode(), "", true);
				}
				HibernateUtil.evict(oyk);
			}

			RedemptionUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}