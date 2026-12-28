package tr.com.mkk.ksp.common.mdb;

import javax.ejb.EJBException;
import javax.jms.Message;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CustomizedDefaultMDB extends DefaultMDB {

	@Override
	protected boolean beforeServiceExecution(String logPrefix, Message message, SP spin, String queueName) throws KSPException {
		String instance = "";
		
		try {
			instance = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}
		
		MkkLogger.log(MkkLevel.INFO, "CustomizedDefaultMDB >> Service Execution on Queue >> INSTANCE: " + instance +" SERVICE_NAME: " + spin.getServiceName() + " QUEUE_NAME:  " + queueName + " SENDER_REF: " +  spin.getAsStringNotFound("SENDER_REFERENCE") + " PURPOSE: " + spin.getAsStringNotFound("PURPOSE"));
		
		spin.put(KSPConstants.EXECUTE_WITH_TVS, true);
		
		setCSVContent("CustomizedDefaultMDB >> ", spin);
		
		return !MessageExecuter.isNotificationExists(spin, false) && checkQueueIsDeferred(message, spin);
	}

	protected void handleKSPException(Message message, SP spin, String queueName, KSPException e) throws EJBException {
		try {
			if (e.mustBeRecovered()) {
				MkkLogger.log(MkkLevel.WARN, queueName + " : Tekrar denenebilecek bir hata alindi", e);
				
				try {
					if (!message.getJMSRedelivered())
						MkkLogger.log(MkkLevel.WARN, queueName + " : Gelen mesaj \n" + spin.convertSPToXml() + "\n Alınan Hata : ", e);
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "handleKSPException >> Method failed but ignored: " + ex.getMessage());
				}

				throw new EJBException(); // kuyruga tekrar konmasi icin EJBException atilir
			}
			else 
				doErrorNotification(spin, e);
		}
		catch (KSPException ex) {
			MkkLogger.log(MkkLevel.ERROR, queueName + " : hata alindi !", ex);
		}
	}

	protected void doErrorNotification(SP executionSP, KSPException e) {
		try {
			if (null == executionSP)
				return;

			String msgType = null;
			String purpose = null;
			
			ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(e.getCode());

			// Daha once cikilan bildirim olup olmadigi kontrol ediliyor. Eger varsa yeniden bildirim cikmiyoruz.
			if (!MessageExecuter.isNotificationExists(executionSP, true)) {
				executionSP.put(BaseConstants.PARAM_DONT_NOTIF, errorCode.getPreventNotif());
				
				MessageExecuter.makeNotification(executionSP, null, msgType, purpose, e);
			}

			// Haberdar edilmek istedigimiz bir hata ise bildirim cik
			if (errorCode.getInformUs()) {
				purpose = BaseConstants.PURPOSE_INFORM_SYSTEM_EXCEPTION;
				msgType = BaseConstants.SOAP_FAULT_MSG_TYPE;
				
				executionSP.remove(BaseConstants.PARAM_DONT_NOTIF);

				MessageExecuter.makeNotification(executionSP, null, msgType, purpose, e);
			}
		}
		catch (Exception ex1) {
			MkkLogger.log(MkkLevel.WARN, null, ex1);
		}
	}
}