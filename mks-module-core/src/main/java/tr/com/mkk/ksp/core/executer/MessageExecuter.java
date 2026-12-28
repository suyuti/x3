package tr.com.mkk.ksp.core.executer;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class MessageExecuter {

	protected MessageChannel channel = null;
	String msgExecuteType = null;
	String msgExecuteQueue = null;

	public MessageExecuter() {
	}

	public MessageExecuter(int channel) {
		this(channel, "", "");
	}

	public MessageExecuter(int channel, String executeType, String msgExecuteQueue) {
		this.channel = CacheUtil.getMessageChannel(String.valueOf(channel));
		this.msgExecuteType = StringUtils.isNotBlank(executeType) ? executeType : this.channel.getIsSynchronous() == 1 ? JMSConstants.MSG_EXECUTE_TYPE_SERIAL : JMSConstants.MSG_EXECUTE_TYPE_PARALLEL;
		this.msgExecuteQueue = StringUtils.isNotBlank(msgExecuteQueue) ? msgExecuteQueue : JMSConstants.WEBLOGIC_JMS_TVS_SERVICE_EXECUTION_QUEUE;
	}

	protected SP doAccessControl(SP spIn) throws KSPException {

		SP sp = new SP(spIn);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		String today = LocalDateTime.now(ZoneId.ofOffset("UTC", ZoneOffset.ofHours(3))).format(formatter);

		sp.put("RECEIVER", spIn.existsAndNotBlank("RECEIVER") ? spIn.getAsString("RECEIVER") : "MKK");
		sp.put("VERSION", BaseConstants.VERSION);
		sp.put("PREPARATION_DATE", spIn.existsAndNotBlank("PREPARATION_DATE") ? spIn.getAsString("PREPARATION_DATE") : today);
		sp.put("RECEIVED_DATE", today);
		sp.put("MSG_CHANNEL", channel.getId());
		sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);

		return ServiceExecuter.executeInNewTx(sp);

	}

	protected SP doActualExecution(SP actualExecutionSP) throws KSPException {

		SP spOut = null;
		boolean executeWithExternalBean = actualExecutionSP.existsAndNotBlank("EXECUTE_WITH_EXTERNAL");
		String logprefix = "doActualExecution [ " + actualExecutionSP.getAsStringNotFound("SENDER_REFERENCE") + " ] >> ";

		if (StringUtils.equals(msgExecuteType, JMSConstants.MSG_EXECUTE_TYPE_SERIAL)) {
			MkkLogger.log(MkkLevel.INFO, logprefix + "business service cagrilma islemi basladi");

			if (executeWithExternalBean)
				spOut = ServiceExecuter.executeExternalInNewTx(actualExecutionSP);
			else if (channel.getId() == BaseConstants.CHANNEL_ONLINE_INTEGRATION)
				spOut = ServiceExecuter.executeOIInNewTx(actualExecutionSP);
			else if (channel.getId() == BaseConstants.CHANNEL_TURIB_INTEGRATION)
				spOut = ServiceExecuter.executeTuribInNewTx(actualExecutionSP);			
			else if (channel.getId() == BaseConstants.CHANNEL_IVR)
				spOut = ServiceExecuter.executeIVRInNewTx(actualExecutionSP);
			else if (channel.getId() == BaseConstants.CHANNEL_MOM || channel.getId() == BaseConstants.CHANNEL_BISTECH)
				spOut = ServiceExecuter.executeTVSInNewTx(actualExecutionSP);
			else
				spOut = ServiceExecuter.executeInNewTx(actualExecutionSP);

			MkkLogger.log(MkkLevel.INFO, logprefix + "business service cagrilma islemi bitti!");
		}
		else {
			if (executeWithExternalBean)
				spOut = ServiceExecuter.executeExternalInNewTx(actualExecutionSP);
			else if (channel.getId() == BaseConstants.CHANNEL_ONLINE_INTEGRATION)
				spOut = ServiceExecuter.executeOIInQueue(actualExecutionSP, msgExecuteQueue);
			else if (channel.getId() == BaseConstants.CHANNEL_TURIB_INTEGRATION)
				spOut = ServiceExecuter.executeTuribInQueue(actualExecutionSP, msgExecuteQueue);
			else
				spOut = ServiceExecuter.executeInQueue(actualExecutionSP, msgExecuteQueue);
		}

		return spOut;
	}

	protected void doErrorNotification(SP executionSP, KSPException e, String senderReference, String errorMsgFunction, boolean checkNotif) {
		try {
			if (null == executionSP)
				return;

			String msgType = null;
			String purpose = null;
			ErrorCode errorCode = CacheUtil.getErrorCode(e.getCode());

			// Daha once cikilan bildirim olup olmadigi kontrol ediliyor. Eger varsa yeniden bildirim cikmiyoruz.
			if (!(checkNotif && isNotificationExists(executionSP, false))) {
				if (BaseConstants.MESSAGE_EXEC_SYSTEM_ERROR_CODES.contains(e.getCode())) {
					purpose = errorMsgFunction;
					msgType = BaseConstants.SOAP_FAULT_MSG_TYPE;
				}

				executionSP.put(BaseConstants.PARAM_DONT_NOTIF, errorCode != null ? errorCode.getPreventNotif() : false);
				makeNotification(executionSP, senderReference, msgType, purpose, e, String.valueOf(channel.getId()));
			}

			// Haberdar edilmek istedigimiz bir hata ise bildirim cik
			if (errorCode != null && errorCode.getInformUs()) {
				MkkLogger.log(MkkLevel.WARN, "(Inform Us) Making notification for the [" + errorCode.getErrorCode() + "] error.");

				purpose = BaseConstants.PURPOSE_INFORM_SYSTEM_EXCEPTION;
				msgType = BaseConstants.SOAP_FAULT_MSG_TYPE;
				executionSP.remove(BaseConstants.PARAM_DONT_NOTIF);

				makeNotification(executionSP, senderReference, msgType, purpose, e, String.valueOf(channel.getId()));
			}
		}
		catch (Exception ex1) {
			MkkLogger.log(MkkLevel.WARN, null, ex1);
		}
	}

	public static void makeNotification(SP notifSP, String senderReference, String msgType, String purpose, KSPException e) {
		makeNotification(notifSP, senderReference, msgType, purpose, e, null);
	}
	
	public static void makeNotification(SP notifSP, String senderReference, String msgType, String purpose, KSPException e, String messageChannel) {
		try {
			SP spNotification = new SP(notifSP);
			spNotification.put("ERROR_CODE", e.getCode());
			spNotification.put("ERROR_DETAILS", Tools.stackTraceToString(e));
			
			if(StringUtils.isNotBlank(messageChannel))
				spNotification.put("MSG_CHANNEL", messageChannel);
			
			if (senderReference != null)
				spNotification.put(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE, senderReference);

			if (!spNotification.existsKey(BaseConstants.MESSAGE_PARAM_MESSAGE_ID))
				spNotification.put(BaseConstants.MESSAGE_PARAM_MESSAGE_ID, "0");

			if (msgType != null && purpose != null) {
				spNotification.put("EX_TYPE", notifSP.getAsStringNotFound(BaseConstants.MESSAGE_PARAM_TYPE));
				spNotification.put("EX_PURPOSE", notifSP.getAsStringNotFound(BaseConstants.MESSAGE_PARAM_PURPOSE));

				spNotification.put(BaseConstants.MESSAGE_PARAM_TYPE, msgType);
				spNotification.put(BaseConstants.MESSAGE_PARAM_PURPOSE, purpose);

				// Remove if exists
				spNotification.remove(BaseConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
			}
			if (!spNotification.existsAndNotBlank(BaseConstants.MESSAGE_PARAM_ORDER_NO))
				spNotification.put(BaseConstants.MESSAGE_PARAM_ORDER_NO, 1);

			if (!spNotification.existsAndNotBlank(BaseConstants.MESSAGE_PARAM_ORDER_INDEX))
				spNotification.put(BaseConstants.MESSAGE_PARAM_ORDER_INDEX, 1);

			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception exp) {
			MkkLogger.log(MkkLevel.WARN, "Error notification for the error [" + e.getMessage() + "] could not be made.", exp);
		}
	}

	public static boolean isNotificationExists(SP spin, boolean includeSystemErrors) throws KSPException {
		boolean isNotifExists = false;
		try {
			SP not = new SP();
			not.setServiceName(MksServiceEnum.NOTIFICATION_IS_EXIST_NOTIFICATION);

			not.putAll(spin, new String[] {
					BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE,
					BaseConstants.MESSAGE_PARAM_MSG_FUNCTION_OID,
					BaseConstants.MESSAGE_PARAM_MESSAGE_OID,
					BaseConstants.MESSAGE_PARAM_TYPE, BaseConstants.MESSAGE_PARAM_PURPOSE });

			if (spin.existsKey("MSG_SEQ_NO"))
				not.put("MSG_SEQ_NO", spin.getAsString("MSG_SEQ_NO"));

			if (spin.existsKey("ORDER_INDEX"))
				not.put("MSG_SEQ_NO", spin.getAsString("ORDER_INDEX"));

			not.put("INCLUDE_SYSTEM_ERRORS", includeSystemErrors);

			String serviceQueueName = spin.getAsStringNotFound("SERVICE_QUEUE_NAME");

			SP notOut = ServiceExecuter.executeInNewTx(not);
			isNotifExists = notOut.getAsString("EXIST").equals(BaseConstants.EVET);
			not.put("NOTIF_COUNT", notOut.existsKey("NOTIF_COUNT") ? notOut.getAsString("NOTIF_COUNT") : "0");

			if(isNotifExists)
				MkkLogger.log(MkkLevel.INFO, "isNotificationExists : queueName : " + serviceQueueName + ", result : " + isNotifExists + ", send SP xml : " + not.convertSPToXml());
			else {
				MkkLogger.log(MkkLevel.INFO, "isNotificationExists : queueName : " + serviceQueueName + ", result : " + isNotifExists );
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "isNotificationExists : Error occured", e);
		}

		return isNotifExists;
	}

}