package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_BRANCH_SUSPENDED_DATES_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_LAST_PAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_BRANCH_SUSPENDED_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_BRANCH_SUSPENDED_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OP_STAT;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.OrderByEnum;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.ApiPage;
import tr.com.mkk.ksp.common.paging.ApiPageResult;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

@Component(name = MksComponent.EcommodityTrade)
public class US274 implements KSPConstants {

	/**
	 * Lisanslı Depo Askıya Alınma Bilgileri Servisi
	 * 
	 * @author skilic
	 * @since 01-09-2024
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TURIB_GET_OE_TURIB_LD_SUSPENDED_INFOS)
	public SP getUnrealizedDebtReceivableInquiry(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String ldMemberCode = spIn.getAsStringNotFound(PARAM_KEY_LD_MBR_CODE);
			String branchCode   = spIn.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			String pageKeySP    = spIn.getAsStringNotFound(PARAM_KEY_PAGE_KEY);
			int pageSize        = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP425_OE_MAX_ROW", "100").getKeyValue());
			
			
			StringBuilder queryBuilder = new StringBuilder();

			Map.Entry<String, String> pageKey = new AbstractMap.SimpleEntry<>(PARAM_KEY_EC_BRANCH_SUSPENDED_DATES_ID,  pageKeySP);
			HashMap<String, String> paramMap = new HashMap<>();
			Optional<HashMap<String, OrderByEnum>> orderBy = Optional.empty();
 		
			queryBuilder.append(" SELECT EC_BRANCH_SUSPENDED_DATES_ID, ");
			queryBuilder.append("        M.MBR_ID AS ldMemberCode, ");
			queryBuilder.append("        M.TITLE AS ldMemberDesc, ");
			queryBuilder.append("        EB.BRANCH_CODE AS branchCode, ");
			queryBuilder.append("        EB.BRANCH_NAME AS branchName, ");
			queryBuilder.append("        TO_CHAR (ECDATE.START_DATE, 'yyyyMMdd') AS ecStartDate, ");
			queryBuilder.append("        TO_CHAR (ECDATE.END_DATE, 'yyyyMMdd') AS ecEndDate ");
			queryBuilder.append(" FROM EC_BRANCHES EB, ");
			queryBuilder.append("      EC_BRANCH_SUSPENDED_DATES ECDATE, ");
			queryBuilder.append("      MEMBERS M ");
			queryBuilder.append(" WHERE EB.OBJID = ECDATE.EC_BRANCH_OID ");
			queryBuilder.append("   AND EB.MBR_ID_OID = M.OBJID ");	
			queryBuilder.append("   AND ECDATE.OP_STAT ='ON' ");
			queryBuilder.append("   AND EB.RECORD_STATUS='A' ");
			queryBuilder.append("   AND ECDATE.RECORD_STATUS ='A' ");
			queryBuilder.append("   AND M.RECORD_STATUS='A' ");
			queryBuilder.append("   AND ECDATE.AP_FLAG ='A' ");
			

			if (StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_LD_MBR_CODE))) {
				queryBuilder.append("   AND M.MBR_ID = :ldMemberCode ");
				paramMap.put("ldMemberCode", ldMemberCode);
			}

			if (StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_BRANCH_CODE))) {
				queryBuilder.append("   AND EB.BRANCH_CODE = :branchCode ");
				paramMap.put("branchCode", branchCode);
			}
			Optional<HashMap<String, String>> parameters = Optional.of(paramMap);
			
			ApiPageResult result = ApiPage.getApiPageResult(queryBuilder.toString(), true, pageKey, parameters, orderBy,pageSize);

			if (result.getResultset() != null && !result.getResultset().isEmpty())
				for (int i = 0; i < result.getResultset().size(); i++) {
					Object[] row = result.getResultset().get(i);
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_CODE, Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_DESC, Tools.defaultEmptyIfNull(row[2]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE, Tools.defaultEmptyIfNull(row[3]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE_NAME, Tools.defaultEmptyIfNull(row[4]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_START_DATE, Tools.defaultEmptyIfNull(row[5]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_END_DATE, Tools.defaultEmptyIfNull(row[6]));
				}
			
			spOut.put(PARAM_KEY_PAGE_KEY, result.getPageKey());
			spOut.put(PARAM_KEY_IS_LAST_PAGE, result.getIsLastPage());
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.TURIB_GET_OE_TURIB_LD_SUSPENDED_INFOS_DETAILED)
	public SP getTuribLdSuspendedInfosDetailed(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String ldMemberCode = spIn.getAsStringNotFound(PARAM_KEY_LD_MBR_CODE);
			String branchCode   = spIn.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			String pageKeySP    = spIn.getAsStringNotFound(PARAM_KEY_PAGE_KEY);
			int pageSize        = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP425_OE_MAX_ROW", "100").getKeyValue());
			
			
			StringBuilder queryBuilder = new StringBuilder();

			Map.Entry<String, String> pageKey = new AbstractMap.SimpleEntry<>(PARAM_KEY_EC_BRANCH_SUSPENDED_DATES_ID,  pageKeySP);
			HashMap<String, String> paramMap = new HashMap<>();
			Optional<HashMap<String, OrderByEnum>> orderBy = Optional.empty();
 		
			queryBuilder.append("SELECT ");
			queryBuilder.append("EC_BRANCH_SUSPENDED_DATES_ID, ");
			queryBuilder.append("M.MBR_ID AS LD_UYE_KODU, ");
			queryBuilder.append("M.TITLE AS UYE_ACIKLAMASI, ");
			queryBuilder.append("EB.BRANCH_CODE AS SUBE_KODU, ");
			queryBuilder.append("EB.BRANCH_NAME AS SUBE_ADI, ");
			queryBuilder.append("CASE EB.BRANCH_OP_STAT WHEN 'A' THEN 'A' WHEN 'P' THEN 'P' ELSE 'S' END AS  SUBE_DURUMU, ");
			queryBuilder.append("TO_CHAR(ECDATE.START_DATE, 'yyyyMMdd') AS ASKIYA_ALINMA_BASLANGIC_TARIHI, ");
			queryBuilder.append("TO_CHAR(ECDATE.END_DATE , 'yyyyMMdd') AS ASKIYA_ALINMA_BITIS_TARIHI, ");
			queryBuilder.append("TO_CHAR (ELD.LICENCE_START_DATE ,'yyyyMMdd') AS LICENCE_START_DATE, ");
			queryBuilder.append("TO_CHAR (ELD.LICENCE_END_DATE ,'yyyyMMdd') AS LICENCE_END_DATE ");
			queryBuilder.append(" FROM ");
			queryBuilder.append("EC_BRANCHES EB, ");
			queryBuilder.append("EC_BRANCH_SUSPENDED_DATES ECDATE, ");
			queryBuilder.append("MEMBERS M, ");
			queryBuilder.append("EC_LDWH_DETAILS ELD  ");
			queryBuilder.append("WHERE  ");
			queryBuilder.append("EB.OBJID = ECDATE.EC_BRANCH_OID ");
			queryBuilder.append("AND EB.MBR_ID_OID = M.OBJID ");
			queryBuilder.append("AND ELD.MBR_ID_OID = M.OBJID    ");
			queryBuilder.append("AND ELD.RECORD_STATUS ='A'  ");
			queryBuilder.append("AND ELD.OP_STAT ='ON'   ");
			queryBuilder.append("AND ECDATE.OP_STAT = 'ON' ");
			queryBuilder.append("AND ECDATE.AP_FLAG = 'A' ");
			queryBuilder.append("AND EB.RECORD_STATUS = 'A' ");
			queryBuilder.append("AND ECDATE.RECORD_STATUS = 'A' ");
			queryBuilder.append("AND M.RECORD_STATUS = 'A' ");
			

			if (StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_LD_MBR_CODE))) {
				queryBuilder.append("   AND M.MBR_ID = :ldMemberCode ");
				paramMap.put("ldMemberCode", ldMemberCode);
			}

			if (StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_BRANCH_CODE))) {
				queryBuilder.append("   AND EB.BRANCH_CODE = :branchCode ");
				paramMap.put("branchCode", branchCode);
			}

			Optional<HashMap<String, String>> parameters = Optional.of(paramMap);
			
			ApiPageResult result = ApiPage.getApiPageResult(queryBuilder.toString(), true, pageKey, parameters, orderBy,pageSize);

			if (result.getResultset() != null && !result.getResultset().isEmpty())
				for (int i = 0; i < result.getResultset().size(); i++) {
					Object[] row = result.getResultset().get(i);
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_CODE, Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_DESC, Tools.defaultEmptyIfNull(row[2]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE, Tools.defaultEmptyIfNull(row[3]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE_NAME, Tools.defaultEmptyIfNull(row[4]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_OP_STAT, Tools.defaultEmptyIfNull(row[5]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_START_DATE, Tools.defaultEmptyIfNull(row[6]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_END_DATE, Tools.defaultEmptyIfNull(row[7]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_BRANCH_SUSPENDED_START_DATE, Tools.defaultEmptyIfNull(row[8]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EC_BRANCH_SUSPENDED_END_DATE, Tools.defaultEmptyIfNull(row[9]));
				}
			
			spOut.put(PARAM_KEY_PAGE_KEY, result.getPageKey());
			spOut.put(PARAM_KEY_IS_LAST_PAGE, result.getIsLastPage());
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}