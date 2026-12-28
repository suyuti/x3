package tr.com.mkk.ksp.tvs.mdb;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;

import tr.com.mkk.ksp.common.mdb.DefaultMDB;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;

@MessageDriven(name = "BistechMessageParserMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_BISTECH_MESSAGE_PARSER_QUEUE) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
@JMSXDelivery(redeliveryParam = MksRedeliveryParam.BISTECH_MESSAGE_PARSER_MDB)
public class BistechMessageParserMDB extends DefaultMDB {

}
