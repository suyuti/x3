package tr.com.mkk.ksp.ecommodity.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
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
public class US78WS {
	
	
	private static final String SERVICE_PARAM_REQUEST_DGS_LIST = "dgsList";
	private static final String SERVICE_PARAM_REQUEST_DGS = "dgs";
	
	private static final String SERVICE_PARAM_REQUEST_GROUP_LIST = "groupList";
	private static final String SERVICE_PARAM_REQUEST_GROUP = "group";	
	
	US78WS(){}
	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_TOB_EC_DGS_LIST)
	public static SP processEcTransactionList(SP spin) throws KSPException{
		try {
			SP resultSP = getEcDgsList(spin);
			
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
	
	public static SP getEcDgsList(SP spin) throws KSPException {
		
		SP spout = new SP();
		PreparedStatement statement = null;
		Connection connection = null;
		ResultSet result = null;
		try {
			
			String mernis = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MERNIS);
			String taxNo = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_TAX_NO);
			String isin = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ISIN);
			String secTypeDesc = spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC);
			
			if (StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.US170_errorCode, "TCKN ya da VKN değerinden biri girilmiş olmalıdır.");
						
			if (StringUtils.isEmpty(secTypeDesc))
				throw new KSPException(ErrorConstants.US172_errorCode, "Kıymet tipi girilmiş olmalıdır.");

			StringBuilder queryBuilder = new StringBuilder();
						
			queryBuilder.append("SELECT");
			queryBuilder.append("   I.MERNIS TCKN,");
			queryBuilder.append("   I.TAX_NO VKN,");
			queryBuilder.append("   TRIM (I.FIRST_NAME || ' ' || I.LAST_NAME || ' ' || I.TITLE) AD_SOYAD_UNVAN,");
			queryBuilder.append("   ST.SEC_TYPE_DESC,");
			queryBuilder.append("   TO_CHAR (TRANSFORM_DATE, 'dd/MM/YYYY'),");
			queryBuilder.append("   S.ISIN ISIN,");
			queryBuilder.append("   S.ISIN_DESC,");
			queryBuilder.append("   EI.HARVEST_DATE,");
			queryBuilder.append("   TO_CHAR (EI.LAST_DEPOSIT_DATE, 'dd/MM/YYYY'),");
			queryBuilder.append("   M.MBR_ID,");
			queryBuilder.append("   M.TITLE MBR_TITLE,");
			queryBuilder.append("   AIM.MBR_ACC_NO,");
			queryBuilder.append("   TO_CHAR (DEPO_DATE, 'dd/MM/YYYY') SON_DEPO_GIRIS,");
			queryBuilder.append("   TRANSFORM_DATE - DEPO_DATE + 1 DGS,");
			queryBuilder.append("   SUM (AMOUNT) ");
			queryBuilder.append(" FROM ");
			queryBuilder.append("   ELUS_ISIN_BALANCE_NET A,");
			queryBuilder.append("   ACCS_IN_MBRS AIM,");
			queryBuilder.append("   ACCOUNT_IDENTITIES AI,");
			queryBuilder.append("   INVESTORS I,");
			queryBuilder.append("   EC_ISIN_DETAIL EI,");
			queryBuilder.append("   ISINS_MICS IM,");
			queryBuilder.append("   ISINS S,");
			queryBuilder.append("   MEMBERS M,");
			queryBuilder.append("   SEC_TYPES ST");
			queryBuilder.append(" WHERE ");
			queryBuilder.append("   A.TRANSFORM_DATE = TRUNC (SYSDATE - 1)");
			queryBuilder.append("   AND A.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append("   AND A.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID");
			queryBuilder.append("   AND AI.REGISTRY_NO_OID = I.OBJID");
			queryBuilder.append("   AND A.ISIN_MIC_OID = IM.OBJID");
			queryBuilder.append("   AND IM.ISIN_OID = S.OBJID");
			queryBuilder.append("   AND A.ISIN_MIC_OID = EI.ISIN_MIC_OID");
			queryBuilder.append("   AND AIM.MBR_ID_OID = M.OBJID");
			queryBuilder.append("   AND S.DET_CLASS_CODE = ST.SEC_TYPE_CODE");
			queryBuilder.append("   AND AIM.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND AI.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND I.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND A.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND EI.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND IM.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND S.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND M.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND ST.RECORD_STATUS = 'A'");

			if (StringUtils.isNotEmpty(mernis))
				queryBuilder.append("   AND I.MERNIS = ? ");
			if (StringUtils.isNotEmpty(taxNo))
				queryBuilder.append("   AND I.TAX_NO = ? ");
			if (StringUtils.isNotEmpty(isin))
				queryBuilder.append("   AND S.ISIN = ? ");
			if (StringUtils.isNotEmpty(secTypeDesc))
				queryBuilder.append("   AND ST.SEC_TYPE_DESC = ? ");
			
			queryBuilder.append(" GROUP BY");
			queryBuilder.append("   I.MERNIS,");
			queryBuilder.append("   I.TAX_NO,");
			queryBuilder.append("   TRIM (I.FIRST_NAME || ' ' || I.LAST_NAME || ' ' || I.TITLE),");
			queryBuilder.append("   ST.SEC_TYPE_DESC,");
			queryBuilder.append("   TO_CHAR (TRANSFORM_DATE,'dd/MM/YYYY'),");
			queryBuilder.append("   S.ISIN,");
			queryBuilder.append("   S.ISIN_DESC,");
			queryBuilder.append("   EI.HARVEST_DATE,");
			queryBuilder.append("   TO_CHAR (EI.LAST_DEPOSIT_DATE,'dd/MM/YYYY'),");
			queryBuilder.append("   M.MBR_ID,");
			queryBuilder.append("   M.TITLE,");
			queryBuilder.append("   AIM.MBR_ACC_NO,");
			queryBuilder.append("   TO_CHAR (DEPO_DATE,'dd/MM/YYYY'),");
			queryBuilder.append("   TRANSFORM_DATE - DEPO_DATE + 1");
			queryBuilder.append("   ORDER BY 1,2,3,4 ");
						
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			statement = connection.prepareStatement(queryBuilder.toString());
			
			statement.setMaxRows(Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GP_OI_TOB_SERVICE_MAX_RESULT, "5000")));
			
			int paramIndex = 1;
			if (StringUtils.isNotEmpty(mernis))
				statement.setString(paramIndex++, mernis);
			if (StringUtils.isNotEmpty(taxNo))
				statement.setString(paramIndex++, taxNo);
			if (StringUtils.isNotEmpty(isin))
				statement.setString(paramIndex++, isin);
			if (StringUtils.isNotEmpty(secTypeDesc))
				statement.setString(paramIndex++, secTypeDesc);
			
			result = statement.executeQuery();
			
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
			while(result.next()) {
				tckn = Tools.defaultEmptyIfNull(result.getString(1));
				vkn = Tools.defaultEmptyIfNull(result.getString(2));
				title = Tools.defaultEmptyIfNull(result.getString(3));
				secType = Tools.defaultEmptyIfNull(result.getString(4));
				key = tckn + vkn + title + secType;
				
				infoSP.clear();
				
				if(!group.contains(key) || group.isEmpty()) {
					
					if(!contentSP.isEmpty()) {
						groupSP.putTableCell(SERVICE_PARAM_REQUEST_DGS_LIST, groupIndex, SERVICE_PARAM_REQUEST_DGS_LIST, contentSP);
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
				
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_PROCESS_DATE, 					Tools.defaultEmptyIfNull(result.getString(5)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN, 							Tools.defaultEmptyIfNull(result.getString(6)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC, 						Tools.defaultEmptyIfNull(result.getString(7)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD, 				Tools.defaultEmptyIfNull(result.getString(8)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE, 				Tools.defaultEmptyIfNull(result.getString(9)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE, 					Tools.defaultEmptyIfNull(result.getString(10)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE, 					Tools.defaultEmptyIfNull(result.getString(11)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO, 					Tools.defaultEmptyIfNull(result.getString(12)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ELUS_STOCK_ENTRY_DATE, 		    Tools.defaultEmptyIfNull(result.getString(13)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ELUS_WAREHOUSE_CUSTODY_DATE, 	Tools.defaultEmptyIfNull(result.getString(14)));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_AMOUNT, 						Tools.defaultEmptyIfNull(result.getBigDecimal(15)));

				contentSP.putTableCell(SERVICE_PARAM_REQUEST_DGS, index, SERVICE_PARAM_REQUEST_DGS, infoSP);
				
				index++;
				
			}

			if(!contentSP.isEmpty()) {
				groupSP.putTableCell(SERVICE_PARAM_REQUEST_DGS_LIST, groupIndex, SERVICE_PARAM_REQUEST_DGS_LIST, contentSP);
				groupListSP.putTableCell(SERVICE_PARAM_REQUEST_GROUP, groupListIndex, SERVICE_PARAM_REQUEST_GROUP, groupSP);
			}
			
			spout.putAll(groupListSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "US78WS >> getEcDgsList error occured: ", e);
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, statement, result);
		}
		return spout;
	}

}
