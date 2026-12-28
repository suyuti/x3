package tr.com.mkk.ksp.management;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.notification.orm.InvNotifOperation;
import tr.com.mkk.ksp.notification.orm.InvNotificationList;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.notification.orm.NotificationList;

@Component(name = MksComponent.Management)
public class NotifControl {

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_DELETE_AND_SEND_NOTIF_LIST)
	public SP deleteAndSendNotifList(SP spIn) throws KSPException {
		try {
			String notifListOid = spIn.getAsString("NOTIF_LIST_OID");
			Session session = HibernateUtil.getSession();

			NotificationList notifList = session.get(NotificationList.class, notifListOid);
			notifList.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.save(notifList);
			session.flush();

			Notification notification = notifList.getNotification();			
			ManagementUtil.updateNotifOperationStat(notification.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_DELETE_AND_SEND_INV_NOTIF_LIST)
	public SP deleteAndSendInvNotifList(SP spIn) throws KSPException {
		try {
			String notifListOid = spIn.getAsString("NOTIF_LIST_OID");
			Session session = HibernateUtil.getSession();

			InvNotificationList invNotifList = session.get(InvNotificationList.class, notifListOid);
			invNotifList.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.save(invNotifList);
			session.flush();

			InvNotifOperation operation = invNotifList.getInvNotifOperation();
			operation.setInvNotifStat(KSPConstants.GIRIS);
			operation.setOpDate(new MKKDateTime(true).getTime());
			session.save(operation);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
