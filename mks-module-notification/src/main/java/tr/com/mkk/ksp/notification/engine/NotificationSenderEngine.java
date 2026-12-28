package tr.com.mkk.ksp.notification.engine;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SYNC_SEND;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ADDRESS;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.orm.NotificationList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.Notification)
public class NotificationSenderEngine {

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='ME' olan kayıtları takasa iletmek için paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SEND_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_MESSAGE_ENGINE)
	public SP sendMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.SONIC_MESAJ, JMSConstants.WEBLOGIC_JMS_NOTIF_TVS_SEND_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='EM' olan kayıtları email ile tanımlanan adrese göndermek için paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SEND_MAIL_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_MAIL_MESSAGE_ENGINE)
	public SP sendMailMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_MAIL_PACKAGE_SIZE, "20").getKeyValue());
			
			processSendingMessageByUlak(inSp, BSConstants.EMAIL, JMSConstants.WEBLOGIC_JMS_NOTIF_SEND_MAIL_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='SW' olan kayıtları swift işlemine göndermekiçin paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SEND_SWIFT_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_SWIFT_MESSAGE_ENGINE)
	public SP sendSwiftMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_SWIFT_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.SWIFT_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_SEND_SWIFT_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='MK' olan kayıtları swift işlemine göndermekiçin paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SEND_EMKT_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_EMKT_MESSAGE_ENGINE)
	public SP sendEmktMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_EMKT_MAX_QUERY_COUNT, "100").getKeyValue());
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_EMKT_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.EMKT_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_SEND_EMKT_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='DM' olan kayıtları nasdaq işlemine göndermek için paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SNOTIFICATION_SEND_BISTECH_MESSAGE_ENGINEEND_NASDAQ_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_BISTECH_MESSAGE_ENGINE)
	public SP sendBistechMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_BISTECH_MESSAGE_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.BISTECH_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_TVS_SEND_BISTECH_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	/**
	 * NOTIF_LISTS tablosunda NOTIF_STAT='U' && TO_NOTIF_TYPE='AC' olan kayıtları nasdaq işlemine göndermek için paketleyip kuyruğa gönderir.
	 * 
	 * @serviceName NOTIFICATION_SEND_ACL_MESSAGE_ENGINE
	 * @param spIn
	 * @return @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_ACL_MESSAGE_ENGINE)
	public SP sendAclMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_ACL_MESSAGE_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.ACL_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_SEND_ACL_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}
	
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_KAP_MESSAGE_ENGINE)
	public SP sendKapMessage(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.NOTIF_SEND_KAP_MESSAGE_PACKAGE_SIZE, "20").getKeyValue());
			processSendingMessage(inSp, BSConstants.KAP_KANAL, JMSConstants.WEBLOGIC_JMS_NOTIF_SEND_KAP_QUEUE, maxCount, packageSize);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	private static void processSendingMessage(SP inSp, String toNotifType, String queueName, int maxCount, int packageSize) throws KSPException {
		try {
			List<?> packagedList = getPackageList(toNotifType, maxCount);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, queueName, MksServiceEnum.NOTIFICATION_SEND_MESSAGES, NotificationList.class, true);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	private static void processSendingMessageByUlak(SP inSp, String toNotifType, String queueName, int maxCount, int packageSize) throws KSPException  {
		try {
			List<?> packagedList = getPackageList(toNotifType, maxCount);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, queueName, MksServiceEnum.NOTIFICATION_SEND_MAIL_MESSAGES, NotificationList.class, true);

		} catch (KSPException ex) {
			ExceptionHandler.throwException(ex);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_MAIL_MESSAGES, queueName = "NOTIF_INV_SEND_QUEUE")
	public SP notifSendMailMessages(SP inSP) throws KSPException, DaoException {
		SP spOut = new SP();
		
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		
		List<String> objidList = null;
		
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
			
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "NotificationSenderEngine >> " + " processPackageOid : " + processPackageOid + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(NotificationList.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}

		if (!objidList.isEmpty())
			sendEmailMessages(objidList);

		return spOut;
	}
	
	public SP sendEmailMessages(List<String> notifList) throws KSPException {
		SP spOut = new SP();
		String objid = "";
		try {
			Session session = HibernateUtil.getSession();
			SP messageSendSP = new SP();
			messageSendSP.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
			
			for (String processNotifOid : notifList) {
				try {
					objid = processNotifOid;
					NotificationList processNotif = session.get(NotificationList.class, processNotifOid);
					
					messageSendSP.put(PARAM_KEY_CHANNEL,       BSConstants.EMAIL);
					messageSendSP.put(PARAM_KEY_MESSAGE,       HibernateUtil.clobToString(processNotif.getNotifBody()));
					
					if(StringUtils.isEmpty(processNotif.getCategory()))
						throw new KSPException(ErrorConstants.BS121_errorCode, "Kategori kodu boş olmamalıdır.");
					
					messageSendSP.put(PARAM_KEY_SUBJECT,       processNotif.getCategory());
					messageSendSP.put(PARAM_KEY_TO_ADDRESS,    processNotif.getToNotifAdress());
					messageSendSP.put(PARAM_KEY_EMAIL_SUBJECT, processNotif.getNotifSubject());
					messageSendSP.put(PARAM_KEY_SYNC_SEND,     true);
					
					ServiceExecuter.executeInNewTx(messageSendSP);

					updateNotifListStat(objid, BSConstants.NOTIF_SENT, "");
				}
				catch (Exception e) {
					updateNotifListStat(objid, BSConstants.NOTIF_EXCEPTION, Tools.stackTraceToString(e));
					MkkLogger.log(MkkLevel.INFO, "updateNotifListStat exception objid >> " + objid );
				}
			}
		}
		catch (Exception e) {
			updateNotifListStat(objid, BSConstants.NOTIF_EXCEPTION, Tools.stackTraceToString(e));
		}

		return spOut;
	}
	
	private static void updateNotifListStat(String objid, String notifStat, String err) throws KSPException {
		SP updateSP = new SP();
		updateSP.clear();
		updateSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIFLIST_STAT);
		updateSP.put(PARAM_KEY_NOTIF_LIST_OID, objid);
		updateSP.put(PARAM_KEY_NOTIF_STAT, notifStat);
		updateSP.put(PARAM_KEY_NOTIF_REASON, err);
		
		ServiceExecuter.executeInNewTx(updateSP);
	}
	
	private static List<?> getPackageList(String toNotifType, int maxCount) throws KSPException {
		Session session = null;
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);
		MKKDateTime now = new MKKDateTime(false);

		try {
			session = HibernateUtil.getSession();
						
			boolean newOIServiceEnabled = CacheUtil.getGeneralParamValue(BSConstants.OI_ASYNC_SERVICE_RESULT_SYSTEM_ENABLED, "0").equals("1");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select notifList.objid from NotificationList notifList");
			
			
			if(toNotifType.equals(BSConstants.ENTEGRASYON) && !newOIServiceEnabled )
				queryBuilder.append(" , NotificationRule nr ");
			
			queryBuilder.append(" where notifList.notifStat = :notifStat ");
			queryBuilder.append("   and notifList.toNotifType = :toNotifType ");
			queryBuilder.append("   and ( ( to_date(:yesterday,'YYYYMMDD') >= notifList.sendStartDate and to_date(:yesterday,'YYYYMMDD') <= notifList.sendEndDate )");
			queryBuilder.append("    or (to_date(:today,'YYYYMMDD') >= notifList.sendStartDate ");
			queryBuilder.append("   and to_date(:today,'YYYYMMDD') <= notifList.sendEndDate ");
			queryBuilder.append("   and :now >= notifList.sendStartTime ) ) ");
			queryBuilder.append("   and notifList.packageId is null ");		
			
			if(toNotifType.equals(BSConstants.ENTEGRASYON) && !newOIServiceEnabled) {
				queryBuilder.append(" and nr.objid = notifList.notifRuleOid and (nr.onlineResult is null or nr.onlineResult <> '1' )");
			}
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("notifStat",   BSConstants.NOTIF_UNSENT);
			query.setParameter("toNotifType", toNotifType);
			query.setParameter("yesterday",   yesterday.toDateString());
			query.setParameter("today",       today.toDateString());
			query.setParameter("now",         now.toTimeString());

			query.setMaxResults(maxCount);
			
			return query.list();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return null;
	}
	
}