package tr.com.mkk.ksp.tvsnotif.mdb;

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

@MessageDriven(name = "NotifTvsPrepBistechMDB", activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_QUEUE),
		@ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_NOTIF_TVS_PREP_BISTECH_QUEUE) })

@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.REQUIRED)
@JMSXDelivery(redeliveryParam = MksRedeliveryParam.NOTIF_TVS_PREP_BISTECH_MDB)
public class NotifTvsPrepBistechMDB extends DefaultMDB {

}
