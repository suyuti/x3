package tr.com.mkk.oi;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_QUERY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MBR_CODES_FOR_TURIBSERVICES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_DATE_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_TIME_DURATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_REF;
import java.sql.Clob;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.OILoggerConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

import static tr.com.mkk.oi.constants.OnlineIntegrationConstants.OE10_MAX_ROW_COUNT;

@Component(name = MksComponent.Online_Integration)
public class OIMessageQueryService {

	/**
	 * SERVICE_OI_MESSAGE_BY_SENDER_REF
	 * 
	 * Handle OiService query message by sender ref
	 * 
	 * sp -> HEADER_TID sp -> HEADER_SENDER_MEMBER sp -> HEADER_SENDER_REFERENCE sp -> QUERY_TID sp -> QUERY_SERVICE_NAME sp -> QUERY_SENDER_REFERENCE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.SERVICE_OI_MESSAGE_BY_SENDER_REF)
	public SP handleOiMessageQueryBySenderRef(SP spin) throws Exception {
		SP spout = new SP();

		try {
			String querySenderReference = "";
			String senderMember = "";
			
			if (spin.existsAndNotEmpty(MESSAGE_PARAM_SENDER_MEMBER_CODE))
				senderMember = spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);
			
			if (spin.existsAndNotEmpty(PARAM_KEY_QUERY_SENDER_REFERENCE))
				querySenderReference = spin.getAsString(PARAM_KEY_QUERY_SENDER_REFERENCE);
			
			
			List<String> messages = getMessages(senderMember, querySenderReference);

			int messageCount = 0;
			if ((messages == null) || ((messageCount = messages.size()) < 1)) {
				spout.put(PARAM_KEY_RESULT, ErrorConstants.BS026_errorCode);
				spout.put(PARAM_KEY_RESULT_DESC, new ErrorCodeModel().findByErrorCode(ErrorConstants.BS026_errorCode).getErrorDesc());

				// note that queryResponse is null
				return spout;
			}

			MkkLogger.log(MkkLevel.DEBUG, logPref(querySenderReference) + "Found " + messageCount + " messages.");

			List<Notification> notifications = getNotifications(senderMember, querySenderReference);
			if (notifications == null || notifications.isEmpty()) {
				MkkLogger.log(MkkLevel.WARN, logPref(querySenderReference) + "Cannot get message notifications/responses from db!");
				
				Message message = HibernateUtil.getSession().get(Message.class, messages.get(0));

				spout.put(MESSAGE_PARAM_MESSAGE_ID, message.getMessageId());
				spout.put(PARAM_KEY_RECEIVER_MEMBER, CacheHelper.getCacheByOid(message.getRcvMbrIdOid(), Member.class).getMbrId());
				spout.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
				spout.put(MESSAGE_PARAM_SENDER_REFERENCE, querySenderReference);
				spout.put(PARAM_KEY_MKK_SENDER_REFERENCE, "");
				spout.put(PARAM_KEY_RESULT, message.getErrorCodeOid() != null ? CacheUtil.getErrorCodeByOid(message.getErrorCodeOid()).getErrorCode()  :  ErrorConstants.BS027_errorCode);
				spout.put(PARAM_KEY_RESULT_DESC, message.getErrorCodeOid() != null ?  CacheUtil.getErrorCodeByOid(message.getErrorCodeOid()).getErrorDesc() :   new ErrorCodeModel().findByErrorCode(ErrorConstants.BS027_errorCode).getErrorDesc());
				return spout;
			}

			Notification notif = notifications.get(0);
			Message message = HibernateUtil.getSession().get(Message.class, notif.getMsgIdOid());
			
			spout.put(MESSAGE_PARAM_MESSAGE_ID, message.getMessageId());
			spout.put(PARAM_KEY_RECEIVER_MEMBER, CacheHelper.getCacheByOid(message.getRcvMbrIdOid(), Member.class).getMbrId());
			spout.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			spout.put(MESSAGE_PARAM_SENDER_REFERENCE, querySenderReference);
			spout.put(PARAM_KEY_MKK_SENDER_REFERENCE, notif.getNotifRefNo());
			spout.put(PARAM_KEY_RESULT, notif.getErrorCodeOid() != null ? CacheUtil.getErrorCodeByOid(notif.getErrorCodeOid()).getErrorCode() : "");
			spout.put(PARAM_KEY_RESULT_DESC, notif.getErrorCodeOid() != null ? CacheUtil.getErrorCodeByOid(notif.getErrorCodeOid()).getErrorDesc() : "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	/**
	 * Mesajın kendisini ve durumunu dönen servis
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.SERVICE_OI_MESSAGE_AND_STATE_QUERY_BY_SENDER_REF)
	public SP handleOiMessageAnStateQueryBySenderRef(SP spin) throws Exception {
		SP spout = new SP();

		try {
			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			String queryType = spin.get(PARAM_KEY_QUERY_TYPE).toString();

			String mbrFromParam = CacheUtil.getGeneralParamByKeyCode(MBR_CODES_FOR_TURIBSERVICES, "").getKeyValue();
			List<String> memberList = Arrays.asList(mbrFromParam.trim().split(","));

			Session session = HibernateUtil.getSession();

			StringBuilder stringQuery = new StringBuilder();

			stringQuery.append("SELECT OI.OBJID  AS OBJID, ");
			stringQuery.append("       'OI'  AS CHANNEL, ");
			stringQuery.append("       OI.SENDER_REF AS REFERENCE_NO, ");
			stringQuery.append("       OI.MEMBER_CODE AS MEMBER_CODE, ");
			stringQuery.append("       TO_DATE( CONCAT(TO_CHAR(OI.PROCESS_DATE, 'YYYY-MM-DD'), OI.PROCESS_TIME), 'YYYY-MM-DD hh24:mi:ss') AS DATE_TIME, ");
			stringQuery.append("       OI.SERVICE_NAME  AS SERVICE_NAME, ");
			stringQuery.append("       DECODE(OI.SEND_FLAG, 'S', 'İşlendi', 'X', 'Hatalı', 'İşleniyor') AS  STATE, ");
			stringQuery.append("       (OI.LAST_CHANGE_DATE-OI.CREATION_DATE)* 24 * 60 * 60 * 1000 AS TIME_DURATION, ");
			stringQuery.append("       OI.API_TYPE  AS API_TYPE, ");
			stringQuery.append("       CASE WHEN OI.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_CODE else OMD.RETURN_CODE end AS RETURN_CODE, ");
			stringQuery.append("       CASE WHEN OI.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_DESC else OMD.RETURN_DESC end AS RETURN_DESC  ");

			if (queryType.equals(MESSAGE_QUERY)) {
				stringQuery.append("       ,OI.MESSAGE AS MESSAGE, ");
				stringQuery.append("       OI.RETURN_MESSAGE AS RETURN_MESSAGE ");
			}

			stringQuery.append(" FROM  KEPOWNER.OI_MESSAGES OI, ");
			stringQuery.append("       KEPOWNER.OI_MESSAGE_DETAILS omd, MESSAGES m, MEMBERS mbr, ERROR_CODES e ");
			stringQuery.append(" WHERE OI.OBJID = omd.OI_MESSAGE_OID(+) ");
			stringQuery.append("      AND OMD.TYPE(+) IN ('4', 'E') ");
			stringQuery.append("      AND m.SENDER_REF(+) = oi.SENDER_REF  ");
			stringQuery.append("      AND m.SDR_MBR_ID_OID(+) = mbr.objid  ");
			stringQuery.append("      AND m.RECEIVED_DATE(+)  = oi.PROCESS_DATE  ");
			stringQuery.append("      AND e.OBJID(+)  = m.ERROR_CODE_OID  ");
			stringQuery.append("      AND mbr.mbr_id = oi.MEMBER_CODE   ");

			if (queryType.equals(MESSAGE_QUERY)) {
				stringQuery.append(" AND OI.OBJID = :objId ");

			}
			stringQuery.append(" AND OI.SENDER_REF = :msgSenderRef ");
			stringQuery.append(" AND OI.MEMBER_CODE = :memberCode ");

			if (memberList.contains(spin.getAsString(PARAM_KEY_SENDER_MEMBER))) {
				stringQuery.append("UNION ALL ");

				stringQuery.append("SELECT TOM.OBJID  AS OBJID, ");
				stringQuery.append("       'TURIB' AS CHANNEL, ");
				stringQuery.append("       TOM.SENDER_REF AS REFERENCE_NO, ");
				stringQuery.append("       TOM.MEMBER_CODE AS MEMBER_CODE, ");
				stringQuery.append("       TO_DATE( CONCAT(TO_CHAR(TOM.PROCESS_DATE, 'YYYY-MM-DD'), TOM.PROCESS_TIME), 'YYYY-MM-DD hh24:mi:ss') AS DATE_TIME, ");
				stringQuery.append("       TOM.SERVICE_NAME AS SERVICE_NAME, ");
				stringQuery.append("       DECODE(TOM.SEND_FLAG, 'S', 'İşlendi', 'X', 'Hatalı', 'İşleniyor') AS  STATE, ");
				stringQuery.append("       (TOM.LAST_CHANGE_DATE-TOM.CREATION_DATE)* 24 * 60 * 60 * 1000 AS TIME_DURATION, ");
				stringQuery.append("       TOM.API_TYPE AS API_TYPE, ");
				stringQuery.append("       CASE WHEN TOM.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_CODE else TOM.RETURN_CODE end AS RETURN_CODE, ");
				stringQuery.append("       CASE WHEN TOM.API_TYPE = 'REST' AND m.objid IS NOT NULL then e.ERROR_DESC else TOM.RETURN_DESC end AS RETURN_DESC  ");

				if (queryType.equals(MESSAGE_QUERY)) {
					stringQuery.append("       ,TOM.INCOMING_MESSAGE AS MESSAGE, ");
					stringQuery.append("       TOM.RETURN_MESSAGE AS RETURN_MESSAGE ");
				}

				stringQuery.append(" FROM  KEPOWNER.TURIB_OI_MESSAGES TOM, MESSAGES m, MEMBERS mbr, ERROR_CODES e ");
				stringQuery.append(" WHERE TOM.RECORD_STATUS = 'A' ");
				stringQuery.append("      AND m.SENDER_REF(+) = TOM.SENDER_REF  ");
				stringQuery.append("      AND m.SDR_MBR_ID_OID(+) = mbr.objid  ");
				stringQuery.append("      AND m.RECEIVED_DATE(+)  = TOM.PROCESS_DATE  ");
				stringQuery.append("      AND e.OBJID(+)  = m.ERROR_CODE_OID  ");
				stringQuery.append("      AND mbr.mbr_id = TOM.MEMBER_CODE   ");

				if (queryType.equals(MESSAGE_QUERY)) {
					stringQuery.append("   AND TOM.OBJID = :objId");

				}
				stringQuery.append(" AND TOM.SENDER_REF = :msgSenderRef ");
				stringQuery.append(" AND TOM.MEMBER_CODE = :memberCode ");

			}

			stringQuery.append("      ORDER BY DATE_TIME DESC");

			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(OE10_MAX_ROW_COUNT, "2000").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			@SuppressWarnings("unchecked")
			Query<Object> querylist = session.createSQLQuery(stringQuery.toString());
			querylist.setMaxResults(maxRowCount);

			if (queryType.equals(MESSAGE_QUERY)) {
				querylist.setParameter("objId", spin.getAsString(PARAM_KEY_ENTRY_KEY));

			}
			querylist.setParameter("msgSenderRef", spin.getAsString(PARAM_KEY_MSG_SENDER_REF));
			querylist.setParameter("memberCode", spin.getAsString(PARAM_KEY_SENDER_MEMBER));

			List<Object> list = querylist.list();
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);

				if (queryType.equals(MESSAGE_QUERY)) {
					spout.put(PARAM_KEY_LIST, i, PARAM_DATE_TIME, Tools.defaultEmptyIfNull(rows[4]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERVICE_NAME, Tools.defaultEmptyIfNull(rows[5]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_API_TYPE, Tools.defaultEmptyIfNull(rows[8]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_MESSAGE, HibernateUtil.clobToString((Clob) rows[11]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_RETURN_MESSAGE, HibernateUtil.clobToString((Clob) rows[12]));
				} else {
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ENTRY_KEY, Tools.defaultEmptyIfNull(rows[0]));
					spout.put(PARAM_KEY_LIST, i, PARAM_DATE_TIME, Tools.defaultEmptyIfNull(rows[4]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERVICE_NAME, Tools.defaultEmptyIfNull(rows[5]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_STATE, Tools.defaultEmptyIfNull(rows[6]));
					spout.put(PARAM_KEY_LIST, i, PARAM_TIME_DURATION, Tools.defaultEmptyIfNull(rows[7]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_API_TYPE, Tools.defaultEmptyIfNull(rows[8]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_RETURN_CODE, Tools.defaultEmptyIfNull(rows[9]));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_RETURN_DESC, Tools.defaultEmptyIfNull(rows[10]));
				}

			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getMessages(String senderMember, String senderRef) throws DaoException {
		// get a session
		Session session = HibernateUtil.getSession();

		// prepare the query
		Query<String> query = session.createQuery("select m.objid from Message m, Member mbr where m.senderReference = :senderRef and m.sdrMbrIdOid = mbr.objid and mbr.mbrId = :senderMember ")
				.setParameter(QUERY_PARAM_SENDER_MEMBER, senderMember)
				.setParameter(QUERY_PARAM_SENDER_REF, senderRef);

		// set the limit
		query.setMaxResults(OILoggerConstants.MAX_QUERY_COUNT);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	private static List<Notification> getNotifications(String senderMember, String senderRef) throws DaoException {
		// get a session
		Session session = HibernateUtil.getSession();

		StringBuilder hql = new StringBuilder();
		hql.append("select n from Notification n, Message m, Member mbr");
		hql.append(" where n.senderReference = m.senderReference ");
		hql.append("   and m.msgFunctionOid = n.msgFunctionOid");
		hql.append("   and m.senderReference = :senderRef");
		hql.append("   and m.sdrMbrIdOid = mbr.objid");
		hql.append("   and mbr.mbrId = :senderMember");

		// prepare the query
		Query<Notification> query = session.createQuery(hql.toString())
				.setParameter(QUERY_PARAM_SENDER_MEMBER, senderMember)
				.setParameter(QUERY_PARAM_SENDER_REF, senderRef);

		// set the limit
		query.setMaxResults(OILoggerConstants.MAX_QUERY_COUNT);

		return query.list();
	}
	
	private static String logPref(String tid) {
		return new StringBuilder().append("[").append(tid).append("] ").toString();
	}
}