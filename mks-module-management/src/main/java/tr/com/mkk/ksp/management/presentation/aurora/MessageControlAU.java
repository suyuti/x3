package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Clob;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.orm.MessageSearchConcept;
import tr.com.mkk.ksp.management.orm.MessageSearchMapping;

public class MessageControlAU extends AuroraScreenUI {

	private static final String CSBAG_PARAM_MSG_SEARCH_FILTER = "MSG_SEARCH_FILTER";
	private static final int MSG_SEARCH_FILTER_COL_NO_CONCEPT_OID = 0;
	private static final int MSG_SEARCH_FILTER_COL_NO_CONCEPT_VALUE = 3;

	/**
	 * Servis : MKK_MANAGEMENT_SEARCH_MESSAGES
	 * 
	 * Amaç : VT deki Mesaj kayıtlarını sorgular
	 * 
	 * @param MSG_TYPE, MSG_FUNCTION, START_DATE, END_DATE, MSG_ID, SENDER_REFERENCE, MSG_LOB, ERROR_STATUS
	 * @return MESSAGES_TABLE
	 * @throws CSException
	 */
	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_SEARCH_MESSAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_SEARCH_MESSAGES)
	public static CSBag searchMessages(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		List<Message> lstMessages = null;

		try {
			validateSearchCriteria(inBag);

			String msgType = inBag.get("MSG_TYPE").toString();
			String msgFunction = inBag.get("MSG_FUNCTION").toString();
			String startDate = inBag.get("START_DATE").toString();
			String endDate = inBag.get("END_DATE").toString();
			String msgID = inBag.get("MSG_ID").toString();
			String senderRef = inBag.get("SENDER_REFERENCE").toString();
			String msgLob = inBag.get("MSG_LOB").toString();
			String errorStatus = inBag.get("ERROR_STATUS").toString();
			String msgChannel = inBag.get("MSG_CHANNEL").toString();

			String purpose = ManagementConstants.PURPOSE_MANAGEMENT_SEARCH_MESSAGES;
			inBag.remove("SENDER_REFERENCE");
			createMessage(inBag, KSPConstants.MANAGE, purpose);

			String[] msgControlFunctions = CacheUtil.getGeneralParamByKeyCode("MESSAGE_CONTROL_AS_FUNCTIONS",
			        "SEND_SETTL_INFO_CSV,SEND_SETTL_INFO_CSV_BRUT,SEND_SETTL_INFO_CSV_REPO,CORRECT_INVS_TRADE_INFO_CSV,CORRECT_INVS_TRADE_INFO_CSV_BRUT").getKeyValue().split(",");

			boolean fromMessageDetails = Arrays.asList(msgControlFunctions).contains(msgFunction);

			session = HibernateUtil.getSession();

			Query<Message> query;
			StringBuilder sqlQueryBuilder = new StringBuilder();

			if (!StringUtils.isEmpty(msgID) || !StringUtils.isEmpty(senderRef)) {
				sqlQueryBuilder.append("select message from Message message where 1=1");

				if (!StringUtils.isEmpty(msgID))
					sqlQueryBuilder.append(" and message.messageId = :messageId");

				if (!StringUtils.isEmpty(senderRef))
					sqlQueryBuilder.append(" and message.senderReference = :senderReference");

				query = session.createQuery(sqlQueryBuilder.toString());

				if (!StringUtils.isEmpty(msgID))
					query.setParameter("messageId", msgID);

				if (!StringUtils.isEmpty(senderRef))
					query.setParameter("senderReference", senderRef);
			}
			else {
				String isSuccessExistsSql = "";
				String tvsMemberOid = new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid();

				HashMap<String, ArrayList<String>> messageFilterMap = null;
				if ((KSPConstants.MESSAGE_CHANNEL_TVS.equals(msgChannel) || KSPConstants.MESSAGE_CHANNEL_BISTECH.equals(msgChannel)) && inBag.getSize(CSBAG_PARAM_MSG_SEARCH_FILTER) > 0) {
					messageFilterMap = getMessageFilterMap(inBag);
				}

				if (KSPConstants.MESSAGE_CHANNEL_BISTECH.equals(msgChannel)) {
					sqlQueryBuilder.append("select message from Message message, BistechMessages bistechMessages");
					sqlQueryBuilder.append(" where trunc(bistechMessages.msgRcvTime) between TO_DATE(:startDate,'YYYYMMDD') and TO_DATE(:endDate,'YYYYMMDD')");
					sqlQueryBuilder.append("   and message.senderReference = bistechMessages.senderReference ");
					sqlQueryBuilder.append("   and message.sdrMbrIdOid = :memberOid ");

					// MSG_FUNCTIONS
					sqlQueryBuilder.append("   and bistechMessages.msgFuncOid in (select objid from MsgFunction mf where mf.msgType.msgType = :msgType ");
					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append("  and mf.msgFunction = :msgFunction");
					sqlQueryBuilder.append(" )");

					if (messageFilterMap != null && !messageFilterMap.isEmpty())
						sqlQueryBuilder.append(getMessageFilterSQL("bistechMessages.msgLob", messageFilterMap));
					else if (!StringUtils.isEmpty(msgLob))
						sqlQueryBuilder.append(" and instr(bistechMessages.msgLob, :msgLob) > 0");
				}
				else if (KSPConstants.MESSAGE_CHANNEL_TVS.equals(msgChannel)) {
					sqlQueryBuilder.append("select message from Message message, SonicJmsMessages sonicJmsMessages");
					sqlQueryBuilder.append(" where sonicJmsMessages.msgType = :msgType");
					sqlQueryBuilder.append("   and sonicJmsMessages.preparationDate between TO_DATE(:startDate,'YYYYMMDD') and TO_DATE(:endDate,'YYYYMMDD')");
					sqlQueryBuilder.append("   and message.senderReference = sonicJmsMessages.senderReference");
					sqlQueryBuilder.append("   and message.sdrMbrIdOid = :memberOid");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and sonicJmsMessages.msgPurpose = :msgFunction");

					if (messageFilterMap != null && !messageFilterMap.isEmpty())
						sqlQueryBuilder.append(getMessageFilterSQL("sonicJmsMessages.messageText", messageFilterMap));
					else if (!StringUtils.isEmpty(msgLob))
						sqlQueryBuilder.append(" and instr(sonicJmsMessages.messageText, :msgLob) > 0");
				}
				else {
					if (StringUtils.isEmpty(msgID))
						ExceptionHandler.throwCSException("Mesaj ID bilgisi zorunludur.");

					sqlQueryBuilder.append("select message from Message message,  MsgFunction mf");
					sqlQueryBuilder.append(" where message.msgTypeOid = mf.msgType.objid ");
					sqlQueryBuilder.append("   and message.msgFunctionOid = mf.objid");
					sqlQueryBuilder.append("   and message.messageId = :messageId");
					sqlQueryBuilder.append("   and mf.msgType.msgType = :msgType");
					sqlQueryBuilder.append("   and message.receivedDate between TO_DATE(:startDate,'YYYYMMDD') and TO_DATE(:endDate,'YYYYMMDD')");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					if (!StringUtils.isEmpty(msgLob))
						sqlQueryBuilder.append(" and instr(message.msgLob, :msgLob) > 0");
				}

				isSuccessExistsSql = (fromMessageDetails ? "(select 1 from MessageDetail md where md.msgIdOid = message.objid and md.errorCodeOid <> '" + ErrorConstants._0000_errorCode + "')"
				        : "(select 1 from Notification notif where notif.msgIdOid = message.objid and notif.errorCodeOid <> '" + ErrorConstants._0000_errorCode + "')");

				if (StringUtils.equals(errorStatus, "0")) {
					sqlQueryBuilder.append(" and not exists ");
					sqlQueryBuilder.append(isSuccessExistsSql);
				}
				else if (StringUtils.equals(errorStatus, "1")) {
					sqlQueryBuilder.append(" and exists ");
					sqlQueryBuilder.append(isSuccessExistsSql);
				}

				sqlQueryBuilder.append(" order by message.receivedDate desc");

				query = session.createQuery(sqlQueryBuilder.toString());

				query.setParameter("msgType", msgType);
				query.setParameter("startDate", startDate);
				query.setParameter("endDate", endDate);
				if (KSPConstants.MESSAGE_CHANNEL_TVS.equals(msgChannel) || KSPConstants.MESSAGE_CHANNEL_BISTECH.equals(msgChannel)) {
					query.setParameter("memberOid", tvsMemberOid);

					String conceptName;
					ArrayList<String> messageFilterList;

					if (messageFilterMap != null) {
						for (Entry<String, ArrayList<String>> messageFilter : messageFilterMap.entrySet()) {
							conceptName = messageFilter.getKey();
							messageFilterList = messageFilter.getValue();
							for (int index = 0; index < messageFilterList.size(); index++)
								query.setString(conceptName + String.valueOf(index), messageFilterList.get(index));
						}
					}
				}
				else
					query.setParameter("messageId", msgID);

				if (!StringUtils.isEmpty(msgFunction))
					query.setParameter("msgFunction", msgFunction);

				if (!StringUtils.isEmpty(msgLob))
					query.setParameter("msgLob", msgLob);
			}

			lstMessages = query.list();
			for (int i = 0; i < lstMessages.size(); i++) {
				Message message = lstMessages.get(i);
				outBag.put("MESSAGES_TABLE", i, "OBJID", message.getObjid());
				outBag.put("MESSAGES_TABLE", i, "MSG_ID", message.getMessageId() == null ? "" : message.getMessageId());
				outBag.put("MESSAGES_TABLE", i, "SENDER_REF", message.getSenderReference() == null ? "" : message.getSenderReference());
				outBag.put("MESSAGES_TABLE", i, "RECORD_COUNT", message.getOrderCount() == null ? "1" : message.getOrderCount());
				outBag.put("MESSAGES_TABLE", i, "MESSAGE", HibernateUtil.clobToString(message.getMsgLob()));

				outBag.put("MESSAGES_TABLE", i, "RECEIVED_DATE", message.getReceivedDate() == null ? ""
				        : MKKDateTimeUtil.formatAsDateDash(MKKDateTimeUtil.parseMKKDateFormattedString(message.getReceivedDate())) + " " + message.getReceivedTime());

				outBag.put("MESSAGES_TABLE", i, "MSG_FUNCTION",
				        CacheHelper.getCacheByOid(message.getMsgFunctionOid(), MsgFunction.class).getFunctionDesc());

			} // end of for

		} // end of try
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}// getMbrSettlementConfirm

	/**
	 * Servis : MKK_MANAGEMENT_RELATED_NOTIFICATIONS
	 * 
	 * Amaç : İlgili mesaj kaydına ait olan bildirimleri sorgular
	 * 
	 * @param MSG_ID_OID, ORDER_COUNT
	 * @return MESSAGES_TABLE
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_RELATED_NOTIFICATIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_RELATED_NOTIFICATIONS)
	public static CSBag getRelatedNotifications(CSBag inBag) throws CSException {
		if (StringUtils.isEmpty(inBag.get("MSG_ID_OID").toString()))
			ExceptionHandler.throwCSException("Lütfen mesaj seçimi yapınız.");

		String msgFunction = null;
		if (inBag.existsBagKey("MSG_FUNCTION"))
			msgFunction = inBag.get("MSG_FUNCTION").toString();

		return getNotifications(inBag.get("MSG_ID_OID").toString(), inBag.get("ORDER_COUNT").toString(), msgFunction, null, null, null, null, null, null, null);
	}

	/**
	 * Servis : MKK_MANAGEMENT_SEARCH_NOTIFICATIONS Amaç : VT deki Bildirim kayıtlarını sorgular
	 * 
	 * @param inBag
	 * @param MSG_TYPE, MSG_FUNCTION, START_DATE, END_DATE, MSG_ID, SENDER_REFERENCE, MSG_LOB, ERROR_STATUS
	 * @return MESSAGES_TABLE
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_SEARCH_NOTIFICATIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_SEARCH_NOTIFICATIONS)
	public static CSBag searchNotifications(CSBag inBag) throws CSException {

		validateSearchCriteria(inBag);

		String msgID = inBag.get("MSG_ID").toString();
		String senderRef = inBag.get("SENDER_REFERENCE").toString();
		String msgType = inBag.get("MSG_TYPE").toString();
		String msgFunction = inBag.get("MSG_FUNCTION").toString();
		String startDate = inBag.get("START_DATE").toString();
		String endDate = inBag.get("END_DATE").toString();
		String msgLob = inBag.get("MSG_LOB").toString();
		String errorStatus = inBag.get("ERROR_STATUS").toString();

		String msgIdOID = null;
		if (inBag.existsBagKey("MSG_ID_OID"))
			msgIdOID = inBag.get("MSG_ID_OID").toString();

		String orderCount = null;
		if (inBag.existsBagKey("ORDER_COUNT"))
			orderCount = inBag.get("ORDER_COUNT").toString();

		return getNotifications(msgIdOID, orderCount, msgFunction, msgID, senderRef, msgType, startDate, endDate, msgLob, errorStatus);
	}

	/**
	 * Servis : MKK_MANAGEMENT_RELATED_NOTIFICATION_DETAILS
	 * 
	 * Amaç : VT "deki Notif_lists Tablosunu getirir. Notifications"i olup da notif_lists"i olmayabilir o yuzden yeni
	 * 
	 * @param inBag
	 * @param MSG_ID_OID
	 * @return MESSAGES_TABLE
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_RELATED_NOTIFICATION_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_RELATED_NOTIFICATION_DETAILS)
	public static CSBag getRelatedNotificationDetails(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		List<Object[]> lstMessages = null;

		try {
			String msgIdOId = inBag.get("MSG_ID_OID").toString();
			String msgId = inBag.get("MSG_ID").toString();
			String errorCodeOID = inBag.get("ERROR_CODE_OID").toString();
			String msgFunction = inBag.get("MSG_FUNCTION").toString();

			if (StringUtils.isEmpty(msgIdOId) && !StringUtils.isEmpty(msgId))
				msgIdOId = getMessageOID(msgId);

			if (!StringUtils.isEmpty(msgIdOId)) {
				session = HibernateUtil.getSession();
				String sqlQuery = " SELECT N.ERROR_CODE_OID,"
				        + "       N.MSG_SEQ_NO,"
				        + "       MF.FUNC_DESC,"
				        + "       NL.NOTIF_STAT,"
				        + "       NL.NOTIF_BODY,"
				        + "       NC.NOTIF_CHANNEL_DESC"
				        + "  FROM NOTIFICATIONS N, MSG_FUNCTIONS MF, NOTIF_LISTS NL, NOTIF_CHANNELS NC"
				        + " WHERE MF.OBJID = N.MSG_FUNCTION_OID"
				        + "   AND NL.NOTIFICATIONS_OID(+) = N.OBJID"
				        + "   AND NC.NOTIF_CHANNEL_CODE = NL.TO_NOTIF_TYPE"
				        + "   AND N.RECORD_STATUS = 'A'"
				        + "   AND MF.RECORD_STATUS = 'A'"
				        + "   AND NL.RECORD_STATUS = 'A'"
				        + "   AND NC.RECORD_STATUS = 'A'"
				        + "   AND N.MSG_ID_OID = :MSG_ID_OID"
				        + "   AND N.ERROR_CODE_OID = :ERROR_CODE_OID ";

				if (!StringUtils.isEmpty(msgFunction))
					sqlQuery += "   AND MF.MSG_FUNCTION = :MSG_FUNCTION ";

				Query<Object[]> query = session.createSQLQuery(sqlQuery);

				query.setParameter("MSG_ID_OID", msgIdOId);
				query.setParameter("ERROR_CODE_OID", errorCodeOID);

				if (!StringUtils.isEmpty(msgFunction))
					query.setParameter("MSG_FUNCTION", msgFunction);

				lstMessages = query.list();
				for (int i = 0; i < lstMessages.size(); i++) {
					Object[] object = lstMessages.get(i);
					String tempErrorCodeOid = (String) object[0];
					outBag.put("NOTIF_LISTS_TABLE", i, "ERROR_CODE", CacheHelper.getCacheByOid(tempErrorCodeOid, ErrorCode.class).getErrorCode());
					outBag.put("NOTIF_LISTS_TABLE", i, "ERROR_DESC", CacheHelper.getCacheByOid(tempErrorCodeOid, ErrorCode.class).getErrorDesc());
					outBag.put("NOTIF_LISTS_TABLE", i, "MSG_SEQ_NO", String.valueOf(object[1]));
					outBag.put("NOTIF_LISTS_TABLE", i, "MSG_FUNCTION", String.valueOf(object[2]));
					outBag.put("NOTIF_LISTS_TABLE", i, "NOTIF_STAT", getNotifStatusStr(String.valueOf(object[3])));
					outBag.put("NOTIF_LISTS_TABLE", i, "NOTIF_BODY", HibernateUtil.clobToString((Clob) object[4]));
					outBag.put("NOTIF_LISTS_TABLE", i, "MSG_CHANNEL", String.valueOf(object[5]));
				}
			}
		}

		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Servis : MKK_MANAGEMENT_GET_RELATED_MESSAGE_FUNCTIONS
	 * 
	 * Amaç : Msg Type ile ilgili olan mesaj fonksiyonlarını döner
	 * 
	 * @param inBag
	 * @param MESSAGE_TYPE
	 * @return MSG_FUNC_LIST
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_RELATED_MESSAGE_FUNCTIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_RELATED_MESSAGE_FUNCTIONS)
	public static CSBag getRelatedMsgFunctions(CSBag inBag) throws CSException {
		Session session = null;
		CSBag spout = new CSBag();

		try {
			session = HibernateUtil.getSession();

			Query<MsgFunction> query = session.createQuery("select mf from MsgFunction as mf "
			        + "where mf.msgType.msgType = :msgType "
			        + "order by functionDesc");

			query.setParameter("msgType", inBag.get("MESSAGE_TYPE").toString());

			List<MsgFunction> list = query.list();

			int i = 0;
			for (MsgFunction msgFunction : list) {
				spout.put("MESSAGE_PURPOSE", i, 0, msgFunction.getMsgFunction());
				spout.put("MESSAGE_PURPOSE", i, 1, msgFunction.getFunctionDesc());

				HibernateUtil.evict(msgFunction);
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return spout;
	}

	/**
	 * Servis : MKK_MANAGEMENT_GET_MESSAGE_SEARCH_CONCEPT_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_MESSAGE_SEARCH_CONCEPT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_MESSAGE_SEARCH_CONCEPT_LIST)
	public static CSBag getMessageSearchConceptList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String messageChannel = null;
			String msgType = null;
			String messageFunction = null;

			if (inBag.existsBagKey("MSG_CHANNEL"))
				messageChannel = inBag.get("MSG_CHANNEL").toString();

			if (StringUtils.isEmpty(messageChannel))
				return outBag;

			if (inBag.existsBagKey("MSG_TYPE"))
				msgType = inBag.get("MSG_TYPE").toString();

			if (inBag.existsBagKey("MSG_FUNCTION"))
				messageFunction = inBag.get("MSG_FUNCTION").toString();

			List<MessageSearchConcept> resutlList = getMessageSearchConceptList(messageChannel, msgType, messageFunction);

			if (!resutlList.isEmpty()) {

				int i = 0;
				for (MessageSearchConcept messageSearchConcept : resutlList) {
					outBag.put("MESSAGE_SEARCH_CONCEPT_LIST", i, "CONCEPT_OID", messageSearchConcept.getObjid());
					outBag.put("MESSAGE_SEARCH_CONCEPT_LIST", i, "CONCEPT_NAME", messageSearchConcept.getConceptName());
					outBag.put("MESSAGE_SEARCH_CONCEPT_LIST", i, "CONCEPT_DESC", messageSearchConcept.getConceptDescription());

					i++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	private static CSBag getNotifications(String msgIdOID, String orderCount, String msgFunction, String msgID, String senderRef, String msgType,
	        String startDate, String endDate, String msgLob, String errorStatus) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		List<Object[]> lstMessages = null;
		String groupStr = " group by notification.errorCodeOid, m.messageId";

		try {

			session = HibernateUtil.getSession();

			String[] msgControlFunctions = CacheUtil.getGeneralParamByKeyCode("MESSAGE_CONTROL_AS_FUNCTIONS",
			        "SEND_SETTL_INFO_CSV,SEND_SETTL_INFO_CSV_BRUT,SEND_SETTL_INFO_CSV_REPO,CORRECT_INVS_TRADE_INFO_CSV,CORRECT_INVS_TRADE_INFO_CSV_BRUT").getKeyValue().split(",");

			if (msgFunction == null) {
				Message msg = session.get(Message.class, msgIdOID);
				msgFunction = CacheHelper.getCacheByOid(msg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction();
			}

			boolean fromMessageDetails = Arrays.asList(msgControlFunctions).contains(msgFunction);

			StringBuilder sqlQueryBuilder = new StringBuilder();
			Query<Object[]> query;

			if (fromMessageDetails) {

				groupStr = " group by md.errorCodeOid, m.messageId";

				if (!StringUtils.isEmpty(msgIdOID)) {
					sqlQueryBuilder.append("select m.messageId, md.errorCodeOid, count(md.objid)");
					sqlQueryBuilder.append("  from MessageDetail md, MsgFunction mf, Message m");
					sqlQueryBuilder.append(" where m.msgFunctionOid = mf.objid");
					sqlQueryBuilder.append("   and m.objid = md.msgIdOid");
					sqlQueryBuilder.append("   and md.msgIdOid = :msgIdOid");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					sqlQueryBuilder.append(groupStr);
					query = session.createQuery(sqlQueryBuilder.toString());

					query.setParameter("msgIdOid", msgIdOID);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

				}
				else if (!StringUtils.isEmpty(msgID) || !StringUtils.isEmpty(senderRef)) {
					sqlQueryBuilder.append("select m.messageId, md.errorCodeOid, count(md.objid)");
					sqlQueryBuilder.append("  from MessageDetail md, MsgFunction mf, Message m ");
					sqlQueryBuilder.append(" where m.msgFunctionOid = mf.objid");
					sqlQueryBuilder.append("   and m.objid = md.msgIdOid");

					if (!StringUtils.isEmpty(senderRef))
						sqlQueryBuilder.append(" and m.senderReference = :senderReference");

					if (!StringUtils.isEmpty(msgID))
						sqlQueryBuilder.append(" and md.msgIdOid in (select objid from Message where messageId = :messageId)");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					sqlQueryBuilder.append(groupStr);

					query = session.createQuery(sqlQueryBuilder.toString());

					if (!StringUtils.isEmpty(senderRef))
						query.setParameter("senderReference", senderRef);

					if (!StringUtils.isEmpty(msgID))
						query.setParameter("messageId", msgID);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

				}
				else {
					String notificationAlias = "md";
					if (StringUtils.isEmpty(msgLob)) {
						sqlQueryBuilder.append("select m.messageId, md.errorCodeOid, count(md.objid)");
						sqlQueryBuilder.append("  from MessageDetail md, MsgFunction mf, Message m");
						sqlQueryBuilder.append(" where 1 = 1");
					}
					else {
						sqlQueryBuilder.append("select m.messageId, md.errorCodeOid, count(md.objid)");
						sqlQueryBuilder.append("  from MsgFunction mf, Message m, MessageDetail md");
						sqlQueryBuilder.append(" where instr(md.messageDetail, :msgLob) > 0");

						notificationAlias = "md";
					}

					sqlQueryBuilder.append(" and m.msgFunctionOid = mf.objid ");
					sqlQueryBuilder.append(" and " + notificationAlias + ".msgIdOid = m.objid ");
					sqlQueryBuilder.append(" and m.receivedDate between TO_DATE(:startDate,'YYYYMMDD') and TO_DATE(:endDate,'YYYYMMDD')");
					sqlQueryBuilder.append(" and mf.msgType.msgType = :msgType");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					if (StringUtils.equals(errorStatus, "0"))
						sqlQueryBuilder.append(" and " + notificationAlias + ".errorCodeOid = '" + ErrorConstants._0000_errorCode + "'");
					else if (StringUtils.equals(errorStatus, "1"))
						sqlQueryBuilder.append(" and " + notificationAlias + ".errorCodeOid <> '" + ErrorConstants._0000_errorCode + "'");

					sqlQueryBuilder.append(" group by " + notificationAlias + ".errorCodeOid, m.messageId");

					query = session.createQuery(sqlQueryBuilder.toString());

					query.setParameter("msgType", msgType);
					query.setParameter("startDate", startDate);
					query.setParameter("endDate", endDate);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

					if (!StringUtils.isEmpty(msgLob))
						query.setParameter("msgLob", msgLob);
				}

			}
			else {

				if (!StringUtils.isEmpty(msgIdOID)) {
					sqlQueryBuilder.append("select m.messageId, notification.errorCodeOid, count(notification.objid)");
					sqlQueryBuilder.append("  from Notification notification, MsgFunction mf, Message m");
					sqlQueryBuilder.append(" where notification.msgFunctionOid = mf.objid");
					sqlQueryBuilder.append("   and m.objid = notification.msgIdOid");
					sqlQueryBuilder.append("   and notification.msgIdOid = :msgIdOid");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					sqlQueryBuilder.append(groupStr);
					query = session.createQuery(sqlQueryBuilder.toString());

					query.setParameter("msgIdOid", msgIdOID);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

				}
				else if (!StringUtils.isEmpty(msgID) || !StringUtils.isEmpty(senderRef)) {
					sqlQueryBuilder.append("select m.messageId, notification.errorCodeOid, count(notification.objid)");
					sqlQueryBuilder.append("  from Notification notification, MsgFunction mf, Message m ");
					sqlQueryBuilder.append(" where notification.msgFunctionOid = mf.objid");
					sqlQueryBuilder.append("   and m.objid = notification.msgIdOid");

					if (!StringUtils.isEmpty(senderRef))
						sqlQueryBuilder.append(" and notification.senderReference = :senderReference");

					if (!StringUtils.isEmpty(msgID))
						sqlQueryBuilder.append(" and notification.msgIdOid in (select objid from Message where messageId = :messageId)");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					sqlQueryBuilder.append(groupStr);

					query = session.createQuery(sqlQueryBuilder.toString());

					if (!StringUtils.isEmpty(senderRef))
						query.setParameter("senderReference", senderRef);

					if (!StringUtils.isEmpty(msgID))
						query.setParameter("messageId", msgID);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

				}
				else {
					String notificationAlias = "notification";
					if (StringUtils.isEmpty(msgLob)) {
						sqlQueryBuilder.append("select m.messageId, notification.errorCodeOid, count(notification.objid)");
						sqlQueryBuilder.append("  from Notification notification, MsgFunction mf, Message m");
						sqlQueryBuilder.append(" where 1 = 1");
					}
					else {
						sqlQueryBuilder.append("select m.messageId, nl.notification.errorCodeOid, count(nl.notification.objid)");
						sqlQueryBuilder.append("  from MsgFunction mf, Message m, NotificationList nl");
						sqlQueryBuilder.append(" where instr(nl.notifBody, :msgLob) > 0");

						notificationAlias = "nl.notification";
					}

					sqlQueryBuilder.append(" and " + notificationAlias + ".msgFunctionOid = mf.objid ");
					sqlQueryBuilder.append(" and " + notificationAlias + ".msgIdOid = m.objid ");
					sqlQueryBuilder.append(" and " + notificationAlias + ".notifCreationDate between TO_DATE(:startDate,'YYYYMMDD') and TO_DATE(:endDate,'YYYYMMDD')");
					sqlQueryBuilder.append(" and mf.msgType.msgType = :msgType");

					if (!StringUtils.isEmpty(msgFunction))
						sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction");

					if (StringUtils.equals(errorStatus, "0"))
						sqlQueryBuilder.append(" and " + notificationAlias + ".errorCodeOid = '" + ErrorConstants._0000_errorCode + "'");
					else if (StringUtils.equals(errorStatus, "1"))
						sqlQueryBuilder.append(" and " + notificationAlias + ".errorCodeOid <> '" + ErrorConstants._0000_errorCode + "'");

					sqlQueryBuilder.append(" group by " + notificationAlias + ".errorCodeOid, m.messageId");

					query = session.createQuery(sqlQueryBuilder.toString());

					query.setParameter("msgType", msgType);
					query.setParameter("startDate", startDate);
					query.setParameter("endDate", endDate);

					if (!StringUtils.isEmpty(msgFunction))
						query.setParameter("msgFunction", msgFunction);

					if (!StringUtils.isEmpty(msgLob))
						query.setParameter("msgLob", msgLob);
				}

			}

			lstMessages = query.list();
			int nToplam = 0;
			int i = 0;
			for (i = 0; i < lstMessages.size(); i++) {
				Object[] object = lstMessages.get(i);
				String sErrorCodeOid = (String) object[1];
				outBag.put("NOTIFICATIONS_TABLE", i, "MESSAGE_ID", String.valueOf(object[0]));
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE", CacheHelper.getCacheByOid(sErrorCodeOid, ErrorCode.class).getErrorCode());
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC", CacheHelper.getCacheByOid(sErrorCodeOid, ErrorCode.class).getErrorDesc());
				outBag.put("NOTIFICATIONS_TABLE", i, "COUNT", String.valueOf(object[2]));
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE_OID", sErrorCodeOid);
				nToplam += ((Long) object[2]).intValue();
			}

			if (!StringUtils.isEmpty(msgIdOID)) {
				i++;
				outBag.put("NOTIFICATIONS_TABLE", i, "MESSAGE_ID", "******");
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE", "******");
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC", "****************************************************");
				outBag.put("NOTIFICATIONS_TABLE", i, "COUNT", "******");
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE_OID", "");
				i++;
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE", "TOPLAM");
				outBag.put("NOTIFICATIONS_TABLE", i, "COUNT", String.valueOf(nToplam));
				outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_CODE_OID", "");
				if (!StringUtils.isEmpty(orderCount))
					outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC",
					        "Tüm bildirimlerin toplam sayısı. Mesaj geribildirim sayısı: [ " + orderCount + " ] olmalıdır.");
				else
					outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC", "");

				if (!StringUtils.isEmpty(msgFunction) && (msgFunction.equals(ManagementConstants.AS12_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)
				        || msgFunction.equals(ManagementConstants.AS42_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)
				        || msgFunction.equals(ManagementConstants.AS72_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)
				        || msgFunction.equals(ManagementConstants.AS10_PURPOSE_CREATE_TRADE_CSV)
				        || msgFunction.equals(ManagementConstants.AS40_PURPOSE_CREATE_TRADE_CSV_BRUT)
				        || msgFunction.equals(ManagementConstants.AS70_PURPOSE_CREATE_TRADE_CSV_OP)
				        || msgFunction.equals(ManagementConstants.PURPOSE_TE30))) {

					if (!StringUtils.isEmpty(orderCount))
						outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC", "Tüm bildirimlerin toplam sayısı. Mesaj geribildirim sayısı : [ " + orderCount + " ] olmalıdır.");
					else
						outBag.put("NOTIFICATIONS_TABLE", i, "ERROR_DESC", "Tüm bildirimlerin toplam sayısı. Mesaj geribildirim sayısı : [ 1 ] olmalıdır.");
				}

				if (!lstMessages.isEmpty())
					putMessageRelatedMsgFunctions(msgIdOID, outBag);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void validateSearchCriteria(CSBag inBag) throws CSException {

		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
		String startDate = inBag.get("START_DATE").toString();
		String endDate = inBag.get("END_DATE").toString();
		try {
			Date startDateFormat = dateFormat.parse(startDate);
			Date endDateFormat = dateFormat.parse(endDate);
			long dateDiff = endDateFormat.getTime() - startDateFormat.getTime();

			if (Math.abs(TimeUnit.DAYS.convert(dateDiff, TimeUnit.MILLISECONDS)) < 8) {
				if (StringUtils.isEmpty(inBag.get("MSG_ID").toString()) && StringUtils.isEmpty(inBag.get("SENDER_REFERENCE").toString())) {
					if (StringUtils.isEmpty(inBag.get("MSG_TYPE").toString())) {
						ExceptionHandler.throwCSException("Mesaj Kodu bilgisi dolu olmalıdır.");
					}

					if (StringUtils.isEmpty(startDate)) {
						ExceptionHandler.throwCSException("Başlangıç tarihi bilgisi dolu olmalıdır.");
					}

					if (StringUtils.isEmpty(endDate)) {
						ExceptionHandler.throwCSException("Bitiş tarihi bilgisi dolu olmalıdır.");
					}

					if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("START_DATE").toString()), new MKKDateTime(inBag.get("END_DATE").toString()))) {
						ExceptionHandler.throwCSException("Başlangıç tarihi, bitiş tarihi önce olmalıdır.");						
					}
				}
			}
			else
				ExceptionHandler.throwCSException("İki tarih arası maksimum bir hafta olmalıdır.");

		}
		catch (Exception e) {
			handleException(e);
		}

	}

	private static String getNotifStatusStr(String statusCode) {
		if (StringUtils.isEmpty(statusCode))
			return "";

		if (statusCode.equals(KSPConstants.NOTIF_SENT))
			return "Gönderildi";
		else if (statusCode.equals(KSPConstants.NOTIF_UNSENT))
			return "Gönderilmedi";
		else if (statusCode.equals(KSPConstants.NOTIF_MSG_RULE_NOT_FOUND))
			return "Mesaj Kuralı Bulunamadı";
		else if (statusCode.equals(KSPConstants.NOTIF_EXCEPTION))
			return "Hatalı";
		else
			return "";
	}

	@SuppressWarnings("unchecked")
	private static void putMessageRelatedMsgFunctions(String msgIdOID, CSBag outBag) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<MsgFunction> query = session
			        .createQuery("select distinct mf from Notification n, MsgFunction mf where mf.objid = n.msgFunctionOid and n.msgIdOid = :msgIdOId order by mf.functionDesc");
			query.setParameter("msgIdOId", msgIdOID);

			List<MsgFunction> list = query.list();
			int i = 0;
			for (MsgFunction msgFunction : list) {
				outBag.put("MESSAGE_PURPOSE", i, 0, msgFunction.getMsgFunction());
				outBag.put("MESSAGE_PURPOSE", i, 1, msgFunction.getFunctionDesc());
				HibernateUtil.evict(msgFunction);

				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static String getMessageOID(String messageId) throws CSException {
		Session session = null;
		Iterator<Message> iterator = null;
		try {
			session = HibernateUtil.getSession();

			Query<Message> query = session.createQuery("select message from Message message where message.messageId = :messageId");
			query.setParameter("messageId", messageId);

			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next().getObjid();

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	private static List<MessageSearchConcept> getMessageSearchConceptList(String messageChannel, String msgType, String messageFunction) throws CSException {
		List<MessageSearchMapping> messageSearchMappingList = getMessageSearchMappingList(messageChannel, msgType, messageFunction);

		MessageSearchConcept temp;
		List<MessageSearchConcept> resultList = new ArrayList<>();
		for (MessageSearchMapping messageSearchMapping : messageSearchMappingList) {
			temp = messageSearchMapping.getMessageSearchConcept();
			if (!resultList.contains(temp))
				resultList.add(temp);
		}

		return resultList;
	}

	@SuppressWarnings("unchecked")
	private static List<MessageSearchMapping> getMessageSearchMappingList(String msgChannel, String msgType, String msgFunction) throws CSException {

		StringBuilder sqlQueryBuilder = new StringBuilder();
		List<MessageSearchMapping> messageSearchMappingList = null;

		try {
			Session session = HibernateUtil.getSession();

			sqlQueryBuilder.append("select mapping from MessageSearchMapping mapping where 1=1");

			if (StringUtils.isNotEmpty(msgChannel))
				sqlQueryBuilder.append(" and mapping.messageChannelId = :messageChannel");

			if (StringUtils.isNotEmpty(msgType))
				sqlQueryBuilder.append(" and mapping.messageType = :msgType");

			if (StringUtils.isNotEmpty(msgFunction))
				sqlQueryBuilder.append(" and mapping.messageFunction = :messageFunction");

			Query<MessageSearchMapping> query = session.createQuery(sqlQueryBuilder.toString());

			if (StringUtils.isNotEmpty(msgChannel))
				query.setParameter("messageChannel", msgChannel);

			if (StringUtils.isNotEmpty(msgType))
				query.setParameter("msgType", msgType);

			if (StringUtils.isNotEmpty(msgFunction))
				query.setParameter("messageFunction", msgFunction);

			messageSearchMappingList = query.list();
		}
		catch (Exception e) {
			handleException(e);
		}

		return messageSearchMappingList;

	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static HashMap<String, ArrayList<String>> getMessageFilterMap(CSBag bagIn) throws CSException {
		String value = "";
		String conceptName = "";
		String conceptOid = "";
		HashMap<String, ArrayList<String>> resultMap = new HashMap();

		String msgType = bagIn.get("MSG_TYPE").toString();
		String msgFunction = bagIn.get("MSG_FUNCTION").toString();
		String msgChannel = bagIn.get("MSG_CHANNEL").toString();

		List<MessageSearchMapping> messageSearchMappingList = getMessageSearchMappingList(msgChannel, msgType, msgFunction);

		int filterSize = bagIn.getSize(CSBAG_PARAM_MSG_SEARCH_FILTER);
		for (int i = 0; i < filterSize; i++) {
			value = bagIn.get(CSBAG_PARAM_MSG_SEARCH_FILTER, i, MSG_SEARCH_FILTER_COL_NO_CONCEPT_VALUE).toString();
			if (StringUtils.isEmpty(value))
				continue;

			conceptOid = bagIn.get(CSBAG_PARAM_MSG_SEARCH_FILTER, i, MSG_SEARCH_FILTER_COL_NO_CONCEPT_OID).toString();

			for (MessageSearchMapping messageSearchMapping : messageSearchMappingList) {
				if (conceptOid.equals(messageSearchMapping.getMessageSearchConcept().getObjid())) {
					conceptName = messageSearchMapping.getMessageSearchConcept().getConceptName();
					if (!resultMap.containsKey(conceptName))
						resultMap.put(conceptName, new ArrayList());

					String tagValue = getXMLTagValue(messageSearchMapping.getXmlTag(), value);
					if (!resultMap.get(conceptName).contains(tagValue)) {
						resultMap.get(conceptName).add(tagValue);
					}

					break;
				}
			}
		}

		return resultMap;
	}

	private static String getXMLTagValue(String tagName, String value) {
		StringBuilder sb = new StringBuilder();
		sb.append("<");
		sb.append(tagName);
		sb.append("(.)*");
		sb.append(">");
		sb.append(value);
		sb.append("</");
		sb.append(tagName);
		sb.append(">");

		return sb.toString();
	}

	private static String getMessageFilterSQL(String tableColumn, HashMap<String, ArrayList<String>> messageFilterMap) {
		StringBuilder sb = new StringBuilder();

		String conceptName;
		ArrayList<String> messageFilterList;
		for (Entry<String, ArrayList<String>> messageFilter : messageFilterMap.entrySet()) {
			sb.append(" and (");
			conceptName = messageFilter.getKey();
			messageFilterList = messageFilter.getValue();
			for (int i = 0; i < messageFilterList.size(); i++) {
				sb.append("( regexp_instr(");
				sb.append(tableColumn);
				sb.append(", ");
				sb.append(":");
				sb.append(conceptName);
				sb.append(i);
				sb.append(" ) > 0 )");

				if (i != messageFilterList.size() - 1)
					sb.append(" or ");
			}
			sb.append(" ) ");
		}

		return sb.toString();
	}

	// MKK_MANAGEMENT_PROCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_PROCESS)
	public static CSBag process(CSBag inbag) throws CSException {

		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		try {

			SP spIn = new SP();
			spIn.impose(inbag.expose());
			if (!spIn.existsAndNotEmpty("MSG_ID"))
				ExceptionHandler.throwCSException("İşlem yapabilmek için mesaj no bilgisi girilmelidir.");
			String purpose = "";
			if (processType.equals(ManagementConstants.PROCESS_TYPE_DELETE))
				purpose = ManagementConstants.PURPOSE_MANAGEMENT_DELETE_MESSAGE_NOTIF;
			else
				purpose = ManagementConstants.PURPOSE_MANAGEMENT_SEND_MESSAGE_NOTIF;

			SP messageSP = createMessage(inbag, KSPConstants.MANAGE, purpose);

			spIn.put("ORDER_INDEX", 0);
			spIn.putAll(messageSP);

			if (processType.equals(ManagementConstants.PROCESS_TYPE_DELETE)) {
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_DELETE_MESSAGE_NOTIF);
			}
			else {
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_SEND_MESSAGE_NOTIF);
			}
			ServiceExecuter.execute(spIn);
			createSuccessScreenMessage(outbag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}