package tr.com.mkk.mks.external.client.executer;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_XML;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTE_WITH_EXTERNAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LANGUAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_MESSAGE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.Translator;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ExternalMessageExecuter extends MessageExecuter {
	
	private String  msgType     = "";
	private String  msgFunction = "";
	private String  serviceType = "";
	
	public String getMsgType() {
		return msgType;
	}

	protected void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	protected void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}
	
	protected void checkServicePrivilege(String serviceName) throws KSPException {
		// Check service is exists
		MksServiceContent mksService = MksServiceRepository.getService(serviceName);
		if (mksService == null)
			throw new KSPException(ErrorConstants.WS030_errorCode, "[ " + serviceName + " ] servis tanımı bulunamadı.", new String[] { serviceName });
	}

	public ExternalMessageExecuter(String messageChannelStr, String msgType, String purpose, String serviceType) throws KSPException {
		super(getChannelId(messageChannelStr));
		this.msgType  = msgType;
		this.msgFunction  = purpose;
		this.serviceType = serviceType;
	}

	public static int getChannelId(String messageChannelStr) throws KSPException {
		// Check Channel
		MessageChannel channel = new MessageChannelModel().findByName(messageChannelStr);
		if (channel == null)
			throw new KSPException(ErrorConstants.WS025_errorCode, "[ " + messageChannelStr + " ] mesaj kanalı tanımlı olmalıdır.", new String[] { messageChannelStr });

		return channel.getId();
	}

	public SP process(SP incomingSP, String incomingJsonMsg) {
		SP serviceResult;
		String messageId  = "";
		String messageOid = "";
		String logPrefix  = "";

		try {
			logPrefix = "process [ " + incomingSP.getAsString(MESSAGE_PARAM_SENDER_REFERENCE) + " ] >> ";

			String serviceName = incomingSP.getServiceName();
			
			// Check service is exists
			MksServiceContent mksService = MksServiceRepository.getService(serviceName);
			if (mksService == null)
				throw new KSPException(ErrorConstants.WS030_errorCode, "[ " + serviceName + " ] servis tanımı bulunamadı.", new String[] { serviceName });

			SP messageSP = doAccessControl(incomingSP, logPrefix, incomingJsonMsg);
			messageId    = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			messageOid   = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);


			// Execute with ExternalBean
			incomingSP.put(PARAM_KEY_EXECUTE_WITH_EXTERNAL, true);

			// Process message
			serviceResult = doActualExecution(incomingSP);

		}
		catch (KSPException kspException) {
			MkkLogger.log(MkkLevel.ERROR, logPrefix.concat("Error occured !! "), kspException);

			serviceResult = new SP();
			serviceResult.put(PARAM_KEY_ERROR_CODE, kspException.getCode());
			serviceResult.put(PARAM_KEY_ERROR_DESC, Translator.translateErrorCode(kspException, incomingSP.getAsStringNotFound(PARAM_KEY_LANGUAGE)));
		}
		catch (Exception exception) {
			MkkLogger.log(MkkLevel.ERROR, logPrefix.concat("Error occured !! "), exception);

			serviceResult = new SP();
			serviceResult.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(exception));
			serviceResult.put(PARAM_KEY_ERROR_DESC, exception.toString());
		}

		// For updating message
		serviceResult.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
		serviceResult.put(MESSAGE_PARAM_MESSAGE_ID , messageId);


		return serviceResult;
	}

	public void updateMessage(String messageOid, String returnMessage, String errorCodeStr) {
		try {
			errorCodeStr = StringUtils.isNotBlank(errorCodeStr) ? errorCodeStr : ErrorConstants._0000_errorCode;
	
			SP updateMessageSP = new SP();
			updateMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE);
			updateMessageSP.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
			updateMessageSP.put(PARAM_KEY_RETURN_MESSAGE, returnMessage);
			ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(errorCodeStr); 
			updateMessageSP.put(PARAM_KEY_ERROR_CODE_OID, errorCode != null ? errorCode.getObjid(): new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS3_errorCode).getObjid());

			ServiceExecuter.executeInNewTx(updateMessageSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while updating message! messageOid : " + messageOid, e);
		}
	}
	
	private SP doAccessControl(SP incomingSP, String logPrefix, String incomingJsonMsg) throws KSPException {
		// Get backup of incoming parameters
		String type     = incomingSP.getAsStringNotFound(MESSAGE_PARAM_TYPE);
		String purpose  = incomingSP.getAsStringNotFound(MESSAGE_PARAM_PURPOSE);
		String userName = incomingSP.getAsString(MESSAGE_PARAM_SENDER_USER);

		// Creating message for SENDER
		MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Message creating for " + userName));

		SP messageSP = new SP(incomingSP);
		messageSP.put(MESSAGE_PARAM_XML    , incomingJsonMsg);
		messageSP.put(MESSAGE_PARAM_TYPE   , msgType);
		messageSP.put(MESSAGE_PARAM_PURPOSE, msgFunction);

		messageSP = doAccessControl(messageSP);
		
		// Set message parameters
		incomingSP.putAll(messageSP);

		String messageOid = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String messageId  = messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID);

		// Resetting backed up parameters
		if (StringUtils.isNotBlank(type))
			incomingSP.put(MESSAGE_PARAM_TYPE, type);

		if (StringUtils.isNotBlank(purpose))
			incomingSP.put(MESSAGE_PARAM_PURPOSE, purpose);

		if (StringUtils.isNotBlank(type) && StringUtils.isNotBlank(purpose))
			incomingSP.remove(MESSAGE_PARAM_MSG_FUNCTION_OID);

		StringBuilder logInfoBuilder = new StringBuilder();
		logInfoBuilder.append(logPrefix);
		logInfoBuilder.append("Service executing....( ").append(serviceType).append(" )");
		logInfoBuilder.append("\n........... USER_NAME      : " + userName);
		logInfoBuilder.append("\n........... MESSAGE_OID    : " + messageOid);
		logInfoBuilder.append("\n........... SERVICE_NAME   : " + incomingSP.getServiceName());

		MkkLogger.log(MkkLevel.INFO, logInfoBuilder.toString());
		
		SP spOut = new SP();
		spOut.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
		spOut.put(MESSAGE_PARAM_MESSAGE_ID , messageId);
		
		return spOut;
	}
}