package tr.com.mkk.ksp.notification;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OI_TEMPLATE_TYPE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotifMbrMailAddress;
import tr.com.mkk.ksp.notification.orm.NotificationRule;

/**
 * 
 * @author osenkal
 *
 */
@Component(name = MksComponent.Notification)
public class BS10 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_NEW_UPDATE_RULEDEF_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Service: SERVICE_NEW_UPDATE_RULEDEF BS10AU.create() tarafından çağırılır. Bildirim sisteminde yeni bir kural tanımı yapmak için ve var olan bir kural tanımını güncellemek için kullanılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_NEW_UPDATE_RULEDEF)
	public SP processOrder_NEW_UPDATE_RULEDEF(SP spIn) throws KSPException {
		String mbrId = spIn.getAsString("MBR_ID");
		String msgTypeCode = spIn.getAsString("MSG_TYPE");
		String msgFunctionCode = spIn.getAsString("MSG_FUNCTION");
		String errorCode = spIn.getAsString("ERROR_CODE");
		String msgChannel = spIn.getAsString("MSG_CHANNEL");

		String notifChannel = spIn.getAsString("NOTIF_CHANNEL");
		String sablonCode = spIn.getAsString("SABLON_CODE");
		String userCode = spIn.getAsString("USER_CODE");
		String paramDate = spIn.getAsString("PARAM_DATE");
		String isPlusMinus = spIn.getAsString("IS_PLUS_MINUS");
		int plusMinusDay = spIn.get("PLUS_MINUS_DAY").toInteger();
		Integer maxDaysForNotif = spIn.get("MAX_DAYS_FOR_NOTIF").toInteger();
		String notifSendTime = spIn.getAsString("NOTIF_SEND_TIME");

		String toType = spIn.getAsString("TO_TYPE");
		boolean ozelBildirim = spIn.get("OZEL_BILDIRIM").toBoolean();
		boolean ozelKulBildirim = spIn.get("OZEL_BILDIRIM").toBoolean();
		String paramMbr = spIn.getAsString("PARAM");
		String paramCancelMbr = spIn.getAsString("PARAM_CANCEL");
		String toMbrId = spIn.getAsString("TO_MBR_ID");
		String paramUsr = spIn.getAsString("PARAM");
		boolean notifErr = spIn.get("NOTIF_IF_ERR").toBoolean();

		String messageOid = spIn.getAsString("MESSAGE_OID");
		String queueOid = spIn.getAsString("QUEUE_OID");

		String msgType = spIn.getAsString("TYPE");
		String msgFunction = spIn.getAsString("PURPOSE");
		String senderMember = spIn.getAsString("SENDER_MEMBER");
		String validation = spIn.getAsString("VALIDATION");
		String xsdGeneratedName = spIn.getAsString("XSD_GENERATED_NAME");
		String endPoint = spIn.getAsString("END_POINT");
		String notifSubject = spIn.getAsString("MAIL_SUBJECT");
		String rcvMbrId = spIn.getAsString("RCV_MEMBER");
		String fromToFlag = spIn.getAsString("FT_FLAG");
		String hasAttachment = spIn.getAsString("HAS_ATTACHMENT");
		String collectInfoService = spIn.existsKey("COLLECT_INFO_SERVICE_OID") ? spIn.getAsString("COLLECT_INFO_SERVICE_OID") : null;
		String exceptionalErrorCodes = spIn.existsKey("EXCEPTIONAL_ERROR_CODES") ? spIn.getAsString("EXCEPTIONAL_ERROR_CODES") : null;
		String swiftMsgType = spIn.getAsString("SWIFT_MSG_TYPE");
		String isOnlineResult = spIn.getAsString("IS_ONLINE_RESULT");
		String onlineServiceName = spIn.getAsString("ONLINE_SERVICE_NAME");
		String oiTemplateType = spIn.existsKey(PARAM_KEY_OI_TEMPLATE_TYPE) ? spIn.getAsString(PARAM_KEY_OI_TEMPLATE_TYPE) : null;

		int synchronous = Integer.parseInt(spIn.getAsString("SYNCHRONOUS"));
		Session session = null;
		NotificationRule notRule = null;
		try {
			session = HibernateUtil.getSession();

			if (StringUtils.equals(BSConstants.ENTEGRASYON, notifChannel)) {
				if (StringUtils.equals(BSConstants.USER, toType) || StringUtils.equals(BSConstants.MEMBER, toType))
					throw new KSPException(ErrorConstants.BS015_errorCode,
							"Bildirim Kanalı ENTEGRASYON ise üyeye ya da kullanıcıya bildirim seçilemez!");
			}

			if (spIn.existsKey("RULE_OID") && !spIn.getAsString("RULE_OID").equals(""))
				notRule = session.get(NotificationRule.class, spIn.getAsString("RULE_OID"));
			else
				notRule = new NotificationRule();

			if (notifChannel.equals(BSConstants.SONIC_MESAJ) && (queueOid.equals("")))
				throw new KSPException(ErrorConstants.MY56_errorCode, "Mesaj Kuyruğu üzerinden yapılacak bildirimler için kuyruk ismi girmelisiniz.");

			if (StringUtils.isEmpty(mbrId))
				throw new KSPException(ErrorConstants.MY55_errorCode, "Bildirimi başlatan üye boş olamaz.");

			if (BSUtil.isSpecialMbrId(mbrId)) {
				notRule.setMbrIdOid(mbrId);
			}
			else {
				if (!senderMember.equals(KSPConstants.MKK_CODE) && !senderMember.equals(mbrId))
					throw new KSPException(ErrorConstants.MY14_errorCode, "Mesajı gönderen üye bildirimi başlatan üye olmalı");
				String userType = BSUtil.getDefinedUser(spIn.getAsString("SENDER"));
				notRule.setMbrIdOid(BSUtil.validateMember(userType, mbrId, msgType, msgFunction, "", KSPConstants.SENDER));
			}

			String msgTypeOid = BSUtil.getDefinedMsgTypeOid(msgTypeCode);
			if (msgTypeOid == null)
				throw new KSPException(ErrorConstants.MF09_errorCode,
				        "Kural tanimi icin gonderdiginiz parametrelerde gecen mesaj tip kodu sistemde tanimli degil", new String[] { msgTypeCode });

			String msgFuncOid = BSUtil.getDefinedMsgFuncOid(msgTypeCode, msgFunctionCode);
			if (msgFuncOid == null)
				throw new KSPException(ErrorConstants.MF10_errorCode,
						"Kural tanimi icin gonderdiginiz parametrelerde gecen mesaj islev kodu sistemde tanimli degil");
			notRule.setMsgFunctionOid(msgFuncOid);

			String templateOid = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(sablonCode).getObjid();
			if (toType.equals(BSConstants.MEMBER)) {
				if (ozelBildirim == true && (paramMbr == null || paramMbr.equals("")))
					throw new KSPException(ErrorConstants.MY33_errorCode, "Üye parametresi eksik");

				if (ozelBildirim == false && (toMbrId == null || toMbrId.equals("")))
					throw new KSPException(ErrorConstants.MY32_errorCode, "Üye kodu eksik");

				if (ozelBildirim == false) {
					paramCancelMbr = "";
					paramMbr = "";
					userCode = "";
					paramUsr = "";
				}
				else {
					toMbrId = "";
					userCode = "";
					paramUsr = "";
				}

			}
			else if (toType.equals(BSConstants.USER)) {
				if (ozelKulBildirim == false) {
					if (StringUtils.isBlank(userCode))
						throw new KSPException(ErrorConstants.MY29_errorCode, "Kullanıcı kodu eksik");
					paramUsr = "";
				}
				else {
					if (StringUtils.isBlank(paramUsr))
						throw new KSPException(ErrorConstants.MY54_errorCode, "Kullanıcı parametresi eksik");
					userCode = "";
				}
				paramCancelMbr = "";
				paramMbr = "";
				toMbrId = "";
			}
			else if (toType.equals(BSConstants.ONLINE_ENTEGRATION)) {
				if (ozelBildirim == true && (StringUtils.isBlank(paramMbr) && StringUtils.isBlank(toMbrId)))
					if (!StringUtils.equals(isOnlineResult, "1"))
						throw new KSPException(ErrorConstants.MY32_errorCode, "Üye parametresi eksik");

				if (ozelBildirim == false) {
					paramCancelMbr = "";
					paramMbr = "";
					userCode = "";
					paramUsr = "";
				}
				else {
					userCode = "";
					paramUsr = "";
				}
			}

			if (notifErr == true)
				notRule.setNotifIfErr(KSPConstants.EVET);
			else if (notifErr == false)
				notRule.setNotifIfErr(KSPConstants.HAYIR);

			if (!StringUtils.isEmpty(errorCode))
				notRule.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
			else
				notRule.setErrorCodeOid("");

			notRule.setToType(toType);
			if (!StringUtils.isEmpty(toMbrId))
				notRule.setToMbrIdOid(BSUtil.getMemberOidFromId(toMbrId));
			else
				notRule.setToMbrIdOid("");

			notRule.setToMbrParam(paramMbr);
			notRule.setToCancelMbrParam(paramCancelMbr);

			notRule.setToUserCodeOid(StringUtils.isNotBlank(userCode) ? BSUtil.getDefinedUser(userCode) : "");
			notRule.setToUsrParam(paramUsr);

			notRule.setNotifChannel(notifChannel);
			notRule.setNotifDayParam(paramDate);
			if (isPlusMinus.equals("N"))
				plusMinusDay = -1 * plusMinusDay;

			notRule.setNotifSendTime(notifSendTime);

			notRule.setPlusMinusDate(plusMinusDay);
			notRule.setMaxTryDay(maxDaysForNotif);
			notRule.setTemplateOid(templateOid);
			notRule.setMsgIdOid(messageOid);
			notRule.setMsgChannel(msgChannel);
			notRule.setQueueOid(queueOid);
			notRule.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			notRule.setValidation(validation);
			notRule.setXsdGeneratedName(xsdGeneratedName);
			notRule.setEndPoint(endPoint);
			notRule.setNotifSubject(notifSubject);
			notRule.setFromToFlag(fromToFlag);
			notRule.setHasAttachment(hasAttachment);
			notRule.setSynchronous(synchronous);
			notRule.setCollectInfoService(collectInfoService);
			notRule.setExceptionalErrorCodes(exceptionalErrorCodes);
			notRule.setSwiftMsgType(swiftMsgType);
			notRule.setOnlineResult(isOnlineResult);
			notRule.setOiTemplateType(oiTemplateType);
			notRule.setOnlineServiceName(onlineServiceName);
			if (notifChannel.equals(BSConstants.SONIC_MESAJ))
				notRule.setRcvMbrIdOid(BSUtil.getMemberOidFromId(rcvMbrId));

			if (spIn.existsKey("RULE_OID") && !spIn.getAsString("RULE_OID").equals(""))
				session.update(notRule);
			else
				session.save(notRule);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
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
	public static void processOrder_DELETE_RULEDEF_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Service: local. BS10AU.create() tarafından çağırılır. Bildirim sistemi için yapılmış bir kural tanımını silmek için kullanılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrder_DELETE_RULEDEF(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			NotificationRule nRule = null;
			try {
				nRule = session.get(NotificationRule.class, spIn.getAsString("RULE_OID"));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.TM73_errorCode, "Kural bulunamadı");
			}
			String msgFuncOid = nRule.getMsgFunctionOid();
			
			if(!BSUtil.hasNotifRuleByMsgFunction(msgFuncOid)) {
				SP executeSP = new SP();
				executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_DELETE_NOTIF_RULE_DEF);
				@SuppressWarnings("unchecked")
				Query<String> query = session.createQuery("select objid from NotifMbrMailAddress where msgFunctionOid = :msgFunctionOid");
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID, msgFuncOid);
				List<String> lst = query.list();
				for(int i=0;i<lst.size();i++) {
					executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, lst.get(i));
					ServiceExecuter.execute(executeSP);
				}
			}
			nRule.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(nRule);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	
	/**
	 * 
	 * Service: SERVICE_MKS_DELETE_NOTIF_RULE_DEF
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */	
	@MksService(serviceName = MksServiceEnum.SERVICE_MKS_DELETE_NOTIF_RULE_DEF)
	public static SP deleteNotifRuleDef(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			NotifMbrMailAddress nma = session.get(NotifMbrMailAddress.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(nma);
				session.refresh(nma);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			nma.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(nma);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}