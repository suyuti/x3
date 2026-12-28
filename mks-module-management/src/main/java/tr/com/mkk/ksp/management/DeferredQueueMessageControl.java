package tr.com.mkk.ksp.management;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.DeferredQueueMessage;

@Component(name = MksComponent.Management)
public class DeferredQueueMessageControl {

	/**
	 * MANAGEMENT_SAVE_DEFERRED_QUEUE_MESSAGE
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_SAVE_DEFERRED_QUEUE_MESSAGE)
	public SP saveDeferredQueueMessage(SP paramSP) throws KSPException {
		try {
			DeferredQueueMessage deferredQueueMessage = new DeferredQueueMessage();
			deferredQueueMessage.setQueueName(paramSP.getAsString("SERVICE_QUEUE_NAME"));
			deferredQueueMessage.setServiceName(paramSP.getAsString("BUSINESS_SERVICE_NAME"));
			deferredQueueMessage.setMessageID(paramSP.existsAndNotBlank("MESSAGE_ID") ? paramSP.get("MESSAGE_ID").toLong() : 0L);
			deferredQueueMessage.setMbrID(paramSP.getAsStringNotFound("MEMBER_ID"));
			deferredQueueMessage.setPurpose(paramSP.getAsStringNotFound("PURPOSE"));
			deferredQueueMessage.setTid(paramSP.getAsStringNotFound("TID"));
			deferredQueueMessage.setJmsMessageID(paramSP.getAsStringNotFound("JMS_MESSAGE_ID"));
			deferredQueueMessage.setReceivedDate(new MKKDateTime().getDateTime());
			deferredQueueMessage.setOpStat(KSPConstants.OP_STAT_GIRIS);

			// Set actual business name to SP from execution
			paramSP.setServiceName(MksServiceEnum.valueOf(paramSP.getAsString("BUSINESS_SERVICE_NAME")));
			deferredQueueMessage.setMessageSP(HibernateUtil.stringToClob(paramSP.convertSPToXml()));

			Session session = HibernateUtil.getSession();
			session.save(deferredQueueMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}