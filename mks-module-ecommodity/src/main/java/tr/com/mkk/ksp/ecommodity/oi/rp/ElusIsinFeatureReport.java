package tr.com.mkk.ksp.ecommodity.oi.rp;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_ISIN_DETAIL_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STOCK_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_LAST_PAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;


import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.OrderByEnum;
import tr.com.mkk.ksp.common.paging.ApiPage;
import tr.com.mkk.ksp.common.paging.ApiPageResult;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;



@Component(name = MksComponent.Ecommodity)
public class ElusIsinFeatureReport {

	@MksService(serviceName = MksServiceEnum.ELUS_ISIN_FEATURE_REPORT)
	public SP getElusIsinFeatureData(SP spin) throws KSPException {

		SP spOut = new SP();
		try {
			String lastDepositDate=spin.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE);
			
			if (StringUtils.isNotBlank(lastDepositDate)  &&  MKKDateTimeUtil.isBeforeDate(new MKKDateTime(lastDepositDate), new MKKDateTime()))
				throw new KSPException(ErrorConstants.US42_errorCode, "Son depolama tarihi güncel tarihinden büyük olmalıdır. "); 
			
			StringBuilder sqlQuery = new StringBuilder();

			Map.Entry<String, String> pageKey = new AbstractMap.SimpleEntry<>(
							PARAM_KEY_EC_ISIN_DETAIL_ID,
							spin.getAsString(PARAM_KEY_PAGE_KEY));
			HashMap<String, String> paramMap = new HashMap<>();
			Optional<HashMap<String, OrderByEnum>> orderBy = Optional.empty();

			sqlQuery.append("SELECT EC_ISIN_DETAIL_ID,  ");
			sqlQuery.append("    To_char (DET.last_deposit_date, 'DD/MM/YYYY') AS lastDepositDate,  ");
			sqlQuery.append("    DET.harvest_date AS harvestDate,  ");
			sqlQuery.append("    CLAS.class_desc AS class,  ");
			sqlQuery.append("    TYP.comm_unit AS commUnit,  ");
			sqlQuery.append("    TYP.comm_desc AS commDesc,   ");
			sqlQuery.append("    BRANC.branch_code AS branchCode,  ");
			sqlQuery.append("    GRUP.group_desc AS groupDesc,   ");
			sqlQuery.append("    SEC.sec_type_desc AS secTypeDesc,  ");
			sqlQuery.append("    isin.det_class_code AS secClassCode,  ");
			sqlQuery.append("    SUB.sub_group_desc AS subGroupDesc,  ");
			sqlQuery.append("    isin.isin AS isin,  ");
			sqlQuery.append("    isin.isin_desc AS isinDesc,  ");
			sqlQuery.append("    MBR.mbr_id AS ldMemberCode,  ");
			sqlQuery.append("    exc.stock_code  || '-' || exc.stock_name AS stockCodeDesc,  ");
			sqlQuery.append("    Decode(det.origin, 'Y', 'Yerli', 'I', 'İthal','') AS origin, ");
			sqlQuery.append("    mic.SEC_STAT AS secStat ");
			sqlQuery.append(" FROM  ");
			sqlQuery.append("    EC_ISIN_DETAIL det,");
			sqlQuery.append("    ec_comm_classes clas,  ");
			sqlQuery.append("    sec_types sec, ");
			sqlQuery.append("    ec_commodity_types typ,  ");
			sqlQuery.append("    ec_comm_groups grup,  ");
			sqlQuery.append("    ec_comm_sub_groups sub,  ");
			sqlQuery.append("    ec_branches branc,  ");
			sqlQuery.append("    isins isin,  ");
			sqlQuery.append("    isins_mics mic,  ");
			sqlQuery.append("    members mbr,  ");
			sqlQuery.append("    EC_STOCK_EXCHANGES exc  ");
			sqlQuery.append(" WHERE  ");
			sqlQuery.append("    DET.comm_class_oid = CLAS.objid (+)  ");
			sqlQuery.append("    AND DET.comm_type_oid = TYP.objid (+)  ");
			sqlQuery.append("    AND DET.comm_group_oid = GRUP.objid (+)  ");
			sqlQuery.append("    AND DET.comm_subgroup_oid = SUB.objid (+)  ");
			sqlQuery.append("    AND DET.branch_oid = BRANC.objid ");
			sqlQuery.append("    AND mic.objid = DET.isin_mic_oid  ");
			sqlQuery.append("    AND isin.objid = mic.isin_oid  ");
			sqlQuery.append("    AND branc.ec_stock_oid(+) = exc.objid  ");
			sqlQuery.append("    AND isin.det_class_code = SEC.sec_type_code  ");
			sqlQuery.append("    AND isin.mbr_id_oid = MBR.objid  ");
			sqlQuery.append("    AND DET.record_status = 'A'  ");
			sqlQuery.append("    AND CLAS.record_status (+) = 'A'  ");
			sqlQuery.append("    AND TYP.record_status (+) = 'A'  ");
			sqlQuery.append("    AND GRUP.record_status (+) = 'A'  ");
			sqlQuery.append("    AND SUB.record_status (+) = 'A'  ");
			sqlQuery.append("    AND BRANC.record_status = 'A'  ");
			sqlQuery.append("    AND isin.record_status = 'A'  ");
			sqlQuery.append("    AND mic.record_status = 'A'  ");
			sqlQuery.append("    AND exc.record_status (+) = 'A'");

			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_LD_MBR_CODE))) {
				sqlQuery.append(" AND MBR.MBR_ID = :ldMemberCode ");
				paramMap.put("ldMemberCode", spin.getAsString(PARAM_KEY_LD_MBR_CODE));
			}
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_BRANCH_CODE))) {
				sqlQuery.append("  AND BRANC.BRANCH_CODE = :branchCode ");
				paramMap.put("branchCode", spin.getAsString(PARAM_KEY_BRANCH_CODE));
			}
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_ISIN))) {
				sqlQuery.append(" AND ISIN.ISIN = :isin ");
				paramMap.put("isin", spin.getAsString(PARAM_KEY_ISIN));
			}

			if (StringUtils.isNotBlank(lastDepositDate)) {
				sqlQuery.append(" AND trunc(DET.LAST_DEPOSIT_DATE) = to_date(:lastDepositDate , 'YYYYMMDD') ");
				paramMap.put("lastDepositDate", spin.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE));
			} else
				sqlQuery.append(" AND trunc(DET.LAST_DEPOSIT_DATE) >= TRUNC(SYSDATE) ");

			Optional<HashMap<String, String>> parameters = Optional.of(paramMap);
			int pageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP388_OE_MAX_ROW", "100").getKeyValue());
			ApiPageResult result = ApiPage.getApiPageResult(sqlQuery.toString(), true, pageKey, parameters, orderBy, pageSize);

			if (result.getResultset() != null && !result.getResultset().isEmpty())
				for (int i = 0; i < result.getResultset().size(); i++) {
					Object[] row = result.getResultset().get(i);
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LAST_DEPOSIT_DATE,Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_HARVERST_DATE,    Tools.defaultEmptyIfNull(row[2]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_CLASS_DESC,       Tools.defaultEmptyIfNull(row[3]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_UNIT,        Tools.defaultEmptyIfNull(row[4]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_DESC,        Tools.defaultEmptyIfNull(row[5]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE,      Tools.defaultEmptyIfNull(row[6]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_GROUP_DESC,       Tools.defaultEmptyIfNull(row[7]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_TYPE_DESC,    Tools.defaultEmptyIfNull(row[8]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_CLASS_CODE,   Tools.defaultEmptyIfNull(row[9]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SUB_GROUP_DESC,   Tools.defaultEmptyIfNull(row[10]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN,             Tools.defaultEmptyIfNull(row[11]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_DESC,        Tools.defaultEmptyIfNull(row[12]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MEMBER_CODE,   Tools.defaultEmptyIfNull(row[13]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_STOCK_CODE_DESC,  Tools.defaultEmptyIfNull(row[14]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ORIGIN,           Tools.defaultEmptyIfNull(row[15]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_STAT,         Tools.defaultEmptyIfNull(row[16]));
				}

			spOut.put(PARAM_KEY_PAGE_KEY, result.getPageKey());
			spOut.put(PARAM_KEY_IS_LAST_PAGE, result.getIsLastPage());

		} catch (Exception e) {

			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
