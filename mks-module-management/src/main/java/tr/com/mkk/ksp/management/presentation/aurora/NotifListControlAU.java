
package tr.com.mkk.ksp.management.presentation.aurora;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.MessageSearchConcept;
import tr.com.mkk.ksp.management.orm.MessageToMkkMapping;
import tr.com.mkk.ksp.notification.orm.NotificationList;

public class NotifListControlAU extends AuroraScreenUI {
	private static final String CSBAG_PARAM_MSG_SEARCH_FILTER = "MSG_SEARCH_FILTER";
	private static final int MSG_SEARCH_FILTER_COL_NO_CONCEPT_OID = 0;
	private static final int MSG_SEARCH_FILTER_COL_NO_CONCEPT_VALUE = 3;
	/**
	 * Servis : MKK_MANAGEMENT_NOTIF_LIST_SEARCH_MESSAGES
	 * 
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_NOTIF_LIST_SEARCH_MESSAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_NOTIF_LIST_SEARCH_MESSAGES)
	public static CSBag notifListsearchMessages(CSBag inBag) throws CSException {

		Session session = null;
		List<NotificationList> lstNotifList = null;
		CSBag outBag = new CSBag();

		try {
			validateSearchCriteria(inBag);

			String startDate = inBag.get("START_DATE").toString();
			String endDate = inBag.get("END_DATE").toString();
			String msgType = inBag.get("MSG_TYPE").toString();
			String msgFunction = inBag.get("MSG_FUNCTION").toString();
			String senderRef = inBag.get("SENDER_REFERENCE").toString();
			String senderRefMkk = inBag.get("SENDER_REFERENCE_MKK").toString();
			String statuType = inBag.get("STATU_TYPE").toString();
			String statuSender = inBag.get("STATU_SEND").toString();
			String msgLob = inBag.get("MSG_LOB").toString();
			String msgID = inBag.get("MSG_ID").toString();

			session = HibernateUtil.getSession();
		
			StringBuilder sqlQueryBuilder = new StringBuilder();

			sqlQueryBuilder.append("select nl");
			sqlQueryBuilder.append("  from NotificationList nl, MsgFunction mf ");
			sqlQueryBuilder.append(" where nl.notification.msgFunctionOid = mf.objid ");
			if (StringUtils.isNotBlank(startDate))
				sqlQueryBuilder.append(" and nl.notification.notifCreationDate >= TO_DATE(:startDate,'YYYYMMDD') ");
			if (StringUtils.isNotBlank(endDate))
				sqlQueryBuilder.append(" and nl.notification.notifCreationDate <= TO_DATE(:endDate,'YYYYMMDD') ");
			if (StringUtils.isNotBlank(senderRef))
				sqlQueryBuilder.append(" and nl.notification.senderReference= :senderRef ");
			if (StringUtils.isNotBlank(senderRefMkk))
				sqlQueryBuilder.append(" and nl.notifListRefNo= :senderRefMkk ");
			if (StringUtils.isNotBlank(statuType))
				sqlQueryBuilder.append(" and nl.toNotifType= :statuType ");
			if (StringUtils.isNotBlank(statuSender))
				sqlQueryBuilder.append(" and nl.notifStat= :statuSender ");
			if (StringUtils.isNotBlank(msgType))
				sqlQueryBuilder.append(" and mf.msgType.msgType = :msgType ");
			if (StringUtils.isNotBlank(msgFunction))
				sqlQueryBuilder.append(" and mf.msgFunction = :msgFunction ");

			HashMap<String, ArrayList<String>> messageFilterMap = null;
			if (inBag.getSize(CSBAG_PARAM_MSG_SEARCH_FILTER) > 0)
				messageFilterMap = getMessageFilterMap(inBag);

			// Messages
			if (StringUtils.isNotBlank(msgID) || messageFilterMap != null && !messageFilterMap.isEmpty() || StringUtils.isNotBlank(msgLob)) {
				sqlQueryBuilder.append(" and nl.notification.msgIdOid in ");
				sqlQueryBuilder.append(" ( ");
				sqlQueryBuilder.append(" 	select m.objid from Message m");
				if (StringUtils.isNotBlank(msgID))
					sqlQueryBuilder.append(" where m.messageId = :msgID ");
				else {
					if (StringUtils.isNotBlank(msgType) || StringUtils.isNotBlank(msgFunction)) {
						sqlQueryBuilder.append(", MsgFunction mf1 ");
						sqlQueryBuilder.append(" where mf1.objid = m.msgFunctionOid");

						if (StringUtils.isNotBlank(msgType))
							sqlQueryBuilder.append(" and mf1.msgType.msgType = :msgType ");

						if (StringUtils.isNotBlank(msgFunction))
							sqlQueryBuilder.append(" and mf1.msgFunction = :msgFunction ");
					}
				}

				if (messageFilterMap != null && !messageFilterMap.isEmpty())
					sqlQueryBuilder.append(getMessageFilterSQL("m.msgLob", messageFilterMap));
				else if (StringUtils.isNotBlank(msgLob))
					sqlQueryBuilder.append("   and instr(m.msgLob, :msgLob) > 0");

				sqlQueryBuilder.append(")");
			}

			Query<NotificationList> query = session.createQuery(sqlQueryBuilder.toString());
			query.setParameter("msgType", msgType);
			query.setParameter("startDate", startDate);
			query.setParameter("endDate", endDate);

			if (inBag.getSize(CSBAG_PARAM_MSG_SEARCH_FILTER) > 0) {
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

			if (!StringUtils.isEmpty(senderRef))
				query.setParameter("senderRef", senderRef);
			if (!StringUtils.isEmpty(senderRefMkk))
				query.setParameter("senderRefMkk", new BigDecimal(senderRefMkk));
			if (!StringUtils.isEmpty(statuType))
				query.setParameter("statuType", statuType);
			if (!StringUtils.isEmpty(statuSender))
				query.setParameter("statuSender", statuSender);
			if (!StringUtils.isEmpty(msgID))
				query.setParameter("msgID", msgID);
			if (!StringUtils.isEmpty(msgFunction))
				query.setParameter("msgFunction", msgFunction);
			if (!StringUtils.isEmpty(msgLob))
				query.setParameter("msgLob", msgLob);

			lstNotifList = query.list();

			NotificationList notifList;
			for (int i = 0; i < lstNotifList.size(); i++) {
				notifList = lstNotifList.get(i);
				outBag.put("MESSAGES_TABLE", i, "OBJID", notifList.getObjid());
				outBag.put("MESSAGES_TABLE", i, "TARIH", notifList.getSendStartDate().toString());
				outBag.put("MESSAGES_TABLE", i, "MKK_REFERANSI", notifList.getNotifListRefNo() == null ? "" : notifList.getNotifListRefNo().toString());
				outBag.put("MESSAGES_TABLE", i, "REFERANS", notifList.getNotification().getSenderReference() == null ? "" : notifList.getNotification().getSenderReference().toString());
				outBag.put("MESSAGES_TABLE", i, "BILDIRIM_TIPI", notifList.getToNotifType() == null ? "" : notifType(notifList.getToNotifType()));
				outBag.put("MESSAGES_TABLE", i, "GONDERIM_DURUMU", notifList.getNotifStat() == null ? "" : notifStat(notifList.getNotifStat()));
				outBag.put("MESSAGES_TABLE", i, "GONDERIM_ZAMANI", notifList.getSendStartDate().toString());
				outBag.put("MESSAGES_TABLE", i, "MESSAGE", notifList.getNotifBody() == null ? "" : HibernateUtil.clobToString(notifList.getNotifBody()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static String notifStat(String tonotifStat) {
		String notifStat = "";
		String notifStatArray[][] = { { "U", "Gönderilmemiş" }, { "S", "Gönderilmiş" }, { "E", "Hatalı" } };
		for (int i = 0; i < notifStatArray.length; i++) {
			if (StringUtils.equals(tonotifStat, notifStatArray[i][0])) {
				notifStat = notifStatArray[i][1];
			}
			else {
				notifStat = "Bilinmiyor";
			}
		}
		return notifStat;
	}

	private static String notifType(String toNotifType) {
		String notifType = "";
		String notifTypeArray[][] = { { "OI", "Online Entegrasyon" }, { "NS", "BISTECH" }, { "AC", "ACL" }, { "PO", "Portal" }, { "IV", "IVR" }, { "EM", "E-mail" }, { "ME", "IBM MQ Mesajı" },
				{ "SW", "SWIFT" } };

		for (int i = 0; i < notifTypeArray.length; i++) {
			if (StringUtils.equals(toNotifType, notifTypeArray[i][0])) {
				notifType = notifTypeArray[i][1];
			}
			else {
				notifType = "Diğer";
			}
		}

		return notifType;
	}

	private static void validateSearchCriteria(CSBag inBag) throws CSException {

		
		if (StringUtils.isEmpty(inBag.get("MSG_TYPE").toString()))
			ExceptionHandler.throwCSException("Mesaj Kodu bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(inBag.get("START_DATE").toString()))
			ExceptionHandler.throwCSException("Başlangıç tarihi bilgisi dolu olmalıdır.");

		if (StringUtils.isEmpty(inBag.get("END_DATE").toString()))
			ExceptionHandler.throwCSException("Bitiş tarihi bilgisi dolu olmalıdır.");

		try {
			long duration = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(inBag.get("START_DATE").toString()), new MKKDateTime(inBag.get("END_DATE").toString()));
			if (duration > 7) {
				ExceptionHandler.throwCSException("Tarih Aralığı 1 haftadan fazla olamaz");
			}
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("START_DATE").toString()), new MKKDateTime(inBag.get("END_DATE").toString())))
				ExceptionHandler.throwCSException("Başlangıç tarihi, bitiş tarihi önce olmalıdır.");
		}
		catch (KSPException e) {
			handleException(e);
		}
	}

	/**
	 * Servis : MKK_MNG_GET_RELATED_NOTIF_LST_MSG_FUNCTION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MNG_GET_RELATED_NOTIF_LST_MSG_FUNCTION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MNG_GET_RELATED_NOTIF_LST_MSG_FUNCTION)
	public static CSBag getRelatedNotifListMsgFunctions(CSBag inBag) throws CSException {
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
	 * Servis : MKK_MANAGEMENT_GET_MESSAGE_SEARCH_LIST_CONCEPT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_MESSAGE_SEARCH_LIST_CONCEPT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_MESSAGE_SEARCH_LIST_CONCEPT)
	public static CSBag getMessageSearchListConcept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String msgType = null;
			String messageFunction = null;
			if (inBag.existsBagKey("MSG_TYPE"))
				msgType = inBag.get("MSG_TYPE").toString();

			if (inBag.existsBagKey("MSG_FUNCTION"))
				messageFunction = inBag.get("MSG_FUNCTION").toString();
			List<MessageSearchConcept> resutlList = getMessageSearchConceptList(msgType, messageFunction);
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

	private static List<MessageSearchConcept> getMessageSearchConceptList(String msgType, String messageFunction) throws CSException {

		List<MessageToMkkMapping> messageToMkkMappingList = getMessageToMKKMappingList(msgType, messageFunction);
		MessageSearchConcept temp;
		List<MessageSearchConcept> resultList = new ArrayList<>();
		for (MessageToMkkMapping messageToMkkMapping : messageToMkkMappingList) {
			temp = messageToMkkMapping.getMessageSearchConcept();
			if (!resultList.contains(temp))
				resultList.add(temp);
		}

		return resultList;
	}

	@SuppressWarnings("unchecked")
	private static List<MessageToMkkMapping> getMessageToMKKMappingList(String msgType, String msgFunction) throws CSException {
		Session session = null;

		StringBuilder sqlQueryBuilder = new StringBuilder();

		try {
			session = HibernateUtil.getSession();
			sqlQueryBuilder.append("select mapping from MessageToMkkMapping mapping where 1=1");
			if (StringUtils.isNotEmpty(msgType))
				sqlQueryBuilder.append(" and mapping.messageType = :msgType");

			if (StringUtils.isNotEmpty(msgFunction))
				sqlQueryBuilder.append(" and mapping.messageFunction = :messageFunction");

			Query<MessageToMkkMapping> query = session.createQuery(sqlQueryBuilder.toString());
			if (StringUtils.isNotEmpty(msgType))
				query.setParameter("msgType", msgType);

			if (StringUtils.isNotEmpty(msgFunction))
				query.setParameter("messageFunction", msgFunction);

			return query.list();
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}
	
	private static HashMap<String, ArrayList<String>> getMessageFilterMap(CSBag bagIn) throws CSException {
	
		String value = "";
		String conceptName = "";
		String conceptOid = "";
		HashMap<String, ArrayList<String>> resultMap = new HashMap<>();
		String msgType = bagIn.get("MSG_TYPE").toString();
		String msgFunction = bagIn.get("MSG_FUNCTION").toString();

		List<MessageToMkkMapping> messageToMkkMappingList = getMessageToMKKMappingList(msgType, msgFunction);
		int filterSize = bagIn.getSize(CSBAG_PARAM_MSG_SEARCH_FILTER);
		for (int i = 0; i < filterSize; i++) {
			value = bagIn.get(CSBAG_PARAM_MSG_SEARCH_FILTER, i, MSG_SEARCH_FILTER_COL_NO_CONCEPT_VALUE).toString();
			if (StringUtils.isEmpty(value))
				continue;
			conceptOid = bagIn.get(CSBAG_PARAM_MSG_SEARCH_FILTER, i, MSG_SEARCH_FILTER_COL_NO_CONCEPT_OID).toString();

			for (MessageToMkkMapping messageToMkkMapping : messageToMkkMappingList) {
				if (conceptOid.equals(messageToMkkMapping.getMessageSearchConcept().getObjid())) {
					conceptName = messageToMkkMapping.getMessageSearchConcept().getConceptName();
					if (!resultMap.containsKey(conceptName))
						resultMap.put(conceptName, new ArrayList<String>());
					String tagValue = getXMLTagValue(messageToMkkMapping.getXmlTag(), value);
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
}