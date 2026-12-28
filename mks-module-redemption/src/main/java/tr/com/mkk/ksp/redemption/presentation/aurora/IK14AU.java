package tr.com.mkk.ksp.redemption.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_AN_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GMS_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DETAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODM_KATSAYI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OYK_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCMB_BAKIYESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCMB_RAPOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOPLAM_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_SONU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_SONU_DEGERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VDMK_CP_LIST;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.IK14;
import tr.com.mkk.ksp.redemption.IK20;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymetMiktari;

public class IK14AU extends AuroraScreenUI {
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AURORA_ITFA_IK14_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_AURORA_ITFA_IK14_PROCESS)
	public static CSBag dibsIK14Process(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = new SP();

		try {
			String secClassCode = "";
			String isinOid = null;
			SP cpTemp;
			SP temp        = new SP();
			SP isinMicSp   = new SP();
			String detClassCode = null;
			OdemeYapilacakKiymet oyk = null;

			String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
			
			if (type.equals("LISTELE")) {
				String opStat = inbag.get(PARAM_KEY_OP_STAT).toString();
				boolean faizBuyukSifir = inbag.existsBagKey(PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR) && inbag.get(PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR).toBoolean();

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select oyk from OdemeYapilacakKiymet oyk  ");
				queryBuilder.append( "where oyk.opStat = :opStat and oyk.islemTuru in (:islemTuru1 ,:islemTuru2, :islemTuru3, :islemTuru4, :islemTuru5, :islemTuru6)");
				queryBuilder.append("   and exists (select ob from OdemeBilgileri ob where ob.odemeYapilacakKiymet = oyk.objid and ob.opStat =:opStat and ob.recordStatus = 'A')");
						
				String odemeTarihi  = "";
				String islemTuru    = "";
				String[] isinMicOid = new String[2];
				if (inbag.existsBagKey(PARAM_KEY_ISIN) && !inbag.get(PARAM_KEY_ISIN).toString().equals(""))
					isinMicOid = getIsinMicOidList(inbag.get(PARAM_KEY_ISIN).toString());

				if (inbag.existsBagKey(PARAM_KEY_ODEME_TARIHI) && !inbag.get(PARAM_KEY_ODEME_TARIHI).toString().equals("")) {
					odemeTarihi = inbag.get(PARAM_KEY_ODEME_TARIHI).toString();
					queryBuilder.append(" and oyk.vadeTarihi = to_date(:odemeTarihi, 'yyyymmdd') ");
				}
				else {
					odemeTarihi = MKKDateTimeUtil.addDays(-30).toString();
					queryBuilder.append(" and oyk.vadeTarihi > to_date(:odemeTarihi, 'yyyymmdd') ");
				}

				if (inbag.existsBagKey(PARAM_KEY_ISIN) && !inbag.get(PARAM_KEY_ISIN).toString().equals("") && isinMicOid[0] != null) {
					queryBuilder.append(" and oyk.isinMicOid in(:isinMicOid1,:isinMicOid2) ");
				}

				if (inbag.existsBagKey(PARAM_KEY_ISLEM_TURU) && !inbag.get(PARAM_KEY_ISLEM_TURU).toString().equals("")) {
					islemTuru = inbag.get(PARAM_KEY_ISLEM_TURU).toString();
					queryBuilder.append(" and oyk.islemTuru = :islemTuru ");
				}

				Session session = HibernateUtil.getSession();
				
				Query<OdemeYapilacakKiymet> query = session.createQuery(queryBuilder.toString());
				query.setParameter("islemTuru1", RedemptionConstants.ISLEM_TURU_ITFA);
				query.setParameter("islemTuru2", RedemptionConstants.ISLEM_TURU_KUPON);
				query.setParameter("islemTuru3", RedemptionConstants.ISLEM_TURU_ERKEN_ITFA);
				query.setParameter("islemTuru4", RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA);
				query.setParameter("islemTuru5", RedemptionConstants.ISLEM_TURU_ANAPARA);
				query.setParameter("islemTuru6", RedemptionConstants.ISLEM_TURU_EK_ODEME);
				query.setParameter("opStat", opStat);
				query.setParameter("odemeTarihi", odemeTarihi);
				if (isinMicOid[0] != null) {
					query.setParameter("isinMicOid1", isinMicOid[0]);
					query.setParameter("isinMicOid2", isinMicOid[1]);
				}
				
				if (!islemTuru.equals(""))
					query.setParameter("islemTuru", islemTuru);

				List<OdemeYapilacakKiymet> oykList = query.list();
				for (int i = 0; i < oykList.size(); i++) {
					oyk = oykList.get(i);
					temp.clear();
					temp.put(PARAM_KEY_ISIN_MIC_OID, oyk.getIsinMicOid());
					temp = RedemptionUtil.call_GET_DEFINED_ISINMIC(temp);
					isinOid = temp.getAsString(PARAM_KEY_ISIN_OID);

					secClassCode = RedemptionUtil.getIsinSecClassCode(isinOid);
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_SEC_CLASS_CODE, secClassCode);

					isinMicSp.clear();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put(PARAM_KEY_ISIN_OID, isinOid);
					isinMicSp.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST);
					isinMicSp.put(PARAM_KEY_ISIN_MIC_OID, oyk.getIsinMicOid());
					isinMicSp = ServiceExecuter.execute(isinMicSp);

					detClassCode = isinMicSp.getAsString(PARAM_KEY_DET_CLASS_CODE);

					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) ||
							secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
						if (RedemptionConstants.ISLEM_TURU_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(isinOid);
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_FAIZ_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_ITFA_KURU));
						}
						else if (RedemptionConstants.ISLEM_TURU_KUPON.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_DIBS_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_DIBS_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI)
											.equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_FAIZ_ORANI));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU_DEGERI, cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_VADE_SONU));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
						else if (RedemptionConstants.ISLEM_TURU_ANAPARA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSANUITE_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_DIBS_AN_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_DIBS_AN_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_DIBS_AN_LIST, k, PARAM_KEY_PAYMENT_DATE).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_DIBS_AN_LIST, k, PARAM_KEY_PAYMENT_RATE));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_DIBS_AN_LIST, k, PARAM_KEY_CURRENCY_RATE));
										break;
									}
								}
							}
						}
						else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_ORANI));
						}
						else if (RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_DIBS_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_DIBS_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_EK_ODEME_TARIH).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_DIBS_CP_LIST, k, PARAM_KEY_EK_ODEME_ORAN));
										break;
									}
								}
							}
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
						bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, RedemptionUtil.getVaranFaizOrani(isinOid));
						bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, "");
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) && !(detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS))) {
						if (RedemptionConstants.ISLEM_TURU_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID(isinOid);
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_FAIZ_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_ITFA_KURU));
						}
						else if (RedemptionConstants.ISLEM_TURU_KUPON.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_VDMK_CP_DESC_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_VDMK_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_VDMK_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_FAIZ_ORANI));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_VADE_SONU));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
						else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_DOVIZ_KURU));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_TARIHI));
						}
						else if (RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_VDMK_CP_DESC_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_VDMK_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_VDMK_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_EK_ODEME_TARIH).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_EK_ODEME_ORAN));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_VDMK_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) && (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS))) {
						if (RedemptionConstants.ISLEM_TURU_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_GMSDESC_BY_ISINOID(isinOid);
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_ODM_KATSAYI, cpTemp.getAsString(PARAM_KEY_ITFA_ODM_KATSAYI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_ITFA_KURU));
						}
						else if (RedemptionConstants.ISLEM_TURU_KUPON.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_GMS_CP_DESC_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_GMS_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_GMS_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_FAIZ_ORANI));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_VADE_SONU));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
						else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_DOVIZ_KURU));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , cpTemp.getAsStringNotFound(PARAM_KEY_ODEME_TARIHI));
						}
						else if (RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_GMS_CP_DESC_BY_ISINOID(isinOid);
							if (cpTemp.existsKey(PARAM_KEY_GMS_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < cpTemp.getSize(PARAM_KEY_GMS_CP_LIST); k++) {
									if (cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_EK_ODEME_TARIH).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_EK_ODEME_ORAN));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, cpTemp.getAsString(PARAM_KEY_GMS_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
						if (RedemptionConstants.ISLEM_TURU_ITFA.equals(oyk.getIslemTuru())) {
							SP spFon = RedemptionUtil.getFonDescByIsinOid(isinOid);
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, spFon.getAsString(PARAM_KEY_FAIZ_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU, spFon.getAsString(PARAM_KEY_ITFA_KURU));
						}
						else if (RedemptionConstants.ISLEM_TURU_KUPON.equals(oyk.getIslemTuru())) {
							SP spFon = RedemptionUtil.getFonCouponDescByIsinOid(isinOid);
							if (spFon.existsKey(PARAM_KEY_FON_CP_LIST, 0, PARAM_KEY_OBJID)) {
								for (int k = 0; k < spFon.getSize(PARAM_KEY_FON_CP_LIST); k++) {
									if (spFon.getAsString(PARAM_KEY_FON_CP_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI).equals(MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()))) {
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, spFon.getAsString(PARAM_KEY_FON_CP_LIST, k, PARAM_KEY_FAIZ_ORANI));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , spFon.getAsString(PARAM_KEY_FON_CP_LIST, k, PARAM_KEY_VADE_SONU));
										bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , spFon.getAsString(PARAM_KEY_FON_CP_LIST, k, PARAM_KEY_ITFA_KURU));
										break;
									}
								}
							}
						}
						else if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(oyk.getIslemTuru())) {
							cpTemp = RedemptionUtil.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI, cpTemp.getAsString(PARAM_KEY_ODEME_ORANI));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ITFA_KURU , cpTemp.getAsString(PARAM_KEY_ODEME_DOVIZ_KURU));
							bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_VADE_SONU , cpTemp.getAsString(PARAM_KEY_ODEME_TARIHI));
						}
					}

					Iterator<OdemeYapilacakKiymetMiktari> it = oyk.getKiymetMiktarlari().iterator();
					BigDecimal miktar = BigDecimal.ZERO;
					while (it.hasNext()) {
						OdemeYapilacakKiymetMiktari oykm = it.next();
						miktar = miktar.add(oykm.getMiktar());
					}
					
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_REF_NO, oyk.getRefNo());
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ISIN, temp.getAsString(PARAM_KEY_ISIN));
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ISLEM_TURU, RedemptionUtil.getProcessTypeDesc(oyk.getIslemTuru()));
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_OBJID, oyk.getObjid());
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_TCMB_BAKIYESI, miktar.toString());
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_TCMB_RAPOR_FLAG, oyk.getTcmbRaporFlag());

					if (faizBuyukSifir &&
							(!bagout.existsBagKey(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI)
									|| (bagout.existsBagKey(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI) && (bagout.get(PARAM_KEY_OYK_LIST, i, PARAM_KEY_FAIZ_ORANI).toBigDecimal().compareTo(BigDecimal.ZERO) <= 0)))) {
						bagout.remove(PARAM_KEY_OYK_LIST, i);
					}
				}
			}
			else if (type.equals("ODEME_TUTARI_HESAPLA")) {
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if ("".equals(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);
				
				IK20.process_IK20_ODEME_TUTARI_HESAPLA(spout);

				createScreenMessage(bagout, "Ödeme Tutarı Hesaplama işlemi başarıyla tamamlanmıştır.");
			}
			else if (type.equals("ODEME_DETAY_GOSTER")) {
				SP odgSp = new SP();
				if ("".equals(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);
				
				odgSp.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString());
				odgSp.put(PARAM_KEY_OP_STAT, inbag.get(PARAM_KEY_OP_STAT).toString());
				odgSp = IK14.processOdemeDetayGoster(odgSp);
				bagout = SPUtil.copySPIntoCSBag(odgSp);
			}
			else if (type.equals("ONAYA_GONDER")) {
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if ("".equals(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);

				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK14_ENTRY));

				// odeme bilgilerinde guncelleme oldu mu kontrolu
				SP tmpSP = new SP();
				SPUtil.copyCSBagIntoSP(inbag, tmpSP);
				tmpSP.setServiceName(MksServiceEnum.IK20_CALCULATE_PAYMENT_AMOUNT);
				ServiceExecuter.execute(tmpSP);
				tmpSP = IK14.processOdemeDetayGoster(tmpSP);
				if (tmpSP.get(PARAM_KEY_TOPLAM_NOMINAL).toBigDecimal().compareTo(inbag.get(PARAM_KEY_TOPLAM_NOMINAL).toBigDecimal()) != 0)
					ExceptionHandler.throwCSException("Ödeme tutarında değişiklik olmuştur ödeme tutarı hesaplanmalıdır.");

				IK14.processIK14OnayaGonder(spout);
				createSuccessScreenMessage(bagout, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else if (type.equals("ONAY")) {
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if ("".equals(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);
				
				if ("".equals(inbag.get(PARAM_KEY_ISIN_DETAY).toString()))
					ExceptionHandler.throwCSException("Ödeme detayı gösterilmeden onay işlemi gerçekleştirilemez.");
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK14_APPROVE));

				IK14.processIK14Onay(spout);
				createSuccessScreenMessage(bagout, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else if (type.equals("DUZELTME")) {
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if ("".equals(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);
				
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK14_CORRECT));

				IK14.processIK14Duzeltme(spout);
				createSuccessScreenMessage(bagout, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
			else if (type.equals("IPTAL")) {
				if (StringUtils.isBlank(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
					ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);

				SPUtil.copyCSBagIntoSP(inbag, spout);
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK14_CANCEL));

				SP serviceSP = new SP();
				serviceSP.putAll(spout);
				serviceSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK14_CANCEL);
				ServiceExecuter.execute(serviceSP);

				createSuccessScreenMessage(bagout, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}
	
	private static String[] getIsinMicOidList(String isin) throws CSException {
		String[] isinMicOid = new String[2];
		try {
			SP temp = new SP();
			temp.put(PARAM_KEY_ISIN, isin);
			SP isinMicSp = RedemptionUtil.call_GET_DEFINED_ISINMIC(temp);
			int sizeIsinmic = isinMicSp.getSize(PARAM_KEY_ISIN_MIC);
			
			for (int k = 0; k < sizeIsinmic; k++)
				isinMicOid[k] = isinMicSp.getAsString(PARAM_KEY_ISIN_MIC, k, PARAM_KEY_ISIN_MIC_OID);

			if (sizeIsinmic == 0)
				ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
		}
		
		return isinMicOid;
	}
}