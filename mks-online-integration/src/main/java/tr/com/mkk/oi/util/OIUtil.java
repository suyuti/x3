package tr.com.mkk.oi.util;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DP_TID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OI_LOG_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.GP_OI_SERVICE_NAMES;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.OILoggerConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.notification.orm.NotificationRule;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.ksp.onlineintegration.orm.OIAsyncServiceResult;
import tr.com.mkk.ksp.onlineintegration.orm.OIMessageDetails;
import tr.com.mkk.ksp.onlineintegration.orm.OIMessages;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.ws.schemas.oilogger.LogRequestType;

@Component(name = MksComponent.Online_Integration)
public class OIUtil {

	/**
	 * CREATE_IO_MESSAGE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CREATE_IO_MESSAGE)
	public SP createOiMessage(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			LogRequestType logRequest = new LogRequestType();
			if (spin.existsAndNotEmpty(PARAM_KEY_CHANNEL))
				logRequest.setChannel(spin.getAsString(PARAM_KEY_CHANNEL));
			if (spin.existsAndNotEmpty(PARAM_KEY_CLIENT_IP))
				logRequest.setClientIP(spin.getAsString(PARAM_KEY_CLIENT_IP));
			if (spin.existsAndNotEmpty(PARAM_KEY_DP_TID))
				logRequest.setDpTid(spin.getAsString(PARAM_KEY_DP_TID));
			if (spin.existsAndNotEmpty(PARAM_KEY_LOG_TYPE))
				logRequest.setLogType(spin.getAsString(PARAM_KEY_LOG_TYPE));
			if (spin.existsAndNotEmpty(PARAM_KEY_MEMBER_CODE))
				logRequest.setMemberCode(spin.getAsString(PARAM_KEY_MEMBER_CODE));
			if (spin.existsAndNotEmpty(PARAM_KEY_MESSAGE_ID))
				logRequest.setMessageId(spin.getAsString(PARAM_KEY_MESSAGE_ID));
			if (spin.existsAndNotEmpty(PARAM_KEY_SENDER_REF))
				logRequest.setSenderRef(spin.getAsString(PARAM_KEY_SENDER_REF));
			if (spin.existsAndNotEmpty(PARAM_KEY_MESSAGE))
				logRequest.setMessage(spin.getAsString(PARAM_KEY_MESSAGE));
			if (spin.existsAndNotEmpty(PARAM_KEY_SERVICE_NAME))
				logRequest.setServiceName(spin.getAsString(PARAM_KEY_SERVICE_NAME));
			if (spin.existsAndNotEmpty(PARAM_KEY_RETURN_CODE))
				logRequest.setReturnCode(spin.getAsString(PARAM_KEY_RETURN_CODE));
			if (spin.existsAndNotEmpty(PARAM_KEY_RETURN_DESC))
				logRequest.setReturnDesc(spin.getAsString(PARAM_KEY_RETURN_DESC));
			if (spin.existsAndNotEmpty(PARAM_KEY_OI_LOG_API_TYPE))
				logRequest.setApi(spin.getAsString(PARAM_KEY_OI_LOG_API_TYPE));

			spout.put(PARAM_KEY_OID, OILoggerUtils.newMessage(logRequest));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * HANDLE_IO_MESSAGE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.HANDLE_IO_MESSAGE)
	public SP handleOiMessageRequest(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			LogRequestType logRequest = new LogRequestType();
			if (spin.existsAndNotEmpty(PARAM_KEY_CHANNEL))
				logRequest.setChannel(spin.getAsString(PARAM_KEY_CHANNEL));
			if (spin.existsAndNotEmpty(PARAM_KEY_CLIENT_IP))
				logRequest.setClientIP(spin.getAsString(PARAM_KEY_CLIENT_IP));
			if (spin.existsAndNotEmpty(PARAM_KEY_DP_TID))
				logRequest.setDpTid(spin.getAsString(PARAM_KEY_DP_TID));
			if (spin.existsAndNotEmpty(PARAM_KEY_LOG_TYPE))
				logRequest.setLogType(spin.getAsString(PARAM_KEY_LOG_TYPE));
			if (spin.existsAndNotEmpty(PARAM_KEY_MEMBER_CODE))
				logRequest.setMemberCode(spin.getAsString(PARAM_KEY_MEMBER_CODE));
			if (spin.existsAndNotEmpty(PARAM_KEY_MESSAGE_ID))
				logRequest.setMessageId(spin.getAsString(PARAM_KEY_MESSAGE_ID));
			if (spin.existsAndNotEmpty(PARAM_KEY_SENDER_REF))
				logRequest.setSenderRef(spin.getAsString(PARAM_KEY_SENDER_REF));
			if (spin.existsAndNotEmpty(PARAM_KEY_MESSAGE))
				logRequest.setMessage(spin.getAsString(PARAM_KEY_MESSAGE));
			if (spin.existsAndNotEmpty(PARAM_KEY_SERVICE_NAME))
				logRequest.setServiceName(spin.getAsString(PARAM_KEY_SERVICE_NAME));
			if (spin.existsAndNotEmpty(PARAM_KEY_RETURN_CODE))
				logRequest.setReturnCode(spin.getAsString(PARAM_KEY_RETURN_CODE));
			if (spin.existsAndNotEmpty(PARAM_KEY_RETURN_DESC))
				logRequest.setReturnDesc(spin.getAsString(PARAM_KEY_RETURN_DESC));
			if (spin.existsAndNotEmpty(PARAM_KEY_OI_LOG_API_TYPE))
				logRequest.setApi(spin.getAsString(PARAM_KEY_OI_LOG_API_TYPE));

			// get a hibernate session
			Session session = HibernateUtil.getSession(KSPConstants.KEPDS);

			// check if the message is already in the db
			Query<OIMessages> query = session.createQuery("select oim from  OIMessages oim where oim.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OID));

			List<OIMessages> list = query.list();

			OIMessages message = list.get(0);

			if (StringUtils.isNotBlank(logRequest.getMessageId())) {
				MkkLogger.log(MkkLevel.DEBUG, "Setting message id " + logRequest.getMessageId() +  " for message " + logRequest.getDpTid());
				message.setMessageId(new BigDecimal(logRequest.getMessageId()));
			}

			OIMessageDetails mDetail = OILoggerUtils.newMessageDetail(logRequest, message);

			String oiServices = CacheUtil.getGeneralParamByKeyCode(GP_OI_SERVICE_NAMES, "").getKeyValue();

			String[] oiServicesArray = StringUtils.split(oiServices, ",");

			if (OILoggerConstants.LOG_TYPE_RETURN_FROM_DP.equals(logRequest.getLogType())) {
				// mark this transaction as completed
				if (logRequest.getReturnCode().equals(ErrorConstants._0000_errorCode)
				        || !Arrays.asList(oiServicesArray).contains(message.getServiceName())) {
					message.setSendFlag(OILoggerConstants.FLAG_SENT);
				}
				else {
					message.setSendFlag(OILoggerConstants.FLAG_ERROR);
				}
				// and set the response message
				message.setReturnMessage(HibernateUtil.stringToClob(logRequest.getMessage()));
			}
			else if (OILoggerConstants.LOG_TYPE_ERROR.equals(logRequest.getLogType())) {
				message.setSendFlag(OILoggerConstants.FLAG_UNRECOVERABLE_ERROR);
				message.setReturnMessage(HibernateUtil.stringToClob(logRequest.getMessage()));
			}

			session.save(mDetail);
			session.update(message);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;

	}

	/**
	 * FIND_IO_MESSAGE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.FIND_IO_MESSAGE)
	public SP findOiMessage(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			spout.put(PARAM_KEY_EXIST, "0");
			// get a hibernate session
			Session session = HibernateUtil.getSession(KSPConstants.KEPDS);

			// check if the message is already in the db
			Query<String> query = session.createQuery("select oim.objid from  OIMessages oim where oim.dpTid = :dpTid ");

			query.setParameter("dpTid", spin.getAsString(PARAM_KEY_TID));

			List<String> list = query.list();

			if (1 == list.size()) {
				spout.put(PARAM_KEY_EXIST, "1");
				spout.put(PARAM_KEY_OID, list.get(0));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * OI_ASYNC_SERVICE_RESULT tablosuna mesajla ile bilgileri ve gönderilecek mesajı kaydeder.
	 * 
	 * @param spin
	 * @param not
	 * @param nRule
	 * @throws KSPException
	 */
	public static String createOnlineServiceResult(SP spIn, Notification not, NotificationRule nRule, SP addServiceParam) throws KSPException {
		String voicedChars = "[İÖŞÜ]";
		try {
			Session session = HibernateUtil.getSession();

			NotificationSimpleTemplate nTemplate = CacheHelper.getCacheByOid(nRule.getTemplateOid(), NotificationTemplate.class,  NotificationSimpleTemplate.class);

			if (nTemplate == null || StringUtils.isBlank(nTemplate.getTemplate()))
				throw new KSPException(ErrorConstants.BS120_errorCode,
				        String.format("Şablon bilgisi cache uzerinden okunamadi! NOTIFICATION_OID [ %s ] NOTIFICATION_TEMPLATE_OID [  %s ]", not.getObjid(), nRule.getTemplateOid()),
				        new String[] { not.getObjid(), nRule.getTemplateOid() });

			MkkLogger.log(MkkLevel.INFO, "createOnlineServiceResult >> NOTIFICATION_OID: " + not.getObjid() + " NOTIFICATION_TEMPLATE_OID : " + nTemplate.getObjid() + " REFERENCE : " + not.getSenderReference());

			if (spIn.existsKey("CORE_RC"))
				spIn.remove("CORE_RC");

			if (spIn.existsKey("CORE_SIGN"))
				spIn.remove("CORE_SIGN");

			BigDecimal refNo = new BigDecimal(HibernateUtil.sequenceGenerator(KSPConstants.SEQ_NOTIFICATIONS_REFNO));

			String serviceName = "";
			if (StringUtils.isNotBlank(nRule.getOnlineServiceName())) {
				serviceName = StringUtils.upperCase(nRule.getOnlineServiceName());
				serviceName = "_" + serviceName.replaceAll(voicedChars, "");
			}

			String messageToBeWritten = "";
			if (addServiceParam != null && !addServiceParam.isEmpty()) {
				SP tempSP = new SP(spIn);
				tempSP.putAll(addServiceParam);
				messageToBeWritten = tempSP.fillTemplate(nTemplate);
			}
			else {
				messageToBeWritten = spIn.fillTemplate(nTemplate);
			}
			
			String regexReceiverMember = "";
			
		
			if (StringUtils.equals(nRule.getOiTemplateType(), KSPConstants.REST)) {
				regexReceiverMember = "\\\"receiverMember\\\"\\s*?:\\s*?\\\"(.*?)\\\"";
			} 
			else {
				regexReceiverMember = "<.*:?receiverMember>(.*)</.*:?receiverMember>";
			}
			
			Pattern patternResult = Pattern.compile(regexReceiverMember);
			Matcher matcherResult = patternResult.matcher(messageToBeWritten);
			
			String mbrId = null;
			if (matcherResult.find())
				mbrId = matcherResult.group(1);

			String referenceKey = ((mbrId != null) ? mbrId + "_" : "") + refNo + serviceName;

			spIn.put("OI_ASYNC_SERVICE_REF_KEY", referenceKey);

			OIAsyncServiceResult oiServiceResult = new OIAsyncServiceResult();
			oiServiceResult.setMbrId(mbrId);
			oiServiceResult.setOrderId(null);
			oiServiceResult.setProcessDate(new MKKDateTime().getDateTime());
			oiServiceResult.setSenderReference(not.getSenderReference());
			oiServiceResult.setReferenceKey(referenceKey);
			oiServiceResult.setServiceName(nRule.getOnlineServiceName());
			oiServiceResult.setServiceResult(HibernateUtil.stringToClob(messageToBeWritten));
			oiServiceResult.setApiType(nRule.getOiTemplateType());
			
			session.save(oiServiceResult);
			session.flush();
			
			return oiServiceResult.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
}