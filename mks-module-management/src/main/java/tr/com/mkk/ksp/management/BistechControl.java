package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;

@Component(name = MksComponent.Management)
public class BistechControl {

	public static final String IPTAL = "I";
	public static final String RESET = "T";

	/**
	 * <b>Servis adi: </b> SERVICE_MANAGEMENT_DELETE_BISTECH_MESSAGES <br>
	 * <b>Amac: </b>BISTECH_MESSAGES tablosundaki kaydın tekrar işlenmesi için DELETE veya tamamen işlenmemesi için güncelleyen servistir <br>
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
	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_DELETE_BISTECH_MESSAGES)
	public SP processDeleteBistechMessages(SP inSP) throws KSPException {
		try {
			String objid    = inSP.get(PARAM_KEY_OBJID).toString();
			String listType = inSP.get(PARAM_KEY_LIST_TYPE).toString();
			
			Session session = HibernateUtil.getSession();
			BistechMessages bistechMessage = session.get(BistechMessages.class, objid);
			
			// Lock the object
			ManagementUtil.lockBistechMessage(bistechMessage);

			bistechMessage.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(bistechMessage);
			session.flush();
			
			if (listType.equals("3")) {
				// Delete all related notif operations
				ManagementUtil.deleteNotifOperations(bistechMessage.getSenderReference());

				// Delete all related notifications
				ManagementUtil.deleteNotifications(bistechMessage.getSenderReference());
			}
			else if (listType.equals("2")) {
				// Delete related messages
				ManagementUtil.deleteMessages(bistechMessage.getSenderReference());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: </b> SERVICE_MANAGEMENT_UPDATE_BISTECH_MESSAGES <br>
	 * <b>Amac: </b>BISTECH_MESSAGES tablosundaki kaydın tekrar işlenmesi için veya tamamen işlenmemesi için güncelleyen servistir <br>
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
	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_BISTECH_MESSAGES)
	public SP processUpdateBistechMessages(SP inSP) throws KSPException {
		try {
			String objid = inSP.get(PARAM_KEY_OBJID).toString();
			Session session = HibernateUtil.getSession();
			
			BistechMessages bistechMessage = session.get(BistechMessages.class, objid);
			
			// Lock the object
			ManagementUtil.lockBistechMessage(bistechMessage);
			
			// Delete all related notif operations
			ManagementUtil.deleteNotifOperations(bistechMessage.getSenderReference());

			// Delete all related notifications
			ManagementUtil.deleteNotifications(bistechMessage.getSenderReference());
	
			// Delete related messages
			ManagementUtil.deleteMessages(bistechMessage.getSenderReference());

			bistechMessage.setMsgState(KSPConstants.STAT_T);
			bistechMessage.setTxId(null);
			bistechMessage.setPackageId(null);
			bistechMessage.setMsgFuncOid(null);

			session.update(bistechMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}