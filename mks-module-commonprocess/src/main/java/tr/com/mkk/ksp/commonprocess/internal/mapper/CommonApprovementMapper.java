package tr.com.mkk.ksp.commonprocess.internal.mapper;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpServiceParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpStateDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicRemoteService;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class CommonApprovementMapper {

	public static CpProcessDefinition map2ProcessDefinition(SP spIn) throws KSPException {
		CpProcessDefinition processDefinition = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				processDefinition = (CpProcessDefinition) HibernateUtil.getSession().get(CpProcessDefinition.class, spIn.getAsString("OBJID"));
			else
				processDefinition = new CpProcessDefinition();

			processDefinition.setProcessName(spIn.getAsString("PROCESS_NAME"));
			processDefinition.setProcessDesc(spIn.getAsString("PROCESS_DESC"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return processDefinition;
	}

	public static CpStepDefinition map2StepDefinition(SP spIn) throws KSPException {
		CpStepDefinition stepDefinition = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				stepDefinition = (CpStepDefinition) HibernateUtil.getSession().get(CpStepDefinition.class, spIn.getAsString("OBJID"));
			else
				stepDefinition = new CpStepDefinition();

			stepDefinition.setProcessDefinition(new CpProcessDefinition(spIn.getAsString("PROCESS_DEF_OID")));
			stepDefinition.setStepDescription(spIn.getAsString("STEP_DESC"));
			stepDefinition.setStateDefinition(new CpStateDefinition(spIn.getAsString("STATE_DEF_OID")));
			stepDefinition.setPageConfig(new DynamicPageConfig(spIn.getAsString("PAGE_CONFIG_OID")));
			stepDefinition.setAuthMemberParamKey(spIn.getAsString("AUTH_PARAM_KEY"));
			stepDefinition.setIsFinalStep(spIn.get("IS_FINAL_STEP").toBoolean());
			stepDefinition.setListMsgType(spIn.getAsString("LIST_MSG_TYPE"));
			stepDefinition.setListMsgFunction(spIn.getAsString("LIST_MSG_FUNCTION"));
			stepDefinition.setListServiceName(spIn.getAsString("CUSTOM_SEARCH_SERVICE_NAME"));
			stepDefinition.setIsDataUpdatable(spIn.get("IS_DATA_UPDATABLE").toBoolean());
			if (spIn.existsAndNotBlank("TIMEOUT_PERIOD"))
				stepDefinition.setTerminationPeriod(spIn.get("TIMEOUT_PERIOD").toInteger());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return stepDefinition;
	}

	public static CpStepActionDefinition map2StepActionDefinition(SP spIn) throws KSPException {
		CpStepActionDefinition stepActionDefinition = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				stepActionDefinition = (CpStepActionDefinition) HibernateUtil.getSession().get(CpStepActionDefinition.class, spIn.getAsString("OBJID"));
			else
				stepActionDefinition = new CpStepActionDefinition();

			stepActionDefinition.setActionName(spIn.getAsString("ACTION_NAME"));
			stepActionDefinition.setStepDefinition(new CpStepDefinition(spIn.getAsString("CURRENT_STEP_DEF")));
			stepActionDefinition.setNextStepDefinition(new CpStepDefinition(spIn.getAsString("NEXT_STEP_DEF")));
			stepActionDefinition.setActionMsgType(spIn.getAsString("ACTION_MSG_TYPE"));
			stepActionDefinition.setActionMsgFunction(spIn.getAsString("ACTION_MSG_FUNCTION"));
			stepActionDefinition.setProcessServiceName(spIn.getAsString("SERVICE_NAME"));
			stepActionDefinition.setValidationServiceName(spIn.getAsString("VALIDATION_SERVICE_NAME"));
			stepActionDefinition.setAuthMemberParamKey(spIn.getAsString("AUTH_MEMBER_PARAM_KEY"));
			stepActionDefinition.setStepActionDefOidForMsg(spIn.getAsString("MSG_STEP_ACTION_DEF"));
			stepActionDefinition.setQueueName(spIn.getAsString("QUEUE_NAME"));
			stepActionDefinition.setMappingType(spIn.getAsString("MAPPING_TYPE"));
			stepActionDefinition.setIsAsync(spIn.get("IS_ASYNC").toBoolean());
			stepActionDefinition.setIsNewTx(spIn.get("IS_NEW_TX").toBoolean());
			stepActionDefinition.setIsNotifEnable(spIn.get("IS_NOTIF_ENABLE").toBoolean());
			stepActionDefinition.setIsBreakOnError(spIn.get("IS_BREAK_ON_ERROR").toBoolean());
			stepActionDefinition.setIsAutoApproval(spIn.get("IS_AUTO_APPROVAL").toBoolean());
			stepActionDefinition.setNotifServiceName(spIn.getAsString("NOTIF_SERVICE_NAME"));
			stepActionDefinition.setNotifMsgFunction(spIn.getAsString("NOTIF_MSG_FUNCTION"));
			stepActionDefinition.setCachedEntity(spIn.getAsString("CACHED_ENTITY_NAME"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return stepActionDefinition;
	}

	public static CpProcessParameter map2ProcessParameter(SP spIn) throws KSPException {
		CpProcessParameter processParameter = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				processParameter = (CpProcessParameter) HibernateUtil.getSession().get(CpProcessParameter.class, spIn.getAsString("OBJID"));
			else
				processParameter = new CpProcessParameter();

			processParameter.setProcessDefinition(new CpProcessDefinition(spIn.getAsString("PROCESS_DEF_OID")));
			processParameter.setParamKey(spIn.getAsString("PARAMETER_NAME"));
			processParameter.setRegex(spIn.getAsString("REGEX"));
			processParameter.setIsMandatory(spIn.get("IS_MANDATORY").toBoolean());
			processParameter.setIsCheckExistence(spIn.get("IS_CHECK_EXISTENCE").toBoolean());
			if (spIn.existsAndNotBlank("REGEX_ERROR_CODE_OID"))
				processParameter.setRegexErrorCode(new ErrorCode(spIn.getAsString("REGEX_ERROR_CODE_OID")));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return processParameter;
	}

	public static CpServiceParamMapping map2ServiceParameterMapping(SP spIn) throws KSPException {
		CpServiceParamMapping serviceParamMapping = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				serviceParamMapping = (CpServiceParamMapping) HibernateUtil.getSession().get(CpServiceParamMapping.class, spIn.getAsString("OBJID"));
			else
				serviceParamMapping = new CpServiceParamMapping();

			serviceParamMapping.setStepActionDefinition(new CpStepActionDefinition(spIn.getAsString("STEP_ACTION_DEF_OID")));
			serviceParamMapping.setProcessParameter(new CpProcessParameter(spIn.getAsString("PROCESS_PARAMETER_OID")));
			serviceParamMapping.setServiceParamName(spIn.getAsString("SERVICE_PARAM_NAME"));
			serviceParamMapping.setIsValidationService(spIn.get("IS_VALIDATION_SERVICE").toBoolean());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return serviceParamMapping;
	}

	public static CpListParamMapping map2SearchParameterMapping(SP spIn) throws KSPException {
		CpListParamMapping listParamMapping = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				listParamMapping = (CpListParamMapping) HibernateUtil.getSession().get(CpListParamMapping.class, spIn.getAsString("OBJID"));
			else
				listParamMapping = new CpListParamMapping();

			listParamMapping.setStepDefinition(new CpStepDefinition(spIn.getAsString("STEP_DEF_OID")));
			listParamMapping.setDynamicComponent(new DynamicComponent(spIn.getAsString("PANEL_COMP_OID")));
			listParamMapping.setDynamicTableColumn(new DynamicTableColumn(spIn.getAsString("TABLE_COLUMN_OID")));
			listParamMapping.setDynamicRemoteService(new DynamicRemoteService(spIn.getAsString("REMOTE_SERVICE_OID")));
			listParamMapping.setInputOutput(spIn.getAsString("PARAMETER_TYPE"));
			listParamMapping.setParamKey(spIn.getAsString("PARAMETER_KEY"));
			listParamMapping.setParamDataType(spIn.getAsString("PARAMETER_DATA_TYPE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return listParamMapping;
	}
}