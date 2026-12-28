package tr.com.mkk.ksp.bistechintegration.mdb;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.EJBException;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;
import javax.jms.TextMessage;

import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.mdb.DefaultMDB;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MessageDriven(name = "BistechMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
        @ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_BISTECH),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.BISTECH_JMS_XSG_MKK_PUT) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class BistechMDB extends DefaultMDB {
	@Override
	public void onMessage(Message message) {
		TextMessage textMessage = null;
		String jmsMsgID = "";
		String jmsMessageContent = "";
		try {
			if (message instanceof TextMessage) {
				textMessage = (TextMessage) message;
				jmsMsgID = textMessage.getJMSMessageID();
				jmsMessageContent = textMessage.getText();

				SP spin = new SP();
				spin.setServiceName(MksServiceEnum.BISTECH_SAVE_MQ_MESSAGE);
				spin.put(BistechConstants.SP_PARAM_KEY_MESSAGE, jmsMessageContent);
				spin.put(BistechConstants.SP_PARAM_KEY_VALIDATE, true);

				// Save MQ message to db
				MkkLogger.log(MkkLevel.INFO, jmsMsgID.concat(" ID li Bistech mesaji islenmeye baslamistir."));

				ServiceExecuter.executeInNewTx(spin);

				MkkLogger.log(MkkLevel.INFO, jmsMsgID.concat(" ID li Bistech mesaji islenerek veritabanina yazilmistir."));
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "BistechMDB@" + message.hashCode() + ": Mesaj TextMessage değildir! Mesaj detayi:\n " + message.toString());
			}
		}
		catch (Exception e) {
			StringBuilder strLog = new StringBuilder();
			strLog.append("BISTECH Mesaj Alımında Hata !! Mesaj queue ya geri birakildi. \n");
			strLog.append("[JMS Mesaj Id : " + jmsMsgID + " ]\n");
			strLog.append("[Mesaj Icerigi: " + jmsMessageContent + " ]\n");

			MkkLogger.log(MkkLevel.ERROR, strLog.toString(), e);
			throw new EJBException(e);
		}
	}
}