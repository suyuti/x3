package tr.com.mkk.ksp.common.mdb;

import javax.annotation.Resource;
import javax.ejb.EJBException;
import javax.ejb.MessageDrivenContext;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@JMSXDelivery
@Component(name = MksComponent.Common)
public class DefaultReportMDB implements MessageListener {

	/**
	 * ReportMDB ve DwReportMDB icin
	 * 
	 * @author merden
	 */
	@Resource
	MessageDrivenContext context = null;

	@Override
	public void onMessage(Message arg0) {
		// TODO Auto-generated method stub

	}

	/**
	 * onMessage metodunda SP servise gonderilmeden once calisir. Default olarak bosdur.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @throws JMSException
	 */
	protected boolean beforeServiceExecution(Message message, SP spin, String queueName) throws KSPException {
		DefaultMDB.setCSVContent("DefaultReportMDB >> ", spin);
		return checkQueueIsDeferred(message, spin);
	}

	public boolean controlJmsXDelivery(Message message) throws JMSException {
		boolean control = true;
		try {
			int JMSXDeliveryCount = message.getIntProperty("JMSXDeliveryCount");
			JMSXDelivery defaultJMSXDelivery = DefaultReportMDB.class.getAnnotation(JMSXDelivery.class);
			boolean check = defaultJMSXDelivery.check();
			MksRedeliveryParam redeliveryParam = defaultJMSXDelivery.redeliveryParam();
			GeneralParam gp = CacheUtil.getGeneralParamByKeyCode(redeliveryParam.name() + JMSConstants.REDELIVERY_LIMIT);
			int jmsXDeliveryLimit = gp == null ? defaultJMSXDelivery.limit() : Integer.parseInt(gp.getKeyValue());
			JMSXDelivery customJMSXDelivery = getClass().getAnnotation(JMSXDelivery.class);
			if (customJMSXDelivery != null) {
				check = customJMSXDelivery.check();
				redeliveryParam = customJMSXDelivery.redeliveryParam();
				gp = CacheUtil.getGeneralParamByKeyCode(redeliveryParam.name() + JMSConstants.REDELIVERY_LIMIT);
				jmsXDeliveryLimit = gp == null ? customJMSXDelivery.limit() : Integer.parseInt(gp.getKeyValue());
			}

			MkkLogger.log(MkkLevel.INFO, "DefaultReportMDB >> JMSXDeliveryCount: " + JMSXDeliveryCount);

			if (check) {
				if (JMSXDeliveryCount <= jmsXDeliveryLimit) {
					control = true;
				}
				else {
					if (message instanceof ObjectMessage) {
						ObjectMessage objectMessage = (ObjectMessage) message;
						String tid = objectMessage.getStringProperty("TID");
						SP spin = (SP) objectMessage.getObject();
						spin.put("JMS_MESSAGE_ID", objectMessage.getJMSMessageID());
						spin.put("JMS_REDELIVERY_COUNT", message.getIntProperty("JMSXDeliveryCount"));
						if (spin.getFaultServiceNameEnum() != null) {
							spin.setServiceName(spin.getFaultServiceNameEnum());
							ServiceExecuter.execute(spin);
							if (tid != null) {
								MkkLogger.log(MkkLevel.INFO, "<s>" + spin.getFaultServiceNameEnum() + "</s><tid>" + tid + "</tid> mesaj islenerek sonlaniyor..");
							}
						}
					}

					control = false;
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": HATA ALINDI.", e);
		}
		return control;

	}

	/**
	 * onMessage metodunda RuntimeException alındığında bu metoda duser. WARN seviyesinde log atip, mesaji kuyruga tekrar koyar.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @param e
	 */
	protected void handleRuntimeException(Message message, SP spin, String queueName, RuntimeException e) {
		MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": HATA ALINDI.", e);
		throw new EJBException(e);// kuyruga tekrar konmasi icin EJBException atilir
	}

	/**
	 * onMessage metodunda JMSException alındığında bu metoda duser. WARN seviyesinde log atip, mesaji kuyruga tekrar koyar.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @param e
	 */
	protected void handleJMSException(Message message, SP spin, String queueName, JMSException e) {
		MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": HATA ALINDI.", e);
		throw new EJBException(e);// kuyruga tekrar konmasi icin EJBException atilir
	}

	/**
	 * onMessage metodunda KSPException alındığında bu metoda duser. exception mustBeRecovered ise WARN seviyesinde loglama yapar, eger ilk kez geliyorsa ERROR seviyesinde bir detayli loglama daha
	 * yapip, mesajı kuyruga tekrar koyar, yoksa WARN seviyesinde loglama yapar. yoksa WARN seviyesinde loglama yapar.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @param e
	 * @throws Exception
	 */
	protected void handleKSPException(Message message, SP spin, String queueName, KSPException e) throws EJBException {
		// mesajin tekrar islenmesi gerekiyorsa kuyruga tekrar konulur
		try {
			if (e.mustBeRecovered()) {
				MkkLogger.log(MkkLevel.INFO, queueName + ": HATA ALINDI.", e);
				
				try {
					if (!message.getJMSRedelivered()) 
						MkkLogger.log(MkkLevel.WARN, queueName + " HATA", new Exception("Gelen mesaj \n" + spin.exposeAsXML() + "\n Alınan Hata Trace \n" + e.getMessage()));
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "handleKSPException >> Method failed but ignored: " + ex.getMessage());
				}

				MkkLogger.log(MkkLevel.WARN, queueName + " HATA", new Exception("Gelen mesaj \n" + spin.exposeAsXML() + "\n Alınan Hata Trace \n" + e.getMessage()));

				throw new EJBException(); // kuyruga tekrar konmasi icin EJBException atilir
			}
			else {
				// mesajin tekrar islenmesi gerekmiyorsa sadece log atilir.
				// rollback icin Exception firlatmaya gerek yok,
				// servis farkli transaction icinde calistirildigi icin
				// buraya gelindiginde zaten rollback yapilmis olur.
				if (!MessageExecuter.isNotificationExists(spin, false)) {
					SP logSP = new SP(spin);
					if (logSP.existsKey("CORE_SIGN"))
						logSP.remove("CORE_SIGN");

					if (logSP.existsKey("CORE_RC"))
						logSP.remove("CORE_RC");

					MkkLogger.log(MkkLevel.WARN, "\n Ilgili islem icin bildirim bulunamamistir !! \n\n " + "QueueName: " + queueName + "\n\n Alınan Hata: " + e.getMessage() + "\n\n SP icerigi: \n" + XmlUtil.formatXMLContent(logSP.convertSPToXml())  + " \n\n " +  " Ek bilgi; message_oid: "+ logSP.getAsStringNotFound("MESSAGE_OID") + " purpose: " + logSP.getAsStringNotFound("PURPOSE") + " sender_ref: " + logSP.getAsStringNotFound("SENDER_REF") + " sender_reference: " + logSP.getAsStringNotFound("SENDER_REFERENCE") );
				}

				MkkLogger.log(MkkLevel.WARN, "handleKSPException : <q>" + queueName + "</q><s>" + spin.getServiceName() + "</s> mesaj islenirken hata alindi !", e);
			}
		}
		catch (KSPException ex) {
			MkkLogger.log(MkkLevel.WARN, " HATA ALINDI.", ex);
		}
	}

	public boolean checkQueueIsDeferred(Message message, SP spin) throws KSPException {
		// From control screen, bypass control then execute messages
		if (spin.existsAndNotBlank("DEFERRED_MESSAGE") && spin.get("DEFERRED_MESSAGE").toBoolean())
			return true;

		String deferredQueueNames = CacheUtil.getGeneralParamByKeyCode("DEFERRED_QUEUE_NAMES", "").getKeyValue();
		if (spin.existsAndNotBlank("SERVICE_QUEUE_NAME") && deferredQueueNames.contains(spin.getAsString("SERVICE_QUEUE_NAME"))) {
			try {
				spin.put("BUSINESS_SERVICE_NAME", spin.getServiceName());
				try {
					spin.put("TID", message.getStringProperty("TID"));
				}
				catch (JMSException e) {
					MkkLogger.log(MkkLevel.WARN, "TID bulunurken hata alindi.", e);
				}

				spin.setServiceName(MksServiceEnum.MANAGEMENT_SAVE_DEFERRED_QUEUE_MESSAGE);
				ServiceExecuter.execute(spin);

				return false;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "Mesaj veritabanina yazilirken hata alinmistir !!!", e);
				ExceptionHandler.throwException(e);
			}
		}

		return true;
	}

}