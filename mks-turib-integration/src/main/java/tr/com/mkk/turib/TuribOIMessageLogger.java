package tr.com.mkk.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DP_TID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OI_LOG_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DP_TID;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.FLAG_ERROR;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.FLAG_SENT;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.FLAG_UNRECOVERABLE_ERROR;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.FLAG_UNSENT;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.GP_TURIB_OI_SERVICE_NAMES;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_ERROR;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_INCOMING_TO_DP;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_RETURN_FROM_DP;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.onlineintegration.orm.TuribOIMessage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Online_Integration)
public class TuribOIMessageLogger {

	@MksService(serviceName = MksServiceEnum.TURIB_IO_MESSAGE_LOGGER)
	public SP logTuribIOMessage(SP logRequestSP) throws KSPException {
		SP spout = new SP();
		try {
			String dpTid   = logRequestSP.getAsString(PARAM_KEY_DP_TID);
			String logType = logRequestSP.getAsString(PARAM_KEY_LOG_TYPE);
			
			TuribOIMessage turibOIMessage = getTuribOIMessage(dpTid);
			boolean isTuribMessageExists  = turibOIMessage != null;
			if (!isTuribMessageExists && logType.equals(LOG_TYPE_INCOMING_TO_DP))
				createNewOIMessage(logRequestSP);
			else if(isTuribMessageExists && (logType.equals(LOG_TYPE_RETURN_FROM_DP) || logType.equals(LOG_TYPE_ERROR)))
				updateOIMessage(turibOIMessage, logRequestSP);
			else
				MkkLogger.log(MkkLevel.WARN, String.format("Ignore writing the log because of logType !! logType: %s, isTuribMessageExists: %s", logType, isTuribMessageExists));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static void createNewOIMessage(SP logRequestSP) throws DaoException, KSPException {
		TuribOIMessage message = new TuribOIMessage();
		message.setClientIp(logRequestSP.getAsString(PARAM_KEY_CLIENT_IP));
		message.setDpTid(logRequestSP.getAsString(PARAM_KEY_DP_TID));
		message.setMemberCode(logRequestSP.getAsString(PARAM_KEY_MEMBER_CODE));
		message.setSenderRef(logRequestSP.getAsString(PARAM_KEY_SENDER_REF));
		message.setServiceName(logRequestSP.getAsString(PARAM_KEY_SERVICE_NAME));
		message.setIncomingMessage(HibernateUtil.stringToClob(logRequestSP.getAsString(PARAM_KEY_MESSAGE)));
		message.setDpChannel(logRequestSP.getAsString(PARAM_KEY_CHANNEL));
		message.setSendFlag(FLAG_UNSENT);
		message.setProcessDate(new MKKDateTime(true).getTime());
		message.setProcessTime(MKKDateTimeUtil.formatAsTime());
		if(StringUtils.isNoneBlank(logRequestSP.getAsStringNotFound(PARAM_KEY_OI_LOG_API_TYPE)))
			message.setApiType(logRequestSP.getAsStringNotFound(PARAM_KEY_OI_LOG_API_TYPE));

		Session session = HibernateUtil.getSession(KSPConstants.KEPDS);
		session.save(message);
		session.flush();
	}
	
	private static void updateOIMessage(TuribOIMessage turibOIMessage, SP logRequestSP) throws DaoException, KSPException {
		turibOIMessage.setReturnMessage(HibernateUtil.stringToClob(logRequestSP.getAsString(PARAM_KEY_MESSAGE)));
		turibOIMessage.setMessageId(logRequestSP.get(PARAM_KEY_MESSAGE_ID).toBigDecimal());
		turibOIMessage.setReturnCode(logRequestSP.getAsString(PARAM_KEY_RETURN_CODE));
		turibOIMessage.setReturnDesc(logRequestSP.getAsString(PARAM_KEY_RETURN_DESC));

		String logType = logRequestSP.getAsString(PARAM_KEY_LOG_TYPE);
		if (LOG_TYPE_RETURN_FROM_DP.equals(logType)) {
			String[] oiServicesArray = StringUtils.split(CacheUtil.getGeneralParamValue(GP_TURIB_OI_SERVICE_NAMES, ""), ",");

			// mark this transaction as completed
			if (logRequestSP.getAsString(PARAM_KEY_RETURN_CODE).equals(ErrorConstants._0000_errorCode) || !Arrays.asList(oiServicesArray).contains(turibOIMessage.getServiceName()))
				turibOIMessage.setSendFlag(FLAG_SENT);
			else
				turibOIMessage.setSendFlag(FLAG_ERROR);

			// and set the response message
			turibOIMessage.setReturnMessage(HibernateUtil.stringToClob(logRequestSP.getAsString(PARAM_KEY_MESSAGE)));
		}
		else if (LOG_TYPE_ERROR.equals(logType)) {
			turibOIMessage.setSendFlag(FLAG_UNRECOVERABLE_ERROR);
		}

		Session session = HibernateUtil.getSession(KSPConstants.KEPDS);
		session.update(turibOIMessage);
		session.flush();
	}
	
	@SuppressWarnings("unchecked")
	private TuribOIMessage getTuribOIMessage(String dpTid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.KEPDS);

			Query<String> oiMessageQuery = session.createQuery("select toim.objid from TuribOIMessage toim where toim.dpTid = :dpTid");
			oiMessageQuery.setParameter(QUERY_PARAM_DP_TID, dpTid);

			List<String> messageList = oiMessageQuery.list();
			if (!messageList.isEmpty())
				return session.get(TuribOIMessage.class, messageList.get(0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}