package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ERROR_OCCURED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_ACTION_DEF_OID;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.InfoMessageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.common.process.orm.CpMemberStepActionDef;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpServiceParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepActionHistory;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.CommonProcess)
public class CommonApprovementStepTransitionService {

	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_MAKE_TRANSITION, queueName = JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE)
	public SP makeTransition(SP spIn) throws KSPException {

		String entryDetailOid = spIn.getAsString("ENTRY_DETAIL_OID");
		String stepActionDefOid = spIn.getAsString(PARAM_KEY_STEP_ACTION_DEF_OID);
		String mbrId = spIn.getAsString("MBR_ID");
		String userCode = spIn.getAsString("USER_CODE");
		String msgIdOid = spIn.getAsString("MSG_ID_OID");
		String note = spIn.getAsString("NOTE");
		boolean dontCreateInfoMsg = false;
		if (spIn.existsAndNotBlank("DONT_CREATE_INFO_MSG"))
			dontCreateInfoMsg = spIn.get("DONT_CREATE_INFO_MSG").toBoolean();

		SP xmlContentSP = null;
		SP serviceInputSp = null;
		SP serviceOutputSp = null;
		CpProcessEntry processEntry = null;
		CpStepActionDefinition stepActionDefinition = null;
		Exception exception = null;
		String errorCode = ErrorConstants._0000_errorCode;
		CpMemberStepActionDef memberStepActionDef = null;

		try {
			Session session = HibernateUtil.getSession();

			processEntry = session.get(CpProcessEntry.class, entryDetailOid);
			if (processEntry == null)
				throw new KSPException(ErrorConstants.CP001_errorCode, "İşlem yapılacak kayıt bulunamadı.");

			stepActionDefinition = session.get(CpStepActionDefinition.class, stepActionDefOid);
			if (stepActionDefinition == null)
				throw new KSPException(ErrorConstants.CP002_errorCode, "Geçiş tanımı bulunamamadı. Lütfen sistem yöneticinize başvurunuz.");

			// StepAction selections to member
			memberStepActionDef = CommonApprovementUtil.getMemberSetActionDef(stepActionDefinition, mbrId);

			// Required different user to approve ?
			if (memberStepActionDef != null && memberStepActionDef.getIsReqDifferentApprove() != null && Boolean.TRUE.equals(memberStepActionDef.getIsReqDifferentApprove())) {
				CpStepActionHistory stepActionHistory = getPreviousStepHistory(stepActionDefinition.getStepDefinition(), processEntry);
				if (stepActionHistory != null && stepActionHistory.getMbrUser().getMbrUsercode().equals(userCode)) {
					MkkLogger.log(MkkLevel.WARN, entryDetailOid + " : bir onceki adim ayni kullanici tarafindan onaylanmistir ! HistoryOID : " + stepActionHistory.getObjid());
					return new SP();
				}
			}

			try {
				if (stepActionDefinition.getProcessServiceName() != null) {
					String xmlContent = processEntry.getUpdatedXmlContent();

					if (xmlContent != null) {
						xmlContentSP = new SP().convertXmlToSP(xmlContent);

						// Execute validation service
						if (StringUtils.isNotBlank(stepActionDefinition.getValidationServiceName())) {
							serviceInputSp = getValidationServiceInput(xmlContentSP, stepActionDefinition);
							serviceInputSp.setServiceName(MksServiceEnum.valueOf(stepActionDefinition.getValidationServiceName()));

							serviceOutputSp = ServiceExecuter.executeInNewTx(serviceInputSp);
						}

						// Execute transition service
						serviceInputSp = getTransitionServiceInput(xmlContentSP, stepActionDefinition, processEntry, msgIdOid);
						serviceInputSp.setServiceName(MksServiceEnum.valueOf(stepActionDefinition.getProcessServiceName()));

						serviceOutputSp = ServiceExecuter.executeInNewTx(serviceInputSp);
					}
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				exception = e;
			}
			if (Boolean.TRUE.equals(stepActionDefinition.getIsNotifEnable()))
				commonApprovementNotificationService(serviceInputSp, serviceOutputSp, stepActionDefinition, msgIdOid);

			if (exception != null)
				errorCode = (exception instanceof KSPException) ? ((KSPException) exception).getCode() : ErrorConstants.SYS0_errorCode;

			// Create Action History
			SP actionHistorySP = new SP();
			actionHistorySP.put("USER_CODE", userCode);
			actionHistorySP.put("NOTE", note);
			actionHistorySP.put("ERROR_CODE", errorCode);
			actionHistorySP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			actionHistorySP.put("PROCESS_ENTRY_OID", processEntry.getObjid());
			actionHistorySP.put(PARAM_KEY_STEP_ACTION_DEF_OID, stepActionDefinition.getObjid());
			if (serviceInputSp != null)
				actionHistorySP.put("INPUT_SP", serviceInputSp);

			if (serviceOutputSp != null)
				actionHistorySP.put("OUTPUT_SP", serviceOutputSp);

			actionHistorySP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_CREATE_ACTION_HISTORY);
			ServiceExecuter.executeInNewTx(actionHistorySP);

			// Update process entry
			SP processEntryUpdateSP = new SP();
			processEntryUpdateSP.put("PROCESS_ENTRY_OID", processEntry.getObjid());

			if (ErrorConstants._0000_errorCode.equals(errorCode)) {
				CpStepDefinition nextDefinition = stepActionDefinition.getNextStepDefinition();
				processEntryUpdateSP.put("STEP_DEF_OID", nextDefinition.getObjid());

				// Auto Approvement ?
				if (!CommonApprovementUtil.canApproveNextStepByAuto(stepActionDefinition, mbrId, userCode)) {
					CpStepActionDefinition nextActionDefinition = CommonApprovementUtil.getActionDefition(stepActionDefinition.getNextStepDefinition(), CommonProcessConstants.CP_PROCESS_TYPE_APPROVE);
					if (nextActionDefinition != null) {
						spIn.put(PARAM_KEY_STEP_ACTION_DEF_OID, nextActionDefinition.getObjid());
						ServiceExecuter.executeInNewTx(spIn);
					}
					else {
						processEntryUpdateSP.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_TAMAM);
						processEntryUpdateSP.put(PARAM_KEY_IS_ERROR_OCCURED, false);
					}
				}
				else {
					// Sending other member case, change mbrIdOid on ProcessEntry
					if (StringUtils.isNotBlank(nextDefinition.getAuthMemberParamKey()) && xmlContentSP != null && xmlContentSP.existsAndNotBlank(nextDefinition.getAuthMemberParamKey())) {
						String mbrID = xmlContentSP.getAsString(nextDefinition.getAuthMemberParamKey());
						Member newMember = new MemberModel().findByMbrId(mbrID);
						if (newMember != null)
							processEntryUpdateSP.put("MBR_ID_OID", newMember.getObjid());
					}

					if (Boolean.TRUE.equals(stepActionDefinition.getNextStepDefinition().getIsFinalStep())) {
						if (CommonProcessConstants.CP_PROCESS_TYPE_CANCEL.equals(stepActionDefinition.getActionName()))
							processEntryUpdateSP.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_IPTAL);
						else {
							processEntryUpdateSP.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_TAMAM);
							processEntryUpdateSP.put(PARAM_KEY_IS_ERROR_OCCURED, false);
						}
					}
					else {
						processEntryUpdateSP.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GIRIS);
						processEntryUpdateSP.put("IS_SET_RECEIVED_DATE", true);
					}
				}

				if (!dontCreateInfoMsg)
					createUserInfoMessage(userCode, msgIdOid, stepActionDefinition.getStepDefinition().getStepDescription());
			}
			else {
				processEntryUpdateSP.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GIRIS);
				processEntryUpdateSP.put("IS_SET_RECEIVED_DATE", true);
				processEntryUpdateSP.put(PARAM_KEY_IS_ERROR_OCCURED, true);
			}

			processEntryUpdateSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_ENTRY);
			ServiceExecuter.executeInNewTx(processEntryUpdateSP);

			// For synchronized call
			if (exception != null)
				throw new KSPException( (exception instanceof KSPException) ? ((KSPException) exception).getCode() : ErrorConstants.SYS0_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

	private static SP getValidationServiceInput(SP xmlContentSP, CpStepActionDefinition stepActionDefinition) throws KSPException {
		return putProcessParameters(xmlContentSP, stepActionDefinition, true);
	}

	private static SP getTransitionServiceInput(SP xmlContentSP, CpStepActionDefinition stepActionDefinition, CpProcessEntry processEntryDetail, String msgIdOid) throws Exception {
		SP serviceInputSp = new SP();

		if (CommonProcessConstants.MAPPING_TYPE_PREVIOUS_SERVICE_OUTPUT.equals(stepActionDefinition.getMappingType())) {
			CpStepActionHistory stepActionHistory = getPreviousStepHistory(stepActionDefinition.getStepDefinition(), processEntryDetail);
			if (stepActionHistory != null)
				serviceInputSp = new SP().convertXmlToSP(HibernateUtil.clobToString(stepActionHistory.getServiceInputSp()));
		}
		else {
			serviceInputSp = putProcessParameters(xmlContentSP, stepActionDefinition, false);
		}

		serviceInputSp.put(KSPConstants.CP_PARAM_KEY_SERVICE_MESSAGE_ID_OID, msgIdOid);

		if (StringUtils.isNotBlank(stepActionDefinition.getStepActionDefOidForMsg())) {
			List<CpStepActionHistory> historyList = CommonApprovementUtil.getStepActionHistoryList(processEntryDetail.getObjid(), stepActionDefinition.getStepActionDefOidForMsg());
			if (historyList != null && !historyList.isEmpty())
				serviceInputSp.put(KSPConstants.CP_PARAM_KEY_SERVICE_MESSAGE_ID_OID, historyList.get(0).getMessage().getObjid());
		}

		return serviceInputSp;
	}

	@SuppressWarnings("unchecked")
	private static CpStepActionHistory getPreviousStepHistory(CpStepDefinition stepDefinition, CpProcessEntry processEntry) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select stepActionHistory from CpStepActionHistory stepActionHistory");
		queryBuilder.append(" where stepActionHistory.stepActionDefinition.nextStepDefinition = :stepDefinition");
		queryBuilder.append("   and stepActionHistory.processEntry = :processEntry");
		queryBuilder.append(" order by stepActionHistory.completionTime desc");

		Query<CpStepActionHistory> query = session.createQuery(queryBuilder.toString());
		query.setParameter("stepDefinition", stepDefinition);
		query.setParameter("processEntry", processEntry);

		Iterator<CpStepActionHistory> iterator = query.iterate();
		if (iterator.hasNext())
			return iterator.next();

		return null;
	}

	private static SP putProcessParameters(SP xmlContentSP, CpStepActionDefinition stepActionDefinition, boolean isValidationService) throws KSPException {
		SP serviceInputSP = new SP();
		try {
			CpServiceParamMapping serviceParamMapping;
			List<CpProcessParameter> processParameters = CommonApprovementUtil.getProcessParamList(stepActionDefinition.getStepDefinition().getProcessDefinition().getObjid());
			for (CpProcessParameter processParameter : processParameters) {
				if (processParameter != null) {
					serviceParamMapping = getServiceParamMapping(stepActionDefinition.getServiceParamMappingList(), processParameter, isValidationService);
					if (serviceParamMapping != null)
						serviceInputSP.put(serviceParamMapping.getServiceParamName(), xmlContentSP.getAsStringNotFound(processParameter.getParamKey()).trim());
					else if (!serviceInputSP.existsAndNotBlank(processParameter.getParamKey()))
						serviceInputSP.put(processParameter.getParamKey(), xmlContentSP.getAsStringNotFound(processParameter.getParamKey()).trim());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return serviceInputSP;
	}

	private static CpServiceParamMapping getServiceParamMapping(Set<CpServiceParamMapping> serviceParamMappingList, CpProcessParameter processParameter, boolean isValidationService) {
		if (serviceParamMappingList != null) {
			for (CpServiceParamMapping serviceParamMapping : serviceParamMappingList) {
				if (processParameter.equals(serviceParamMapping.getProcessParameter()) &&
						((isValidationService && serviceParamMapping.getIsValidationService()) || (!isValidationService && !serviceParamMapping.getIsValidationService()))) {

					return serviceParamMapping;
				}
			}
		}

		return null;
	}

	private static SP commonApprovementNotificationService(SP serviceInputSp, SP serviceOutputSp, CpStepActionDefinition stepActionDefinition, String msgIdOid) throws KSPException {
		SP commonNotifSp = new SP();
		try {
			commonNotifSp.putAll(serviceInputSp);
			commonNotifSp.putAll(serviceOutputSp);

			if (StringUtils.isNotBlank(stepActionDefinition.getNotifServiceName())) {
				commonNotifSp.putAll(ServiceExecuter.execute(serviceInputSp.setServiceName(MksServiceEnum.valueOf(stepActionDefinition.getNotifServiceName()))));
			}
			MsgFunction msgFunction = StringUtils.isEmpty(stepActionDefinition.getNotifMsgFunction()) ? new MsgFunctionModel().findByMsgFunction(stepActionDefinition.getActionMsgFunction())
			        : new MsgFunctionModel().findByMsgFunction(stepActionDefinition.getNotifMsgFunction());
			commonNotifSp.put("PURPOSE", msgFunction.getMsgFunction());
			commonNotifSp.put("TYPE", msgFunction.getMsgType().getMsgType());
			commonNotifSp.put("MESSAGE_OID", msgIdOid);
			commonNotifSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			commonNotifSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(commonNotifSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return commonNotifSp;
	}

	private static void createUserInfoMessage(String userCode, String msgIdOid, String stepDescription) {
		String messageID = "";
		try {
			Message msg = HibernateUtil.getSession().get(Message.class, msgIdOid);
			messageID = msg.getMessageId();
			String message = "Ortak onay sürecindeki " + messageID + " mesaj numaralı " + stepDescription + " işlemi gerçekleşmiştir.";

			InfoMessageUtil.createUrgentUserInfoMessage("Ortak Onay İşlem Bildirimi", message, userCode, KSPConstants.MKK_BATCH_USER);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Ortak onay kullanici bilgi mesaji cikarirken hata alinmistir. messageID : " + messageID + ", stepDescription : " + stepDescription, e);
		}
	}

}