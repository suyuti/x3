package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTION_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTION_MSG_FUNCTION_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTION_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTION_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_MEMBER_PARAM_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_PARAM_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CACHED_ENTITY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENT_STEP_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ASYNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_AUTO_APPROVAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BREAK_ON_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_CHECK_EXISTENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_DATA_UPDATABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_FINAL_STEP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MANDATORY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NEW_TX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NOTIF_ENABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_VALIDATION_SERVICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_MSG_FUNCTION_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAPPING_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_STEP_ACTION_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEXT_STEP_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PANEL_COMP_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_DATA_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PARAMETER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUEUE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGEX_ERROR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMOTE_SERVICE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_PARAM_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_ACTION_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_COLUMN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIMEOUT_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATION_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DEF_OID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STEP_DEF_OID_LIST;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpServiceParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;

public class CommonApprovementDefinitionAU extends AuroraScreenUI {

	private static final String TABLE_PROCESS_DEF = "PROCESS_DEF_TABLE";
	private static final String TABLE_STEP_DEF = "STEP_DEF_TABLE";
	private static final String TABLE_STEP_ACTION_DEF = "STEP_ACTION_DEF_TABLE";
	private static final String TABLE_PROCESS_PARAMETERS = "PROCESS_PARAMETERS_TABLE";
	private static final String TABLE_SERVICE_PARAM_MAPPING = "SERVICE_PARAM_MAPPING_TABLE";
	private static final String TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE = "SEARCH_PARAMETER_MAPPINGS_TABLE";
	
	 private static final String SUREC_KODU_ZORUNLU = "Süreç Kodu girilmesi zorunludur.";
	 private static final String DURUM_KODU_GIRILMELI = "Durum Kodu girilmesi zorunludur.";
	 private static final String PARAMETRE_ADI_GIRILMELI = "Parametre Adı girilmesi zorunludur.";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_PROCESS_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_LIST_PROCESS_DEF)
	@SuppressWarnings("unchecked")
	public static CSBag listProcessDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processName = inbag.get("PROCESS_CODE").toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select processDefinition from CpProcessDefinition processDefinition";
			if (StringUtils.isNotBlank(processName))
				queryStr += " where processName like :processName";

			Query<CpProcessDefinition> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(processName))
				query.setParameter("processName", "%" + processName + "%");

			List<CpProcessDefinition> resultList = query.list();
			CpProcessDefinition processDefinition;
			for (int i = 0; i < resultList.size(); i++) {
				processDefinition = resultList.get(i);

				outBag.put(TABLE_PROCESS_DEF, i, PARAM_KEY_OBJID, processDefinition.getObjid());
				outBag.put(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_NAME, processDefinition.getProcessName());
				outBag.put(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_DESC, processDefinition.getProcessDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_PROCESS_DEF)
	public static CSBag performProcessDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_PROCESS_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_PROCESS_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_PROCESS_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_PROCESS_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_NAME).toString()))
					ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_DESC).toString()))
					ExceptionHandler.throwCSException("Süreç Açıklaması girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_PROCESS_DEFINITION);

				serviceSP.put(PARAM_KEY_PROCESS_NAME, inbag.get(PARAM_KEY_PROCESS_NAME).toString());
				serviceSP.put(PARAM_KEY_PROCESS_DESC, inbag.get(PARAM_KEY_PROCESS_DESC).toString());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_PROCESS_DEF); i++) {
					if (inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {
						if (StringUtils.isBlank(inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_NAME).toString()))
							ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

						if (StringUtils.isBlank(inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_DESC).toString()))
							ExceptionHandler.throwCSException("Süreç Açıklaması girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PROCESS_NAME, inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_NAME).toString());
						serviceSP.put(PARAM_KEY_PROCESS_DESC, inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_PROCESS_DESC).toString());

						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_PROCESS_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_PROCESS_DEF); i++) {
					if (inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {
						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_STEP_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_LIST_STEP_DEF)
	@SuppressWarnings("unchecked")
	public static CSBag listStepDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select stepDefinition from CpStepDefinition stepDefinition";
			if (StringUtils.isNotBlank(processDefOid))
				queryStr += " where stepDefinition.processDefinition.objid = :processDefOid";

			queryStr += " order by stepDefinition.processDefinition.processDesc, stepDefinition.stepDescription ";

			Query<CpStepDefinition> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(processDefOid))
				query.setParameter(QUERY_PARAM_PROCESS_DEF_OID, processDefOid);

			List<CpStepDefinition> resultList = query.list();
			CpStepDefinition stepDefinition;
			MsgFunction msgFunction;
			for (int i = 0; i < resultList.size(); i++) {
				stepDefinition = resultList.get(i);

				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_OBJID, stepDefinition.getObjid());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_PROCESS_DEF_OID, stepDefinition.getProcessDefinition().getObjid());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_STEP_DESC, stepDefinition.getStepDescription());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_STATE_DEF_OID, stepDefinition.getStateDefinition().getObjid());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_AUTH_PARAM_KEY, stepDefinition.getAuthMemberParamKey());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_TIMEOUT_PERIOD, stepDefinition.getTerminationPeriod());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME, stepDefinition.getListServiceName());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_IS_FINAL_STEP, stepDefinition.getIsFinalStep());
				outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_IS_DATA_UPDATABLE, stepDefinition.getIsDataUpdatable());
				if (stepDefinition.getPageConfig() != null)
					outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_PAGE_CONFIG_OID, stepDefinition.getPageConfig().getObjid());

				if (StringUtils.isNotBlank(stepDefinition.getListMsgFunction()) && StringUtils.isNotBlank(stepDefinition.getListMsgType())) {
					msgFunction =  getMsgFunction(stepDefinition.getListMsgType(), stepDefinition.getListMsgFunction());
					if (msgFunction != null) {
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_TYPE, msgFunction.getMsgType().getMsgType());
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION, msgFunction.getMsgFunction());
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION_DESC, msgFunction.getFunctionDesc());
					}
					else {
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_TYPE, stepDefinition.getListMsgType());
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION, stepDefinition.getListMsgFunction());
						outBag.put(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION_DESC, "-");
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static MsgFunction getMsgFunction(String definition, String listMsgFunction) throws CSException  {
		try {
			return new MsgFunctionModel().findByTypeAndMsgFunction(definition, listMsgFunction);
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_STEP_DEF)
	public static CSBag performStepDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_STEP_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_STEP_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_STEP_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_STEP_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString()))
					ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_STEP_DESC).toString()))
					ExceptionHandler.throwCSException("Adım Açıklaması girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_STATE_DEF_OID).toString()))
					ExceptionHandler.throwCSException(DURUM_KODU_GIRILMELI);

				if (!inbag.get(PARAM_KEY_IS_FINAL_STEP).toBoolean() && StringUtils.isBlank(inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString()))
					ExceptionHandler.throwCSException("Dinamik Sayfa girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_STEP_DEFINITION);

				serviceSP.put(PARAM_KEY_PROCESS_DEF_OID, inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_STEP_DESC, inbag.get(PARAM_KEY_STEP_DESC).toString());
				serviceSP.put(PARAM_KEY_STATE_DEF_OID, inbag.get(PARAM_KEY_STATE_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString());
				serviceSP.put(PARAM_KEY_AUTH_PARAM_KEY, inbag.get(PARAM_KEY_AUTH_PARAM_KEY).toString());
				serviceSP.put(PARAM_KEY_TIMEOUT_PERIOD, inbag.get(PARAM_KEY_TIMEOUT_PERIOD).toString());
				serviceSP.put(PARAM_KEY_IS_FINAL_STEP, inbag.get(PARAM_KEY_IS_FINAL_STEP).toBoolean());
				serviceSP.put(PARAM_KEY_LIST_MSG_TYPE, inbag.get(PARAM_KEY_LIST_MSG_TYPE).toString());
				serviceSP.put(PARAM_KEY_LIST_MSG_FUNCTION, inbag.get(PARAM_KEY_LIST_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME, inbag.get(PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_IS_DATA_UPDATABLE, inbag.get(PARAM_KEY_IS_DATA_UPDATABLE).toString());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_STEP_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_STEP_DEF); i++) {
					if (inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_PROCESS_DEF_OID).toString()))
							ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_STEP_DESC).toString()))
							ExceptionHandler.throwCSException("Adım Açıklaması girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_STATE_DEF_OID).toString()))
							ExceptionHandler.throwCSException(DURUM_KODU_GIRILMELI);

						if (!inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_IS_FINAL_STEP).toBoolean() && StringUtils.isBlank(inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString()))
							ExceptionHandler.throwCSException("Dinamik Sayfa girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PROCESS_DEF_OID, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_PROCESS_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_STEP_DESC, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_STEP_DESC).toString());
						serviceSP.put(PARAM_KEY_STATE_DEF_OID, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_STATE_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString());
						serviceSP.put(PARAM_KEY_AUTH_PARAM_KEY, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_AUTH_PARAM_KEY).toString());
						serviceSP.put(PARAM_KEY_TIMEOUT_PERIOD, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_TIMEOUT_PERIOD).toString());
						serviceSP.put(PARAM_KEY_IS_FINAL_STEP, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_IS_FINAL_STEP).toBoolean());
						serviceSP.put(PARAM_KEY_LIST_MSG_TYPE, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_TYPE).toString());
						serviceSP.put(PARAM_KEY_LIST_MSG_FUNCTION, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_CUSTOM_SEARCH_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_IS_DATA_UPDATABLE, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_IS_DATA_UPDATABLE).toString());

						ServiceExecuter.execute(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_STEP_DEF); i++) {
					if (inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_STEP_ACTION_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_LIST_STEP_ACTION_DEF)
	@SuppressWarnings("unchecked")
	public static CSBag listStepActionDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();
			String stepDefOid = inbag.get("CURRENT_STEP_DEF_OID").toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select stepActionDefinition from CpStepActionDefinition stepActionDefinition where 1=1";
			if (StringUtils.isNotBlank(processDefOid))
				queryStr += " and stepActionDefinition.stepDefinition.processDefinition.objid = :processDefOid";

			if (StringUtils.isNotBlank(stepDefOid))
				queryStr += " and stepActionDefinition.stepDefinition.objid = :stepDefOid";

			Query<CpStepActionDefinition> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(processDefOid))
				query.setParameter(QUERY_PARAM_PROCESS_DEF_OID, processDefOid);

			if (StringUtils.isNotBlank(stepDefOid))
				query.setParameter("stepDefOid", stepDefOid);

			List<CpStepActionDefinition> resultList = query.list();
			CpStepActionDefinition stepActionDefinition;
			MsgFunction msgFunction;
			for (int i = 0; i < resultList.size(); i++) {
				stepActionDefinition = resultList.get(i);

				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_OBJID, stepActionDefinition.getObjid());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_PROCESS_DEF_OID, stepActionDefinition.getStepDefinition().getProcessDefinition().getObjid());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_NAME, stepActionDefinition.getActionName());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_CURRENT_STEP_DEF, stepActionDefinition.getStepDefinition().getObjid());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_SERVICE_NAME, stepActionDefinition.getProcessServiceName());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_VALIDATION_SERVICE_NAME, stepActionDefinition.getValidationServiceName());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_MSG_STEP_ACTION_DEF, stepActionDefinition.getStepActionDefOidForMsg());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_AUTH_MEMBER_PARAM_KEY, stepActionDefinition.getAuthMemberParamKey());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_QUEUE_NAME, stepActionDefinition.getQueueName());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_ASYNC, stepActionDefinition.getIsAsync());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_NEW_TX, stepActionDefinition.getIsNewTx());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_NOTIF_ENABLE, stepActionDefinition.getIsNotifEnable());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_BREAK_ON_ERROR, stepActionDefinition.getIsBreakOnError());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_MAPPING_TYPE, stepActionDefinition.getMappingType());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_AUTO_APPROVAL, stepActionDefinition.getIsAutoApproval());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NOTIF_SERVICE_NAME, stepActionDefinition.getNotifServiceName());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NOTIF_MSG_FUNCTION, stepActionDefinition.getNotifMsgFunction());
				outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_CACHED_ENTITY_NAME, stepActionDefinition.getCachedEntity());

				if (stepActionDefinition.getNextStepDefinition() != null)
					outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NEXT_STEP_DEF, stepActionDefinition.getNextStepDefinition().getObjid());

				if (StringUtils.isNotBlank(stepActionDefinition.getActionMsgFunction()) && StringUtils.isNotBlank(stepActionDefinition.getActionMsgType())) {
					msgFunction = getMsgFunction(stepActionDefinition.getActionMsgType(), stepActionDefinition.getActionMsgFunction());
					if (msgFunction != null) {
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_TYPE, msgFunction.getMsgType().getMsgType());
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_FUNCTION, msgFunction.getMsgFunction());
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_FUNCTION_DESC, msgFunction.getFunctionDesc());
					}
					else {
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_TYPE, stepActionDefinition.getActionMsgType());
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_FUNCTION, stepActionDefinition.getActionMsgFunction());
						outBag.put(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_FUNCTION_DESC, "-");
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_PERFORM_STEP_ACTION_DEF
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_STEP_ACTION_DEF)
	public static CSBag performStepActionDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_STEP_ACTION_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_STEP_ACTION_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_STEP_ACTION_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_STEP_ACTION_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_ACTION_NAME).toString()))
					ExceptionHandler.throwCSException("Aksiyon Adı girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_CURRENT_STEP_DEF).toString()))
					ExceptionHandler.throwCSException("Mevcut Durum Kodu girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_NEXT_STEP_DEF).toString()))
					ExceptionHandler.throwCSException("Sonraki Durum Kodu girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_ACTION_MSG_TYPE).toString()))
					ExceptionHandler.throwCSException("Mesaj Fonksiyonu girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_STEP_ACTION_DEFINITION);

				serviceSP.put(PARAM_KEY_ACTION_NAME, inbag.get(PARAM_KEY_ACTION_NAME).toString());
				serviceSP.put(PARAM_KEY_CURRENT_STEP_DEF, inbag.get(PARAM_KEY_CURRENT_STEP_DEF).toString());
				serviceSP.put(PARAM_KEY_NEXT_STEP_DEF, inbag.get(PARAM_KEY_NEXT_STEP_DEF).toString());
				serviceSP.put(PARAM_KEY_ACTION_MSG_TYPE, inbag.get(PARAM_KEY_ACTION_MSG_TYPE).toString());
				serviceSP.put(PARAM_KEY_ACTION_MSG_FUNCTION, inbag.get(PARAM_KEY_ACTION_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_SERVICE_NAME, inbag.get(PARAM_KEY_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_VALIDATION_SERVICE_NAME, inbag.get(PARAM_KEY_VALIDATION_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_MSG_STEP_ACTION_DEF, inbag.get(PARAM_KEY_MSG_STEP_ACTION_DEF).toString());
				serviceSP.put(PARAM_KEY_AUTH_MEMBER_PARAM_KEY, inbag.get(PARAM_KEY_AUTH_MEMBER_PARAM_KEY).toString());
				serviceSP.put(PARAM_KEY_QUEUE_NAME, inbag.get(PARAM_KEY_QUEUE_NAME).toString());
				serviceSP.put(PARAM_KEY_MAPPING_TYPE, inbag.get(PARAM_KEY_MAPPING_TYPE).toString());
				serviceSP.put(PARAM_KEY_IS_ASYNC, inbag.get(PARAM_KEY_IS_ASYNC).toString());
				serviceSP.put(PARAM_KEY_IS_NEW_TX, inbag.get(PARAM_KEY_IS_NEW_TX).toString());
				serviceSP.put(PARAM_KEY_IS_NOTIF_ENABLE, inbag.get(PARAM_KEY_IS_NOTIF_ENABLE).toString());
				serviceSP.put(PARAM_KEY_IS_BREAK_ON_ERROR, inbag.get(PARAM_KEY_IS_BREAK_ON_ERROR).toString());
				serviceSP.put(PARAM_KEY_IS_AUTO_APPROVAL, inbag.get(PARAM_KEY_IS_AUTO_APPROVAL).toString());
				serviceSP.put(PARAM_KEY_NOTIF_SERVICE_NAME, inbag.get(PARAM_KEY_NOTIF_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_NOTIF_MSG_FUNCTION, inbag.get(PARAM_KEY_NOTIF_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_CACHED_ENTITY_NAME, inbag.get(PARAM_KEY_CACHED_ENTITY_NAME).toString());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_STEP_ACTION_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_STEP_ACTION_DEF); i++) {
					if (inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_NAME).toString()))
							ExceptionHandler.throwCSException("Aksiyon Adı girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_CURRENT_STEP_DEF).toString()))
							ExceptionHandler.throwCSException("Mevcut Durum Kodu girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NEXT_STEP_DEF).toString()))
							ExceptionHandler.throwCSException("Sonraki Durum Kodu girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_TYPE).toString()))
							ExceptionHandler.throwCSException("Mesaj Fonksiyonu girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PROCESS_DEF_OID, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_PROCESS_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_ACTION_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_NAME).toString());
						serviceSP.put(PARAM_KEY_CURRENT_STEP_DEF, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_CURRENT_STEP_DEF).toString());
						serviceSP.put(PARAM_KEY_NEXT_STEP_DEF, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NEXT_STEP_DEF).toString());
						serviceSP.put(PARAM_KEY_ACTION_MSG_TYPE, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_TYPE).toString());
						serviceSP.put(PARAM_KEY_ACTION_MSG_FUNCTION, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_ACTION_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_SERVICE_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_VALIDATION_SERVICE_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_VALIDATION_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_MSG_STEP_ACTION_DEF, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_MSG_STEP_ACTION_DEF).toString());
						serviceSP.put(PARAM_KEY_AUTH_MEMBER_PARAM_KEY, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_AUTH_MEMBER_PARAM_KEY).toString());
						serviceSP.put(PARAM_KEY_QUEUE_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_QUEUE_NAME).toString());
						serviceSP.put(PARAM_KEY_MAPPING_TYPE, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_MAPPING_TYPE).toString());
						serviceSP.put(PARAM_KEY_IS_ASYNC, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_ASYNC).toString());
						serviceSP.put(PARAM_KEY_IS_NEW_TX, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_NEW_TX).toString());
						serviceSP.put(PARAM_KEY_IS_NOTIF_ENABLE, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_NOTIF_ENABLE).toString());
						serviceSP.put(PARAM_KEY_IS_BREAK_ON_ERROR, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_BREAK_ON_ERROR).toString());
						serviceSP.put(PARAM_KEY_IS_AUTO_APPROVAL, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_IS_AUTO_APPROVAL).toString());
						serviceSP.put(PARAM_KEY_NOTIF_SERVICE_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NOTIF_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_NOTIF_MSG_FUNCTION, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_NOTIF_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_CACHED_ENTITY_NAME, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_CACHED_ENTITY_NAME).toString());

						ServiceExecuter.execute(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_ACTION_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_STEP_ACTION_DEF); i++) {
					if (inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_STEP_ACTION_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_LIST_PROCESS_PARAMETER_DEF
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_PROCESS_PARAMETER_DEF)
	public static CSBag listProcessParameterDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<CpProcessParameter> resultList = CommonApprovementUtil.getProcessParamList(inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString());

			CpProcessParameter processParameter;
			for (int i = 0; i < resultList.size(); i++) {
				processParameter = resultList.get(i);

				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_OBJID, processParameter.getObjid());
				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PROCESS_DEF_OID, processParameter.getProcessDefinition().getObjid());
				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PARAMETER_NAME, processParameter.getParamKey());
				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_REGEX, processParameter.getRegex());
				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_IS_MANDATORY, processParameter.getIsMandatory());
				outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_IS_CHECK_EXISTENCE, processParameter.getIsCheckExistence());

				if (processParameter.getRegexErrorCode() != null)
					outBag.put(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_REGEX_ERROR_CODE_OID, processParameter.getRegexErrorCode().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_PERFORM_PROCESS_PARAMETER_DEF
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_PROCESS_PARAMETER_DEF)
	public static CSBag performProcessParameterDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_PROCESS_PARAMETERS, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_PROCESS_PARAMETER_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_PROCESS_PARAMETER_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_PROCESS_PARAMETER_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString()))
					ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PARAMETER_NAME).toString()))
					ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_PROCESS_PARAMETER_DEFINITION);

				serviceSP.put(PARAM_KEY_PROCESS_DEF_OID, inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(PARAM_KEY_PARAMETER_NAME).toString());
				serviceSP.put(PARAM_KEY_REGEX, inbag.get(PARAM_KEY_REGEX).toString());
				serviceSP.put(PARAM_KEY_REGEX_ERROR_CODE_OID, inbag.get(PARAM_KEY_REGEX_ERROR_CODE_OID).toString());
				serviceSP.put(PARAM_KEY_IS_MANDATORY, inbag.get(PARAM_KEY_IS_MANDATORY).toBoolean());
				serviceSP.put(PARAM_KEY_IS_CHECK_EXISTENCE, inbag.get(PARAM_KEY_IS_CHECK_EXISTENCE).toBoolean());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_PARAMETER_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_PROCESS_PARAMETERS); i++) {
					if (inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PROCESS_DEF_OID).toString()))
							ExceptionHandler.throwCSException(SUREC_KODU_ZORUNLU);

						if (StringUtils.isBlank(inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PARAMETER_NAME).toString()))
							ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PROCESS_DEF_OID, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PROCESS_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_PARAMETER_NAME).toString());
						serviceSP.put(PARAM_KEY_REGEX, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_REGEX).toString());
						serviceSP.put(PARAM_KEY_REGEX_ERROR_CODE_OID, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_REGEX_ERROR_CODE_OID).toString());
						serviceSP.put(PARAM_KEY_IS_MANDATORY, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_IS_MANDATORY).toBoolean());
						serviceSP.put(PARAM_KEY_IS_CHECK_EXISTENCE, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_IS_CHECK_EXISTENCE).toBoolean());

						ServiceExecuter.execute(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_PROCESS_PARAMETER_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_PROCESS_PARAMETERS); i++) {
					if (inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PROCESS_PARAMETERS, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_SERVICE_PARAM_MAPPING_DEF)
	public static CSBag listServiceParameterMappingDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select serviceParamMapping from CpServiceParamMapping serviceParamMapping";
			if (StringUtils.isNotBlank(processDefOid))
				queryStr += " where serviceParamMapping.stepActionDefinition.stepDefinition.processDefinition.objid =:processDefOid";

			queryStr += " order by serviceParamMapping.stepActionDefinition.stepDefinition.processDefinition.processDesc, serviceParamMapping.serviceParamName asc";

			Query<CpServiceParamMapping> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(processDefOid))
				query.setParameter(QUERY_PARAM_PROCESS_DEF_OID, processDefOid);

			List<CpServiceParamMapping> resultList = query.list();
			CpServiceParamMapping serviceParamMapping;
			for (int i = 0; i < resultList.size(); i++) {
				serviceParamMapping = resultList.get(i);

				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_OBJID, serviceParamMapping.getObjid());
				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_PROCESS_DEF_OID, serviceParamMapping.getStepActionDefinition().getStepDefinition().getProcessDefinition().getObjid());
				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_PROCESS_PARAMETER_OID, serviceParamMapping.getProcessParameter().getObjid());
				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_SERVICE_PARAM_NAME, serviceParamMapping.getServiceParamName());
				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_IS_VALIDATION_SERVICE, serviceParamMapping.getIsValidationService());
				outBag.put(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_STEP_ACTION_DEF_OID, serviceParamMapping.getStepActionDefinition().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_SERVICE_PARAM_MAPPING_DEF)
	public static CSBag performServiceParameterMappingDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_SERVICE_PARAM_MAPPING, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_SERVICE_PARAM_MAPPING_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_SERVICE_PARAM_MAPPING_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_SERVICE_PARAM_MAPPING_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_PARAMETER_OID).toString()))
					ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_STEP_ACTION_DEF_OID).toString()))
					ExceptionHandler.throwCSException("Aksiyon girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_SERVICE_PARAM_NAME).toString()))
					ExceptionHandler.throwCSException("Servis Parametre Adı girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_SERVICE_PARAM_MAPPING_DEFINITION);

				serviceSP.put(PARAM_KEY_PROCESS_PARAMETER_OID, inbag.get(PARAM_KEY_PROCESS_PARAMETER_OID).toString());
				serviceSP.put(PARAM_KEY_SERVICE_PARAM_NAME, inbag.get(PARAM_KEY_SERVICE_PARAM_NAME).toString());
				serviceSP.put(PARAM_KEY_STEP_ACTION_DEF_OID, inbag.get(PARAM_KEY_STEP_ACTION_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_IS_VALIDATION_SERVICE, inbag.get(PARAM_KEY_IS_VALIDATION_SERVICE).toBoolean());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_SERVICE_PARAM_MAPPING_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_SERVICE_PARAM_MAPPING); i++) {
					if (inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_PROCESS_PARAMETER_OID).toString()))
							ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

						if (StringUtils.isBlank(inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_STEP_ACTION_DEF_OID).toString()))
							ExceptionHandler.throwCSException("Aksiyon girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_SERVICE_PARAM_NAME).toString()))
							ExceptionHandler.throwCSException("Servis Parametre Adı girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PROCESS_PARAMETER_OID, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_PROCESS_PARAMETER_OID).toString());
						serviceSP.put(PARAM_KEY_SERVICE_PARAM_NAME, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_SERVICE_PARAM_NAME).toString());
						serviceSP.put(PARAM_KEY_STEP_ACTION_DEF_OID, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_STEP_ACTION_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_IS_VALIDATION_SERVICE, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_IS_VALIDATION_SERVICE).toBoolean());

						ServiceExecuter.execute(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_SERVICE_PARAM_MAPPING_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_SERVICE_PARAM_MAPPING); i++) {
					if (inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_SERVICE_PARAM_MAPPING, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_SEARCH_PARAMETER_MAPPING_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_LIST_SEARCH_PARAMETER_MAPPING_DEF)
	public static CSBag listSearchParameterMappingDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();
			String stepDefOid = inbag.get(PARAM_KEY_STEP_DEF_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select listParamMapping from CpListParamMapping listParamMapping where 1=1";
			if (StringUtils.isNotBlank(processDefOid))
				queryStr += " and listParamMapping.stepDefinition.processDefinition.objid =:processDefOid";

			if (StringUtils.isNotBlank(stepDefOid))
				queryStr += " and listParamMapping.stepDefinition.objid =:stepDefOid";

			queryStr += " order by listParamMapping.stepDefinition.processDefinition.processDesc, listParamMapping.stepDefinition.stepDescription asc";

			Query<CpListParamMapping> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(processDefOid))
				query.setParameter(QUERY_PARAM_PROCESS_DEF_OID, processDefOid);

			if (StringUtils.isNotBlank(stepDefOid))
				query.setParameter("stepDefOid", stepDefOid);

			List<CpListParamMapping> resultList = query.list();
			CpListParamMapping listParamMapping;
			for (int i = 0; i < resultList.size(); i++) {
				listParamMapping = resultList.get(i);

				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_OBJID, listParamMapping.getObjid());
				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PROCESS_DEF_OID, listParamMapping.getStepDefinition().getProcessDefinition().getObjid());
				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_STEP_DEF_OID, listParamMapping.getStepDefinition().getObjid());
				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_TYPE, listParamMapping.getInputOutput());
				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_DATA_TYPE, listParamMapping.getParamDataType());
				outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_KEY, listParamMapping.getParamKey());

				if (listParamMapping.getDynamicComponent() != null)
					outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PANEL_COMP_OID, listParamMapping.getDynamicComponent().getObjid());

				if (listParamMapping.getDynamicTableColumn() != null)
					outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_TABLE_COLUMN_OID, listParamMapping.getDynamicTableColumn().getObjid());

				if (listParamMapping.getDynamicRemoteService() != null)
					outBag.put(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_REMOTE_SERVICE_OID, listParamMapping.getDynamicRemoteService().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PERFORM_SEARCH_PARAMETER_MAPPING_DEF)
	public static CSBag performSearchParameterMappingDefinition(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_ADD_LIST_PARAM_MAPPING_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_UPDATE_LIST_PARAM_MAPPING_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_CP_DELETE_LIST_PARAM_MAPPING_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {
				if (StringUtils.isBlank(inbag.get(PARAM_KEY_STEP_DEF_OID).toString()))
					ExceptionHandler.throwCSException(DURUM_KODU_GIRILMELI);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PARAMETER_KEY).toString()))
					ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_ADD_SEARCH_PARAM_MAPPING_DEFINITION);

				serviceSP.put(PARAM_KEY_STEP_DEF_OID, inbag.get(PARAM_KEY_STEP_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_PANEL_COMP_OID, inbag.get(PARAM_KEY_PANEL_COMP_OID).toString());
				serviceSP.put(PARAM_KEY_TABLE_COLUMN_OID, inbag.get(PARAM_KEY_TABLE_COLUMN_OID).toString());
				serviceSP.put(PARAM_KEY_REMOTE_SERVICE_OID, inbag.get(PARAM_KEY_REMOTE_SERVICE_OID).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_TYPE, inbag.get(PARAM_KEY_PARAMETER_TYPE).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_DATA_TYPE, inbag.get(PARAM_KEY_PARAMETER_DATA_TYPE).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_KEY, inbag.get(PARAM_KEY_PARAMETER_KEY).toString());

				ServiceExecuter.execute(serviceSP);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_SEARCH_PARAM_MAPPING_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE); i++) {
					if (inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_SELECT).toString().equals("1")) {
						if (StringUtils.isBlank(inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_STEP_DEF_OID).toString()))
							ExceptionHandler.throwCSException(DURUM_KODU_GIRILMELI);

						if (StringUtils.isBlank(inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_KEY).toString()))
							ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMELI);

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_STEP_DEF_OID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_STEP_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_PANEL_COMP_OID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PANEL_COMP_OID).toString());
						serviceSP.put(PARAM_KEY_TABLE_COLUMN_OID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_TABLE_COLUMN_OID).toString());
						serviceSP.put(PARAM_KEY_REMOTE_SERVICE_OID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_REMOTE_SERVICE_OID).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_TYPE, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_TYPE).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_DATA_TYPE, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_DATA_TYPE).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_KEY, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_PARAMETER_KEY).toString());

						ServiceExecuter.execute(serviceSP);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_SEARCH_PARAM_MAPPING_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE); i++) {
					if (inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_SEARCH_PARAMETER_MAPPINGS_TABLE, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_IS_PROCESS_DEF_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_IS_PROCESS_DEF_HAS_RELATED_DATA)
	@SuppressWarnings("unchecked")
	public static CSBag isProcessDefinitionHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> processDefOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_PROCESS_DEF); i++) {
				if (inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					processDefOIDList.add(inbag.get(TABLE_PROCESS_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (processDefOIDList.isEmpty())
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append("Seçmiş olduğunuz kayıtlar");

			Query<String> query;
			Iterator<String> iterator;
			Session session = HibernateUtil.getSession();

			// Check CpStepDefinition
			query = session.createQuery("select 1 from CpStepDefinition where processDefinition.objid in ( :processDefOIDList ) ");
			query.setParameterList(QUERY_PARAM_PROCESS_DEF_OID_LIST, processDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				deleteMessageBuilder.append(" ile ");
				deleteMessageBuilder.append(" Adım Tanımı");
			}

			// Check CpStepActionDefinition
			query = session.createQuery("select 1 from CpStepActionDefinition  where stepDefinition.processDefinition.objid in ( :processDefOIDList )");
			query.setParameterList(QUERY_PARAM_PROCESS_DEF_OID_LIST, processDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");

				deleteMessageBuilder.append(" Adım Aksiyon Tanımı");
			}

			// Check CpServiceParamMapping
			query = session.createQuery("select 1 from CpProcessParameter where processDefinition.objid in ( :processDefOIDList )");
			query.setParameterList(QUERY_PARAM_PROCESS_DEF_OID_LIST, processDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");
				deleteMessageBuilder.append(" Süreç Parametre Tanımı");
			}

			// Check CpServiceParamMapping
			query = session.createQuery("select 1 from CpServiceParamMapping where stepActionDefinition.stepDefinition.processDefinition.objid in ( :processDefOIDList )");
			query.setParameterList(QUERY_PARAM_PROCESS_DEF_OID_LIST, processDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");
				deleteMessageBuilder.append(" Servis Parametre Tanımı");
			}

			if (deleteMessageBuilder.indexOf("ile") > 0)
				deleteMessageBuilder.append(" kayıtları");

			deleteMessageBuilder.append(" silinecektir.\nOnaylıyor musunuz?");

			outBag.put("DELETE_MESSAGE", deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_IS_STEP_DEF_HAS_RELATED_DATA
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_IS_STEP_DEF_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_IS_STEP_DEF_HAS_RELATED_DATA)
	@SuppressWarnings("unchecked")
	public static CSBag isStepDefinitionHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> stepDefOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_STEP_DEF); i++) {
				if (inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					stepDefOIDList.add(inbag.get(TABLE_STEP_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (stepDefOIDList.isEmpty())
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append("Seçmiş olduğunuz kayıtlar");

			Query<String> query;
			Iterator<String> iterator;
			Session session = HibernateUtil.getSession();

			// Check CpStepActionDefinition
			query = session.createQuery("select 1 from CpStepActionDefinition  where stepDefinition.objid in ( :stepDefOIDList )");
			query.setParameterList(QUERY_PARAM_STEP_DEF_OID_LIST, stepDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");

				deleteMessageBuilder.append(" Adım Aksiyon Tanımı");
			}

			// Check CpServiceParamMapping
			query = session.createQuery(
			        "select 1 from CpServiceParamMapping where stepActionDefinition.stepDefinition.objid in ( :stepDefOIDList ) or stepActionDefinition.nextStepDefinition.objid in ( :stepDefOIDList )");
			query.setParameterList(QUERY_PARAM_STEP_DEF_OID_LIST, stepDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");

				deleteMessageBuilder.append(" Servis Parametre Tanımı");
			}

			// Check CpListParamMapping
			query = session.createQuery("select 1 from CpListParamMapping where stepDefinition.objid in ( :stepDefOIDList )");
			query.setParameterList("stepDefOIDList", stepDefOIDList);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(", ");
				else
					deleteMessageBuilder.append(" ile ");

				deleteMessageBuilder.append(" Listeleme Parametre Tanımı");
			}

			if (deleteMessageBuilder.indexOf("ile") > 0)
				deleteMessageBuilder.append(" tablosundaki kayıtlar");

			deleteMessageBuilder.append(" silinecektir.\nOnaylıyor musunuz?");

			outBag.put("DELETE_MESSAGE", deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// ----------------------------------------------------------------- Combo Data Service ------------------------------------------------------------------
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_DEFINITION_COMBO_DATA)
	public static CSBag getProcessDefinitionComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<CpProcessDefinition> processList = CommonApprovementUtil.getProcessDefinitionList();
			CpProcessDefinition processDef;
			for (int i = 0; i < processList.size(); i++) {
				processDef = processList.get(i);

				outBag.put("PROCESS_DEFS", i, 0, processDef.getObjid());
				outBag.put("PROCESS_DEFS", i, 1, processDef.getProcessDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_GET_PROCESS_PARAM_COMBO_DATA
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_PARAM_COMBO_DATA)
	public static CSBag getProcessParameterComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();

			if (StringUtils.isNotBlank(processDefOid)) {
				List<CpProcessParameter> processParamList = CommonApprovementUtil.getProcessParamList(processDefOid);
				CpProcessParameter processParameter;
				for (int i = 0; i < processParamList.size(); i++) {
					processParameter = processParamList.get(i);

					outBag.put("PROCESS_PARAMS", i, 0, processParameter.getObjid());
					outBag.put("PROCESS_PARAMS", i, 1, processParameter.getParamKey());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_GET_PROCESS_ACTIONS_COMBO_DATA
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_ACTIONS_COMBO_DATA)
	public static CSBag getProcessActionsComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();

			if (StringUtils.isNotBlank(processDefOid)) {
				List<CpStepActionDefinition> stepActionList = CommonApprovementUtil.getActionDefitionList(processDefOid);
				CpStepActionDefinition stepAction;
				for (int i = 0; i < stepActionList.size(); i++) {
					stepAction = stepActionList.get(i);
					if (stepAction.getNextStepDefinition() != null && stepAction.getNextStepDefinition().getStateDefinition() != null) {
						outBag.put("PROCESS_ACTIONS", i, 0, stepAction.getObjid());
						outBag.put("PROCESS_ACTIONS", i, 1, stepAction.getStepDefinition().getStateDefinition().getStateDescription() + " >> "
						        + stepAction.getNextStepDefinition().getStateDefinition().getStateDescription());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_APPROVEMENT_GET_PROCESS_STEPS_COMBO_DATA
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_STEPS_COMBO_DATA)
	public static CSBag getProcessStepsComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processDefOid = inbag.get(PARAM_KEY_PROCESS_DEF_OID).toString();

			if (StringUtils.isNotBlank(processDefOid)) {
				List<CpStepDefinition> stepDefList = CommonApprovementUtil.getProcessStepDefitions(processDefOid);
				CpStepDefinition stepDefinition;
				for (int i = 0; i < stepDefList.size(); i++) {
					stepDefinition = stepDefList.get(i);
					if (stepDefinition.getStateDefinition() != null) {
						outBag.put("PROCESS_STEPS", i, 0, stepDefinition.getObjid());
						outBag.put("PROCESS_STEPS", i, 1, stepDefinition.getStateDefinition().getStateName() + " - " + stepDefinition.getStateDefinition().getStateDescription());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}