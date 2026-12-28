package tr.com.mkk.ksp.common;

import javax.jms.Message;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class DeadQueueUtil {

	@MksService(serviceName = MksServiceEnum.SERVICE_EXECUTE_DEAD_QUEUE_MESSAGE)
	public SP executeDeadQueueMessage(SP spIn) throws KSPException {
		try {
			deadQueueBeforeServiceExecution(null, spIn, JMSConstants.WEBLOGIC_JMS_DEAD_QUEUE);

			SP spOut = ServiceExecuter.execute(spIn);
			if (spOut.existsKey("DEAD_QUEUE_MESSAGE_OID"))
				spIn.put("DEAD_QUEUE_MESSAGE_OID", spOut.getAsString("DEAD_QUEUE_MESSAGE_OID"));

			deadQueueAfterServiceExecution(null, spIn, null);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	public static boolean deadQueueBeforeServiceExecution(Message message, SP spin, String queueName) throws KSPException {
		try {
			spin.put("OLD_SERVICE_NAME", spin.existsKey("OLD_SERVICE_NAME") ? spin.getAsString("OLD_SERVICE_NAME") : spin.getServiceName());
			spin.put("QUEUE_NAME", queueName);
			spin.setServiceName(MksServiceEnum.SAVE_DEAD_QUEUE_MESSAGE);

			SP messageSP = new SP();
			messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			messageSP.put("RECEIVER", KSPConstants.MKK_CODE);
			messageSP.put("SENDER", KSPConstants.MKK_BATCH_USER);
			messageSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			messageSP.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			messageSP.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			messageSP.put("SENDER_REFERENCE", "");
			messageSP.put("PURPOSE", KSPConstants.PURPOSE_DEAD_QUEUE_MESSAGE);
			messageSP.put("VERSION", KSPConstants.VERSION);
			messageSP.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
			messageSP.put("XML", "No SmartCard is present");
			messageSP.put("SIGN", "");
			messageSP = ServiceExecuter.executeInNewTx(messageSP);

			spin.put("DEAD_NOTIF_MESSAGE_OID", messageSP.getAsString("MESSAGE_OID"));
			spin.put("DEAD_MESSAGE_JMS_MESSAGE_ID", message == null ? spin.getAsString("DEAD_MESSAGE_JMS_MESSAGE_ID") : message.getJMSMessageID());
			spin.put("DEAD_NOTIF_MESSAGE_ID", messageSP.getAsString("MESSAGE_ID"));
			spin.put("DEAD_NOTIF_MSG_FUNC_OID", messageSP.getAsString("MSG_FUNCTION_OID"));

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return true;
	}

	public static void deadQueueAfterServiceExecution(Message message, SP spin, String queueName) throws KSPException {
		try {
			SP spNotification = new SP();
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);

			SP newSP = new SP(spin);
			String xml = newSP.sanitize().convertSPToXml();
			newSP.clear();
			xml = StringUtils.remove(xml, "<![CDATA[");
			xml = StringUtils.remove(xml, "]]>");
			spNotification.put("SP_XML", xml);
			spNotification.put("MSG_FUNCTION_OID", spin.getAsString("DEAD_NOTIF_MSG_FUNC_OID"));
			spNotification.put("MESSAGE_ID", spin.getAsString("DEAD_NOTIF_MESSAGE_ID"));
			spNotification.put("MESSAGE_OID", spin.getAsString("DEAD_NOTIF_MESSAGE_OID"));
			spNotification.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spNotification.put("ORDER_INDEX", "1");
			ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}
}