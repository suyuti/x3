package tr.com.mkk.ksp.ecommodity.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.intface.KspServiceParamConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US68WS {
	
	
	private static final String SERVICE_PARAM_REQUEST_TRANSACTION_LIST = "transactionList";
	private static final String SERVICE_PARAM_REQUEST_TRANSACTION = "transaction";
	
	private static final String SERVICE_PARAM_REQUEST_GROUP_LIST = "groupList";
	private static final String SERVICE_PARAM_REQUEST_GROUP = "group";	
	
	US68WS(){}
	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_TOB_EC_TRANSACTION_LIST)
	public static SP processEcTransactionList(SP spin) throws KSPException{
		try {
			SP resultSP = getEcTransactionList(spin);
			
			if (spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE))
				return resultSP;
			
			String serviceXmlResult = resultSP.convert2ServiceXml(SERVICE_PARAM_REQUEST_GROUP_LIST, "tbs");
			return new SP().put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static SP getEcTransactionList(SP spin) throws KSPException {
		
		SP spout = new SP();
		try {
			
			String mernis = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MERNIS);
			String taxNo = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_TAX_NO);
			String isin = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ISIN);
			String secTypeDesc = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC);
			
			if (StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.US170_errorCode, "TCKN ya da VKN değerinden biri girilmiş olmalıdır.");
			
			
			int days = Integer.parseInt(CacheUtil.getGeneralParamValue("US68_TRANSACTION_DAYS", "150"));
			
			List<String> entryInstCodeList = Arrays.asList(CacheUtil.getGeneralParamValue("US68_ENTRY_INST_CODE_LIST", "USIHC").trim().split(","));
			List<String> exitInstCodeList = Arrays.asList(CacheUtil.getGeneralParamValue("US68_EXIT_INST_CODE_LIST", "USIPG,USALS,RTSAT").trim().split(","));


			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("SELECT * FROM ( ");
			queryBuilder.append("SELECT");
			queryBuilder.append("    INV.MERNIS TCKN,");
			queryBuilder.append("    INV.TAX_NO VKN,");
			queryBuilder.append("    NVL2 (INV.TITLE,");
			queryBuilder.append("    INV.TITLE,");
			queryBuilder.append("    INV.FIRST_NAME || ' ' || INV.LAST_NAME),");
			queryBuilder.append("    ST.SEC_TYPE_DESC,");
			queryBuilder.append("    'ÇIKIŞ',");
			queryBuilder.append("    to_char(T.TRANSACTION_DATE,'DD/MM/YYYY'),");
			queryBuilder.append("    T.TRANSACTION_TIME,");
			queryBuilder.append("    T.TRANSACTION_ID,");
			queryBuilder.append("    IC.INST_CODE_DESC,");
			queryBuilder.append("    I.ISIN ISIN,");
			queryBuilder.append("    I.ISIN_DESC,");
			queryBuilder.append("    EID.HARVEST_DATE,");
			queryBuilder.append("    to_char(EID.LAST_DEPOSIT_DATE,'DD/MM/YYYY'),");
			queryBuilder.append("    M.MBR_ID,");
			queryBuilder.append("    AIM.MBR_ACC_NO,");
			queryBuilder.append("    T.AMOUNT ");
			queryBuilder.append("FROM");
			queryBuilder.append("    TRANSACTIONS T,");
			queryBuilder.append("    INST_CODES IC,");
			queryBuilder.append("    MEMBERS M,");
			queryBuilder.append("    ACCS_IN_MBRS AIM,");
			queryBuilder.append("    ACCOUNT_IDENTITIES AI,");
			queryBuilder.append("    INVESTORS INV,");
			queryBuilder.append("    ISINS I,");
			queryBuilder.append("    ISINS_MICS IM,");
			queryBuilder.append("    EC_ISIN_DETAIL EID,");
			queryBuilder.append("    SEC_TYPES ST, ");
			queryBuilder.append("    SEC_CLASSES SC ");
			queryBuilder.append("WHERE");
			queryBuilder.append("    T.FROM_MBR_ID_OID = M.OBJID");
			queryBuilder.append("    AND T.FROM_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AI.REGISTRY_NO_OID = INV.OBJID");
			queryBuilder.append("    AND T.ISIN_MIC_OID = IM.OBJID");
			queryBuilder.append("    AND I.OBJID = IM.ISIN_OID");
			queryBuilder.append("    AND IM.OBJID = EID.ISIN_MIC_OID");
			queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE");
			queryBuilder.append("    AND TRANSACTION_DATE >= TRUNC (SYSDATE - :days)");
			queryBuilder.append("    AND T.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND IC.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND M.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AIM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AI.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND INV.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND I.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND IM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND EID.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND ST.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND SC.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND SC.OBJID = ST.SEC_CLASS_CODE_OID");
			queryBuilder.append("    AND SC.SEC_CLASS_CODE = 'EUS'");
			queryBuilder.append("    AND IC.OBJID = T.INST_CODE_OID");			
			queryBuilder.append("    AND IC.INST_CODE in (:exitInstCodeList) ");
			
			if (StringUtils.isNotEmpty(mernis))
				queryBuilder.append("    AND INV.MERNIS = :mernis ");
			if (StringUtils.isNotEmpty(taxNo))
				queryBuilder.append("    AND INV.TAX_NO = :taxNo ");
			if (StringUtils.isNotEmpty(isin))
				queryBuilder.append("    AND I.ISIN = :isin");
			if (StringUtils.isNotEmpty(secTypeDesc))
				queryBuilder.append("    AND ST.SEC_TYPE_DESC = :secTypeDesc");
			
			queryBuilder.append(" UNION ALL");
			
			queryBuilder.append("  SELECT");
			queryBuilder.append("    INV.MERNIS TCKN,");
			queryBuilder.append("    INV.TAX_NO VKN,");
			queryBuilder.append("    NVL2 (INV.TITLE,");
			queryBuilder.append("    INV.TITLE,");
			queryBuilder.append("    INV.FIRST_NAME || ' ' || INV.LAST_NAME),");
			queryBuilder.append("    ST.SEC_TYPE_DESC,");
			queryBuilder.append("    'GIRIŞ',");
			queryBuilder.append("    to_char(T.TRANSACTION_DATE,'DD/MM/YYYY'),");
			queryBuilder.append("    T.TRANSACTION_TIME,");
			queryBuilder.append("    T.TRANSACTION_ID,");
			queryBuilder.append("    IC.INST_CODE_DESC,");
			queryBuilder.append("    I.ISIN ISIN,");
			queryBuilder.append("    I.ISIN_DESC,");
			queryBuilder.append("    EID.HARVEST_DATE,");
			queryBuilder.append("    to_char(EID.LAST_DEPOSIT_DATE,'DD/MM/YYYY'),");
			queryBuilder.append("    M.MBR_ID,");
			queryBuilder.append("    AIM.MBR_ACC_NO,");
			queryBuilder.append("    T.AMOUNT ");
			queryBuilder.append("FROM");
			queryBuilder.append("    TRANSACTIONS T,");
			queryBuilder.append("    INST_CODES IC,");
			queryBuilder.append("    MEMBERS M,");
			queryBuilder.append("    ACCS_IN_MBRS AIM,");
			queryBuilder.append("    ACCOUNT_IDENTITIES AI,");
			queryBuilder.append("    INVESTORS INV,");
			queryBuilder.append("    ISINS I,");
			queryBuilder.append("    ISINS_MICS IM,");
			queryBuilder.append("    EC_ISIN_DETAIL EID,");
			queryBuilder.append("    SEC_TYPES ST, ");
			queryBuilder.append("    SEC_CLASSES SC ");			
			queryBuilder.append("WHERE");
			queryBuilder.append("    T.TO_MBR_ID_OID = M.OBJID");
			queryBuilder.append("    AND T.TO_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID");
			queryBuilder.append("    AND AI.REGISTRY_NO_OID = INV.OBJID");
			queryBuilder.append("    AND T.ISIN_MIC_OID = IM.OBJID");
			queryBuilder.append("    AND I.OBJID = IM.ISIN_OID");
			queryBuilder.append("    AND IM.OBJID = EID.ISIN_MIC_OID");
			queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE");
			queryBuilder.append("    AND TRANSACTION_DATE >= TRUNC (SYSDATE - :days)");
			queryBuilder.append("    AND T.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND IC.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND M.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AIM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND AI.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND INV.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND I.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND IM.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND EID.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND ST.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND SC.RECORD_STATUS = 'A'");
			queryBuilder.append("    AND SC.OBJID = ST.SEC_CLASS_CODE_OID");
			queryBuilder.append("    AND SC.SEC_CLASS_CODE = 'EUS'");	
			queryBuilder.append("    AND IC.OBJID = T.INST_CODE_OID");			
			queryBuilder.append("    AND IC.INST_CODE IN (:entryInstCodeList)");
			
			if (StringUtils.isNotEmpty(mernis))
				queryBuilder.append("    AND INV.MERNIS = :mernis ");
			if (StringUtils.isNotEmpty(taxNo))
				queryBuilder.append("    AND INV.TAX_NO = :taxNo ");
			if (StringUtils.isNotEmpty(isin))
				queryBuilder.append("    AND I.ISIN = :isin");
			if (StringUtils.isNotEmpty(secTypeDesc))
				queryBuilder.append("    AND ST.SEC_TYPE_DESC = :secTypeDesc");
			
			queryBuilder.append(" )   ORDER BY 1,2,3,4 ");
			
			Session session = HibernateUtil.getSession();
			
			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setMaxResults(Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GP_OI_TOB_SERVICE_MAX_RESULT, "5000")));
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_DAYS, days);
			
			if (StringUtils.isNotEmpty(mernis))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MERNIS, mernis);
			if (StringUtils.isNotEmpty(taxNo))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TAX_NO, taxNo);
			if (StringUtils.isNotEmpty(isin))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN, isin);
			if (StringUtils.isNotEmpty(secTypeDesc))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_DESC, secTypeDesc);
			
			query.setParameterList("entryInstCodeList", entryInstCodeList);
			query.setParameterList("exitInstCodeList", exitInstCodeList);
			
			List<Object[]> list = query.list();
			
			SP infoSP = new SP();
			SP contentSP = new SP();
			int index = 0;
			int groupIndex = 0;
			String tckn;
			String vkn;
			String title;
			String secType;
			String key;
			Set<String> group = new HashSet<>();
			SP groupSP = new SP();
			SP groupListSP = new SP();
			int groupListIndex = 0;
			for(Object[] row : list) {
				tckn = Tools.defaultEmptyIfNull(row[0]);
				vkn = Tools.defaultEmptyIfNull(row[1]);
				title = Tools.defaultEmptyIfNull(row[2]);
				secType = Tools.defaultEmptyIfNull(row[3]);
				key = tckn + vkn + title + secType;
				
				infoSP.clear();
				
				if(!group.contains(key) || group.isEmpty()) {
					
					if(!contentSP.isEmpty()) {
						groupSP.putTableCell(SERVICE_PARAM_REQUEST_TRANSACTION_LIST, groupIndex, SERVICE_PARAM_REQUEST_TRANSACTION_LIST, contentSP);
					    groupIndex ++;
						contentSP.clear();
						index = 0;
					}
					
					if (!groupSP.isEmpty()) {
						groupListSP.putTableCell(SERVICE_PARAM_REQUEST_GROUP, groupListIndex, SERVICE_PARAM_REQUEST_GROUP, groupSP);
						groupListIndex++;
						groupSP.clear();
						groupIndex = 0;
					}
					
					groupSP.put(KspServiceParamConstants.SERVICE_KEY_MERNIS, 					tckn);
					groupSP.put(KspServiceParamConstants.SERVICE_KEY_TAX_NO, 					vkn);
					groupSP.put(KspServiceParamConstants.SERVICE_KEY_NAME_SURNAME_TITLE, 		title);
					groupSP.put(KspServiceParamConstants.SERVICE_KEY_SEC_TYPE, 					secType);					

				    group.add(key);
				}				
				
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_DIRECTION, 						Tools.defaultEmptyIfNull(row[4]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_DATE, 				Tools.defaultEmptyIfNull(row[5]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_TIME, 				Tools.defaultEmptyIfNull(row[6]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_MKK_NO, 			Tools.defaultEmptyIfNull(row[7]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_INSTRUCTION_DESC, 				Tools.defaultEmptyIfNull(row[8]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN, 							Tools.defaultEmptyIfNull(row[9]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC, 						Tools.defaultEmptyIfNull(row[10]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD, 				Tools.defaultEmptyIfNull(row[11]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE, 				Tools.defaultEmptyIfNull(row[12]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE, 					Tools.defaultEmptyIfNull(row[13]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO, 					Tools.defaultEmptyIfNull(row[14]));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_AMOUNT, 			Tools.defaultEmptyIfNull(row[15]));
				
				contentSP.putTableCell(SERVICE_PARAM_REQUEST_TRANSACTION, index, SERVICE_PARAM_REQUEST_TRANSACTION, infoSP);
				
				index++;
				
			}

			if(!contentSP.isEmpty()) {
				groupSP.putTableCell(SERVICE_PARAM_REQUEST_TRANSACTION_LIST, groupIndex, SERVICE_PARAM_REQUEST_TRANSACTION_LIST, contentSP);
				groupListSP.putTableCell(SERVICE_PARAM_REQUEST_GROUP, groupListIndex, SERVICE_PARAM_REQUEST_GROUP, groupSP);
			}
			
			spout.putAll(groupListSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "US68WS >> getEcTransactionList error occured: ", e);
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

}
