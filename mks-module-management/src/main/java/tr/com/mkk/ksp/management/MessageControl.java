package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_REF;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Management)
public class MessageControl {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_DELETE_MESSAGE_NOTIF)
	public SP deleteMessageNotif(SP inSP) throws KSPException {
		SP outSP = new SP();
		try {
			String messageId = inSP.get("MSG_ID").toString();
			Session session = HibernateUtil.getSession();

			Query<Message> query = session.createQuery("select msg from Message msg where msg.messageId=:messageId");
			query.setParameter(QUERY_PARAM_MESSAGE_ID, messageId);
			List<Message> messageList = query.list();
			if (messageList.isEmpty())
				ExceptionHandler.throwCSException("Mesaj kaydını bulunamadı !");

			Message message = messageList.get(0);
			message.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(message);
			session.flush();

			// Delete all related message details
			deleteMessageDetails(message.getObjid());
			
			// Delete all related notif operations
			deleteNotifOperations(message.getObjid());
			
			// Delete all related notif operations
			deleteNotifList(message.getObjid());

			// Delete all related notif operations
			deleteNotifications(message.getObjid());

			outSP.put(PARAM_KEY_SENDER_REF, message.getSenderReference());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_SEND_MESSAGE_NOTIF)
	public SP process(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			inSP.setServiceName(MksServiceEnum.MANAGEMENT_DELETE_MESSAGE_NOTIF);
			SP spOut = ServiceExecuter.execute(inSP);
			
			if (spOut.existsKey(PARAM_KEY_SENDER_REF)) {
				
				Query<BistechMessages> query = session.createQuery("select bm from BistechMessages bm where bm.senderReference=:senderRef");
				query.setParameter(QUERY_PARAM_SENDER_REF, spOut.getAsString(PARAM_KEY_SENDER_REF));
				List<BistechMessages> bistechMessageList = query.list();
				
				if (!bistechMessageList.isEmpty()) {
					BistechMessages bm = bistechMessageList.get(0);
					bm.setMsgState(ManagementConstants.BISTECH_MESSAGE_STATE_READY);
					bm.setMsgFuncOid("");
					bm.setTxId("");
					session.update(bm);
				}
				else {
					Query<SonicJmsMessages> querySonic = session.createQuery("select sjm from SonicJmsMessages sjm where sjm.senderReference=:senderRef");
					querySonic.setParameter(QUERY_PARAM_SENDER_REF, spOut.getAsString(PARAM_KEY_SENDER_REF));
					List<SonicJmsMessages> sonicMessageList = querySonic.list();
					
					if(!sonicMessageList.isEmpty()) {
						SonicJmsMessages sjm = sonicMessageList.get(0);
						sjm.setJmsFlag(ManagementConstants.SONIC_JMS_FLAG);
						session.update(sjm);
					}
				}
				
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void deleteMessageDetails(String messageOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update MessageDetail md set md.recordStatus = 'D' where md.msgIdOid = :messageOid");
		updateQuery.setParameter(QUERY_PARAM_MESSAGE_OID, messageOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteMessageDetails [ %s ] >> %d record(s) deleted", messageOid, updatedRecordCount));
	}
	
	private static void deleteNotifications(String messageOid) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		Query<?> updateQuery = session.createQuery("update Notification n set n.recordStatus = 'D' where n.msgIdOid=:messageOid");
		updateQuery.setParameter(QUERY_PARAM_MESSAGE_OID, messageOid);
		
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifications [ %s ] >> %d record(s) deleted", messageOid, updatedRecordCount));
	}
	
	private static void deleteNotifOperations(String messageOid) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		Query<?> updateQuery = session.createQuery("update NotifOperation n set n.recordStatus = 'D' where n.notificationOid in (select n.objid from Notification n where n.msgIdOid=:messageOid)");
		updateQuery.setParameter(QUERY_PARAM_MESSAGE_OID, messageOid);
		
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifOperations [ %s ] >> %d record(s) deleted", messageOid, updatedRecordCount));
	}
	
	private static void deleteNotifList(String messageOid) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		Query<?> updateQuery = session.createQuery("update NotificationList n set n.recordStatus = 'D' where n.notification in (select n from Notification n where n.msgIdOid=:messageOid)");
		updateQuery.setParameter(QUERY_PARAM_MESSAGE_OID, messageOid);
		
		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteNotifOperations [ %s ] >> %d record(s) deleted", messageOid, updatedRecordCount));
	}
}