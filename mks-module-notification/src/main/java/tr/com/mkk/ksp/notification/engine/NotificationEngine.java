package tr.com.mkk.ksp.notification.engine;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.orm.NotifOperation;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * NOTIF_OPERATIONS tablosuna Giriş(G) durumundaki kayıtları bulup ortak paket yapısıyla paketleyen servis. Hazırlanan paketler işlenmek üzere kuyruğa gönderen motorları içeren sınıf.
 * 
 * @author merden
 *
 */

@Component(name = MksComponent.Notification)
public class NotificationEngine {

	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'ME' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_SONIC_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_SONIC_ENGINE)
	public SP processMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.SONIC_MESAJ, JMSConstants.WEBLOGIC_JMS_NOTIF_TVS_PREP_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'EM' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_MAIL_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_MAIL_ENGINE)
	public SP processMail(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_MAIL_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.EMAIL, JMSConstants.WEBLOGIC_JMS_NOTIF_PREP_MAIL_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'OI' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_INTEGRATION_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_INTEGRATION_ENGINE)
	public SP processIntegration(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_INTEGRATION_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.ENTEGRASYON, JMSConstants.WEBLOGIC_JMS_NOTIF_PREP_INTEGRATION_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'SW' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_SWIFT_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_SWIFT_ENGINE)
	public SP processSwift(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_SWIFT_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.SWIFT_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_PREP_SWIFT_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}


	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'ME' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_BISTECH_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_BISTECH_ENGINE)
	public SP processBistechMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_NASDAQ_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.BISTECH_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_TVS_PREP_BISTECH_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_OPERATIONS tablosunda NOTIF_STAT='G' durumda NOTIF_CHANNEL = 'AC' olan bildirimleri paketleyip ilgili kuyruk üzerinden kural eşleştirme servisini çalıştırır.
	 * 
	 * @serviceName NOTIFICATION_PREP_ACL_ENGINE
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_ACL_ENGINE)
	public SP processAclMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_ACL_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.ACL_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_PREP_ACL_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_PREP_KAP_ENGINE)
	public SP processKapMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("NOTIF_PREP_KAP_PACKAGE_SIZE", "20").getKeyValue());
			process(inSp, BSConstants.KAP_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_PREP_KAP_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}	

	public static SP process(SP inSp, String notifChannel, String serviceQueue, int maxCount, int packageSize) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select nop.objid from NotifOperation nop, Notification n where n.objid = nop.notificationOid and nop.packageId is null and nop.notifStat = :notifStat and nop.notifChannel = :notifChannel order by n.senderReference asc ");
			query.setParameter("notifStat", BSConstants.NOTIF_ENTRY);
			query.setParameter("notifChannel", notifChannel);
			query.setMaxResults(maxCount);
			List<?> packagedList = query.list();
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, serviceQueue, MksServiceEnum.NOTIFICATION_MATCH_NOTIFICATIONS, NotifOperation.class, true);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return new SP();
	}
}