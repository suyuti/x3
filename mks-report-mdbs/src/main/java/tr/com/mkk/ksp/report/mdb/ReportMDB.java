package tr.com.mkk.ksp.report.mdb;

import java.io.IOException;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.EJBException;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;
import javax.jms.ObjectMessage;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.mdb.DefaultReportMDB;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MessageDriven(name = "ReportMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_REPORT_QUEUE) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
@JMSXDelivery(limit = 1, redeliveryParam = MksRedeliveryParam.REPORT_MDB)
public class ReportMDB extends DefaultReportMDB {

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
				reportClass = spin.getAsStringNotFound("REPORT_CLASS");

				if (tid != null) {
					MkkLogger.log(MkkLevel.INFO, "JMS_MESSAGE_ID: " + objectMessage.getJMSMessageID() + " <tid>" + tid + "</tid> mesaj islenmeye basliyor.");
				}

				boolean willBeExecuted = beforeServiceExecution(message, spin, queueName);
				// yeni transaction icinde calistilir
				if (willBeExecuted)
					if (spin.existsKey("CUSTOM")) {// Custom Rapor

						spin.put("CUSTOM_SERVICE", spin.getServiceName());
						spin.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_CUSTOM_REPORT);
						ServiceExecuter.execute(spin);

					}
					else {// Standart Rapor
						if (spin.existsKey("CSV_REPORT")) {
							try {
								CsvReader csv = CsvReader.parse(spin.getAsString("CSV_REPORT"));
								while (csv.readRecord()) {
									spin.put("CSV_ROW", csv.getRawRecord());
									ServiceExecuter.execute(spin);
								}
							}
							catch (IOException e) {
								MkkLogger.log(MkkLevel.WARN, "ReportMDB CSV Parse IO Exception");
							}
						}
						else
							ServiceExecuter.execute(spin);
					}
				else
					MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": beforeServiceExecution kosulu nedeniyle calistirilmadi !");

			}
			else {// ObjectMessage degilse
				MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": Message is not an ObjectMessage");
			}
		}
		catch (Exception e) {
			handleException(message, spin, queueName, e);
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

	private void handleException(Message message, SP spin, String queueName, Throwable e) {
		MkkLogger.log(MkkLevel.WARN, "<q>" + queueName + "</q><s>" + spin.getServiceName() + "</s> mesaj islenirken hata alindi.", e);
		if (spin.existsKey("REPORT_LOG_OID")) {
			try {
				spin.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_HATALI);
				spin.put("ERROR_DESC", e.getMessage());
				spin.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG_FOR_MDB_EXCEPTION);
				ServiceExecuter.executeInNewTx(spin);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
		}

		throw new EJBException(new Exception(e));
	}
}
