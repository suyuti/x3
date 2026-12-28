package tr.com.mkk.ksp.asenk.mdb;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;

import tr.com.mkk.ksp.common.DeadQueueUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.mdb.DefaultMDB;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.constants.JMSConstants;

/**
 * @author vdogan, merden, iaydemir
 */
@MessageDriven(name = "DeadQueueMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_DEAD_QUEUE) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
@JMSXDelivery(check = false)
public class DeadQueueMDB extends DefaultMDB {

	@Override
	public void afterServiceExecution(Message message, SP spin, String queueName) throws KSPException {
		DeadQueueUtil.deadQueueAfterServiceExecution(message, spin, queueName);
	}

	@Override
	protected boolean beforeServiceExecution(String logPrefix, Message message, SP spin, String queueName) throws KSPException {
		return DeadQueueUtil.deadQueueBeforeServiceExecution(message, spin, queueName);
	}
}