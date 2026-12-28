package tr.com.mkk.ksp.report.mdb;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.ObjectMessage;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.mdb.DefaultReportMDB;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MessageDriven(name = "DwReportMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_DW_REPORT_QUEUE) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
@JMSXDelivery(limit = 1, redeliveryParam = MksRedeliveryParam.DW_REPORT_MDB)
public class DwReportMDB extends DefaultReportMDB {

	public void onMessage(Message message) {
		SP spin = new SP();
		String queueName = "";
		String tid = null;
		String reportClass = null;
		try {
			if (!controlJmsXDelivery(message))
				return;
			queueName = message.getJMSDestination().toString();
			if (message instanceof ObjectMessage) {
				// mesaji alinir
				ObjectMessage objectMessage = (ObjectMessage) message;
				tid = objectMessage.getStringProperty("TID");
				spin = (SP) objectMessage.getObject();
				spin.put("JMS_MESSAGE_ID", objectMessage.getJMSMessageID());
				spin.put("JMS_REDELIVERY_COUNT", message.getIntProperty("JMSXDeliveryCount"));
				reportClass = spin.getAsString("REPORT_CLASS");

				if (tid != null) {
					MkkLogger.log(MkkLevel.INFO, "JMS_MESSAGE_ID: " + objectMessage.getJMSMessageID() + " <tid>" + tid + "</tid> mesaj islenmeye basliyor.");
				}

				boolean willBeExecuted = beforeServiceExecution(message, spin, queueName);
				// yeni transaction icinde calistilir
				if (willBeExecuted)
					if (spin.existsKey("CUSTOM")) {// Custom Rapor
						spin.put("CUSTOM_SERVICE", spin.getServiceName());
						spin.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_CUSTOM_REPORT);
						ServiceExecuter.executeReportInNewTx(spin);
					}
					else// Standart Rapor
						ServiceExecuter.executeReportInNewTx(spin);
				else
					MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": beforeServiceExecution kosulu nedeniyle calistirilmadi !");

			}
			else {// ObjectMessage degilse
				MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": Message is not an ObjectMessage");
			}
		}
		catch (KSPException e) {
			handleKSPException(message, spin, queueName, e);
		}
		catch (JMSException e) {
			handleJMSException(message, spin, queueName, e);
		}
		catch (RuntimeException e) {
			handleRuntimeException(message, spin, queueName, e);
		}
		finally {
			if (!StringUtils.isEmpty(reportClass)) {
				if (tid != null)
					MkkLogger.log(MkkLevel.INFO, "processQueueMessage : <tid>" + tid + "</tid><q>" + queueName + "</q><s>" + reportClass + "</s> mesaj islendi.");
				else
					MkkLogger.log(MkkLevel.INFO, "processQueueMessage : <q>" + queueName + "</q><s>" + reportClass + "</s> mesaj islendi.");
			}
			else if (tid != null) {
				MkkLogger.log(MkkLevel.INFO, "<tid>" + tid + "</tid> mesaj islendi.");
			}
		}
	}

	protected void handleRuntimeException(Message message, SP spin, String queueName, RuntimeException e) {
		handleException(message, spin, queueName, e);
	}

	protected void handleJMSException(Message message, SP spin, String queueName, JMSException e) {
		handleException(message, spin, queueName, e);
	}

	protected void handleKSPException(Message message, SP spin, String queueName, KSPException e) {
		handleException(message, spin, queueName, e);
	}

	private void handleException(Message message, SP spin, String queueName, Throwable e) {
		MkkLogger.log(MkkLevel.WARN, "<q>" + queueName + "</q><s>" + spin.getServiceName() + "</s> mesaj islenirken hata alindi.", e);
		if (spin.existsKey("REPORT_LOG_OID")) {
			try {
				spin.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_HATALI);
				spin.put("ERROR_DESC", e.getMessage());
				spin.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG);
				ServiceExecuter.executeInNewTx(spin);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
		}
	}
}