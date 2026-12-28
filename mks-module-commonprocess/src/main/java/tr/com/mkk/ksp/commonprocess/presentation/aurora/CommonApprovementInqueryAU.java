package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPLETION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_LOG_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HISTORY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ASYNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ERROR_OCCURED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_UPDATED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_SEARCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATED_FIELD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;

import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntryLog;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpStepActionHistory;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class CommonApprovementInqueryAU extends AuroraScreenUI implements KSPConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_SEARCH_PROCESS_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_SEARCH_PROCESS_ENTRIES)
	public static CSBag searchProcessEntries(CSBag inBag) throws CSException {
		try {
			SP listServiceSP = new SP();
			listServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_LIST_ENTRY_DETAILS);
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_FROM_INQUERY		, true);
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_REQUEST_TYPE		, inBag.get(PARAM_KEY_REQUEST_TYPE).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MBR_ID				, inBag.get(PARAM_KEY_MBR_ID).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_START_DATE			, inBag.get(PARAM_KEY_START_DATE).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_END_DATE			, inBag.get(PARAM_KEY_END_DATE).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MESSAGE_ID			, inBag.get(PARAM_KEY_MESSAGE_ID).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SENDER_REFERENCE	, inBag.get(PARAM_KEY_SENDER_REFERENCE).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_TEXT_SEARCH		, inBag.get(PARAM_KEY_TEXT_SEARCH).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_STATUS				, inBag.existsBagKey(PARAM_KEY_STATUS) ? inBag.get(PARAM_KEY_STATUS).toString() : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_STEP_DEF_OID		, "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_PROCESS_DEF_OID	, inBag.get(PARAM_KEY_PROCESS_DEF_OID).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MAX_ROW_COUNT		, CacheUtil.getGeneralParamValue(CommonProcessConstants.CP_DETAIL_MAX_ROW_COUNT, "1000"));

			SP searchSP = new SP();
			int inputRowNum = 0;
			String parameterKey;
			String parameterValue;
			for (int index = 0; index < inBag.getSize(PARAM_KEY_PARAMETER_LIST); index++) {
				if (StringUtils.isBlank(inBag.get(PARAM_KEY_PARAMETER_LIST, index, PARAM_KEY_PARAMETER_VALUE).toString()))
					continue;

				parameterKey   = inBag.get(PARAM_KEY_PARAMETER_LIST, index, PARAM_KEY_PARAMETER_KEY).toString();
				parameterValue = inBag.get(PARAM_KEY_PARAMETER_LIST, index, PARAM_KEY_PARAMETER_VALUE).toString();

				searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM		, parameterKey);
				searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE	, parameterValue);
				searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE			, true);
				searchSP.put(CP_PARAM_KEY_SEARCH_SELECT_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_OUTPUT_PARAM				, parameterKey);

				inputRowNum++;
			}

			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SEARCH_SP, searchSP);

			SP resultSP = ServiceExecuter.execute(listServiceSP);

			CSBag outBag = new CSBag();
			ConcurrentHashMap<String, String> rowDataMap;
			for (int rowNum = 0; rowNum < resultSP.getSize(CommonProcessConstants.CP_DETAIL_TABLE); rowNum++) {
				rowDataMap = resultSP.getRow(CommonProcessConstants.CP_DETAIL_TABLE, rowNum);
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_OBJID				, rowDataMap.get(PARAM_KEY_OBJID));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_MESSAGE_ID		, rowDataMap.get(PARAM_KEY_MESSAGE_ID));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_ORDER_NO			, rowDataMap.get(PARAM_KEY_ORDER_NO));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_USER_CODE			, rowDataMap.get(PARAM_KEY_MBR_USERCODE));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_MBR_ID			, rowDataMap.get(PARAM_KEY_MBR_ID));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_RECEIVED_DATE		, rowDataMap.get(PARAM_KEY_RECEIVED_DATE));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_IS_ERROR_OCCURED	, rowDataMap.get(PARAM_KEY_IS_ERROR_OCCURED));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_IS_UPDATED		, rowDataMap.get(PARAM_KEY_IS_UPDATED));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_STATUS			, getEntryStatus(rowDataMap.get(PARAM_KEY_OP_STAT)));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_PROCESS_DESC		, rowDataMap.get(PARAM_KEY_PROCESS_DESC));
				outBag.put(CommonProcessConstants.CP_INQUERY_TABLE, rowNum, PARAM_KEY_STATE_DESCRIPTION	, rowDataMap.get(PARAM_KEY_STATE_DESCRIPTION));
			}

			// Pagination parameters
			setPaginationParams(outBag, CommonProcessConstants.CP_DETAIL_PAGE_SIZE, CommonProcessConstants.CP_DETAIL_MAX_ROW_COUNT, CommonProcessConstants.CP_DETAIL_SELECT_ALL_ALLOWED);

			return outBag;
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_PARAMETERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_GET_PROCESS_PARAMETERS)
	public static CSBag getProcessParameters(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<CpProcessParameter> processParamList = CommonApprovementUtil.getProcessParamList(inBag.get(PARAM_KEY_PROCESS_DEF_OID).toString());

			CpProcessParameter processParameter;
			for (int i = 0; i < processParamList.size(); i++) {
				processParameter = processParamList.get(i);
				outBag.put("PROCESS_PARAMETERS", i, PARAM_KEY_PARAMETER_KEY, processParameter.getParamKey());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_DATA)
	public static CSBag getProcessEntryData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			CpProcessEntry processEntry = HibernateUtil.getSession().get(CpProcessEntry.class, inBag.get(PARAM_KEY_ENTRY_OID).toString());

			if (processEntry != null) {
				String xmlContent = processEntry.getXmlContent();
				if (xmlContent != null) {
					SP xmlContentSP = new SP().convertXmlToSP(xmlContent);
					ConcurrentHashMap<String, Object> spContentMap = xmlContentSP.getInternalHashMap();
					int i = 0;
					for (Entry<String, Object> spContent : spContentMap.entrySet()) {
						outBag.put("CONTENT_DATA_TABLE", i, PARAM_KEY_PARAMETER_KEY, spContent.getKey());
						outBag.put("CONTENT_DATA_TABLE", i, PARAM_KEY_PARAMETER_VALUE, String.valueOf(spContent.getValue()));
						i++;
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_HISTORY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_HISTORY)
	public static CSBag getProcessEntryHistory(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<CpStepActionHistory> processEntryHistoryList = CommonApprovementUtil.getStepActionHistoryList(inBag.get(PARAM_KEY_ENTRY_OID).toString(), null);
			int i = 0;
			for (CpStepActionHistory processEntryHistory : processEntryHistoryList) {
				outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_MESSAGE_ID		, processEntryHistory.getMessage().getMessageId());
				outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_USER_CODE		, processEntryHistory.getMbrUser().getMbrUsercode());
				outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_COMPLETION_DATE, MKKDateTimeUtil.formatAsDateWithHourMinute(processEntryHistory.getCompletionTime()));
				outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_IS_ASYNC		, processEntryHistory.getIsAsync());
				outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_SERVICE_NAME	, processEntryHistory.getServiceName());
				if (ErrorConstants._0000_errorCode.equals(processEntryHistory.getErrorCode().getErrorCode()))
					outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_ERROR_CODE	, "Başarılı");
				else
					outBag.put(PARAM_KEY_HISTORY_TABLE, i, PARAM_KEY_ERROR_CODE	, processEntryHistory.getErrorCode().getErrorCode());

				outBag.put(PARAM_KEY_HISTORY_TABLE, i, "STEP_TRANS",
						processEntryHistory.getStepActionDefinition().getStepDefinition().getStateDefinition().getStateName() + " >> "
								+ processEntryHistory.getStepActionDefinition().getNextStepDefinition().getStateDefinition().getStateName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_LOG, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_GET_PROCESS_ENTRY_LOG)
	public static CSBag getProcessEntryLog(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<CpProcessEntryLog> query = session.createQuery("select processEntryLog from CpProcessEntryLog processEntryLog where processEntryLog.processEntry.objid = :entryOid order by updateDate");
			query.setParameter("entryOid", inBag.get(PARAM_KEY_ENTRY_OID).toString());
			List<CpProcessEntryLog> list = query.list();
			int i = 0;
			for (CpProcessEntryLog processEntryLog : list) {
				outBag.put(PARAM_KEY_ENTRY_LOG_TABLE, i, PARAM_KEY_UPDATED_FIELD, processEntryLog.getUpdatedField());
				outBag.put(PARAM_KEY_ENTRY_LOG_TABLE, i, PARAM_KEY_NEW_VALUE	, processEntryLog.getNewValue());
				outBag.put(PARAM_KEY_ENTRY_LOG_TABLE, i, PARAM_KEY_OLD_VALUE	, processEntryLog.getOldValue());
				outBag.put(PARAM_KEY_ENTRY_LOG_TABLE, i, PARAM_KEY_UPDATE_USER	, processEntryLog.getUpdateUser());
				outBag.put(PARAM_KEY_ENTRY_LOG_TABLE, i, PARAM_KEY_UPDATE_DATE	, MKKDateTimeUtil.formatAsDateWithHourMinute(processEntryLog.getUpdateDate()));
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static String getEntryStatus(String opStat) {
		switch (opStat) {
		case KSPConstants.OP_STAT_GIRIS:
			return "Devam Ediyor";
		case KSPConstants.OP_STAT_TAMAM:
			return "Tamamlandı";
		case KSPConstants.OP_STAT_IPTAL:
			return "İptal Edildi";
		default:
			return "";
		}
	}
}