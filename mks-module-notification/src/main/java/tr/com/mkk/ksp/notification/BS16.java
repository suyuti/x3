package tr.com.mkk.ksp.notification;

import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.MailUtil;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.orm.NotificationAttachment;
import tr.com.mkk.ksp.notification.orm.NotificationList;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class BS16 {
	/**
	 * @serviceName:NOTIFICATION_SEND_MESSAGES Amac: Mesaj gönderimi için yazılmış bir servistir. NotifLists tablosundan PACKAGE_ID ile alınan kayıtları işler Input:SP(PACKAGE_ID)
	 * 
	 * @param inSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_MESSAGES, queueName = "NOTIF_SEND_QUEUE")
	public SP sendMessages(SP inSP) throws KSPException {
		SP spOut = new SP();
		String processPackageOid = inSP.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = "BS16 >> " + " processPackageOid : " + processPackageOid;


		List<String> objidList = null;
		try {
			objidList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(NotificationList.class, processPackageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

			return spOut;
		}

		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_MESSAGE);

		SP updateSP = new SP();

		for (String objid : objidList) {
			MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + objid);
			try {
				tmpSP.put("LIST_OID", objid);
				ServiceExecuter.executeInNewTx(tmpSP);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : " + objid + " id li notifList kaydi hata aldi.", e);

				updateSP.clear();
				updateSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIFLIST_STAT);
				updateSP.put("NOTIF_LIST_OID", objid);
				updateSP.put("NOTIF_STAT", BSConstants.NOTIF_EXCEPTION);
				updateSP.put("NOTIF_REASON", Tools.stackTraceToString(e));
				ServiceExecuter.executeInNewTx(updateSP);

				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);
			}
		}


		return spOut;
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_SEND_MESSAGE <br>
	 * <b>Amac: </b>Mesaj gönderimi için yazılmış bir servistir. Gönderilen kayıtların durumu gönderildi(S) olarak güncellenir. <br>
	 * <b>Spec: </b>BS16 --- <br>
	 * <b>Input: </b>SP(LIST_OID) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>spIn</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_MESSAGE)
	public SP sendMessage(SP spIn) throws KSPException {
		String notificationType = "", destination = "", message = "";
		String listOid = "";
		Session session = null;
		NotificationList notList = null;

		try {

			session = HibernateUtil.getSession();
			listOid = spIn.get("LIST_OID").toString();

			try {
				notList = session.get(NotificationList.class, listOid, LockOptions.UPGRADE.setTimeOut(LockOptions.NO_WAIT));
				MkkLogger.log(MkkLevel.INFO, "BS16 servis NotifList objid: " + listOid + " kayit kilitlendi.");

			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.INFO, "BS16 servis NotifList objid: " + listOid + " kayit kilitleme hatasi.");
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(notList.getSendStartDate()), new MKKDateTime(true))) {
				MkkLogger.log(MkkLevel.INFO, "BS16 servis NotifList objid: " + listOid + " bildirim ileri valorlu gönderilmeyecek.");
				return spIn;
			}

			notificationType = notList.getToNotifType();
			destination = notList.getToNotifAdress();
			message = HibernateUtil.clobToString(notList.getNotifBody());

			if (notificationType.equals(BSConstants.SONIC_MESAJ)) {
				sendSonicMessage(destination, message, notList.getNotifListRefNo().toString(), notList.getNotification().getMsgFunctionOid(), BSConstants.MKKUSER, KSPConstants.TAKASBANK_CODE,
						KSPConstants.MKK_CODE);

			}
			else if (notificationType.equals(BSConstants.EMAIL)) {
				sendEmailMessage(notList, destination, message, notList.getNotifSubject());

			}
			else if (notificationType.equals(BSConstants.ENTEGRASYON)) {
				sendIntegrationMessage(destination, message, notList.getNotifListRefNo().toString());

			}
			else if (notificationType.equals(BSConstants.ACL_KANAL)) {
				sendIntegrationMessage(destination, message, notList.getNotifListRefNo().toString());

			}
			else if (notificationType.equals(BSConstants.SWIFT_KANAL)) {
				sendSwiftMessage(destination, message, notList);

			}
			else if (notificationType.equals(BSConstants.EMKT_KANAL)) {// SERVIS
				ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.OI_SEND_EMKT_MESSAGE).put("DESTINATION", destination).put("MESSAGE", message).put("NOTIFLIST_REFNO",
						notList.getNotifListRefNo().toString()));

			}
			else if (notificationType.equals(BSConstants.BISTECH_KANAL)) {
				sendBistechMessage(destination, message, notList.getNotifListRefNo().toString());
			}
			else if (notificationType.equals(BSConstants.KAP_KANAL)) {
				sendKapMessage(destination, message, notList.getNotifListRefNo().toString());
			}			
			else {
				throw new KSPException(ErrorConstants.BS028_errorCode, "Bildirim kanalı eşleşmedi.");
			}

			MkkLogger.log(MkkLevel.INFO, "NotifSender NotifList objid: " + listOid + " kayit gönderildi. NOTIF_STAT: 'S' ");

			notList.setNotifStat(BSConstants.NOTIF_SENT);
			notList.setSendTime(new MKKDateTime().getDateTime());
			session.update(notList);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	private static void sendSwiftMessage(String destination, String message, NotificationList notList) throws KSPException {

		try {
			MkkLogger.log(MkkLevel.INFO, "Swift icin MKK SENDER REFERENCE : " + notList.getNotifListRefNo().toString() + " TABLO:" + destination + " aktariliyor.");
			SP notifSP = new SP();
			try {
				if (notList.getAdditionalServiceParam() != null)
					notifSP.convertXmlToSP(HibernateUtil.clobToString(notList.getAdditionalServiceParam()));
				else
					notifSP.convertXmlToSP(HibernateUtil.clobToString(notList.getNotification().getServiceParam()));
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			notifSP.put("NOTIF_LIST_OID", notList.getObjid());
			notifSP.put("MSG_BODY_MX", message);
			notifSP.setServiceName(MksServiceEnum.SWIFT_PROCESS_MESSAGE_FOR_OUTSERVICE);
			ServiceExecuter.execute(notifSP);

			MkkLogger.log(MkkLevel.INFO, "Swift icin MKK SENDER REFERENCE : " + notList.getNotifListRefNo().toString() + " TABLO :" + destination + " aktarildi.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
	
	private static void sendKapMessage(String destination, String message, String notListRefno) throws KSPException {

		try {
			HttpUtil httpUtil = new HttpUtil();
			long currentTime = System.currentTimeMillis();			
			int connTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KAP, "36000").getKeyValue());
			int readTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.READ_TIME_OUT_FOR_KAP, "36000").getKeyValue());

			String responseMessage = httpUtil.postStringMessage(destination, message, "", "", connTimeOut, readTimeOut);
			
			long endTime = System.currentTimeMillis() - currentTime;
			if (endTime > 10000) {
				MkkLogger.log(MkkLevel.INFO, "Notification KAP message " + notListRefno + " KAP RESPONSE [" + responseMessage + "] elapsed time: " + (endTime));
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Notification KAP message " + notListRefno + " elapsed time: " + (endTime));
			}
			
			handleIntegrationResponseMessage(responseMessage);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void sendIntegrationMessage(String destination, String message, String notListRefno) throws KSPException {

		try {
			HttpUtil httpUtil = new HttpUtil();

			long currentTime = System.currentTimeMillis();
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_BS16, "36000").getKeyValue());
			String responseMessage = httpUtil.postStringMessage(destination, message, "", "", timeOut);
			long endTime = System.currentTimeMillis() - currentTime;
			if (endTime > 10000) {
				MkkLogger.log(MkkLevel.INFO, "ONLINE_INTEGRATION " + notListRefno + " DP RESPONSE [" + responseMessage + "] elapsed time: " + (endTime));
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "ONLINE_INTEGRATION " + notListRefno + " elapsed time: " + (endTime));
			}
			
			handleIntegrationResponseMessage(responseMessage);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void handleIntegrationResponseMessage(String responseMessage) throws KSPException {
		String result = "";
		String resultDesc = "";

		String regexResponseCode = "<.*:?responseCode>(.*)</.*:?responseCode>";
		String regexResponseDesc = "<.*:?responseDesc>(.*)</.*:?responseDesc>";

		Pattern patternResponse = Pattern.compile(regexResponseCode);
		Matcher matcherResponse = patternResponse.matcher(responseMessage);

		if (matcherResponse.find()) {

			result = matcherResponse.group(1);

			patternResponse = Pattern.compile(regexResponseDesc);
			matcherResponse = patternResponse.matcher(responseMessage);
			if (matcherResponse.find())
				resultDesc = matcherResponse.group(1);

			if (!StringUtils.equals(ErrorConstants._0000_errorCode, result)) {
				MkkLogger.log(MkkLevel.WARN, null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
				throw new KSPException(ErrorConstants.SYS0_errorCode,
						null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
			}

		}
		else {
			String regexResultErrorCode = "<.*:?resultErrorCode>(.*)</.*:?resultErrorCode>";
			String regexResultDetail = "<.*:?resultDetail>(.*)</.*:?resultDetail>";

			Pattern patternResult = Pattern.compile(regexResultErrorCode);
			Matcher matcherResult = patternResult.matcher(responseMessage);

			if (matcherResult.find()) {

				result = matcherResult.group(1);

				patternResult = Pattern.compile(regexResultDetail);
				matcherResult = patternResult.matcher(responseMessage);
				if (matcherResult.find())
					resultDesc = matcherResult.group(1);

				if (!StringUtils.equals("1", result)) {
					MkkLogger.log(MkkLevel.WARN, null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
					throw new KSPException(ErrorConstants.SYS0_errorCode,
							null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
				}
			}
			else {

				String regexResultSystemErrorCode = "<.*:?SYSTEM_ERROR_CODE>(.*)</.*:?SYSTEM_ERROR_CODE>";
				String regexResultSystemErrorDetail = "<.*:?SYSTEM_ERROR_MESSAGE>(.*)</.*:?SYSTEM_ERROR_MESSAGE>";

				Pattern patternResultSystemErrCode = Pattern.compile(regexResultSystemErrorCode);
				Matcher matcherResultSystemErrCode = patternResultSystemErrCode.matcher(responseMessage);

				if (matcherResultSystemErrCode.find()) {

					result = matcherResultSystemErrCode.group(1);

					patternResultSystemErrCode = Pattern.compile(regexResultSystemErrorDetail);
					matcherResultSystemErrCode = patternResultSystemErrCode.matcher(responseMessage);
					if (matcherResultSystemErrCode.find())
						resultDesc = matcherResultSystemErrCode.group(1);

					MkkLogger.log(MkkLevel.WARN, null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
					throw new KSPException(ErrorConstants.SYS0_errorCode,
							null != result ? "Response : [" + result + "] [" + resultDesc + "]" : responseMessage);
				}

			}
		}
	}

	@SuppressWarnings("unchecked")
	private static void sendEmailMessage(NotificationList notifList, String destination, String message, String notListSubject) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String ambientInfo = CacheUtil.getGeneralParamByKeyCode("AMBIENT_INFORMATION", "").getKeyValue();
			if (StringUtils.isNotEmpty(ambientInfo)) {
				message = ambientInfo + "\n \n \n" + message;
				notListSubject = ambientInfo + " " + notListSubject;
			}
			

			MailUtil smtpMailSender = new MailUtil();
			StringTokenizer strT = new StringTokenizer(destination, KSPConstants.ADDRESS_EMAIL_SEPARATOR);
			String[] emailList = new String[strT.countTokens()];

			int cnt = 0;
			while (strT.hasMoreElements())
				emailList[cnt++] = strT.nextToken();

			Query<String> query = HibernateUtil.getSession()
			        .createQuery("select nt.rendererType from NotificationRule nr, NotificationTemplate nt where nt.objid = nr.templateOid and nr.objid = :notifRuleOid");
			query.setParameter("notifRuleOid", notifList.getNotifRuleOid());
			TemplateRendererType rendererType = TemplateRendererType.getTemplateRendererTypeByRendererType(query.list().get(0));
			
			Query<NotificationAttachment> queryNotificationAttachment = session.createQuery("select attachment from NotificationAttachment attachment where attachment.notificationOid = :notifOid");
			queryNotificationAttachment.setParameter("notifOid", notifList.getNotification().getObjid());
			List<NotificationAttachment> attachmentList = queryNotificationAttachment.list();

			int attachmentListSize = attachmentList.size();
			if (attachmentListSize > 0) {
				SP attachFileSP = new SP();
				for (int i = 0; i < attachmentListSize; i++) {
					NotificationAttachment notifAttachment = attachmentList.get(i);
					if (notifAttachment.getNotifRuleOid() == null || StringUtils.equals(notifAttachment.getNotifRuleOid(), notifList.getNotifRuleOid())) {
						attachFileSP.put("ATTACHMENT_LIST", i, "FILE_NAME", notifAttachment.getFilename());
						attachFileSP.put("ATTACHMENT_LIST", i, "FILE_CONTENT", Base64Util.getBase64Encoder(notifAttachment.getAttachment().getBytes(1, Math.toIntExact(notifAttachment.getAttachment().length()))));
					}

					HibernateUtil.evict(notifAttachment);
				}

				smtpMailSender.postMail(emailList, notListSubject, message, attachFileSP, rendererType);
			}
			else {
				smtpMailSender.postMail(emailList, notListSubject, message, rendererType);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void sendSonicMessage(String destination, String message, String notListRefno, String msgFunctionOid, String user, String receiverMbr, String senderMbr) throws Exception {

		String type = null, purpose = null;
		HashMap<String, String> rootMsgMap = XmlUtil.getAllContentValueByXpath(message, null, BSConstants.XPATH_TVS_NOTIF_ROOT_MSG);
		if (StringUtils.isNotBlank(rootMsgMap.get(BSConstants.TVS_NOTIF_ROOT_MSG_FIELD_TYPE)))
			type = rootMsgMap.get(BSConstants.TVS_NOTIF_ROOT_MSG_FIELD_TYPE);

		if (StringUtils.isNotBlank(rootMsgMap.get(BSConstants.TVS_NOTIF_ROOT_MSG_FIELD_FUNCTION)))
			purpose = rootMsgMap.get(BSConstants.TVS_NOTIF_ROOT_MSG_FIELD_FUNCTION);

		if (type == null && purpose == null) {
			MsgFunction msgFunc = MsgFunctionUtil.getMsgFunctionByOid(msgFunctionOid);
			type = msgFunc.getMsgType().getMsgType();
			purpose = msgFunc.getMsgFunction();
		}

		Properties sonicMessageProp = new Properties();
		sonicMessageProp.put("SENDER_REFERENCE", notListRefno);
		sonicMessageProp.put("TYPE", type == null ? "" : type);
		sonicMessageProp.put("PURPOSE", purpose);
		sonicMessageProp.put("USER", user);
		sonicMessageProp.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		sonicMessageProp.put("RECEIVER_MEMBER", receiverMbr);
		sonicMessageProp.put("SENDER_MEMBER", senderMbr);

		JmsUtil.sendMessageToQueue(destination, message, sonicMessageProp);
	}

	private static void sendBistechMessage(String destination, String message, String notListRefno) throws Exception {

		JmsUtil.sendBistechMessageToQueue(destination, message);

	}
}