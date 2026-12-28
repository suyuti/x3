package tr.com.mkk.ksp.management;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.management.orm.DeadQueueMessage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Management)
public class DeadQueueMessageControl {

	@MksService(serviceName = MksServiceEnum.SAVE_DEAD_QUEUE_MESSAGE)
	public SP saveDeadQueueMessage(SP inSP) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			DeadQueueMessage deadQueueMsg = new DeadQueueMessage();
			deadQueueMsg.setMsgIdOid(inSP.getAsString("DEAD_NOTIF_MESSAGE_OID"));
			deadQueueMsg.setJmsMessageId(inSP.getAsString("DEAD_MESSAGE_JMS_MESSAGE_ID"));
			deadQueueMsg.setOpDate(new MKKDateTime().getDateTime());
			deadQueueMsg.setMessage(HibernateUtil.stringToClob(new String(inSP.expose())));
			deadQueueMsg.setOpStat(KSPConstants.DEAD_QUEUE_ENTER);
		
			if (inSP.existsAndNotEmpty("ERROR_CODE_FOR_DEAD_QUEUE")) {
				deadQueueMsg.setErrorCode(inSP.getAsString("ERROR_CODE_FOR_DEAD_QUEUE"));
				deadQueueMsg.setErrorDesc(inSP.getAsString("ERROR_DESC_FOR_DEAD_QUEUE"));
			} 
			
			session.save(deadQueueMsg);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "DeadQueueMessageControl >> DEAD_QUEUE_MESSAGE_OID: " + deadQueueMsg.getObjid());
			inSP.put("DEAD_QUEUE_MESSAGE_OID", deadQueueMsg.getObjid());
			spOut.put("DEAD_QUEUE_MESSAGE_OID", deadQueueMsg.getObjid());

			if (inSP.existsKey("MAKE_NOTIF")) {
				SP notifSP = new SP(inSP);
				notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				notifSP.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
				notifSP.put("PURPOSE", KSPConstants.PURPOSE_DEAD_QUEUE_MESSAGE);
				notifSP.put("MESSAGE_ID", deadQueueMsg.getObjid());
				notifSP.put("ORDER_INDEX", "1");
				notifSP.put("DEAD_QUEUE_OID", deadQueueMsg.getObjid());
				if (inSP.existsAndNotBlank("DEAD_MESSAGE_PURPOSE")) {
					MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction(inSP.getAsString("DEAD_MESSAGE_PURPOSE"));
					notifSP.put("OPERATION_DESC", msgFunction.getFunctionDesc());
				}

				ServiceExecuter.execute(notifSP);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return spOut;
	}

}