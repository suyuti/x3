/*
 * Created on 23.Ağu.2004
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.notification;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationQueue;

/**
 * 
 * @author osenkal
 *
 */
public class BS18 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void insertNotifQueue_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Service: local. BS18AU.save() tarafından çağırılır. Kuyruk ismi ekleme
	 * işlemi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP insertNotifQueue(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = spIn.getAsString("MBR_ID");
			String queueName = spIn.getAsString("QUEUE_NAME");

			String mbrIdOid = BSUtil.getMemberOidFromId(mbrId);

			NotificationQueue nq = new NotificationQueue();

			nq.setMbrIdOid(mbrIdOid);
			nq.setQueueName(queueName);
			nq.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(nq);
			session.flush();

			CacheUtil.refreshCache(NotificationQueue.class);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void deleteNotifQueue_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Service: local. BS18AU.save() tarafından çağırılır. Kuyruk ismi silme
	 * işlemi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteNotifQueue(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String nqOid = spIn.getAsString("NQ_OID");

			NotificationQueue nq = session.get(NotificationQueue.class, nqOid);

			nq.setRecordStatus(KSPConstants.STATUS_DELETED);

			session.update(nq);
			session.flush();
			session.evict(nq);

			CacheUtil.refreshCacheObject(NotificationQueue.class, nqOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void updateNotifQueue_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Service: local. BS18AU.save() tarafından çağırılır. Kuyruk ismi
	 * güncelleme işlemi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP updateNotifQueue(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String nqOid = spIn.getAsString("NQ_OID");
			String mbrId = spIn.getAsString("MBR_ID");
			String queueName = spIn.getAsString("QUEUE_NAME");

			String mbrIdOid = BSUtil.getMemberOidFromId(mbrId);

			NotificationQueue nq = session.get(NotificationQueue.class, nqOid);
			nq.setMbrIdOid(mbrIdOid);
			nq.setQueueName(queueName);
			session.update(nq);
			session.flush();

			CacheUtil.refreshCache(NotificationQueue.class);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}
