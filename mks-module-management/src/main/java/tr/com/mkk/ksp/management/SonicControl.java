package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;

@Component(name = MksComponent.Management)
public class SonicControl {

	public static final String IPTAL = "I";
	public static final String RESET = "T";

	/**
	 * <b>Servis adi: </b> SERVICE_MANAGEMENT_DELETE_SONIC_JMS_QUEUE_MESSAGES <br>
	 * <b>Amac: </b>SONIC_JMS_QUEUES tablosundaki kaydın tekrar işlenmesi için DELETE veya tamamen işlenmemesi için güncelleyen servistir <br>
	 * <b>Spec: </b>- <br>
	 * <b>Input: </b>OBJID, LIST_TYPE, APPROVE_STATUS <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param inSP
	 * @return SP
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_DELETE_SONIC_JMS_QUEUE_MESSAGES)
	public SP processDeleteSonicMessages(SP inSP) throws KSPException {
		try {
			String objid = inSP.get(PARAM_KEY_OBJID).toString();
			String listType = inSP.get(PARAM_KEY_LIST_TYPE).toString();
			
			Session session = HibernateUtil.getSession();
			
			SonicJmsMessages sonicMessage = session.get(SonicJmsMessages.class, objid); 
			// Lock the object
			ManagementUtil.lockBistechMessage(sonicMessage);

			sonicMessage.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(sonicMessage);
			session.flush();

			if (listType.equals("3")) {
				// Delete all related notif operations
				ManagementUtil.deleteNotifOperations(sonicMessage.getSenderReference());

				// Delete all related notifications
				ManagementUtil.deleteNotifications(sonicMessage.getSenderReference());
			}
			else if (listType.equals("2")) {
				// Delete related messages
				ManagementUtil.deleteMessages(sonicMessage.getSenderReference());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b> SERVICE_MANAGEMENT_UPDATE_SONIC_JMS_QUEUE_MESSAGES <br>
	 * <b>Amac: </b>SONIC_JMS_QUEUES tablosundaki kaydın tekrar işlenmesi için veya tamamen işlenmemesi için güncelleyen servistir <br>
	 * <b>Spec: </b>- <br>
	 * <b>Input: </b>OBJID, LIST_TYPE, APPROVE_STATUS <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param inSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_SONIC_JMS_QUEUE_MESSAGES)
	public SP processUpdateSonicMessages(SP inSP) throws KSPException {
		try {
			String objid = inSP.get(PARAM_KEY_OBJID).toString();
			Session session = HibernateUtil.getSession();
			
			SonicJmsMessages sonicMessage = session.get(SonicJmsMessages.class, objid);
			
			// Lock the object
			ManagementUtil.lockBistechMessage(sonicMessage);
			
			// Delete all related notif operations
			ManagementUtil.deleteNotifOperations(sonicMessage.getSenderReference());

			// Delete all related notifications
			ManagementUtil.deleteNotifications(sonicMessage.getSenderReference());
	
			// Delete related messages
			ManagementUtil.deleteMessages(sonicMessage.getSenderReference());
	
			sonicMessage.setJmsFlag(KSPConstants.STAT_T);
			session.update(sonicMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}