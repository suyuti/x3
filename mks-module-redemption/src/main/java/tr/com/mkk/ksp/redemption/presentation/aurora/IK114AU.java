package tr.com.mkk.ksp.redemption.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_AN_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GMS_CP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODM_KATSAYI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_DETAY_GOSTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_DETAY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OYK_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCMB_BAKIYESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCMB_RAPOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOPLAM_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOPLAM_ODEME_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_SONU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_SONU_DEGERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VDMK_CP_LIST;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.IK14;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymetMiktari;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class IK114AU extends AuroraScreenUI {
	
	private static List<String> islemTuruListesi = Collections.unmodifiableList(Arrays.asList(
			RedemptionConstants.ISLEM_TURU_ITFA,
			RedemptionConstants.ISLEM_TURU_KUPON,
			RedemptionConstants.ISLEM_TURU_ERKEN_ITFA,
			RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA,
			RedemptionConstants.ISLEM_TURU_ANAPARA,
			RedemptionConstants.ISLEM_TURU_EK_ODEME)); 
	
	public static final String ISIN_MIC_OID_QUERY_PARAM_1 = "isinMicOid1";
	public static final String ISIN_MIC_OID_QUERY_PARAM_2 = "isinMicOid2";
	public static final String ERROR_MESSAGE = ". seçili kayıt hata aldı : ";

	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AURORA_ITFA_IK114_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_AURORA_ITFA_IK114_PROCESS)
	public static CSBag process(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = new SP();
        boolean hasMsgOut = false;
		try {
			String secClassCode = "";
			String isinOid = null;
			SP cpTemp;
			String detClassCode = null;
			OdemeYapilacakKiymet oyk = null;
			StringBuilder screenMessage = new StringBuilder("");
			String errorMessage;
			
			int maxSelectedRowNumber = Integer.parseInt(CacheUtil.getGeneralParamValue(RedemptionConstants.GP_MAX_SELECTED_ROWS_FOR_IK114, "10"));

			String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
			
			String opStat = "";
			if (StringUtils.equals(RedemptionConstants.OP_TYPE_ENTRY, inbag.get(PARAM_KEY_OP_TYPE).toString()))
				opStat = RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS;
			else if(StringUtils.equals(RedemptionConstants.OP_TYPE_APPROVE, inbag.get(PARAM_KEY_OP_TYPE).toString()))
				opStat = RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB;
			
			if (type.equals(PARAM_KEY_LIST)) {

				boolean faizBuyukSifir = inbag.existsBagKey(PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR) && inbag.get(PARAM_KEY_FAIZ_ORANI_BUYUK_SIFIR).toBoolean();

				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("SELECT ");
				queryBuilder.append("    oyk, ");
				queryBuilder.append("    im.isin.objid, ");
				queryBuilder.append("    im.isin.isin, ");
				queryBuilder.append("    st.secTypeCode, ");
				queryBuilder.append("    sc.secClassCode, ");
				queryBuilder.append("    mbr.mbrId ");
				queryBuilder.append("FROM ");
				queryBuilder.append("    OdemeYapilacakKiymet oyk, ");
				queryBuilder.append("    IsinsMic im, ");
				queryBuilder.append("    Member mbr, ");
				queryBuilder.append("    SecType st, ");
				queryBuilder.append("    SecClasses sc ");
				queryBuilder.append("WHERE ");
				queryBuilder.append("    oyk.opStat = :opStat ");
				queryBuilder.append("    AND oyk.islemTuru IN (:islemTuruListesi) ");
				queryBuilder.append("    AND im.isin.mbrIdOid = mbr.objid ");
				queryBuilder.append("    AND oyk.isinMicOid = im.objid ");
				queryBuilder.append("    AND im.isin.detClassCode = st.secTypeCode ");
				queryBuilder.append("    AND st.secClassCodeOid = sc.objid ");
				queryBuilder.append("    AND EXISTS ( ");
				queryBuilder.append("        SELECT ob ");
				queryBuilder.append("    FROM ");
				queryBuilder.append("        OdemeBilgileri ob ");
				queryBuilder.append("    WHERE ");
				queryBuilder.append("       ob.odemeYapilacakKiymet = oyk.objid ");
				queryBuilder.append("       AND ob.opStat =:opStat ");
				queryBuilder.append("       AND ob.recordStatus = 'A') ");

						
				String odemeTarihi  	= "";
				String islemTuru    	= "";
				String kiymetSinifi    	= "";
				String ihracciUyeKodu   = "";
				String isin				= "";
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
				
				if(inbag.existsBagKey(PARAM_KEY_IHRACCI_UYE_KODU) && !inbag.get(PARAM_KEY_IHRACCI_UYE_KODU).toString().equals("")){
					ihracciUyeKodu = inbag.get(PARAM_KEY_IHRACCI_UYE_KODU).toString();
					queryBuilder.append(" and mbr.mbrId = :ihracciUyeKodu ");
				}
				
				if(inbag.existsBagKey(PARAM_KEY_KIYMET_SINIFI) && !inbag.get(PARAM_KEY_KIYMET_SINIFI).toString().equals("")){
					kiymetSinifi = inbag.get(PARAM_KEY_KIYMET_SINIFI).toString();
					queryBuilder.append(" and sc.secClassCode = :kiymetSinifi ");
				}				

				if (inbag.existsBagKey(PARAM_KEY_ISIN) && !inbag.get(PARAM_KEY_ISIN).toString().equals("") && isinMicOid[0] != null) {
					queryBuilder.append(" and oyk.isinMicOid in(:isinMicOid1,:isinMicOid2) ");
				}

				if (inbag.existsBagKey(PARAM_KEY_ISLEM_TURU) && !inbag.get(PARAM_KEY_ISLEM_TURU).toString().equals("")) {
					islemTuru = inbag.get(PARAM_KEY_ISLEM_TURU).toString();
					queryBuilder.append(" and oyk.islemTuru = :islemTuru ");
				}

				Session session = HibernateUtil.getSession();
				
				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				query.setParameterList(KSPQueryParameterConstants.QUERY_PARAM_ISLEM_TURU_LISTESI, islemTuruListesi);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, opStat);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ODEME_TARIHI, odemeTarihi);
				if (isinMicOid[0] != null) {
					query.setParameter(ISIN_MIC_OID_QUERY_PARAM_1, isinMicOid[0]);
					query.setParameter(ISIN_MIC_OID_QUERY_PARAM_2, isinMicOid[1]);
				}
				
				if (!StringUtils.isEmpty(islemTuru))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISLEM_TURU, islemTuru);
				
				if (!StringUtils.isEmpty(ihracciUyeKodu))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_IHRACCI_UYE_KODU, ihracciUyeKodu);

				if (!StringUtils.isEmpty(kiymetSinifi))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_KIYMET_SINIFI, kiymetSinifi);
				
				List<Object[]> oykList = query.list();
				Object[] items = null;
				for (int i = 0; i < oykList.size(); i++) {
					items = oykList.get(i);
					oyk = (OdemeYapilacakKiymet)items[0];
					isinOid = (String)items[1];
					isin = (String)items[2];
					detClassCode = (String)items[3];
					secClassCode = (String)items[4];
					ihracciUyeKodu = (String)items[5];

					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_SEC_CLASS_CODE, secClassCode);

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
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ISIN, isin);
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_IHRACCI_UYE_KODU, ihracciUyeKodu);
					bagout.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_KIYMET_SINIFI, secClassCode);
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
			else if (type.equals(RedemptionConstants.PARAM_KEY_ODEME_TUTARI_HESAPLA)) {
				checkSelectedRows(inbag, maxSelectedRowNumber);
				spout.setServiceName(MksServiceEnum.IK20_CALCULATE_PAYMENT_AMOUNT);
				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						spout.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(spout);
					}
				}
				createScreenMessage(bagout, "Ödeme Tutarı Hesaplama işlemi başarıyla tamamlanmıştır.");
			}
			else if (type.equals(RedemptionConstants.PARAM_KEY_ODEME_DETAY_GOSTER)) {
				if (!StringUtils.isEmpty(inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString()))
				{
					SP odgSp = new SP();
					odgSp.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID).toString());
					odgSp.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, inbag.get(KSPParameterConstants.PARAM_KEY_MEMBER_ID).toString());
					odgSp.put(KSPParameterConstants.PARAM_KEY_VADE_TARIHI, inbag.get(KSPParameterConstants.PARAM_KEY_VADE_TARIHI).toString());
					odgSp.put(PARAM_KEY_OP_STAT, opStat);
					odgSp = IK14.processOdemeDetayGoster(odgSp);
					bagout = SPUtil.copySPIntoCSBag(odgSp);
				}
			}
			else if (type.equals(RedemptionConstants.PARAM_KEY_ONAYA_GONDER)) {
				
				checkSelectedRows(inbag, maxSelectedRowNumber);
				SPUtil.copyCSBagIntoSP(inbag, spout);
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK114_ENTRY));
				spout.setServiceName(MksServiceEnum.IK114_PROCESS_SEND_APPROVE);
				SP tmpSP = new SP();
				int selectedIndex = 0;
				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						try {
							selectedIndex++;
							spout.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString());
							// odeme bilgilerinde guncelleme oldu mu kontrolu
							tmpSP.clear();
							tmpSP.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString());
							tmpSP.put(PARAM_KEY_OP_STAT, opStat);
							tmpSP.setServiceName(MksServiceEnum.IK20_CALCULATE_PAYMENT_AMOUNT);
							ServiceExecuter.executeInNewTx(tmpSP);
							tmpSP.setServiceName(MksServiceEnum.IK114_PROCESS_PAYMENT_DETAIL_VIEW);
							tmpSP = ServiceExecuter.executeInNewTx(tmpSP);
							if (tmpSP.get(PARAM_KEY_TOPLAM_NOMINAL).toBigDecimal().compareTo(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_TOPLAM_NOMINAL).toBigDecimal()) != 0)
								ExceptionHandler.throwCSException(selectedIndex + ". seçili kayıt için ödeme tutarında değişiklik olmuştur ödeme tutarı hesaplanmalıdır.");
							ServiceExecuter.executeInNewTx(spout);
						}
						catch (Exception e) {
							errorMessage = selectedIndex + ERROR_MESSAGE + e.getMessage();
							screenMessage.append(errorMessage + "\n");
							MkkLogger.log(MkkLevel.WARN, errorMessage, e);
						}
					}
				}
				hasMsgOut = true;
			}
			else if (type.equals(RedemptionConstants.PARAM_KEY_ONAY)) {
				
				checkSelectedRows(inbag, maxSelectedRowNumber);
				SPUtil.copyCSBagIntoSP(inbag, spout);
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK114_APPROVE));
				SP odgSp = new SP();
				String oykOid = "";
				int selectedIndex = 0;
												
				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						oykOid = inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString();
						odgSp.clear();
						odgSp.setServiceName(MksServiceEnum.IK114_PROCESS_PAYMENT_DETAIL_VIEW);
						odgSp.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, oykOid);
						odgSp.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, inbag.get(PARAM_KEY_OYK_LIST,i,KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_KODU).toString());
						odgSp.put(KSPParameterConstants.PARAM_KEY_VADE_TARIHI, inbag.get(PARAM_KEY_OYK_LIST,i,KSPParameterConstants.PARAM_KEY_ODEME_TARIHI).toString());
						odgSp.put(PARAM_KEY_OP_STAT, opStat);
						
						inbag.put(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ODEME_DETAY_GOSTER, SPUtil.copySPIntoCSBag(ServiceExecuter.execute(odgSp)));
					}
				}				
				
				SP executeSP = new SP();

				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						try {
							selectedIndex++;
							oykOid = inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString();
							odgSp = SPUtil.copyCSBagToSP(inbag.get(PARAM_KEY_OYK_LIST, i, PARAM_KEY_ODEME_DETAY_GOSTER).toCSBag());
							
							executeSP.clear();
							
							executeSP.setServiceName(MksServiceEnum.IK114_PROCESS_APPROVE);
							
							executeSP.putAll(spout);
							for(int t=0;t<odgSp.getSize(PARAM_KEY_ODEME_DETAY_LIST);t++) {
								executeSP.put(PARAM_KEY_TABLE,t,PARAM_KEY_UYE_KODU,odgSp.get(PARAM_KEY_ODEME_DETAY_LIST,t,PARAM_KEY_UYE_KODU));
								executeSP.put(PARAM_KEY_TABLE,t,PARAM_KEY_ODEME_TUTARI,odgSp.get(PARAM_KEY_ODEME_DETAY_LIST,t,PARAM_KEY_ODEME_TUTARI));
							}
							executeSP.put(PARAM_KEY_TOPLAM_ODEME_TUTARI, odgSp.get(PARAM_KEY_TOPLAM_ODEME_TUTARI).toBigDecimal());	
							executeSP.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, oykOid);
							ServiceExecuter.executeInNewTx(executeSP);
						}
						catch (Exception e) {
							errorMessage = selectedIndex + ERROR_MESSAGE + e.getMessage();
							screenMessage.append(errorMessage + "\n");
							MkkLogger.log(MkkLevel.WARN, errorMessage, e);							
						}
					}
				}				
				hasMsgOut = true;
			}
			else if (type.equals(RedemptionConstants.PARAM_KEY_IPTAL)) {
				checkSelectedRows(inbag, maxSelectedRowNumber);
				SPUtil.copyCSBagIntoSP(inbag, spout);
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK114_CANCEL));
				spout.setServiceName(MksServiceEnum.DIBS_ITFA_IK14_CANCEL);
				int selectedIndex = 0;
				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						try {
							selectedIndex++;
							spout.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString());
							ServiceExecuter.executeInNewTx(spout);
						}
						catch (Exception e) {
							errorMessage = selectedIndex + ERROR_MESSAGE + e.getMessage();
							screenMessage.append(errorMessage + "\n");
							MkkLogger.log(MkkLevel.WARN, errorMessage, e);
						}
					}
				}
				hasMsgOut = true;
			}
			else if (type.equals(RedemptionConstants.PARAM_KEY_DUZELTME)) {
				checkSelectedRows(inbag, maxSelectedRowNumber);
				SPUtil.copyCSBagIntoSP(inbag, spout);
				spout.putAll(createMessage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK114_CORRECT));
				spout.setServiceName(MksServiceEnum.IK114_PROCESS_EDIT);
				int selectedIndex = 0;
				for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
					if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
						try {
							selectedIndex++;
							spout.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_OBJID).toString());
							ServiceExecuter.executeInNewTx(spout);
						}
						catch (Exception e) {
							errorMessage = selectedIndex + ERROR_MESSAGE + e.getMessage();
							screenMessage.append(errorMessage + "\n");
							MkkLogger.log(MkkLevel.WARN, errorMessage, e);
						}
					}
				}
				hasMsgOut = true;
			}
			
			
			if(hasMsgOut)
				createSuccessScreenMessage(bagout, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID),screenMessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}
	
	private static void checkSelectedRows(CSBag inbag, int maxSelectedRowNumber) throws CSException, KSPException {
		int selectedIndex = 0;
		
		Set<String> userMap = new HashSet<>();
		
		for(int i=0;i<inbag.getSize(PARAM_KEY_OYK_LIST);i++) {
			if(StringUtils.equals(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_CHECK).toString(),"1")) {
				if(!userMap.isEmpty() && !userMap.contains(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_IHRACCI_UYE_KODU).toString()))
					throw new KSPException(ErrorConstants.IK76_errorCode,"Tek bir ihraççı üye ile toplu ödeme yapılabilir.");
				else
					userMap.add(inbag.get(PARAM_KEY_OYK_LIST,i,PARAM_KEY_IHRACCI_UYE_KODU).toString());
				selectedIndex++;
			}
		}
		if (selectedIndex==0)
			ExceptionHandler.throwCSException(RedemptionConstants.WARNING_NO_RECORD_SELECTED);
		
		if (selectedIndex>maxSelectedRowNumber)
			ExceptionHandler.throwCSException(maxSelectedRowNumber + RedemptionConstants.WARNING_MAX_RECORD_SELECTED);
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