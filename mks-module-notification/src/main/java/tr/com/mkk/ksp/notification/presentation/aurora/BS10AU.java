/*
 * Created on 02.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BILDIRIM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HAYIR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NOTIFY_SUCCESS_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLLECT_INFO_SERVICE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_POINT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCEPTIONAL_ERROR_CODES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FT_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_ATTACHMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HATA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ALL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ONLINE_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_TRY_DAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIFICATION_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_IF_ERR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_SEND_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIF_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTUSERRULES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OI_TEMPLATE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONLINE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_BY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OZEL_BILDIRIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_ACC_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_TO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_TO_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PLUS_MINUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PLUS_MINUS_DAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUEUE_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUEUE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUEUE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RULE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SORGULA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SYNCHRONOUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMPLATE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XSD_GENARATED_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.notification.BS10;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationQueue;
import tr.com.mkk.ksp.notification.orm.NotificationRule;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;

/**
 * 
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class BS10AU extends AuroraScreenUI {

	/**
	 * AURORA Servis: MKK_BS10_GETONENOTIFICATIONUSERDEF_000 BS10 ekraninda kullanilan yardimci bir servistir. Ekranda Bildirim sistemi kural tanimlari tablosundan bir satir secildiginde, o kayda ait
	 * detay bilgilerini getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS10_GETONENOTIFICATIONUSERDEF_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS10_GETONENOTIFICATIONUSERDEF_000)
	public static CSBag getOneNotificationUserDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();
		
			String oid = inBag.get(PARAM_KEY_OID).toString();
			NotificationRule nRule=  session.get(NotificationRule.class, oid);
			if (nRule != null) {
				outBag.put(PARAM_KEY_NOTIF_SUBJECT, nRule.getNotifSubject() != null ? nRule.getNotifSubject() : "");
				if (nRule.getMbrIdOid().equals(BSConstants.ALL)) {
					outBag.put(PARAM_KEY_IS_ALL, "1");
					outBag.put(PARAM_KEY_FROM_MEMBER, "");
				}
				else {
					outBag.put(PARAM_KEY_IS_ALL, "0");
					outBag.put(PARAM_KEY_FROM_MEMBER, BSUtil.getMemberIdFromOid(nRule.getMbrIdOid()));
				}

				SP spMsgFunc = BSUtil.getDefinedMsgFunc(nRule.getMsgFunctionOid());
				String msgType = BSUtil.getDefinedMsgTypeCode(spMsgFunc.getAsString(PARAM_KEY_MSG_TYPE_OID));
				String msgFuncCode = spMsgFunc.getAsString(PARAM_KEY_MSG_FUNC_CODE);

				outBag.put(PARAM_KEY_MSG_TYPE, msgType);
				outBag.put(PARAM_KEY_MSG_FUNCTION, msgFuncCode);

				String errorCodeOid = nRule.getErrorCodeOid();
				String notifErr = nRule.getNotifIfErr();

				if (notifErr.equals(EVET) && errorCodeOid != null) {
					outBag.put(PARAM_KEY_ERROR_CODE, CacheHelper.getCacheByOid(nRule.getErrorCodeOid(), ErrorCode.class).getErrorCode());
					outBag.put(PARAM_KEY_NOTIF_IF_ERR, "1");
				}
				else if (notifErr.equals(EVET) && errorCodeOid == null) {
					outBag.put(PARAM_KEY_ERROR_CODE, "");
					outBag.put(PARAM_KEY_NOTIF_IF_ERR, "1");
				}
				else if (notifErr.equals(HAYIR)) {
					outBag.put(PARAM_KEY_ERROR_CODE, "");
					outBag.put(PARAM_KEY_NOTIF_IF_ERR, "0");
				}

				outBag.put(PARAM_KEY_NOTIFICATION_TYPE, nRule.getNotifChannel());

				if (nRule.getNotifDayParam() != null)
					outBag.put(PARAM_KEY_DATE_PARAM, nRule.getNotifDayParam());
				else
					outBag.put(PARAM_KEY_DATE_PARAM, "");

				if (nRule.getPlusMinusDate().compareTo(Integer.parseInt("0")) < 0)
					outBag.put(PARAM_KEY_PLUS_MINUS, HAYIR);
				else
					outBag.put(PARAM_KEY_PLUS_MINUS, EVET);

				outBag.put(PARAM_KEY_PLUS_MINUS_DAY, nRule.getPlusMinusDate().toString());
				outBag.put(PARAM_KEY_NOTIF_SEND_TIME, nRule.getNotifSendTime());
				outBag.put(PARAM_KEY_MAX_TRY_DAY, nRule.getMaxTryDay().toString());
				outBag.put(PARAM_KEY_TEMPLATE_CODE, CacheHelper.getCacheByOid(nRule.getTemplateOid(), NotificationTemplate.class, NotificationSimpleTemplate.class).getTemplateCode());
				outBag.put(PARAM_KEY_TO_TYPE, nRule.getToType());
				outBag.put(PARAM_KEY_VALIDATION, nRule.getValidation());
				outBag.put(PARAM_KEY_XSD_GENARATED_NAME, nRule.getXsdGeneratedName());
				outBag.put(PARAM_KEY_END_POINT, null != nRule.getEndPoint() ? nRule.getEndPoint() : "");
				outBag.put(PARAM_KEY_FT_FLAG, null != nRule.getFromToFlag() ? nRule.getFromToFlag() : "");
				outBag.put(PARAM_KEY_RCV_MEMBER, null != nRule.getRcvMbrIdOid() ? BSUtil.getMemberIdFromOid(nRule.getRcvMbrIdOid()) : "");
				outBag.put(PARAM_KEY_HAS_ATTACHMENT, nRule.getHasAttachment());
				outBag.put(PARAM_KEY_SYNCHRONOUS, nRule.getSynchronous());
				outBag.put(MESSAGE_PARAM_MSG_CHANNEL, nRule.getMsgChannel());
				outBag.put(PARAM_KEY_COLLECT_INFO_SERVICE_OID, nRule.getCollectInfoService());
				outBag.put(PARAM_KEY_EXCEPTIONAL_ERROR_CODES, nRule.getExceptionalErrorCodes());
				outBag.put(PARAM_KEY_SWIFT_MSG_TYPE, "");

				if (nRule.getQueueOid() != null && !nRule.getQueueOid().equals("")) {
					outBag.put(PARAM_KEY_QUEUE_NAME, CacheHelper.getCacheByOid(nRule.getQueueOid(), NotificationQueue.class).getQueueName());
					outBag.put(PARAM_KEY_QUEUE_MEMBER, BSUtil.getMemberIdFromOid(CacheHelper.getCacheByOid(nRule.getQueueOid(), NotificationQueue.class).getMbrIdOid()));
					outBag.put(PARAM_KEY_QUEUE_OID, CacheHelper.getCacheByOid(nRule.getQueueOid(), NotificationQueue.class).getObjid());
				}
				else {
					outBag.put(PARAM_KEY_QUEUE_NAME, "");
					outBag.put(PARAM_KEY_QUEUE_MEMBER, "");
					outBag.put(PARAM_KEY_QUEUE_OID, "");
				}

				if (nRule.getToType().equals(BSConstants.MEMBER)) {
					if (nRule.getToMbrIdOid() != null) {
						outBag.put(PARAM_KEY_TO_MBR_ID, BSUtil.getMemberIdFromOid(nRule.getToMbrIdOid()));
						outBag.put(PARAM_KEY_PARAM_TO, "");
						outBag.put(PARAM_KEY_PARAM_TO_CANCEL, "");
						outBag.put(PARAM_KEY_TO_USER_CODE, "");
						outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
						outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "-1");
					}
					else {
						outBag.put(PARAM_KEY_TO_MBR_ID, "");
						outBag.put(PARAM_KEY_PARAM_TO, nRule.getToMbrParam());
						outBag.put(PARAM_KEY_PARAM_TO_CANCEL, nRule.getToCancelMbrParam());
						outBag.put(PARAM_KEY_TO_USER_CODE, "");
						outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
						outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "1");
					}
				}
				else if (nRule.getToType().equals(BSConstants.USER)) {
					if (nRule.getToUserCodeOid() != null) {
						outBag.put(PARAM_KEY_TO_USER_CODE, BSUtil.getDefinedUserCode(nRule.getToUserCodeOid()));
						outBag.put(PARAM_KEY_TO_MBR_ID, "");
						outBag.put(PARAM_KEY_PARAM_TO, "");
						outBag.put(PARAM_KEY_PARAM_TO_CANCEL, "");
						outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
						outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "0");
					}
					else {
						outBag.put(PARAM_KEY_TO_USER_CODE, "");
						outBag.put(PARAM_KEY_PARAM_TO, nRule.getToUsrParam());
						outBag.put(PARAM_KEY_TO_MBR_ID, "");
						outBag.put(PARAM_KEY_PARAM_TO_CANCEL, "");
						outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
						outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "1");
					}
				}
				else if (nRule.getToType().equals(BSConstants.ONLINE_ENTEGRATION)) {
					outBag.put(PARAM_KEY_TO_USER_CODE, "");
					outBag.put(PARAM_KEY_TO_MBR_ID, null != nRule.getToMbrIdOid() ? BSUtil.getMemberIdFromOid(nRule.getToMbrIdOid()) : "");
					outBag.put(PARAM_KEY_PARAM_TO, null != nRule.getToMbrParam() ? nRule.getToMbrParam() : "");
					outBag.put(PARAM_KEY_PARAM_TO_CANCEL, nRule.getToCancelMbrParam());
					outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
					outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
					outBag.put(PARAM_KEY_IS_ONLINE_RESULT, nRule.isAsyncOnlineResult());
					outBag.put(PARAM_KEY_ONLINE_SERVICE_NAME, nRule.getOnlineServiceName());
					outBag.put(PARAM_KEY_OI_TEMPLATE_TYPE, nRule.getOiTemplateType());
					if (null != nRule.getToMbrIdOid() && null != nRule.getToMbrParam())
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "1");
					else
						outBag.put(PARAM_KEY_OZEL_BILDIRIM, "0");
				}
				else if (nRule.getToType().equals(BSConstants.SWIFT)) {
					outBag.put(PARAM_KEY_TO_MBR_ID, "");
					outBag.put(PARAM_KEY_PARAM_TO, nRule.getToMbrParam());
					outBag.put(PARAM_KEY_PARAM_TO_CANCEL, "");
					outBag.put(PARAM_KEY_TO_USER_CODE, "");
					outBag.put(PARAM_KEY_PARAM_ACC_NO, "");
					outBag.put(PARAM_KEY_PARAM_ACC_MBR, "");
					outBag.put(PARAM_KEY_OZEL_BILDIRIM, "0");
					outBag.put(PARAM_KEY_SWIFT_MSG_TYPE, nRule.getSwiftMsgType());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS10_GETMESSAGEPURPOSES_000 Mesaj islevleri combo'sunu doldurmak icin kullanilan yardimci servistir. Mesaj tipi degistiginde bu combo mesaj tipine gore doldurulur.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS10_GETMESSAGEPURPOSES_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS10_GETMESSAGEPURPOSES_000)
	public static CSBag getMessagePurposes(CSBag inBag) throws CSException {

		if (inBag.get(PARAM_KEY_MESSAGE_TYPE).toString().isEmpty() && inBag.existsBagKey("JUST_CLEAN"))
			return new CSBag();
		
		CSBag outBag = new CSBag();
		try {
			String msgTypeCode = inBag.get(PARAM_KEY_MESSAGE_TYPE).toString();
			String msgTypeOid  = BSUtil.getDefinedMsgTypeOid(msgTypeCode);

			SP spIn = new SP();
			spIn.put(PARAM_KEY_MSG_TYPE_OID, msgTypeOid);
			spIn.put(PARAM_KEY_ORDER_BY    , "functionDesc");
			spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB);
			SP spOut = ServiceExecuter.execute(spIn);

			int size = spOut.getSize(PARAM_KEY_MSG_FUNC_LIST);
			for (int i = 0; i < size; i++) {
				outBag.put(PARAM_KEY_MESSAGE_PURPOSE, i, 0, spOut.getAsString(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_FUNC_CODE));
				outBag.put(PARAM_KEY_MESSAGE_PURPOSE, i, 1, spOut.getAsString(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_FUNC_DESC));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS10_GETNOTIFICATIONUSERDEFS_000 Daha onceden tanimlanmis olan bildirim sistemi kural tanimlarini listeler.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS10_GETNOTIFICATIONUSERDEFS_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS10_GETNOTIFICATIONUSERDEFS_000)
	public static CSBag getNotificationUserDefs(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String inMsgType = null;
			String inMsgFuncCode = null;
			String mbrId = "";
			String msgFunctionOid = "";
			boolean sorgula = false;
			
			Session session = HibernateUtil.getSession();
			
			String sqlStr  = "select nu,m.mbrId from NotificationRule as nu, Member as m  where nu.mbrIdOid = m.objid";
			String sqlStr2 = "select nu,nu.mbrIdOid from NotificationRule as nu where nu.mbrIdOid = 'ALL'";

			if (inBag.existsBagKey(PARAM_KEY_SORGULA))
				sorgula = true;
			
			if (sorgula && !inBag.get(PARAM_KEY_MSG_TYPE).toString().equals(""))
				inMsgType = inBag.get(PARAM_KEY_MSG_TYPE).toString();
			
			if (sorgula && !inBag.get(PARAM_KEY_MSG_FUNCTION).toString().equals("")) {
				inMsgFuncCode = inBag.get(PARAM_KEY_MSG_FUNCTION).toString();
				msgFunctionOid = BSUtil.getDefinedMsgFuncOid(inMsgType, inMsgFuncCode);
				sqlStr += " and nu.msgFunctionOid = :msgFunctionOid";
				sqlStr2 += " and nu.msgFunctionOid = :msgFunctionOid";
			}
			
			sqlStr += " order by m.mbrId";
			
			Query<Object[]> query  = session.createQuery(sqlStr);
			Query<Object[]> query2 = session.createQuery(sqlStr2);
			if (sorgula && !inBag.get(PARAM_KEY_MSG_FUNCTION).toString().equals("")) {
				query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFunctionOid);
				query2.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFunctionOid);
			}
			
			List<Object[]> list  = query.list();
			List<Object[]> list2 = query2.list();

			for (int i = 0; i < list2.size(); i++)
				list.add(list2.get(i));

			String dateParam = "";
			SP notifQueueSP = new SP();
			notifQueueSP.setServiceName(MksServiceEnum.NOTIFICATION_GET_NOTIF_QUEUE);
			
			for (int index = 0; index < list.size(); index++) {
				Object[] nu = list.get(index);
				NotificationRule nRule = (NotificationRule) nu[0];
				mbrId = BSUtil.getMemberIdFromOid(nRule.getMbrIdOid());
				if (nRule.getNotifDayParam() != null)
					dateParam = nRule.getNotifDayParam();
				else
					dateParam = "";
				
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_OID, nRule.getObjid());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "BILDIRIM_SEKLI", nRule.getNotifChannel());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "KUYRUK", null != nRule.getQueueOid() ? ServiceExecuter.execute(notifQueueSP.put(PARAM_KEY_QUEUE_OID, nRule.getQueueOid())).getAsString(PARAM_KEY_QUEUE_NAME) : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "UYE", null != nRule.getRcvMbrIdOid() ? BSUtil.getMemberIdFromOid(nRule.getRcvMbrIdOid()) : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "BILDIRIM_TARIHI", dateParam + nRule.getPlusMinusDate());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "MAX_GUN", nRule.getMaxTryDay().toString());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "SABLON_KODU", CacheHelper.getCacheByOid(nRule.getTemplateOid(), NotificationTemplate.class, NotificationSimpleTemplate.class).getTemplateCode());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "MESAJ_KODU", inMsgType);
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "MESAJ_ISLEVI", inMsgFuncCode);
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "MESAJ_KANALI", nRule.getMsgChannel());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "BILDIRIMI_BASLATAN_UYE", mbrId);
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "BILDIRIM_YAPILACAK_UYE", null != nRule.getToMbrIdOid() ? BSUtil.getMemberIdFromOid(nRule.getToMbrIdOid()) : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "UYE_PARAM", nRule.getToMbrParam());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "IPTAL_UYE_PARAM", null != nRule.getToCancelMbrParam() ? nRule.getToCancelMbrParam() : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "KULLANICI", null != nRule.getToUserCodeOid() ? BSUtil.getDefinedUserCode(nRule.getToUserCodeOid()) : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "KULLANICI_PARAM", null != nRule.getToUsrParam() ? nRule.getToUsrParam() : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_FT_FLAG, null != nRule.getFromToFlag() ? nRule.getFromToFlag() : "");
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "HAS_ATTACHMENT", nRule.getHasAttachment());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, "SENKRON", nRule.getSynchronous());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_COLLECT_INFO_SERVICE_OID, nRule.getCollectInfoService());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_EXCEPTIONAL_ERROR_CODES, nRule.getExceptionalErrorCodes());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_SWIFT_MSG_TYPE, nRule.getSwiftMsgType());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_IS_ONLINE_RESULT, nRule.isAsyncOnlineResult());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_ONLINE_SERVICE_NAME, nRule.getOnlineServiceName());
				outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_OI_TEMPLATE_TYPE, null != nRule.getOiTemplateType() ? nRule.getOiTemplateType() : "");				 

				String errorCodeOid = nRule.getErrorCodeOid();
				String notifErr = nRule.getNotifIfErr();
				if (notifErr.equals(EVET) && errorCodeOid != null) {
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_HATA_KODU, CacheHelper.getCacheByOid(nRule.getErrorCodeOid(), ErrorCode.class).getErrorCode());
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_NOTIF_IF_ERR, "1");
				}
				else if (notifErr.equals(EVET) && errorCodeOid == null) {
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_HATA_KODU, "");
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_NOTIF_IF_ERR, "1");
				}
				else if (notifErr.equals(HAYIR)) {
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_HATA_KODU, "");
					outBag.put(PARAM_KEY_NOTUSERRULES, index, PARAM_KEY_NOTIF_IF_ERR, "0");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS10_SAVE_000 Kural tanımlarının ekleme-güncelleme-silme işlemleri için yazılmış servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS10_SAVE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS10_SAVE_000)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String msgId = "";

		SP spIn = new SP();
		try {
			String purpose = inBag.get(MESSAGE_PARAM_PURPOSE).toString();

			String msgFunction = "";

			// Oncelikle mesaj alinma islemi yapilir
			if (purpose.equals("1")) {
				msgFunction = BSConstants.PURPOSE_NEW_NOTIF_RULE;
			}
			else if (purpose.equals("2")) {
				msgFunction = BSConstants.PURPOSE_UPDATE_NOTIF_RULE;
			}
			else if (purpose.equals("3")) {
				msgFunction = BSConstants.PURPOSE_DELETE_NOTIF_RULE;
			}

			spIn.impose(inBag.expose());
			spIn.put(MESSAGE_PARAM_TYPE, BILDIRIM);
			spIn.put(MESSAGE_PARAM_PURPOSE, msgFunction);
			spIn.put(MESSAGE_PARAM_SENDER_USER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			spIn.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			spIn.put("REMOVE_XML_SIGN", "");
			spIn.putAll(createMessage(inBag, BILDIRIM, msgFunction, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			msgId = spIn.getAsString(MESSAGE_PARAM_MESSAGE_ID);

			spIn.put(PARAM_KEY_ORDER_INDEX, 1);
			if (purpose.equals("1")) {
				spIn.remove(PARAM_KEY_RULE_OID);
			}

			if (purpose.equals("3")) {
				spIn.put(PARAM_KEY_RULE_OID, inBag.get(PARAM_KEY_RULE_OID).toString());
				BS10.processOrder_DELETE_RULEDEF(spIn);
			}
			else {
				if (inBag.get(PARAM_KEY_IS_ALL).toBoolean())
					spIn.put(PARAM_KEY_MBR_ID, BSConstants.ALL);
				else
					spIn.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());

				spIn.put(PARAM_KEY_MSG_TYPE, inBag.get(PARAM_KEY_MSG_TYPE).toString());
				spIn.put(PARAM_KEY_MSG_FUNCTION, inBag.get(PARAM_KEY_MSG_FUNCTION).toString());
				spIn.put(PARAM_KEY_ERROR_CODE, inBag.get(PARAM_KEY_ERROR_CODE).toString());
				spIn.put("NOTIF_CHANNEL", inBag.get("NOTIF_CHANNEL").toString());
				spIn.put("TO_TYPE", inBag.get("TO_TYPE").toString());
				spIn.put("OZEL_BILDIRIM", inBag.get("OZEL_BILDIRIM").toString());
				spIn.put("PARAM", inBag.get("PARAM").toString());
				spIn.put("PARAM_DATE", inBag.get("PARAM_DATE").toString());
				spIn.put("USER_CODE", inBag.get("USER_CODE").toString());
				spIn.put("TO_MBR_ID", inBag.get("TO_MBR_ID").toString());
				spIn.put("MAX_DAYS_FOR_NOTIF", inBag.get("MAX_DAYS_FOR_NOTIF").toString());
				spIn.put("SABLON_CODE", inBag.get("SABLON_CODE").toString());
				spIn.put(PARAM_KEY_PLUS_MINUS_DAY, inBag.get(PARAM_KEY_PLUS_MINUS_DAY).toString());
				spIn.put("IS_PLUS_MINUS", inBag.get("IS_PLUS_MINUS").toString());
				spIn.put("PARAM_CANCEL", inBag.get("PARAM_CANCEL").toString());
				spIn.put(PARAM_KEY_NOTIF_IF_ERR, inBag.get(PARAM_KEY_NOTIF_IF_ERR).toString());
				spIn.put(MESSAGE_PARAM_MSG_CHANNEL, inBag.get(MESSAGE_PARAM_MSG_CHANNEL).toString());
				spIn.put(PARAM_KEY_QUEUE_OID, inBag.get(PARAM_KEY_QUEUE_OID).toString());
				spIn.put("NOTIF_SEND_TIME", inBag.get("NOTIF_SEND_TIME").toString());
				spIn.put("END_POINT", inBag.get("END_POINT").toString());
				spIn.put("MAIL_SUBJECT", inBag.get("MAIL_SUBJECT").toString());
				spIn.put("RCV_MEMBER", inBag.get("RCV_MEMBER").toString());
				spIn.put(PARAM_KEY_FT_FLAG, inBag.get(PARAM_KEY_FT_FLAG).toString());
				spIn.put(PARAM_KEY_SYNCHRONOUS, inBag.get(PARAM_KEY_SYNCHRONOUS).toString());
				spIn.put(PARAM_KEY_COLLECT_INFO_SERVICE_OID, inBag.get(PARAM_KEY_COLLECT_INFO_SERVICE_OID).toString());
				spIn.put(PARAM_KEY_EXCEPTIONAL_ERROR_CODES, inBag.get(PARAM_KEY_EXCEPTIONAL_ERROR_CODES).toString());
				spIn.put(PARAM_KEY_SWIFT_MSG_TYPE, inBag.get(PARAM_KEY_SWIFT_MSG_TYPE).toString());
				spIn.put(PARAM_KEY_IS_ONLINE_RESULT, inBag.get(PARAM_KEY_IS_ONLINE_RESULT).toString());
				spIn.put(PARAM_KEY_ONLINE_SERVICE_NAME, inBag.get(PARAM_KEY_ONLINE_SERVICE_NAME).toString());
				
				if (StringUtils.equals(inBag.get(PARAM_KEY_IS_ONLINE_RESULT).toString(), "1") && StringUtils.isBlank(inBag.get(PARAM_KEY_OI_TEMPLATE_TYPE).toString()))
					throw new CSException(0, "Şablon tipi seçilmelidir.");
				else if (StringUtils.equals(inBag.get(PARAM_KEY_IS_ONLINE_RESULT).toString(), "1") && StringUtils.isNotBlank(inBag.get(PARAM_KEY_OI_TEMPLATE_TYPE).toString())) {
					spIn.put(PARAM_KEY_OI_TEMPLATE_TYPE, inBag.get(PARAM_KEY_OI_TEMPLATE_TYPE).toString());
				}
				
				if(StringUtils.equals(inBag.get(PARAM_KEY_IS_ONLINE_RESULT).toString(),"1") && StringUtils.isBlank(inBag.get(PARAM_KEY_ONLINE_SERVICE_NAME).toString()))
					throw new CSException(0, "Online servis adı girilmiş olmalıdır. ");

				if (purpose.equals("2"))
					spIn.put(PARAM_KEY_RULE_OID, inBag.get(PARAM_KEY_RULE_OID).toString());
				
				spIn.setServiceName(MksServiceEnum.SERVICE_NEW_UPDATE_RULEDEF);
				ServiceExecuter.executeInNewTx(spIn);
			}

			makeNotification(spIn, ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE, String.valueOf(1), true);

			createSuccessScreenMessage(outBag, msgId);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
}