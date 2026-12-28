package tr.com.mkk.ksp.distress.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOKE_TUTAR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISTRESS_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTIVE_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXEC_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_KOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIKTAR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHA_BILGILERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHA_KOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHA_SIRA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SGK_KOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TUR_KOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TUTAR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TRANSACTION_DATE;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.distress.internal.DistressUtil;

@Component(name = MksComponent.Distress)
public class HC72WS {

	private static final String TAG_NAME_SHA = "sha";
	private static final int MAX_SHA_NO = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MAX_SHA_NO", "30").getKeyValue());

	@SuppressWarnings("unchecked")
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_HC_GET_DISTRESS_TRANSACTIONS)
	public SP getDistressTransactions(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String opType          = spIn.getAsStringNotFound(PARAM_KEY_OP_TYPE);
			String accNo           = spIn.getAsStringNotFound(PARAM_KEY_ACC_NO);
			String registryNo      = spIn.getAsStringNotFound(PARAM_KEY_REGISTRY_NO);
			String transactionDate = spIn.getAsString(PARAM_KEY_TRANSACTION_DATE);
			String memberID        = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			
			if (StringUtils.isNotBlank(accNo)) {
				SP accountSP = new SP();
				accountSP.put(PARAM_KEY_ACC_NO    , accNo);
				accountSP.put(PARAM_KEY_MEMBER_ID , memberID);
				accountSP = DistressUtil.getAccount(accountSP);
				if (accountSP.isEmpty())
					throw new KSPException(ErrorConstants.TM992_errorCode, "Hesap Numarası MKS sisteminde bulunamadı");
			}

			if (StringUtils.isNotBlank(registryNo)) {
				SP registryNoSP = DistressUtil.getInvestorByRegNo(registryNo, KSPConstants.HEPSI);
				if (!registryNoSP.existsAndNotBlank(PARAM_KEY_INV_OID))
					throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil bulunamadı");
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT DECODE(DT.OP_TYPE,'G','HACIZ KOYMA','C','HACIZ KALDIRMA') OP_TYPE, ");
			queryBuilder.append("       INVS.REGISTRY_NO REGISTRY_NO, ");
			queryBuilder.append("       INVS.FIRST_NAME FIRST_NAME, ");
			queryBuilder.append("       INVS.LAST_NAME LAST_NAME, ");
			queryBuilder.append("       INVS.TITLE TITLE, ");
			queryBuilder.append("       DI.EXECUTIVE_OFFICE EXECUTIVE_OFFICE, ");
			queryBuilder.append("       DI.FILE_NO FILE_NO, ");
			queryBuilder.append("       TO_CHAR(DI.NOTICE_DATE,'yyyyMMdd') NOTICE_DATE, ");
			queryBuilder.append("       NVL(DI.CREDIT_AMOUNT,0) DISTRESS_AMOUNT, ");
			queryBuilder.append("       MBRS.MBR_ID MBR_ID, ");
			queryBuilder.append("       AIM.MBR_ACC_NO MBR_ACC_NO, ");
			queryBuilder.append("       DI.DIST_DESC DESCRIPTION, ");
			queryBuilder.append("       SA.SUB_ACC_CODE SUB_ACC_CODE, ");
			queryBuilder.append("       SA.SUB_ACC_DESC SUB_ACC_DESC, ");
			queryBuilder.append("       MCS.MIC MIC, ");
			queryBuilder.append("       ISNS.ISIN ISIN, ");
			queryBuilder.append("       SAD.ADD_DEF_CODE ADD_DEF_CODE, ");
			queryBuilder.append("       TO_CHAR(DT.TRANSACTION_DATE,'yyyyMMdd') TRANSACTION_DATE, ");
			queryBuilder.append("       NVL(DT.AMOUNT,0) AMOUNT, ");
			queryBuilder.append("       NVL(DT.EXEC_AMOUNT,0) EXEC_AMOUNT, ");
			queryBuilder.append("       TO_CHAR(DT.EXCH_PRICE_DATE,'yyyyMMdd') EXCH_PRICE_DATE, ");
			queryBuilder.append("       NVL(DT.TRL_AMOUNT,0) TRL_AMOUNT, ");
			queryBuilder.append("       (SELECT NVL(CLOSING_PRICE_S2,0) FROM SECURITY_PRICES WHERE RECORD_STATUS = 'A' AND ISIN_MIC_OID = DT.ISIN_MIC_OID AND EXCH_PRICE_DATE = DT.EXCH_PRICE_DATE) SECURITY_PRICE, ");
			queryBuilder.append("       DECODE(DT.TRANS_REASON, '', DECODE(DT.INST_OID, '', 'İŞTİRAK'), DT.TRANS_REASON) TRANS_REASON, ");
			queryBuilder.append("       DI.DIST_REASON DIST_REASON ");
			queryBuilder.append("  FROM DIST_LISTS DL, ");
			queryBuilder.append("       DIST_INFOS DI, ");
			queryBuilder.append("       DIST_TRANSACTIONS DT, ");
			queryBuilder.append("       MEMBERS MBRS, ");
			queryBuilder.append("       ACCS_IN_MBRS AIM, ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD, ");
			queryBuilder.append("       ISINS_MICS IM, ");
			queryBuilder.append("       ISINS ISNS, ");       
			queryBuilder.append("       MICS MCS, ");
			queryBuilder.append("       SUB_ACCOUNTS SA, ");
			queryBuilder.append("       INVESTORS INVS, ");
			queryBuilder.append("       (SELECT DT.OBJID DT_OBJID, DI.OBJID DI_OBJID FROM DIST_INFOS DI, DIST_TRANSACTIONS DT WHERE DT.RELATED_REF_OID = DI.OBJID ");
			queryBuilder.append("        UNION ALL");
			queryBuilder.append("        SELECT DT.OBJID DT_OBJID, DRI.DIST_INFO_OID DI_OBJID FROM DIST_RMV_INFOS DRI, DIST_TRANSACTIONS DT WHERE DT.RELATED_REF_OID = DRI.OBJID ) TEMP ");
			queryBuilder.append(" WHERE DL.RECORD_STATUS           = 'A' ");
			queryBuilder.append("   AND DI.RECORD_STATUS           = 'A' ");
			queryBuilder.append("   AND DT.RECORD_STATUS           = 'A' ");
			queryBuilder.append("   AND MBRS.RECORD_STATUS         = 'A' ");
			queryBuilder.append("   AND AIM.RECORD_STATUS          = 'A' ");
			queryBuilder.append("   AND SAD.RECORD_STATUS          = 'A' ");
			queryBuilder.append("   AND IM.RECORD_STATUS           = 'A' ");
			queryBuilder.append("   AND ISNS.RECORD_STATUS         = 'A' ");
			queryBuilder.append("   AND MCS.RECORD_STATUS          = 'A' ");
			queryBuilder.append("   AND SA.RECORD_STATUS           = 'A' ");
			queryBuilder.append("   AND INVS.RECORD_STATUS         = 'A' ");
			queryBuilder.append("   AND TEMP.DT_OBJID              = DT.OBJID           ");
			queryBuilder.append("   AND TEMP.DI_OBJID              = DI.OBJID           ");
			queryBuilder.append("   AND DL.OBJID                   = DT.DIST_LIST_OID   ");			
			queryBuilder.append("   AND DI.INV_REGNO_OID           = INVS.OBJID         ");
			queryBuilder.append("   AND DL.FROM_CSD_ACC_ID_OID     = AIM.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND DL.FROM_MBR_ID_OID         = AIM.MBR_ID_OID     ");
			queryBuilder.append("   AND DL.FROM_MBR_ID_OID         = MBRS.OBJID         ");
			queryBuilder.append("   AND DL.FROM_SUB_ACC_ID_OID     = SA.OBJID           ");
			queryBuilder.append("   AND DT.ISIN_MIC_OID            = IM.OBJID           ");
			queryBuilder.append("   AND IM.ISIN_OID                = ISNS.OBJID         ");
			queryBuilder.append("   AND IM.MIC_OID                 = MCS.OBJID          ");        
			queryBuilder.append("   AND DT.ADD_DEF_CODE_OID        = SAD.OBJID          ");
			queryBuilder.append("   AND MBRS.MBR_ID                = :mbrId             ");
			queryBuilder.append("   AND TRUNC(DT.TRANSACTION_DATE) = :transactionDate   ");

			if (StringUtils.isNotBlank(registryNo))
				queryBuilder.append(" AND INVS.REGISTRY_NO = :registryNo ");

			if (StringUtils.isNotBlank(accNo))
				queryBuilder.append(" AND AIM.MBR_ACC_NO = :mbrAccNo ");

			if (StringUtils.isNotBlank(opType))
				queryBuilder.append(" AND DT.OP_TYPE = :opType ");

			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID, memberID);
			query.setParameter(QUERY_PARAM_TRANSACTION_DATE, new MKKDateTime(transactionDate).getTime());
			if (StringUtils.isNotBlank(registryNo))
				query.setParameter(QUERY_PARAM_REGISTRY_NO, registryNo);

			if (StringUtils.isNotBlank(accNo))
				query.setParameter(QUERY_PARAM_MBR_ACC_NO, accNo);

			if (StringUtils.isNotBlank(opType))
				query.setParameter(QUERY_PARAM_OP_TYPE, opType);

			List<Object[]> transcationList = query.list();
			int index = 0;
			for (Object[] record : transcationList) {
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_PROCESS_TYPE    , Tools.defaultEmptyIfNull(record[0]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_REGISTRY_NO     , Tools.defaultEmptyIfNull(record[1]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_FIRST_NAME      , Tools.defaultEmptyIfNull(record[2]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_LAST_NAME       , Tools.defaultEmptyIfNull(record[3]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TITLE           , Tools.defaultEmptyIfNull(record[4]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_EXECUTIVE_OFFICE, Tools.defaultEmptyIfNull(record[5]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_FILE_NO         , Tools.defaultEmptyIfNull(record[6]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_NOTICE_DATE     , Tools.defaultEmptyIfNull(record[7]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_DISTRESS_AMOUNT , Tools.defaultEmptyIfNull(record[8]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ID          , Tools.defaultEmptyIfNull(record[9]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ACC_NO      , Tools.defaultEmptyIfNull(record[10]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_DESCRIPTION     , Tools.defaultEmptyIfNull(record[11]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_SUB_ACC_CODE    , Tools.defaultEmptyIfNull(record[12]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_SUB_ACC_DESC    , Tools.defaultEmptyIfNull(record[13]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MIC             , Tools.defaultEmptyIfNull(record[14]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_ISIN            , Tools.defaultEmptyIfNull(record[15]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_ADD_DEF_CODE    , Tools.defaultEmptyIfNull(record[16]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TRANSACTION_DATE, Tools.defaultEmptyIfNull(record[17]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_AMOUNT          , Tools.defaultEmptyIfNull(record[18]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_EXEC_AMOUNT     , Tools.defaultEmptyIfNull(record[19]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_EXCH_PRICE_DATE , Tools.defaultEmptyIfNull(record[20]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TRL_AMOUNT      , Tools.defaultEmptyIfNull(record[21]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_SECURITY_PRICE  , Tools.defaultEmptyIfNull(record[22]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TRANS_REASON    , Tools.defaultEmptyIfNull(record[23]));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_DIST_REASON     , Tools.defaultEmptyIfNull(record[24]));
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.OI_HC_GET_CURRENT_SHA_INFO)
	public SP getCurrentShaInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			

			String hesapId = spIn.getAsStringNotFound(PARAM_KEY_HESAP_ID);
			String hin = spIn.getAsStringNotFound(PARAM_KEY_HIN);
			String sgkKod = spIn.getAsString(PARAM_KEY_SGK_KOD);
				
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ");
			queryBuilder.append("   ehchb.BLOKE_TUTAR_TRY AS blokeTutar,  ");
			queryBuilder.append("	ehchb.OID AS hesapID, ");
			queryBuilder.append("	ehchb.HESAP_NO AS hesapNo, ");
			queryBuilder.append("	ehchb.SUBE_AD AS subeAd, ");
			queryBuilder.append("	ehchb.SUBE_KOD AS subeKod, ");
			queryBuilder.append("	ehchb.TUR_KODU AS turKod, ");
			queryBuilder.append("	ehchb.KIYMET_ALT_HESAP AS altHesap, ");
			queryBuilder.append("	ehchb.KIYMET_UYE_KOD AS uyeKod, ");
			queryBuilder.append("	ehchb.KIYMET_KOD AS kiymetKod, ");
			queryBuilder.append("	ehchb.KIYMET_TUR AS kiymetTur, ");
			queryBuilder.append("	ehchb.KIYMET_EK_TANIM AS ekTanim, ");
			queryBuilder.append("	ehchb.KIYMET_MIKTAR AS miktar, ");
			queryBuilder.append("	ehchbd.ACIKLAMA AS aciklama , ");
			queryBuilder.append("	ehchbd.KOD AS shaKod, ");
			queryBuilder.append("	ehchbd.SIRA_NO AS shasira, ");
			queryBuilder.append("	ehchbd.TUTAR AS tutar ");
			queryBuilder.append("FROM ");
			queryBuilder.append("	EHACIZ_ENT_SGK.ENT_HACIZ_CVP ehc, ");
			queryBuilder.append("	EHACIZ_ENT_SGK.ENT_HACIZ_CVP_HESAP_BIL ehchb , ");
			queryBuilder.append("	EHACIZ_ENT_SGK.ENT_HACIZ_CVP_HESAP_BIL_DHA ehchbd ");
			queryBuilder.append("WHERE ");
			queryBuilder.append("	ehchb.HACIZ_CEVAP_OID = ehc.OID ");
			queryBuilder.append("	AND ehchbd.HACIZ_CEVAP_HESAP_BILGI_OID = ehchb.OID ");
			queryBuilder.append("	AND ehchbd.SIRA_NO <= " + MAX_SHA_NO );
			queryBuilder.append("	AND ehc.GONDERIM_DURUMU = 'ON' ");
			
			if (StringUtils.isNotBlank(hin))
				queryBuilder.append("	AND ehc.HBNO =:hin ");

			if (StringUtils.isNotBlank(sgkKod))
				queryBuilder.append("	AND ehc.VDKODU =:sgkKod ");

			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(hin))
				query.setParameter("hin", hin);

			if (StringUtils.isNotBlank(sgkKod))
				query.setParameter("sgkKod", sgkKod);

			List<Object[]> result = query.list();
			
			if(result.isEmpty())
				throw new KSPException("8000", "Sorgulanan bilgilere karşılık kayıt yoktur.");

			Map<Object, HashMap<Object, Object>> hesapMap = new LinkedHashMap<>();
			for (Object[] record : result) {
				Object hesapIdKey = record[1];

				HashMap<Object, Object> hesapRow = hesapMap.get(hesapIdKey);
				if (hesapRow == null) {
					hesapRow = new HashMap<>();
					hesapRow.put(PARAM_KEY_HESAP_ID, Tools.defaultEmptyIfNull(record[1]));
					hesapRow.put(PARAM_KEY_HESAP_NO, Tools.defaultEmptyIfNull(record[2]));
					hesapRow.put(PARAM_KEY_BLOKE_TUTAR, Tools.defaultEmptyIfNull(record[0]));
					hesapRow.put(PARAM_KEY_SUBE_ADI, Tools.defaultEmptyIfNull(record[3]));
					hesapRow.put(PARAM_KEY_SUBE_KODU, Tools.defaultEmptyIfNull(record[4]));
					hesapRow.put(PARAM_KEY_TUR_KOD, Tools.defaultEmptyIfNull(record[5]));

					HashMap<Object, Object> kiymetMap = new HashMap<>();
					kiymetMap.put(PARAM_KEY_ALT_HESAP, Tools.defaultEmptyIfNull(record[6]));
					kiymetMap.put(PARAM_KEY_UYE_KODU, Tools.defaultEmptyIfNull(record[7]));
					kiymetMap.put(PARAM_KEY_KIYMET_KOD, Tools.defaultEmptyIfNull(record[8]));
					kiymetMap.put(PARAM_KEY_KIYMET_TURU, Tools.defaultEmptyIfNull(record[9]));
					kiymetMap.put(PARAM_KEY_EK_TANIM, Tools.defaultEmptyIfNull(record[10]));
					kiymetMap.put(PARAM_KEY_MIKTAR, Tools.defaultEmptyIfNull(record[11]));
					hesapRow.put(PARAM_KEY_KIYMET, kiymetMap);

					HashMap<Object, Object> shaBilgileriMap = new HashMap<>();
					shaBilgileriMap.put(TAG_NAME_SHA, new ArrayList<HashMap<Object, Object>>());
					hesapRow.put(PARAM_KEY_SHA_BILGILERI, shaBilgileriMap);

					hesapMap.put(hesapIdKey, hesapRow);
				}

				@SuppressWarnings("unchecked")
				ArrayList<HashMap<Object, Object>> shaList = (ArrayList<HashMap<Object, Object>>) ((HashMap<Object, Object>) hesapRow.get(PARAM_KEY_SHA_BILGILERI)).get(TAG_NAME_SHA);

				HashMap<Object, Object> shaMap = new HashMap<>();
				shaMap.put(PARAM_KEY_ACIKLAMA, Tools.defaultEmptyIfNull(record[12]));
				shaMap.put(PARAM_KEY_SHA_KOD, Tools.defaultEmptyIfNull(record[13]));
				shaMap.put(PARAM_KEY_SHA_SIRA, Tools.defaultEmptyIfNull(record[14]));
				shaMap.put(PARAM_KEY_TUTAR, Tools.defaultEmptyIfNull(record[15]));
				shaList.add(shaMap);
			}

			if (!hesapMap.isEmpty()) {
				spOut.putObject(PARAM_KEY_HESAP_LIST, new ArrayList<>(hesapMap.values()));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}


}