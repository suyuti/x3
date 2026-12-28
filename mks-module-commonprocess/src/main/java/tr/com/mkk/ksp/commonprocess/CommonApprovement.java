package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntryLog;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepActionHistory;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.CommonProcess)
public class CommonApprovement implements KSPConstants{
	
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_MAKE_PROCESS_ENTRY)
	public static SP commApprovementEntry(SP spIn) throws KSPException {
		try {
			String processName = spIn.getAsString("PROCESS_NAME");
			SP processParameters = spIn.get(CP_PARAM_KEY_PROCESS_PARAMETERS).toSP();

			checkProcessParameters(processParameters, processName);

			String messageOid = spIn.getAsString("MESSAGE_OID");
			Member member = CommonApprovementUtil.getMember(spIn);
			String requestType = spIn.getAsString("REQUEST_TYPE");
			int orderNo = Integer.parseInt(spIn.getAsString("ORDER_INDEX"));

			String xmlContent = processParameters.convertSPToXml();

			CpStepDefinition stepDefinition = CommonApprovementUtil.getStepDefitionByState(processName, KSPConstants.OP_STAT_GIRIS);
			if (stepDefinition == null)
				throw new KSPException(ErrorConstants.CP003_errorCode, "Step tanımı bulunamamadı. Lütfen sistem yöneticinize başvurunuz.");

			CpProcessEntry cpPrEntry = new CpProcessEntry();
			cpPrEntry.setIsErrorOccured(false);
			cpPrEntry.setMbrIdOid(member.getObjid());
			cpPrEntry.setMsgIdOid(messageOid);
			cpPrEntry.setOpStat(KSPConstants.OP_STAT_GIRIS);
			cpPrEntry.setOrderNo(orderNo);
			cpPrEntry.setReceivedDate(new MKKDateTime().getDateTime());
			cpPrEntry.setRequestType(requestType);
			cpPrEntry.setStepDefinition(stepDefinition);
			cpPrEntry.setXmlContent(xmlContent);
			cpPrEntry.setUpdatedXmlContent(xmlContent);

			Session session = HibernateUtil.getSession();
			session.save(cpPrEntry);
			session.flush();

			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			CpStepActionDefinition stepActionDefinition = CommonApprovementUtil.getActionDefition(stepDefinition, CommonProcessConstants.CP_PROCESS_TYPE_ENTRY);
			if (stepActionDefinition != null) {
				// Create Action History
				SP actionHistorySP = new SP();
				actionHistorySP.put(PARAM_KEY_USER_CODE, userCode);
				actionHistorySP.put("NOTE", "First Entry");
				actionHistorySP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				actionHistorySP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
				actionHistorySP.put(CP_PARAM_KEY_PROCESS_ENTRY_OID, cpPrEntry.getObjid());
				actionHistorySP.put("STEP_ACTION_DEF_OID", stepActionDefinition.getObjid());

				ServiceExecuter.executeBatchInQueue(actionHistorySP);
			}

			// If member allow auto approvement and creator user has privilige for approvement
			CommonApprovementUtil.makeFirstAutoApprovement(stepDefinition, CommonProcessConstants.CP_PROCESS_TYPE_APPROVE, messageOid, "First Auto Approvement", cpPrEntry.getObjid(), mbrId, userCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_ENTRY)
	public static SP updateProcessEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CpProcessEntry processEntry = session.get(CpProcessEntry.class, spIn.getAsString(CP_PARAM_KEY_PROCESS_ENTRY_OID));
			if (spIn.existsAndNotBlank(PARAM_KEY_STEP_DEF_OID))
				processEntry.setStepDefinition(new CpStepDefinition(spIn.getAsString(PARAM_KEY_STEP_DEF_OID)));

			if (spIn.existsAndNotBlank("OP_STAT"))
				processEntry.setOpStat(spIn.getAsString("OP_STAT"));

			if (spIn.existsAndNotBlank("MBR_ID_OID"))
				processEntry.setMbrIdOid(spIn.getAsString("MBR_ID_OID"));

			if (spIn.existsAndNotBlank("IS_ERROR_OCCURED"))
				processEntry.setIsErrorOccured(spIn.get("IS_ERROR_OCCURED").toBoolean());

			if (spIn.existsAndNotBlank("IS_SET_RECEIVED_DATE") && spIn.get("IS_SET_RECEIVED_DATE").toBoolean())
				processEntry.setReceivedDate(new MKKDateTime().getDateTime());

			session.save(processEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_ENTRY_DATA)
	public static SP updateProcessEntryData(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			CpProcessEntry processEntry = session.get(CpProcessEntry.class, spIn.getAsString(CP_PARAM_KEY_PROCESS_ENTRY_OID));
			SP xmlContentSP = new SP().convertXmlToSP(processEntry.getUpdatedXmlContent());

			Map<String, Object> newDataMap = spIn.convertSPToHasMap();

			String dataKey;
			String dataValue;
			SP cpProcessEntryLog = new SP();

			String groupKey = UUID.randomUUID().toString();
			boolean isUpdated = false;
			for (Entry<String, Object> newDataEntry : newDataMap.entrySet()) {
				dataKey = newDataEntry.getKey();
				dataValue = String.valueOf(newDataEntry.getValue());

				if (!"objid".equalsIgnoreCase(dataKey) && xmlContentSP.existsKey(dataKey) && !xmlContentSP.getAsString(dataKey).equals(dataValue)) {

					cpProcessEntryLog.clear();
					cpProcessEntryLog.put(CP_PARAM_KEY_PROCESS_ENTRY_OID, spIn.getAsString(CP_PARAM_KEY_PROCESS_ENTRY_OID));
					cpProcessEntryLog.put(PARAM_KEY_STEP_DEF_OID, spIn.getAsString(PARAM_KEY_STEP_DEF_OID));
					cpProcessEntryLog.put("UPDATED_FIELD", xmlContentSP.getAsString(dataKey));
					cpProcessEntryLog.put("NEW_VALUE", dataValue);
					cpProcessEntryLog.put("UPDATE_USER", userCode);
					cpProcessEntryLog.put("GROUP_KEY", groupKey);
					cpProcessEntryLog.setServiceName(MksServiceEnum.COMMON_PROCESS_ENTRY_LOGS);
					ServiceExecuter.execute(cpProcessEntryLog);

					xmlContentSP.put(dataKey, dataValue);
					isUpdated = true;
				}
			}

			session.flush();

			if (isUpdated) {
				processEntry.setUpdatedXmlContent(xmlContentSP.convertSPToXml());
				processEntry.setIsUpdated(Boolean.TRUE);
				session.save(processEntry);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_ENTRY_LOGS)
	public SP commonProcessEntryLog(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String updatedField = spIn.getAsStringNotFound("UPDATED_FIELD");
			String newValue = spIn.getAsStringNotFound("NEW_VALUE");
			String updateUser = spIn.getAsStringNotFound("UPDATE_USER");
			String groupKey = spIn.getAsStringNotFound("GROUP_KEY");

			Date now = new MKKDateTime().getDateTime();
			CpProcessEntry processEntry = session.get(CpProcessEntry.class, spIn.getAsStringNotFound(CP_PARAM_KEY_PROCESS_ENTRY_OID));
			CpStepDefinition stepDefinition = new CpStepDefinition(spIn.getAsStringNotFound(PARAM_KEY_STEP_DEF_OID));

			CpProcessEntryLog log = new CpProcessEntryLog();
			log.setProcessEntry(processEntry);
			log.setStepDefinition(stepDefinition);
			log.setUpdatedField(updatedField);
			log.setOldValue(updatedField);
			log.setNewValue(newValue);
			log.setUpdateDate(now);
			log.setUpdateUser(updateUser);
			log.setGroupKey(groupKey);
			session.save(log);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_CREATE_ACTION_HISTORY)
	public static SP createActionHistory(SP spIn) throws KSPException {
		try {
			String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
			String note = spIn.getAsString("NOTE");
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String errorCode = spIn.getAsString("ERROR_CODE");
			String processEntryOid = spIn.getAsString(CP_PARAM_KEY_PROCESS_ENTRY_OID);
			String stepActionDefinitionOid = spIn.getAsString("STEP_ACTION_DEF_OID");
			SP processInputSp = spIn.existsKey("INPUT_SP") ? spIn.get("INPUT_SP").toSP() : null;
			SP processOutputSp = spIn.existsKey("OUTPUT_SP") ? spIn.get("OUTPUT_SP").toSP() : null;

			Session session = HibernateUtil.getSession();

			CpStepActionDefinition stepActionDefinition = session.get(CpStepActionDefinition.class, stepActionDefinitionOid);
			if (stepActionDefinition == null)
				throw new KSPException(ErrorConstants.CP007_errorCode, "Tarihçe oluşturulacak Aksiyon tanımı bulunamadı");

			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser user = null;
			if (userSP.existsAndNotEmpty("USER_OID"))
				user = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			// Action History
			CpStepActionHistory actionHistory = new CpStepActionHistory();

			actionHistory.setMbrUser(user);
			actionHistory.setNote(note);
			actionHistory.setServiceName(stepActionDefinition.getProcessServiceName());
			actionHistory.setCompletionTime(new MKKDateTime().getDateTime());
			actionHistory.setMessage(new Message(msgIdOid));
			actionHistory.setProcessEntry(new CpProcessEntry(processEntryOid));
			actionHistory.setStepActionDefinition(stepActionDefinition);
			actionHistory.setIsAsync(stepActionDefinition.getIsAsync());

			ErrorCode tempErrorCode = new ErrorCodeModel().findByErrorCode(errorCode);
			if (tempErrorCode != null)
				actionHistory.setErrorCode(tempErrorCode);

			if (processInputSp != null)
				actionHistory.setServiceInputSp(HibernateUtil.stringToClob(processInputSp.convertSPToXml()));

			if (processOutputSp != null)
				actionHistory.setServiceOutputSp(HibernateUtil.stringToClob(processOutputSp.convertSPToXml()));

			session.save(actionHistory);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CP_MAKE_TRANSITION_FOR_AUTO_APPROVEMENT_BATCH)
	public static SP invokeApprovementMakeTransition(SP spIn) throws KSPException {
		try {
			String mbrId = null;
			String userCode = null;
			Session session = null;
			Message message = null;
			CpProcessEntry processEntry;

			List<CpProcessEntry> processEntryList = CommonApprovementUtil.getProcessEntries(KSPConstants.OP_STAT_GIRIS, CommonProcessConstants.CP_PROCESS_TYPE_APPROVE);
			
			spIn.put(KSPConstants.JOB_QUERY_SIZE, processEntryList.size());
			
			List<String> entryOidList = new ArrayList<>();
			for (int i = 0; i < processEntryList.size(); i++) {
				processEntry = processEntryList.get(i);
				
				entryOidList.clear();
				entryOidList.add(processEntry.getObjid());
				
				session = HibernateUtil.getSession();
				mbrId = CacheHelper.getCacheByOid(processEntry.getMbrIdOid(), Member.class).getMbrId();
				message = session.get(Message.class, processEntry.getMsgIdOid());
				userCode = (session.get(MbrUser.class, message.getSdrUsercodeOid())).getMbrUsercode();

				CpStepActionDefinition actionDefinion = CommonApprovementUtil.getActionDefition(processEntry.getStepDefinition(), CommonProcessConstants.CP_PROCESS_TYPE_APPROVE);
				if (CommonApprovementUtil.canApproveNextStepByAuto(actionDefinion, mbrId, userCode)) {
					CommonApprovementUtil.processEntry(actionDefinion.getStepDefinition().getObjid(), CommonProcessConstants.CP_PROCESS_TYPE_APPROVE,
							spIn.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID).toString(),
							"Updated", entryOidList, mbrId, userCode);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void checkProcessParameters(SP spIn, String processName) throws Exception {
		StringBuilder missingParameters = new StringBuilder();
		StringBuilder incorrectRegex = new StringBuilder();
		String definedKey = "";

		List<CpProcessParameter> resultList = CommonApprovementUtil.getProcessParamList(CommonApprovementUtil.findProcessDefinitionByName(processName).getObjid());

		for (int i = 0; i < resultList.size(); i++) {
			CpProcessParameter processParameter = resultList.get(i);
			
			Boolean booleanIsMandatory = processParameter.getIsMandatory();
			if (Boolean.TRUE.equals(booleanIsMandatory)) {
				definedKey = processParameter.getParamKey();

				if (!spIn.existsKey(definedKey))
					missingParameters.append(definedKey + " - ");

				if (processParameter.getRegex() != null && spIn.existsKey(definedKey) && !CommonApprovementUtil.checkReqex(processParameter.getRegex(), spIn.getAsString(definedKey)))
					incorrectRegex.append(definedKey + " - ");
			}
		}

		String missingParametersStr = missingParameters.toString();
		if (missingParametersStr.length() > 0) {
			throw new KSPException(ErrorConstants.CP004_errorCode,
					" {0} parametreleri eksik. Lütfen bu parametreleri kontrol ediniz. ", new String[] { missingParametersStr.substring(0, missingParametersStr.length() - 2) });
		}

		String incorrectRegexStr = incorrectRegex.toString();
		if (incorrectRegexStr.length() > 0) {
			throw new KSPException(ErrorConstants.CP005_errorCode,
					" {0} parametre değerleri reqex ile uyumsuz. Lütfen bu parametre değerlerini kontrol ediniz. ",
					new String[] { incorrectRegexStr.substring(0, incorrectRegexStr.length() - 2) });
		}
	}

	public static CpListParamMapping getListParamMapping(List<CpListParamMapping> listParamMappings, String tableColumnKey) {
		if (listParamMappings != null) {
			for (CpListParamMapping listParamMapping : listParamMappings) {
				if (tableColumnKey.equals(listParamMapping.getDynamicTableColumn().getColumnName()))
					return listParamMapping;
			}
		}

		return null;
	}

}