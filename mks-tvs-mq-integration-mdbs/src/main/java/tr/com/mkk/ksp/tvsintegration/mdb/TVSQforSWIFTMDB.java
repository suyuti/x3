package tr.com.mkk.ksp.tvsintegration.mdb;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.MessageDrivenContext;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;
import javax.jms.MessageListener;

import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.tvsintegration.util.TVSInternalUtil;

/**
 * @author iaydemir
 */
@MessageDriven(name = "TVSQforSWIFTMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_TVS),
		@ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.TVS_JMS_SWIFT_QUEUE_NAME) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TVSQforSWIFTMDB implements MessageListener {

	@Resource
	private MessageDrivenContext context;

	public void onMessage(Message message) {
		TVSInternalUtil.processMessage(message);
	}
}
