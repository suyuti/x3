package tr.com.mkk.ksp.notification.engine;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOBILE_TOKEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OUTGOING_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PUSH_NOTIFICATION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_BODY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MOBILE_TOKEN;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_TITLE;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationChannel;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationPeriod;
import tr.com.mkk.ksp.notification.orm.InvNotification;
import tr.com.mkk.ksp.notification.orm.InvNotificationList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;



/**
 * 
 * @author merden
 *
 */
@Component(name = MksComponent.Notification)
public class InvestorNotificationSenderEngine {

	private static final String ULAK_BULK_ASYNC_NOTIFICATION_URL 		= "ULAK_BULK_ASYNC_NOTIF_URL";
	private static final String ULAK_BULK_ASYNC_PUSH_NOTIF_CONN_TIMEOUT = "ULAK_BULK_ASYNC_PUSH_NOTIF_CONN_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_PUSH_NOTIF_READ_TIMEOUT = "ULAK_BULK_ASYNC_PUSH_NOTIF_READ_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_NOTIFICATION_TITLE 		= "e-YATIRIMCI";

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_MESSAGE)
	public SP sendInvMessage(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String invListOid = spIn.getAsString("INV_LIST_OID");
			String emailSubject = CacheUtil.getGeneralParamByKeyCode("BILDIRIM_GONDERIM_EMAIL_KONU", "").getKeyValue();

			Query<?> query = session.createQuery("select invNotif from InvNotificationList invNotif where invNotif.objid =:objid");
			query.setParameter("objid", invListOid);
			InvNotificationList invNotList = (InvNotificationList) query.list().get(0);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(invNotList);
				session.refresh(invNotList);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (invNotList.getNotifStat().equals(KSPConstants.NOTIF_SENT))
				throw new KSPException(ErrorConstants.MF33_errorCode, "Mesaj iki kere gönderilemez");

			String message = HibernateUtil.clobToString(invNotList.getMsgBody());

			if (invNotList.getInvNotifOperation().getEcasType().equals(BSConstants.ECAS_TYPE_KAP)) 
				emailSubject = CacheUtil.getGeneralParamByKeyCode("KAP_INV_EMAIL_SUBJECT", "").getKeyValue();

			SP messageSP = new SP();
			messageSP.put("INV_PROC_NOTIF_OID", invNotList.getInvNotificationOid());
			messageSP.put("CHANNEL", InvNotificationChannel.getByMapValue(invNotList.getNotifChannel()).name());
			messageSP.put("TO_ADDRESS", invNotList.getToNotifAdress());
			messageSP.put("EMAIL_SUBJECT", emailSubject);
			messageSP.put("SUBJECT", invNotList.getNotifSubject());
			messageSP.put("MESSAGE",  message);
			messageSP.put("PERIOD", invNotList.getInvNotificationChoice() != null ? InvNotificationPeriod.getByMapValue(invNotList.getInvNotificationChoice().getPeriod()).name()
					: InvNotificationPeriod.INSTANT.name());

			InvNotification invNotification = session.get(InvNotification.class, invNotList.getInvNotificationOid());
			if (StringUtils.isNotBlank(invNotification.getInstCodeOid())) {
				InstructionCode instructionCode = session.get(InstructionCode.class, invNotification.getInstCodeOid());
				messageSP.put("INST_CODE_DESC", instructionCode.getInstCodeDesc());
			}
			else
				messageSP.put("INST_CODE_DESC", "");

			messageSP.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
			messageSP = ServiceExecuter.execute(messageSP);

			invNotList.setOutgoingOid(messageSP.getAsString("OUTGOING_OID"));
			invNotList.setSendDate(new MKKDateTime(true).toDateString());
			invNotList.setSendTime(new MKKDateTime(false).toTimeString());
			invNotList.setNotifStat(KSPConstants.NOTIF_SENT);

			session.update(invNotList);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "Objid: " + invNotList.getObjid() + " INV_NOTIFICATION_LISTS tablosuna yazildi, Gonderilen adres :" + invNotList.getToNotifAdress());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	public SP sendInvEmailMessages(List<String> notifList) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String emailSubject = CacheUtil.getGeneralParamByKeyCode("BILDIRIM_GONDERIM_EMAIL_KONU", "").getKeyValue();
			String convertedMessage, message, greetingMessage = "";

			int index = 0;
			SP bulkMessageSendSP = new SP();
			bulkMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL);
			for (String processNotifOid : notifList) {
				InvNotificationList processNotif = session.get(InvNotificationList.class, processNotifOid);
				message = HibernateUtil.clobToString(processNotif.getMsgBody());

				if (processNotif.getInvNotifOperation().getEcasType().equals(BSConstants.ECAS_TYPE_KAP)) 
					emailSubject = CacheUtil.getGeneralParamByKeyCode("KAP_INV_EMAIL_SUBJECT", "").getKeyValue();

				bulkMessageSendSP.put("EMAIL_LIST", index, "TO_ADDRESS", processNotif.getToNotifAdress());
				bulkMessageSendSP.put("EMAIL_LIST", index, "MESSAGE_CONTENT", message);
				bulkMessageSendSP.put("EMAIL_LIST", index, "CATEGORY_CODE", processNotif.getNotifSubject());
				bulkMessageSendSP.put("EMAIL_LIST", index, "EMAIL_SUBJECT", emailSubject);
				bulkMessageSendSP.put("EMAIL_LIST", index, "PERIOD",
						processNotif.getInvNotificationChoice() != null ? InvNotificationPeriod.getByMapValue(processNotif.getInvNotificationChoice().getPeriod()).name()
								: InvNotificationPeriod.INSTANT.name());

				InvNotification invNotification = session.get(InvNotification.class, processNotif.getInvNotificationOid());
				if (StringUtils.isNotBlank(invNotification.getInstCodeOid())) {
					InstructionCode instructionCode = session.get(InstructionCode.class, invNotification.getInstCodeOid());
					bulkMessageSendSP.put("EMAIL_LIST", index, "INST_CODE_DESC", instructionCode.getInstCodeDesc());
				}
				else
					bulkMessageSendSP.put("EMAIL_LIST", index, "INST_CODE_DESC", "");

				index++;
			}

			SP sendEmailResponse = ServiceExecuter.execute(bulkMessageSendSP);

			String referenceNo = sendEmailResponse.getAsString("REFERENCE_NO");
			
			spOut.put("OUTGOING_REFERENCE_NO", referenceNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public SP sendInvEmptyEmailMessages(List<String> registryOidList, InvNotificationPeriod period) throws KSPException {
		try {
			int index = 0;
			SP bulkMessageSendSP = new SP();
			bulkMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL);
			for (String registryOid : registryOidList) {
				SP adresSP = BSUtil.getAddressOfInvestor(registryOid, KSPConstants.ADRES_WEB);
				bulkMessageSendSP.put("EMAIL_LIST", index, "TO_ADDRESS", adresSP.getAsString("EMAIL1"));
				bulkMessageSendSP.put("EMAIL_LIST", index, "MESSAGE_CONTENT", "");
				bulkMessageSendSP.put("EMAIL_LIST", index, "CATEGORY_CODE", "YATBIL");
				bulkMessageSendSP.put("EMAIL_LIST", index, "EMAIL_SUBJECT", "EMPTY_FOR_REPORT");
				bulkMessageSendSP.put("EMAIL_LIST", index, "PERIOD", period.name());
				bulkMessageSendSP.put("EMAIL_LIST", index, "INST_CODE_DESC", "");
				index++;
			}

 			ServiceExecuter.execute(bulkMessageSendSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public SP sendInvSMSMessages(List<String> notifList) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String smsMessageContent = "";

			int index = 0;
			SP bulkMessageSendSP = new SP();
			bulkMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_BULK_SEND_ASYNC_SMS);
			for (String processNotifOid : notifList) {

				InvNotificationList processNotif =session.get(InvNotificationList.class, processNotifOid);
				smsMessageContent = HibernateUtil.clobToString(processNotif.getMsgBody());

				bulkMessageSendSP.put("SMS_LIST", index, "PHONE_NUMBER", processNotif.getToNotifAdress());
				bulkMessageSendSP.put("SMS_LIST", index, "MESSAGE_CONTENT", smsMessageContent);
				bulkMessageSendSP.put("SMS_LIST", index, "CATEGORY_CODE", processNotif.getNotifSubject());
				bulkMessageSendSP.put("SMS_LIST", index, "PERIOD",
						processNotif.getInvNotificationChoice() != null ? InvNotificationPeriod.getByMapValue(processNotif.getInvNotificationChoice().getPeriod()).name()
								: InvNotificationPeriod.INSTANT.name());

				InvNotification invNotification = session.get(InvNotification.class, processNotif.getInvNotificationOid());
				if (StringUtils.isNotBlank(invNotification.getInstCodeOid())) {
					InstructionCode instructionCode = session.get(InstructionCode.class, invNotification.getInstCodeOid());
					bulkMessageSendSP.put("SMS_LIST", index, "INST_CODE_DESC", instructionCode.getInstCodeDesc());
				}
				else
					bulkMessageSendSP.put("SMS_LIST", index, "INST_CODE_DESC", "");

				index++;
			}

			SP sendEmailResponse = ServiceExecuter.execute(bulkMessageSendSP);

			String referenceNo = sendEmailResponse.getAsString("REFERENCE_NO");
			
			spOut.put("OUTGOING_REFERENCE_NO", referenceNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_BULK_MESSAGE_DISPATCHER)
	public SP sendBulkMessageDispatcher(SP spin) throws KSPException {
		try {
			List<String> invNotificationLists =  Arrays.asList(StringUtils.split(spin.getAsString("LIST_ARRAY"), ","));
			if(spin.existsKey("SEND_SMS_PARAM")) {
				return sendInvSMSMessages(invNotificationLists);
			}else {
				return sendInvEmailMessages(invNotificationLists);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_UPDATE_INV_NOTIFICATION_LIST)
	public SP updateInvNotifList(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String referenceNo = spIn.getAsString("REFERENCE_NO");
			String packageId = spIn.getAsString("PACKAGE_ID");

			Query<?> query = session.createSQLQuery("update INV_NOTIFICATION_LISTS set OUTGOING_OID = :OUTGOING_OID, SEND_DATE = to_date(:SEND_DATE, 'YYYYMMDD'), SEND_TIME = :SEND_TIME , NOTIF_STAT = :NOTIF_STAT where PACKAGE_ID = :PACKAGE_ID ");
			
			query.setParameter("OUTGOING_OID", referenceNo);
			query.setParameter("SEND_DATE", new MKKDateTime(true).toDateString());
			query.setParameter("SEND_TIME", new MKKDateTime(false).toTimeString());
			query.setParameter("NOTIF_STAT", KSPConstants.NOTIF_SENT);
			query.setParameter("PACKAGE_ID", packageId);
			query.executeUpdate();


		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INV_SMS_MESSAGE_ENGINE)
	public SP sendInvSmsMessages(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_SMS_PACKAGE_SIZE, "20").getKeyValue());
			processSendInvSmsMessages(inSp, BSConstants.CHANNEL_SMS, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE, maxCount, packageSize, false);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INV_SMS_MESSAGE_ENGINE_FOR_TVS)
	public SP sendInvSmsMessagesForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_SMS_PACKAGE_SIZE, "20").getKeyValue());
			processSendInvSmsMessages(inSp, BSConstants.CHANNEL_SMS, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_SEND_QUEUE, maxCount, packageSize, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return new SP();
	}

	public SP processSendInvSmsMessages(SP inSp, String channel, String queueName, int maxCount, int packageSize, boolean isTvs) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			List<String> instCodesObjidList = BSUtil.getInsCodesObjidListForTvs();
			
			if(isTvs && instCodesObjidList.isEmpty())
			{
				MkkLogger.log(MkkLevel.WARN, "InvestorNotificationSenderEngine >> processSendInvSmsMessages >> skipping for TVS");
				return new SP();
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			
			
			queryBuilder.append("select inl.objid from InvNotificationList as inl, InvNotification as ipn ");
			queryBuilder.append("where inl.notifStat = :notifStat ");
			queryBuilder.append("and inl.packageId is null ");
			queryBuilder.append("and inl.notifChannel =:channel ");
			queryBuilder.append("and inl.invNotificationOid = ipn.objid ");						

			
			if(!instCodesObjidList.isEmpty()) {
				if(isTvs)
					queryBuilder.append(" and ipn.instCodeOid  in (:instCodeOidList) ");
				else
					queryBuilder.append(" and ipn.instCodeOid not in (:instCodeOidList) ");
			}

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("notifStat", KSPConstants.NOTIF_UNSENT);
			query.setParameter("channel", InvNotificationChannel.valueOf(channel).getMapValue());
			
			if(!instCodesObjidList.isEmpty()) 
				query.setParameterList("instCodeOidList", instCodesObjidList);
			
			query.setMaxResults(maxCount);

			List<?> packagedList = query.list();
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			if (packagedList.size() > 0)
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, queueName, MksServiceEnum.NOTIFICATION_SEND_INVESTOR_SMS_MESSAGES, InvNotificationList.class, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Yatırımcı bildirim mesajları gönderme işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_SMS_MESSAGES, queueName = "NOTIF_INV_SEND_QUEUE")
	public SP sendSmsMessages(SP inSP) throws KSPException {
		SP spOut = new SP();
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = "InvNotificationSenderEngine >> " + " processPackageOid : " + processPackageOid;

		List<String> objidList = null;
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(InvNotificationList.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}

		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_INVESTOR_MESSAGE);


		boolean sendBulkByUlak = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_SEND_BULK_BY_ULAK, KSPConstants.HAYIR).equals(KSPConstants.EVET);

		if (!sendBulkByUlak) {
			for (String objid : objidList) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + objid);
				try {
					tmpSP.put("LIST_OID", objid);
					ServiceExecuter.executeInNewTx(tmpSP);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " : " + objid + " id li InvNotificationList kaydi hata aldi.", e);
					updateInvNotifList(objid, e.getCode(), BSConstants.NOTIF_EXCEPTION);
					spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);
				}
			}
		}
		else {
			if (sendBulkByUlak && objidList.size() > 0) {
				try {					
					SP dispatcherSP = new SP();
					dispatcherSP.setServiceName(MksServiceEnum.NOTIFICATION_BULK_MESSAGE_DISPATCHER);
					dispatcherSP.put("SEND_SMS_PARAM", "1");
					dispatcherSP.put("LIST_ARRAY", StringUtils.join(objidList, ","));
					SP resultSP = ServiceExecuter.executeInNewTx(dispatcherSP);
					resultSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_UPDATE_INV_NOTIFICATION_LIST);
					resultSP.put("PACKAGE_ID", processPackageOid);
					resultSP.put("REFERENCE_NO", resultSP.getAsString("OUTGOING_REFERENCE_NO"));
					ServiceExecuter.executeInNewTx(resultSP);
				}
				catch (KSPException e) {
					updateInvNotifList(objidList, e.getCode(), BSConstants.NOTIF_EXCEPTION);

					spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
					spOut.put("ERROR_CODE", e.getCode());
				}
			}
		}


		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INV_MAIL_MESSAGE_ENGINE)
	public SP sendInvEmailMessages(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE, "20").getKeyValue());
			processsendInvEmailMessages(inSp, BSConstants.CHANNEL_EMAIL, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE, maxCount, packageSize, false);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INV_MAIL_MESSAGE_ENGINE_FOR_TVS)
	public SP sendInvEmailMessagesForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE, "20").getKeyValue());
			processsendInvEmailMessages(inSp, BSConstants.CHANNEL_EMAIL, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_SEND_QUEUE, maxCount, packageSize, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	public SP processsendInvEmailMessages(SP inSp, String channel, String queueName, int maxCount, int packageSize, boolean isTvs) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			List<String> instCodesObjidList = BSUtil.getInsCodesObjidListForTvs();
			
			if(isTvs && instCodesObjidList.isEmpty())
			{
				MkkLogger.log(MkkLevel.WARN, "InvestorNotificationSenderEngine >> processsendInvEmailMessages >> skipping for TVS");
				return new SP();
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select inl.objid from InvNotificationList as inl, InvNotification inp ");
			queryBuilder.append("where inl.notifStat = :notifStat ");
			queryBuilder.append("and inl.packageId is null ");
			queryBuilder.append("and inl.notifChannel =:channel ");
			queryBuilder.append("and inl.invNotificationOid = inp.objid ");						
			
			if(!instCodesObjidList.isEmpty()) {
				if(isTvs)
					queryBuilder.append(" and inp.instCodeOid  in (:instCodeOidList) ");
				else
					queryBuilder.append(" and inp.instCodeOid not in (:instCodeOidList) ");
			}

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("notifStat", KSPConstants.NOTIF_UNSENT);
			query.setParameter("channel", InvNotificationChannel.valueOf(channel).getMapValue());
			
			
			if(!instCodesObjidList.isEmpty()) 
				query.setParameterList("instCodeOidList", instCodesObjidList);
			
			query.setMaxResults(maxCount);

			List<?> packagedList = query.list();
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			if (packagedList.size() > 0)
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, queueName, MksServiceEnum.NOTIFICATION_SEND_INVESTOR_MAIL_MESSAGES, InvNotificationList.class, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.BATCH_NOTIFICATION_SEND_INV_MAIL_MESSAGE_FOR_REPORT)
	public SP sendInvMessagesForReport(SP inSp) throws Exception {
		try {
			String period = inSp.getAsString("PERIOD");
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE, "20").getKeyValue());
			processsendInvMessagesForReport(inSp, period, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE, packageSize, false);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.BATCH_NOTIFICATION_SEND_INV_MAIL_MESSAGE_FOR_REPORT_FOR_TVS)
	public SP sendInvMessagesForReportForTvs(SP inSp) throws Exception {
		try {
			String period = inSp.getAsString("PERIOD");
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE, "20").getKeyValue());
			processsendInvMessagesForReport(inSp, period, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_SEND_QUEUE, packageSize, true);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}

	public SP processsendInvMessagesForReport(SP inSp, String period, String queueName, int packageSize, boolean isTvs) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String opDate = inSp.getAsStringNotFound("OP_DATE");

			String dateSql = " SYSDATE ";
			
			List<String> instCodesObjidList = BSUtil.getInsCodesObjidListForTvs();
			
			if(isTvs && instCodesObjidList.isEmpty())
			{
				MkkLogger.log(MkkLevel.WARN, "InvestorNotificationSenderEngine >> processsendInvMessagesForReport >> skipping for TVS");
				return new SP();
			}

			if (!StringUtils.isEmpty(opDate)) {
				dateSql = " to_date( :opDate, 'YYYYMMDD') ";
			}

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select distinct i.registryNoOid from InvNotificationChoice as i ");
			queryBuilder.append("where i.channel =:channel ");
			queryBuilder.append("and i.period = :period ");
			queryBuilder.append("and i.corpAclOid is null ");
			queryBuilder.append("and not exists (SELECT 1 ");
			queryBuilder.append("FROM InvNotificationList il, InvNotification inp ");
			queryBuilder.append("WHERE il.invNotificationChoice = i.objid ");
			queryBuilder.append("and il.invNotificationOid = inp.objid ");						
			
			if(!instCodesObjidList.isEmpty()) {
				if(isTvs)
					queryBuilder.append(" and inp.instCodeOid  in (:instCodeOidList) ");
				else
					queryBuilder.append(" and inp.instCodeOid not in (:instCodeOidList) ");
			}		
			
			queryBuilder.append((period.equals("D") ? "	and il.sendDate = TRUNC( " + dateSql + " - 1  )) " : "	and il.sendDate between TRUNC(" + dateSql + " - 7) and TRUNC(" + dateSql + " - 1 )) "));

			
			Query<?> query = session.createQuery(queryBuilder.toString());		
			
			if (!StringUtils.isEmpty(opDate)) {
				query.setParameter("opDate", opDate);
			}
			query.setParameter("channel", InvNotificationChannel.EMAIL.getMapValue());
			query.setParameter("period", period);
			
			if(!instCodesObjidList.isEmpty()) 
				query.setParameterList("instCodeOidList", instCodesObjidList);

			List<?> packagedList = query.list();
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			if (!packagedList.isEmpty()) {
				PackageUtil.doPackaging(packagedList, packageSize, null, null, queueName,
						period.equals("D") ? MksServiceEnum.NOTIFICATION_SEND_INVESTOR_EMPTY_DAILY_MAIL_MESSAGES : MksServiceEnum.NOTIFICATION_SEND_INVESTOR_EMPTY_WEEKLY_MAIL_MESSAGES,
						true);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Yatırımcı bildirim mesajları gönderme işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_MAIL_MESSAGES, queueName = "NOTIF_INV_SEND_QUEUE")
	public SP sendMailMessages(SP inSP) throws KSPException {
		SP spOut = new SP();
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = "InvNotificationSenderEngine >> " + " processPackageOid : " + processPackageOid;

		List<String> objidList = null;
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(InvNotificationList.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}

		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_INVESTOR_MESSAGE);

		boolean sendBulkByUlak = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_SEND_BULK_BY_ULAK, KSPConstants.HAYIR).equals(KSPConstants.EVET);

		if (!sendBulkByUlak) {
			for (String objid : objidList) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + objid);
				try {
					tmpSP.put("INV_LIST_OID", objid);
					ServiceExecuter.executeInNewTx(tmpSP);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " : " + objid + " id li InvNotificationList kaydi hata aldi.", e);
					updateInvNotifList(objid, e.getCode(), BSConstants.NOTIF_EXCEPTION);
					spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);
				}
			}
		}
		else {
			if (sendBulkByUlak && objidList.size() > 0) {

				try {
					SP dispatcherSP = new SP();
					dispatcherSP.setServiceName(MksServiceEnum.NOTIFICATION_BULK_MESSAGE_DISPATCHER);
					dispatcherSP.put("LIST_ARRAY", StringUtils.join(objidList, ","));
					SP resultSP = ServiceExecuter.executeInNewTx(dispatcherSP);
					resultSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_UPDATE_INV_NOTIFICATION_LIST);
					resultSP.put("PACKAGE_ID", processPackageOid);
					resultSP.put("REFERENCE_NO", resultSP.getAsString("OUTGOING_REFERENCE_NO"));
					ServiceExecuter.executeInNewTx(resultSP);
				}
				catch (KSPException e) {
					updateInvNotifList(objidList, e.getCode(), BSConstants.NOTIF_EXCEPTION);
					spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
					spOut.put("ERROR_CODE", e.getCode());

				}

			}
		}


		return spOut;
	}

	/**
	 * Yatırımcı günlük boş bildirim mesajları gönderme işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_EMPTY_DAILY_MAIL_MESSAGES, queueName = "NOTIF_INV_SEND_QUEUE")
	public SP sendEmptyDailyMailMessages(SP inSP) throws KSPException {
		SP spOut = new SP();
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = "InvNotificationSenderEngine >> " + " processPackageOid : " + processPackageOid;


		List<String> objidList = null;
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(Investor.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}


		if (objidList.size() > 0) {

			try {
				sendInvEmptyEmailMessages(objidList, InvNotificationPeriod.DAILY);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, "sendEmptyMailMessages >> ULAK sisteminde toplu gonderim yapilirken hata alindi, tum kayitlar hataliya cekiliyor", e);

				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", e.getCode());

			}

		}


		return spOut;
	}

	/**
	 * Yatırımcı haftalık boş bildirim mesajları gönderme işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_EMPTY_WEEKLY_MAIL_MESSAGES, queueName = "NOTIF_INV_SEND_QUEUE")
	public SP sendEmptyWeeklyMailMessages(SP inSP) throws KSPException {
		SP spOut = new SP();
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = "InvNotificationSenderEngine >> " + " processPackageOid : " + processPackageOid;


		List<String> objidList = null;
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(Investor.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}


		if (objidList.size() > 0) {

			try {
				sendInvEmptyEmailMessages(objidList, InvNotificationPeriod.WEEKLY);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, "sendEmptyMailMessages >> ULAK sisteminde toplu gonderim yapilirken hata alindi, tum kayitlar hataliya cekiliyor", e);

				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", e.getCode());

			}

		}


		return spOut;
	}

	private void updateInvNotifList(String objid, String errorCode, String notifStat) throws KSPException {
		SP updateSP = new SP();
		updateSP.setServiceName(MksServiceEnum.UPDATE_INV_NOTIFICATION_LIST_STAT);
		updateSP.put("INV_NOTIFICATION_LIST_OID", objid);
		updateSP.put("NOTIF_STAT", notifStat);
		updateSP.put("ERROR_CODE", errorCode);
		ServiceExecuter.executeInNewTx(updateSP);
	}
	
	
	private void updateInvNotifList(List<String> objidList, String errorCode, String notifStat) throws KSPException {
		SP updateSP = new SP();
		updateSP.setServiceName(MksServiceEnum.UPDATE_INV_NOTIFICATION_LIST_STAT);
		updateSP.put("INV_NOTIFICATION_LIST_OID_LIST", StringUtils.join(objidList,","));
		updateSP.put("NOTIF_STAT", notifStat);
		updateSP.put("ERROR_CODE", errorCode);
		ServiceExecuter.executeInNewTx(updateSP);
	}
	
	@MksService(serviceName = MksServiceEnum.SEND_INV_PUSH_NOTIFICATION_MESSAGE_ENGINE)
	public SP sendInvPushNotificationMessages(SP inSp) throws KSPException {
		try {
			int maxCount 	= Integer.parseInt(inSp.getAsString(PARAM_KEY_MAX_QUERY_COUNT));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.INV_NOTIF_SEND_PUSH_NOTIF_PACKAGE_SIZE, "20").getKeyValue());
			processSendInvPushNotificationMessages(inSp, BSConstants.CHANNEL_PUSH, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE, maxCount, packageSize);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	public SP processSendInvPushNotificationMessages(SP inSp, String channel, String queueName, int maxCount, int packageSize) throws KSPException {
		try {
			Session session 			= HibernateUtil.getSession();
			
			StringBuilder queryBuilder 	= new StringBuilder();

			queryBuilder.append("select inl.objid from InvNotificationList as inl, InvNotification as ipn ");
			queryBuilder.append(" where inl.notifStat = :notifStat                                        ");
			queryBuilder.append("   and inl.packageId is null                                             ");
			queryBuilder.append("   and inl.notifChannel =:channel                                        ");
			queryBuilder.append("   and inl.invNotificationOid = ipn.objid                                ");
	
			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("notifStat", KSPConstants.NOTIF_UNSENT);
			query.setParameter("channel", 	InvNotificationChannel.valueOf(channel).getMapValue());
			
			query.setMaxResults(maxCount);

			List<?> packagedList = query.list();
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, queueName, MksServiceEnum.SEND_INVESTOR_PUSH_NOTIFACTION_MESSAGES, InvNotificationList.class, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SEND_INVESTOR_PUSH_NOTIFACTION_MESSAGES, queueName = JMSConstants.WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE)
	public SP sendPushNotificationMessages(SP inSP) throws KSPException {

		List<String> objidList 		= null;
		SP spOut 					= new SP();
		String processPackageOid 	= inSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
		String logPrefix 			= "InvNotificationSenderEngine >> " + " processPackageOid : " + processPackageOid;
		
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(InvNotificationList.class, processPackageOid);

			spOut.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
			spOut.put(PARAM_KEY_ERROR_CODE, 	ErrorConstants.PKG01_errorCode);

			return spOut;
		}

		if (!objidList.isEmpty()) { 
			try {					
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.SEND_INV_BULK_PUSH_NOTIFACTION);
				serviceSP.put(PARAM_KEY_OBJID_LIST, StringUtils.join(objidList, ","));

				SP resultSP = ServiceExecuter.executeInNewTx(serviceSP);
				
				resultSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_UPDATE_INV_NOTIFICATION_LIST);
				resultSP.put(PARAM_KEY_PACKAGE_ID, 		processPackageOid);
				resultSP.put(PARAM_KEY_REFERENCE_NO, 	resultSP.getAsString(PARAM_KEY_OUTGOING_REFERENCE_NO));
				
				ServiceExecuter.executeInNewTx(resultSP);
			}
			catch (KSPException e) {
				updateInvNotifList(objidList, e.getCode(), BSConstants.NOTIF_EXCEPTION);

				spOut.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
				spOut.put(PARAM_KEY_ERROR_CODE, 	e.getCode());
			}
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.SEND_INV_BULK_PUSH_NOTIFACTION)
	public SP sendInvBulkPushNotification(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {			
			Session session 					= HibernateUtil.getSession();
			
			SP bulkMessageSendSP 				= new SP();
			bulkMessageSendSP.setServiceName(MksServiceEnum.SEND_ASYNC_BULK_PUSH_NOTIFACTION);
			
			int index 							= 0;
			String messageContent 				= "";
			List<String> invNotificationLists 	= Arrays.asList(StringUtils.split(spIn.getAsString(PARAM_KEY_OBJID_LIST), ","));
			
			for (String notificationOid : invNotificationLists) {

				InvNotificationList invNotificationList = session.get(InvNotificationList.class, notificationOid);
				messageContent 							= HibernateUtil.clobToString(invNotificationList.getMsgBody());

				bulkMessageSendSP.put(PARAM_KEY_PUSH_NOTIFICATION_LIST, index, PARAM_KEY_MESSAGE_CONTENT, 	messageContent);
				bulkMessageSendSP.put(PARAM_KEY_PUSH_NOTIFICATION_LIST, index, PARAM_KEY_MOBILE_TOKEN, 		invNotificationList.getToNotifAdress());
				
				Investor investor = session.get(Investor.class, invNotificationList.getRegistryNoOid());
				bulkMessageSendSP.put(PARAM_KEY_PUSH_NOTIFICATION_LIST, index, PARAM_KEY_REGISTRY_NO, 	investor.getRegistryNo());

				index++;
			}

			SP sendEmailResponse 	= ServiceExecuter.execute(bulkMessageSendSP);
			String referenceNo 		= sendEmailResponse.getAsString(PARAM_KEY_REFERENCE_NO);

			
			spOut.put(PARAM_KEY_OUTGOING_REFERENCE_NO, referenceNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.SEND_ASYNC_BULK_PUSH_NOTIFACTION)
	public SP sendAsyncBulkPushNotification(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String asyncServiceUrl 			= CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_NOTIFICATION_URL, "https://ulakdev.mkk.com.tr/api/async/pushnotification/investor/send/batch");
			Integer asyncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_PUSH_NOTIF_CONN_TIMEOUT, "10000"));
			Integer asyncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_PUSH_NOTIF_READ_TIMEOUT, "20000"));

			List<HashMap<String, Object>> requestMap 	= generateBulkRequestMapForPushNotification(spIn);
			HashMap<String, Object> responseMap 		= RestClientUtil.callPostMethod(asyncServiceUrl, asyncServiceConnTimeout, asyncServiceReadTimeout, requestMap);

			spOut.put(PARAM_KEY_REFERENCE_NO, (String) responseMap.get(SERVICE_KEY_REFERENCE_NO));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Asenkron Bulk Push Notification gönderilirken hata alindi.", e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	private static List<HashMap<String, Object>> generateBulkRequestMapForPushNotification(SP spIn) throws KSPException {
		
		HashMap<String, Object> paramMap;
		List<HashMap<String, Object>> requestMapList = new ArrayList<>();

		try {
			for (int i = 0; i < spIn.getSize(PARAM_KEY_PUSH_NOTIFICATION_LIST); i++) {
				paramMap = new HashMap<>();

				String mobileToken 	= spIn.getAsString(PARAM_KEY_PUSH_NOTIFICATION_LIST, i, PARAM_KEY_MOBILE_TOKEN);				
				String body 		= spIn.getAsString(PARAM_KEY_PUSH_NOTIFICATION_LIST, i, PARAM_KEY_MESSAGE_CONTENT);
				String registryNo	= spIn.getAsString(PARAM_KEY_PUSH_NOTIFICATION_LIST, i, PARAM_KEY_REGISTRY_NO);
				
				paramMap.put(SERVICE_KEY_BODY,			body);
				paramMap.put(SERVICE_KEY_REGISTRY_NO,	registryNo);
				paramMap.put(SERVICE_KEY_MOBILE_TOKEN, 	mobileToken);
				paramMap.put(SERVICE_KEY_TITLE,			ULAK_BULK_ASYNC_NOTIFICATION_TITLE);

				requestMapList.add(paramMap);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return requestMapList;
	}
}