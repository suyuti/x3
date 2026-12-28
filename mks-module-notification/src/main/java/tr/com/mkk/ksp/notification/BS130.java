package tr.com.mkk.ksp.notification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationChannel;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationPeriod;
import tr.com.mkk.ksp.notification.orm.InvNotifOperation;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;
import tr.com.mkk.ksp.notification.orm.InvNotification;
import tr.com.mkk.ksp.notification.orm.InvNotificationChoice;
import tr.com.mkk.ksp.notification.orm.InvNotificationList;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class BS130 {

	@MksService(serviceName = MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS, queueName = JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE)
	public SP matchNotifications(SP spIn) throws KSPException {
		String inoOid = null;
		SP sp = new SP();
		SP inoSP = new SP();
		SP outSP = new SP();

		try {
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
			String logPrefix = "BS130 >> " + " packageOid : " + packageOid;


			List<?> invNotifOperationList = null;
			try {
				invNotifOperationList = (List<?>) PackageUtil.getPackageContent(packageOid);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(InvNotifOperation.class, packageOid);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			for (int i = 0; i < invNotifOperationList.size(); i++) {
				sp.clear();
				inoOid = invNotifOperationList.get(i).toString();
				try {
					MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + inoOid);

					sp.put("INO_OID", inoOid);
					sp.setServiceName(MksServiceEnum.NOTIFICATION_MATCH_INV_NOTIFICATION);
					ServiceExecuter.executeInNewTx(sp);
				}
				catch (KSPException e) {
					try {

						inoSP.put("INO_OID", inoOid);
						inoSP.put("INV_NOTIF_STAT", BSConstants.STAT_HATALI);
						inoSP.put("INV_NOTIF_ERROR_DESC", e.getMessage());
						inoSP.put("PACKAGE_ID", packageOid);
						inoSP.setServiceName(MksServiceEnum.BS_UPDATE_INV_NOTIF_OPERATION_STAT);
						ServiceExecuter.executeInNewTx(inoSP);

						outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);

						MkkLogger.log(MkkLevel.INFO, logPrefix + " : " + inoOid + " id li kayit hata aldi.", e);
					}
					catch (Exception e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
					}
				}
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN,
					"NOTIF_INV_PREP_QUEUE kuyruguna iletilen paket PACKAGE_ID: " + spIn.getAsString("PROCESS_PACKAGE_OID") + " hata aldi", e);
			inoSP.clear();
			inoSP.put("PACKAGE_ID", spIn.getAsString("PROCESS_PACKAGE_OID"));
			inoSP.put("INV_NOTIF_STAT", BSConstants.NOTIF_EXCEPTION);
			inoSP.put("INV_NOTIF_ERROR_DESC", e.getMessage());
			inoSP.put("USE_INO", "1");
			inoSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_BY_PACKAGE_ID);
			ServiceExecuter.executeInNewTx(inoSP);
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MATCH_INV_NOTIFICATION)
	public SP matchInvNotification(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String inoOid = null;

		boolean isNotifListCreated = false;

		try {
			session = HibernateUtil.getSession();

			inoOid = spIn.getAsString("INO_OID");

			InvNotifOperation ino;
			InvNotification invNotif;

			MkkLogger.log(MkkLevel.INFO, "InvNotifOperation oid : " + inoOid + " kaydini hazirlamaya basladi.");

			ino = session.get(InvNotifOperation.class, inoOid);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ino);
				session.refresh(ino);
			}
			catch (Exception e1) {
				MkkLogger.log(MkkLevel.INFO, "InvNotifOperation oid : " + inoOid + " kilitlenememistir.");

				if (spIn.existsAndNotEmpty("M080_RETRY") && spIn.getAsString("M080_RETRY").equals(inoOid)) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				else {
					spIn.put("M080_RETRY", inoOid);
					Thread.sleep(Long.parseLong(CacheUtil.getGeneralParamValue("BS130_M080_WAIT_TIMEOUT", "3000")));
					ServiceExecuter.execute(spIn);
				}
			}

			Query<?> query = session.createQuery("select iNotif from InvNotification iNotif where iNotif.objid = :objid");
			query.setParameter("objid", ino.getInvNotificationOid());
			invNotif = (InvNotification) query.list().get(0);

			SP spIns = new SP().convertXmlToSP(HibernateUtil.clobToString(invNotif.getServiceParam()));

			spIns.put("SMS_START_DATE", "");
			spIns.put("SMS_END_DATE", "");
			spIns.put("INTERACTIVE_ID", "");
			spIns.put("INV_NOTIF_OPERATION_OID", ino.getObjid());

			if (ino.getEcasType().equals(BSConstants.ECAS1_TYPE) || ino.getEcasType().equals(BSConstants.ECAS2_TYPE)) {
				String instCodeOid = "";
				if (spIns.existsAndNotBlank(("MKK_INST_CODE")))
					instCodeOid = BSUtil.findInstructionCodeOid(spIns.getAsString("MKK_INST_CODE"));
				else if (spIns.existsAndNotBlank(("MKK_INST_CODE_OID")))
					instCodeOid = spIns.getAsString("MKK_INST_CODE_OID");
				else {
					instCodeOid = invNotif.getInstCodeOid();
				}

				InvNotifRule invNotifRule = BSUtil.getInvNotifRule(instCodeOid);

				SP collectInfoSP = new SP(spIns);
				collectInfoSP.setServiceName(MksServiceEnum.PREP_INV_NOTIF_INFO_COLLECT_SERVICE);
				spIns.putAll(ServiceExecuter.execute(collectInfoSP));

				if (StringUtils.isNotBlank(invNotifRule.getInfoCollectServiceName())) {
					collectInfoSP = new SP(spIns);
					collectInfoSP.setServiceName(MksServiceEnum.valueOf(invNotifRule.getInfoCollectServiceName()));
					spIns.putAll(ServiceExecuter.execute(collectInfoSP));
				}

				spIns.put("INV_NOTIFICATION_COHICE_OID", ino.getInvNotificationChoice().getObjid());
				spIns.put("INV_NOTIF_RULE_OID", invNotifRule.getObjid());

				isNotifListCreated = prepareInvNotificationList(spIns);

				// Update notif Operation Status
				updateInvNotifOperation(inoOid, isNotifListCreated);
			}
			else if (ino.getEcasType().equals(BSConstants.ECAS_TYPE_KAP)) {
				prepareInvNotificationListForKAP(spIns);
			}

			MkkLogger.log(MkkLevel.INFO, "InvNotifOperation oid : " + inoOid + " kaydini hazirlama bitti.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static boolean prepareInvNotificationList(SP spIns) throws KSPException {
		Session session = null;
		boolean check = false;
		String destination = "";
		String validGsm = "";

		BigDecimal instPrice;

		InvNotifOperation invNotifOperation;
		InvNotificationChoice invNotificationChoice;

		try {

			instPrice = spIns.get("MKK_INST_TRANSFER_AMOUNT").toBigDecimal();

			session = HibernateUtil.getSession();

			invNotifOperation = session.get(InvNotifOperation.class, spIns.getAsString("INV_NOTIF_OPERATION_OID"));
			invNotificationChoice = invNotifOperation.getInvNotificationChoice();

			InvNotifRule invNotifRule = CacheHelper.getCacheByOid(spIns.getAsString("INV_NOTIF_RULE_OID"), InvNotifRule.class);

			String logPrefix = "InvNotifOperation oid : " + invNotifOperation.getObjid() + " Sicil oid : " + invNotificationChoice.getRegistryNoOid()
					+ "InvNotificationChoice oid : " + invNotificationChoice.getObjid() + "  Type : " + invNotificationChoice.getEcasType() + " icin inv_notification_list kaydı hazırlanıyor.";

			MkkLogger.log(MkkLevel.INFO, logPrefix);

			if (invNotificationChoice.getLimit().compareTo(instPrice) != 1) {

				String registryNoOid = invNotificationChoice.getRegistryNoOid();

				SP invSp = BSUtil.getAddressOfInvestor(registryNoOid, KSPConstants.ADRES_WEB);

				String periodCode = InvNotificationPeriod.getByMapValue(invNotificationChoice.getPeriod()).toString();

				String notifChannel = InvNotificationChannel.getByMapValue(invNotificationChoice.getChannel()).toString();
				spIns.put("NOTIF_CHANNEL", notifChannel);
				spIns.put("GREETING_MESSAGE", BSUtil.getInvestorGreetingMessage(registryNoOid).getAsString("GREETING_MESSAGE"));
				spIns.put("PERIOD_CODE", periodCode);
				spIns.put("SEND_RCV", invNotificationChoice.getFromToFlag());

				MkkLogger.log(MkkLevel.INFO, logPrefix + " Period : " + periodCode + " Karsilama Mesaji : " + spIns.getAsString("GREETING_MESSAGE"));

				if (notifChannel.equals(BSConstants.CHANNEL_EMAIL)) {
					if (invSp.existsAndNotBlank("EMAIL1"))
						destination = invSp.getAsString("EMAIL1");
					else
						throw new KSPException(ErrorConstants.WS014_errorCode, "Email bilgisi boş olmamalıdır.");
					spIns.put("ORIGINATOR", BSConstants.BS30_EMAIL_FROM);
					spIns.put("GATEWAY", "EMAIL");
					spIns.put("DESTINATION", destination);
				}
				else if (notifChannel.equals(BSConstants.CHANNEL_SMS)) {
					if (invSp.existsAndNotBlank("MOBILE"))
						destination = invSp.getAsString("MOBILE");
					else
						throw new KSPException(ErrorConstants.WS015_errorCode, "Cep tel bilgisi boş olmamalıdır.");
					validGsm = BSUtil.gsmControlAndFormat(destination);
					spIns.put("ORIGINATOR", KSPConstants.MKK_CODE);
					spIns.put("DESTINATION", validGsm);
					if (!validGsm.equals("F"))
						destination = validGsm;
				}else if (notifChannel.equals(BSConstants.CHANNEL_PUSH)) {
					if (invSp.existsAndNotBlank("MOBILE_TOKEN"))
						destination = invSp.getAsString("MOBILE_TOKEN");
					else
						throw new KSPException(ErrorConstants.WS017_errorCode, "Mobile Token Bilgisi boş olmamalıdır.");
					
					spIns.put("ORIGINATOR", KSPConstants.MKK_CODE);
					spIns.put("DESTINATION", destination);
				}

				String templateOid = invNotifRule.getNotifTemplateOid();
				NotificationSimpleTemplate nt = CacheHelper.getCacheByOid(templateOid, NotificationTemplate.class, NotificationSimpleTemplate.class);

				if (nt == null || StringUtils.isBlank(nt.getTemplate()))
					ExceptionHandler.throwException(new Exception("NOTIFICATION_TEMPLATE_OID: " + templateOid + " cache uzerinden okunamadi!."));

				spIns.put("TEMP_PARAM_FROM_TO_FLAG", invNotificationChoice.getFromToFlag());
				spIns.put("TEMP_PARAM_CHANNEL", invNotifOperation.getChannel());
				spIns.put("TEMP_PARAM_ECAS_TYPE", invNotifOperation.getEcasType());
				spIns.put("TEMP_PARAM_FROM_TO_FLAG", invNotificationChoice.getFromToFlag());
				spIns.put("TEMP_PARAM_LANGUAGE", invNotificationChoice.getLanguage());
				spIns.put("TEMP_PARAM_LIMIT", invNotificationChoice.getLimit());
				spIns.put("TEMP_PARAM_PERIOD", invNotificationChoice.getPeriod());
				spIns.put("TEMP_PARAM_ECAS2_RCV_FLAG", invNotifRule.getEcas2RcvFlag());
				spIns.put("TEMP_PARAM_INSTANT_FLAG", invNotifRule.getInstantFlag());

				InvNotification invNotification = session.get(InvNotification.class, invNotifOperation.getInvNotificationOid());
				invNotification.setServiceParam(spIns.convertSPToXml());
				session.update(invNotification);
				session.flush();

				String message = spIns.fillTemplate(nt);

				BSUtil.createInvNotificationList(invNotifOperation, registryNoOid, destination, message, invNotificationChoice);

				check = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return check;
	}

	private static void prepareInvNotificationListForKAP(SP spIn) throws KSPException {
		String invNotifOperationOid = "";
		try {
			Session session = HibernateUtil.getSession();

			invNotifOperationOid = spIn.getAsString("INV_NOTIF_OPERATION_OID");

			InvNotifOperation invNotifOperation = session.get(InvNotifOperation.class, invNotifOperationOid);

			String logPrefix = "prepareInvNotificationListForKAP [ " + invNotifOperationOid + " ] >> ";


			String corpAclOid = invNotifOperation.getCorpAclOid();

			NotificationSimpleTemplate notificationTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.TEMPLATE_PORTAL_KAP_INV_NOTIF);
			if (notificationTemplate == null || StringUtils.isBlank(notificationTemplate.getTemplate()))
				ExceptionHandler.throwException(new Exception("NotificationTemplateCode : " + KSPConstants.TEMPLATE_PORTAL_KAP_INV_NOTIF + " cache uzerinden okunamadi!."));

			// Prepare message content
			String messageBody = spIn.fillTemplate(notificationTemplate);

			// Get Investor notification choice list for corpAclOid
			List<InvNotificationChoice> notifChoiceList = BSUtil.getNotifChoiceByCorpAclOid(corpAclOid);
			if (notifChoiceList == null || notifChoiceList.size() == 0)
				throw new KSPException(ErrorConstants.BS038_errorCode, "Yatırımcı bildirim tercihi bulunmamaktadır");

			String notifSubject = KSPConstants.NOTIF_SUBJECT_KAP_YATIRIMCI_BILDIRIM;

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_LIST_FOR_KAP);
			serviceSP.put("MESSAGE_BODY", messageBody);
			serviceSP.put("NOTIF_SUBJECT", notifSubject);
			serviceSP.put("NOTIF_OPERATION_OID", invNotifOperationOid);

			String recordInfo = "";
			StringBuilder errorBuilder = new StringBuilder();
			int errorCount = 0;
			for (InvNotificationChoice invNotificationChoice : notifChoiceList) {
				try {
					recordInfo = "InvestorOid [ " + invNotificationChoice.getRegistryNoOid() + " ] channel [ " + invNotificationChoice.getChannel() + " ]";
					serviceSP.put("NOTIF_CHOICE_OID", invNotificationChoice.getObjid());
					ServiceExecuter.execute(serviceSP);

				}
				catch (Exception e) {
					errorBuilder.append("\n");
					errorBuilder.append(recordInfo);
					errorBuilder.append(" - ");
					errorBuilder.append(e.getMessage());
					errorCount++;
					MkkLogger.log(MkkLevel.INFO, logPrefix + recordInfo + " >> error occured while preparing inv_notification_list record. Error : " + e.getMessage());
				}
			}

			if (errorBuilder.length() > 0) {
				String errorContent = "Hata alan yatırımcı bildirimleri >> ";
				errorContent += errorBuilder.toString();
				if (errorContent.length() > 4000)
					errorContent = errorContent.substring(0, 3999);

				// Update to ADDRESS NOT FOUND
				updateInvNotifOperation(invNotifOperationOid, BSConstants.STAT_ADRES_BULUNAMADI, errorCount + " adet hatalı islem var", errorContent);
			}
			else {
				// Update to OK
				updateInvNotifOperation(invNotifOperationOid, BSConstants.INVNOTIF_MSG_OKEY, "", "");
			}
		}
		catch (Exception e) {
			// Update to ERROR
			updateInvNotifOperation(invNotifOperationOid, BSConstants.STAT_HATALI, "", e.getMessage());
		}
	}

	private static void updateInvNotifOperation(String notifOperationOid, boolean isNotifListCreated) throws KSPException {
		SP invNotifOperationSP = new SP();
		invNotifOperationSP.setServiceName(MksServiceEnum.BS_UPDATE_INV_NOTIF_OPERATION_STAT);
		invNotifOperationSP.put("INO_OID", notifOperationOid);

		if (isNotifListCreated) {
			invNotifOperationSP.put("INV_NOTIF_STAT", BSConstants.INVNOTIF_MSG_OKEY);
		}
		else {
			invNotifOperationSP.put("INV_NOTIF_STAT", BSConstants.INVNOTIF_LIST_KAYIT_ATAMADI);
			invNotifOperationSP.put("INV_NOTIF_REASON", new KSPException(ErrorConstants.BS014_errorCode).getMessage());
		}

		ServiceExecuter.execute(invNotifOperationSP);
	}

	@MksService(serviceName = MksServiceEnum.INVESTOR_NOTIF_GET_EXTRA_REGISTRY_FOR_RTSAT)
	public SP getExtraPlInvestorsForRTSAT(SP spIns) throws KSPException {
		SP spOut = new SP();
		try {

			// RTSAT talimatları için rehine gönderene bakılır
			if (spIns.getAsString("MKK_INST_CODE").equals(KSPConstants.REHIN_TEMINAT_SATIS) &&
					spIns.getAsString("MKK_INST_FROM_MBR_SUB_ACC").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {

				SP senderAccounts = BSUtil.getColleteralAccounts(spIns.getAsString("MKK_INST_MSG_ID_OID"), spIns.getAsString("MKK_INST_MSG_SEQ"));
				for (int i = 0; i < senderAccounts.getSize("LIST"); i++) {

					MkkLogger.log(MkkLevel.INFO,
							" RTSAT islemi Uye: "
									+ senderAccounts.getAsString("LIST", i, "MBR_ID_OID") + " Hesap: "
									+ senderAccounts.getAsString("LIST", i, "CSD_ID_OID") + " RcvHesap: "
									+ senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));

					SP memberSP = BSUtil.getMember(senderAccounts.getAsString("LIST", i, "MBR_ID_OID"), "");
					spIns.put("MKK_PL_OWNER_MBR_CODE", memberSP.getAsString("MBR_ID"));
					spIns.put("MKK_PL_OWNER_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
					spIns.put("MKK_PL_OWNER_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
					spIns.put("MKK_PL_OWNER_MBR_OID", senderAccounts.getAsString("LIST", i, "MBR_ID_OID"));

					SP accSP = BSUtil.getMbrAccFromAccOid(senderAccounts.getAsString("LIST", i, "CSD_ID_OID"));
					spIns.put("MKK_PL_OWNER_MBR_ACC", accSP.getAsString("ACC_NO"));
					spIns.put("MKK_PL_OWNER_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
					spIns.put("MKK_PL_OWNER_MBR_ACC_OID", senderAccounts.getAsString("LIST", i, "CSD_ID_OID"));

					accSP.clear();
					memberSP.clear();
					accSP = BSUtil.getMbrAccFromAccOid(senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));
					memberSP = BSUtil.getMember(accSP.getAsString("MBR_ID_OID"), "");

					spIns.put("MKK_PL_RECEIVER_MBR_CODE", memberSP.getAsString("MBR_ID"));
					spIns.put("MKK_PL_RECEIVER_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
					spIns.put("MKK_PL_RECEIVER_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
					spIns.put("MKK_PL_RECEIVER_MBR_OID", accSP.getAsString("MBR_ID_OID"));

					spIns.put("MKK_PL_RECEIVER_ACC_TITLE", accSP.getAsString("TITLE"));
					spIns.put("MKK_PL_RECEIVER_ACC", accSP.getAsString("ACC_NO"));
					spIns.put("MKK_PL_RECEIVER_MBR_ACC_OID", senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));
				}

				MkkLogger.log(MkkLevel.INFO,
						"RTSAT islemi Althesap: " + spIns.getAsString("MKK_INST_FROM_MBR_SUB_ACC")
								+ " Sender Hesap: " + spIns.getAsString("MKK_PL_OWNER_MBR_ACC_OID") + " RcvHesap: "
								+ spIns.getAsString("MKK_PL_RECEIVER_MBR_ACC_OID"));

				ArrayList<String> plSenders = BSUtil
						.getInvestorsByMbrAccOid(spIns.getAsString("MKK_INST_FROM_MBR_SUB_ACC").equals(KSPConstants.REHIN_VERILEN_KIYMETLER)
								? spIns.getAsString("MKK_PL_RECEIVER_MBR_ACC_OID")
								: spIns.getAsString("MKK_PL_OWNER_MBR_ACC_OID"));

				for (int j = 0; j < plSenders.size(); j++) {
					spOut.put("LIST", j, "REGISTRY_NO_OID", (String) plSenders.get(j));
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INVESTOR_NOTIF_EXTRA_INFO_FOR_RTSAT)
	public SP getExtraInfoForRTSAT(SP spIns) throws KSPException {
		try {

			// RTSAT talimatları için rehine gönderene bakılır
			if (spIns.getAsString("MKK_INST_CODE").equals(KSPConstants.REHIN_TEMINAT_SATIS) &&
					spIns.getAsString("MKK_INST_FROM_MBR_SUB_ACC").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {

				SP senderAccounts = BSUtil.getColleteralAccounts(spIns.getAsString("MKK_INST_MSG_ID_OID"), spIns.getAsString("MKK_INST_MSG_SEQ"));
				for (int i = 0; i < senderAccounts.getSize("LIST"); i++) {

					MkkLogger.log(MkkLevel.INFO,
							" RTSAT islemi Uye: "
									+ senderAccounts.getAsString("LIST", i, "MBR_ID_OID") + " Hesap: "
									+ senderAccounts.getAsString("LIST", i, "CSD_ID_OID") + " RcvHesap: "
									+ senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));

					SP memberSP = BSUtil.getMember(senderAccounts.getAsString("LIST", i, "MBR_ID_OID"), "");
					spIns.put("MKK_PL_OWNER_MBR_CODE", memberSP.getAsString("MBR_ID"));
					spIns.put("MKK_PL_OWNER_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
					spIns.put("MKK_PL_OWNER_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
					spIns.put("MKK_PL_OWNER_MBR_OID", senderAccounts.getAsString("LIST", i, "MBR_ID_OID"));

					SP accSP = BSUtil.getMbrAccFromAccOid(senderAccounts.getAsString("LIST", i, "CSD_ID_OID"));
					spIns.put("MKK_PL_OWNER_MBR_ACC", accSP.getAsString("ACC_NO"));
					spIns.put("MKK_PL_OWNER_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
					spIns.put("MKK_PL_OWNER_MBR_ACC_OID", senderAccounts.getAsString("LIST", i, "CSD_ID_OID"));

					accSP.clear();
					memberSP.clear();
					accSP = BSUtil.getMbrAccFromAccOid(senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));
					memberSP = BSUtil.getMember(accSP.getAsString("MBR_ID_OID"), "");

					spIns.put("MKK_PL_RECEIVER_MBR_CODE", memberSP.getAsString("MBR_ID"));
					spIns.put("MKK_PL_RECEIVER_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
					spIns.put("MKK_PL_RECEIVER_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
					spIns.put("MKK_PL_RECEIVER_MBR_OID", accSP.getAsString("MBR_ID_OID"));

					spIns.put("MKK_PL_RECEIVER_ACC_TITLE", accSP.getAsString("TITLE"));
					spIns.put("MKK_PL_RECEIVER_ACC", accSP.getAsString("ACC_NO"));
					spIns.put("MKK_PL_RECEIVER_MBR_ACC_OID", senderAccounts.getAsString("LIST", i, "PL_CSD_ID_OID"));
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIns;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_LIST_FOR_KAP)
	public SP createInvNotificationListForKAP(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotifOperation notifOperation = session.get(InvNotifOperation.class, spIn.getAsString("NOTIF_OPERATION_OID"));
			InvNotificationChoice invNotificationChoice = session.get(InvNotificationChoice.class, spIn.getAsString("NOTIF_CHOICE_OID"));

			String destination = "";
			String messageBody = spIn.getAsString("MESSAGE_BODY");
			String notifSubject = spIn.getAsString("NOTIF_SUBJECT");

			if (InvNotificationChannel.EMAIL.getMapValue().equals(invNotificationChoice.getChannel())) {
				destination = BSUtil.getEmailOfInvestor(invNotificationChoice.getRegistryNoOid());

				spIn.put("GATEWAY", "EMAIL");
				spIn.put("DESTINATION", destination);
				spIn.put("ORIGINATOR", BSConstants.BS30_EMAIL_FROM);
			}
			else if (InvNotificationChannel.SMS.getMapValue().equals(invNotificationChoice.getChannel())) {
				destination = BSUtil.getMobileOfInvestor(invNotificationChoice.getRegistryNoOid());

				String validMobileNumber = BSUtil.gsmControlAndFormat(destination);
				if (!validMobileNumber.equals("F"))
					destination = validMobileNumber;

				spIn.put("GATEWAY", "SMS");
				spIn.put("DESTINATION", destination);
				spIn.put("ORIGINATOR", KSPConstants.MKK_CODE);
			}

			InvNotificationList invNotificationList = new InvNotificationList();
			invNotificationList.setInvNotificationOid(notifOperation.getInvNotificationOid());
			invNotificationList.setInvNotifOperation(notifOperation);
			invNotificationList.setInvNotificationChoice(invNotificationChoice);
			invNotificationList.setNotifChannel(invNotificationChoice.getChannel());
			invNotificationList.setRegistryNoOid(invNotificationChoice.getRegistryNoOid());
			invNotificationList.setToNotifAdress(destination);
			invNotificationList.setMsgBody(HibernateUtil.stringToClob(messageBody));
			invNotificationList.setNotifSubject(notifSubject);
			invNotificationList.setSendStartDate(new MKKDateTime(true).toDateString());
			invNotificationList.setSendStartTime(new MKKDateTime(false).toTimeString());
			invNotificationList.setNotifStat(KSPConstants.NOTIF_UNSENT);
			invNotificationList.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(invNotificationList);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void updateInvNotifOperation(String notifOperationOid, String notifStat, String notifReason, String errorDesc) throws KSPException {
		SP invNotifOperationSP = new SP();
		invNotifOperationSP.put("INO_OID", notifOperationOid);
		invNotifOperationSP.put("INV_NOTIF_STAT", notifStat);
		invNotifOperationSP.put("INV_NOTIF_REASON", notifReason);
		invNotifOperationSP.put("INV_NOTIF_ERROR_DESC", errorDesc);
		invNotifOperationSP.setServiceName(MksServiceEnum.BS_UPDATE_INV_NOTIF_OPERATION_STAT);
		ServiceExecuter.execute(invNotifOperationSP);
	}
}