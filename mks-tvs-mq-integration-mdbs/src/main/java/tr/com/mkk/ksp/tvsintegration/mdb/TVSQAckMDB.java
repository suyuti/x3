package tr.com.mkk.ksp.tvsintegration.mdb;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.EJBException;
import javax.ejb.MessageDriven;
import javax.ejb.MessageDrivenContext;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.tvsintegration.constants.TVSConstants;
import tr.com.mkk.ksp.tvsintegration.orm.ConfirmMessages;
import tr.com.mkk.ksp.tvsintegration.util.TVSInternalUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Takasbank MQ'den gelen mesajları işleyen MDB
 * 
 * @author iaydemir
 * 
 */
@MessageDriven(name = "TVSQAckMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_TVS),
		@ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.TVS_JMS_TVSQACKName) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TVSQAckMDB implements MessageListener {

	@Resource
	private MessageDrivenContext context;

	public static void processMessage(Message message, String queueName) {

		String jmsMessageId = null;
		Session session = null;
		TextMessage textMessage = null;
		SP confirmSP = new SP();
		String notifListRefNo = "";
		String senderReference = null;

		try {
			if (message instanceof TextMessage) {

				textMessage = (TextMessage) message;

				jmsMessageId = textMessage.getJMSMessageID();
				senderReference = textMessage.getStringProperty("SENDER_REFERENCE");

				if (StringUtils.isNotBlank(senderReference)) {
					session = HibernateUtil.getSession();
					ConfirmMessages confirmJMSMessage = new ConfirmMessages();
					confirmJMSMessage.setReferenceNo(senderReference);
					confirmJMSMessage.setJmsFlag(TVSConstants.JMS_FLAG_FINISHED);
					confirmJMSMessage.setJmsMessageId(textMessage.getJMSMessageID());
					session.save(confirmJMSMessage);
					session.flush();

					notifListRefNo = confirmJMSMessage.getReferenceNo().toString();
					confirmSP.put("JMS_MESSAGE_ID", jmsMessageId);
					confirmSP.put("NOTIFLIST_REF_NO", notifListRefNo);
					confirmSP.setServiceName(MksServiceEnum.UPDATE_NOTIFLIST_CONFIRM_FLAG);
					ServiceExecuter.execute(confirmSP);
				}
				else {
					MkkLogger.log(MkkLevel.INFO, "TVSQAckMDB > jmsMessageId : " + jmsMessageId + " SENDER_REFERENCE is null");
					TVSInternalUtil.informMessageForSenderReference(textMessage.toString());
				}

				MkkLogger.log(MkkLevel.INFO, "TVSQAckMDB > JMS_MESSAGE_ID : " + jmsMessageId + " NOTIFLIST_REF_NO : " + notifListRefNo + " QUEUE :" + queueName);

			}
			else {
				MkkLogger.log(MkkLevel.WARN, "TVSQAckMDB > " + message.hashCode() + ": Message is not a TextMessage");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "TVSQAckMDB > Hata alindi: " + Tools.stackTraceToString(e));

			try {
				TVSInternalUtil.informMessageForMissingData(senderReference, (textMessage != null ? textMessage.toString() : "") + " NOTIFLIST_REF_NO : " + notifListRefNo);
				if (!message.getJMSRedelivered()) {
					MkkLogger.log(MkkLevel.WARN, "TVSQAckMDB > Hata alindi.\n  Hata alınan mesaj içeriği :\n" + textMessage.getText());
				}
			}
			catch (Exception e2) {
				MkkLogger.log(MkkLevel.WARN, null, e2);
			}

			throw new EJBException();
		}
	}

	public void onMessage(Message message) {
		processMessage(message, JMSConstants.TVS_JMS_TVSQACKName);
	}

}