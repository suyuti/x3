package tr.com.mkk.ksp.notification;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotifOperation;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.notification.orm.NotificationRule;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * @author merden
 *
 */

@Component(name = MksComponent.Notification)
public class BS14 {

	/**
	 * <b>Servis adi: </b>NOTIFICATION_MATCH_NOTIFICATIONS <br>
	 * <b>Spec: </b>BS14 --- <br>
	 * <b>Input: </b>SP(PROCESS_PACKAGE_OID) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MATCH_NOTIFICATIONS, queueName = "NOTIF_PREP_QUEUE")
	public SP matchNotifications(SP spIn) throws KSPException {
		String nopOid = null;
		SP sp = new SP();

		SP outSP = new SP();

		try {
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
			String logPrefix = "BS14 >> " + " packageOid : " + packageOid;

			List<?> nopOidList = null;
			try {
				nopOidList = (List<?>) PackageUtil.getPackageContent(packageOid);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(NotifOperation.class, packageOid);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			for (int i = 0; i < nopOidList.size(); i++) {
				sp.clear();
				nopOid = nopOidList.get(i).toString();
				try {
					MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + nopOid);

					sp.put("NOTIF_OP_OID", nopOid);
					sp.setServiceName(MksServiceEnum.NOTIFICATION_MATCH_NOTIFICATION);
					ServiceExecuter.executeInNewTx(sp);
				}
				catch (KSPException e) {
					try {
						if (e.getCode().equals(ErrorConstants.BS001_errorCode))
							BSUtil.updateNotifStat(nopOid, BSConstants.STAT_ADRES_BULUNAMADI, null, null, true);
						else
							BSUtil.updateNotifStat(nopOid, BSConstants.STAT_HATALI, e.getMessage(), null, true);

						outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);

						MkkLogger.log(MkkLevel.INFO, logPrefix + " : " + nopOid + " id li kayit hata aldi.", e);
					}
					catch (Exception e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
					}
				}
			}

		}
		catch (Exception e) {
			SP notifSP = new SP();
			notifSP.put("PACKAGE_ID", spIn.getAsString("PROCESS_PACKAGE_OID"));
			notifSP.put("NOTIF_STAT", BSConstants.NOTIF_EXCEPTION);
			notifSP.put("NOTIF_ERROR_DESC", e.getMessage());
			notifSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_BY_PACKAGE_ID);
			ServiceExecuter.executeInNewTx(notifSP);
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_MATCH_NOTIFICATION <br>
	 * <b>Amac: </b>NOTIF_OPERATIONS tablosundaki bir kayda uygun kural ve şablona göre bildirimleri hazırlayan ve NOTIF_LISTS tablosuna kaydeden servis. Mesajın başarılı bir şekilde hazırlanması
	 * durumunda NOTIF_STAT 'O' olarak güncellenir. <br>
	 * <b>Spec: </b>BS14 --- <br>
	 * <b>Input: </b>SP(NOTIFICATION_OID,NOTIF_OP_OID) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>spOut</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MATCH_NOTIFICATION)
	public SP matchNotification(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String msgFuncOid = "", msgFunction = "", msgType = "", msgChannel = "", sdrMbrIdOid = "", ruleMessage = "", tempRuleMessage = "";
		boolean matched = false;
		BigDecimal notifListRefNo = null;
		String hatasizErrorOid = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();
		String today = new MKKDateTime(true).toDateString();
		boolean isSenkron = spIn.existsKey("IS_SENKRON") ? true : false;
		Notification not;
		NotifOperation nop;
		try {
			session = HibernateUtil.getSession();

			Query<NotifOperation> queryNotifOperation = session.createQuery("select nop from NotifOperation nop where nop.objid = :objid");
			queryNotifOperation.setParameter("objid", spIn.getAsString("NOTIF_OP_OID"));
			nop = queryNotifOperation.list().get(0);

			Query<Notification> queryNotification = session.createQuery("select notif from Notification notif where notif.objid = :objid");
			queryNotification.setParameter("objid", nop.getNotificationOid());
			not = queryNotification.list().get(0);

			spIn.convertXmlToSP(HibernateUtil.clobToString(not.getServiceParam()));

			spIn.put("CREATE_DATE", not.getNotifCreationDate());
			spIn.put("ERROR_CODE_OID", not.getErrorCodeOid());
			spIn.put("MSG_FUNCTION_OID", nop.getMsgFunctionOid());
			if (not.getMsgIdOid() != null)
				spIn.put("MSG_ID_OID", not.getMsgIdOid());
			spIn.put("SENDER_REFERENCE", not.getSenderReference());

			if (spIn.existsKey("TYPE"))
				msgType = spIn.getAsString("TYPE");

			/**
			 * Talimat bilgileri çekiliyor.
			 */
			if (msgType.equals(KSPConstants.TALIMAT)) {
				spIn.putAll(BSUtil.findUniqueInstNotifByOid(spIn.getAsString("TRANS_OID")));
				spIn.put("SENDER_REFERENCE", spIn.getAsString("MKK_INST_SENDER_REF"));
				msgFunction = spIn.getAsString("MKK_INST_CODE");
				msgFuncOid = BSUtil.getDefinedMsgFuncOid(msgType, msgFunction);

				msgChannel = spIn.getAsString("MKK_INST_MSG_CHANNEL");

				spIn.put("SENDER_MEMBER", BSUtil.getMemberIdFromOidFromCache(spIn.getAsString("SENDER_MEMBER_OID")));
			}
			else {
				msgFuncOid = spIn.getAsString("MSG_FUNCTION_OID");

				if (spIn.existsKey("MSG_CHANNEL"))
					msgChannel = spIn.getAsString("MSG_CHANNEL");
				else if (not.getMsgIdOid() != null) {
					SP sChannel = BSUtil.getMessageDetail(not.getMsgIdOid());
					msgChannel = sChannel.existsAndNotBlank("MSG_CHANNEL") ? sChannel.getAsString("MSG_CHANNEL")
							: String.valueOf(BaseConstants.CHANNEL_SCREEN);
				}
			}

			if (spIn.existsKey("SENDER_MEMBER_OID"))
				sdrMbrIdOid = spIn.getAsString("SENDER_MEMBER_OID");

			Query<NotificationRule> queryNotificationRule = session.createQuery("select nu from NotificationRule as nu " +
					" where nu.msgFunctionOid = :msgFunctionOid " +
					" and nu.notifChannel = :notifChannel ");

			queryNotificationRule.setParameter("msgFunctionOid", msgFuncOid);
			queryNotificationRule.setParameter("notifChannel", nop.getNotifChannel());
			List<NotificationRule> rulesList = queryNotificationRule.list();

			int index = 0;
			Exception error = null;
			SP tempSPOut;
			SP sequenceSP = new SP();
			sequenceSP.setServiceName(MksServiceEnum.SERVICE_SEQUENCE_GENERATOR);
			sequenceSP.put(KSPParameterConstants.PARAM_KEY_SEQUENCE_NAME, BSConstants.SEQ_NOTIF_LIST_REFNO);
			SP newSpIn = new SP();
			SP infoSP = new SP();
			SP notifListSP = new SP();

			for (NotificationRule nRule : rulesList) {
				try {
					newSpIn.clear();
					newSpIn.putAll(spIn);
					
					if (nRule.getNotifChannel().equals(BSConstants.ENTEGRASYON) && !nRule.isAsyncOnlineResult()) {

						String receiverMember = nRule.getToMbrIdOid() != null ? (CacheHelper.getCacheByOid(nRule.getToMbrIdOid(), Member.class).getMbrId())
								: (nRule.getToMbrParam() != null ? spIn.getAsStringNotFound(nRule.getToMbrParam()) : "");
						if (StringUtils.isNotBlank(receiverMember)) {
							SP memberSP = BSUtil.getMemberFromCache("", receiverMember);
							if (memberSP != null && memberSP.get("HAS_OI_ASYNC_SERVICE").toBoolean())
								continue;
						}
					}

					if (nRule.getCollectInfoService() != null) {
						infoSP.clear();
						if (spIn.existsKey("MSG_ID_OID"))
							infoSP.put("MSG_ID_OID", spIn.getAsString("MSG_ID_OID"));
						else
							infoSP.put("MSG_ID_OID", not.getMsgSeqNo());

						infoSP.put("MSG_FUNCTION_OID", msgFuncOid);
						infoSP.put("MSG_SEQ_NO", not.getMsgSeqNo());
						if (msgType.equals(KSPConstants.TALIMAT)) {
							infoSP.put("MKK_INST_CODE", spIn.getAsString("MKK_INST_CODE"));
							infoSP.put("MKK_INST_SENDER_REF", spIn.getAsString("MKK_INST_SENDER_REF"));
							infoSP.put("MKK_INST_DATE", spIn.getAsString("MKK_INST_DATE"));
							infoSP.put("MKK_INST_TIME", spIn.getAsString("MKK_INST_TIME"));

						}
						infoSP.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
						infoSP.setServiceName(MksServiceEnum.valueOf(nRule.getCollectInfoService()));
						infoSP = ServiceExecuter.execute(infoSP);
						if (!infoSP.existsKey("MKK_INST_SENDER_REF") && msgType.equals(KSPConstants.TALIMAT))
							infoSP.put("MKK_INST_SENDER_REF", not.getSenderReference());
						newSpIn.putAll(infoSP);
					}

					tempRuleMessage = BSUtil.controlNotification(newSpIn, nRule, sdrMbrIdOid, msgChannel, not.getErrorCodeOid(), hatasizErrorOid);

					ruleMessage += StringUtils.isNotEmpty(tempRuleMessage) ? (" Kural: " + nRule.getObjid() + " : " + tempRuleMessage) : "";

					if (StringUtils.isNotEmpty(tempRuleMessage))
						continue;

					notifListRefNo = ServiceExecuter.execute(sequenceSP).get(KSPParameterConstants.PARAM_KEY_SEQUENCE_NO).toBigDecimal();


					newSpIn.put("NOTIF_REFNO", notifListRefNo);
					newSpIn.put("NOTIF_PREP_DATE", today);

					SP destinationSP = BSUtil.getDestination(nRule, newSpIn);

					notifListSP.clear();
					notifListSP.put("SP", newSpIn);
					notifListSP.putAll(destinationSP);
					notifListSP.put("NOTIF_LIST_REFNO", notifListRefNo);
					notifListSP.put("NOTIFICATION_OID", not.getObjid());
					notifListSP.put("NOTIF_RULE_OID", nRule.getObjid());
					notifListSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_NOTIF_LIST);

					tempSPOut = isSenkron ? ServiceExecuter.execute(notifListSP) : ServiceExecuter.executeInNewTx(notifListSP);
					// Didn't create any NotifList
					if (tempSPOut.getSize("TABLE") == 0)
						continue;

					for (int i = 1; i < tempSPOut.getSize("TABLE"); i++)
						spOut.put("TABLE", index++, "NOTIF_LIST_OID", tempSPOut.get("TABLE", i, "NOTIF_LIST_OID"));

					index++;
					HibernateUtil.evict(nRule);

					matched = true;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Kural objid : " + nRule.getObjid() + " islenirken alinan hata : ", e);

					if (isSenkron && e instanceof KSPException && ExceptionHandler.isSystemError(((KSPException)e).getCode()))
						ExceptionHandler.throwException(e);
					else
						error = e;

					ruleMessage += " Error : " + e.getMessage();
				}
			}

			if (StringUtils.isNotBlank(ruleMessage)) {
				if (ruleMessage.length() > 4000)
					ruleMessage = ruleMessage.substring(0, 3999);
			}

			if (matched) {
				BSUtil.updateNotifStat(nop.getObjid(), error != null ? KSPConstants.NOTIF_MSG_PARTIAL_OKEY : KSPConstants.NOTIF_MSG_OKEY, null, ruleMessage, !isSenkron);
			}
			else {
				if (error == null)
					BSUtil.updateNotifStat(nop.getObjid(), KSPConstants.NOTIF_MSG_RULE_NOT_FOUND, null, StringUtils.isNotBlank(ruleMessage) ? ruleMessage : "Kayit bildirim kurali ile eslesmedi ",
							!isSenkron);
				else {
					BSUtil.updateNotifStat(nop.getObjid(), BSConstants.STAT_HATALI, null, ruleMessage, !isSenkron);
					ExceptionHandler.throwException(error);;
				}
			}

			HibernateUtil.evict(not);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}