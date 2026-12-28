package tr.com.mkk.ksp.notification.tvs;

import org.hibernate.query.Query;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import swiftNetBusinessEnvelope.RequestPayloadType;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class BS52WS {
	public static SP processMessage(SP spIn) throws KSPException {
		try {
			String xmlMessage = spIn.getAsString("XML");
			String senderReference = spIn.getAsString("SENDER_REFERENCE");
			RequestPayloadType requestPayloadType = ((RequestPayloadDocument) Tools.unmarshal(xmlMessage)).getRequestPayload();

			String nackNotifReference = parseBizMsgIdr(requestPayloadType, senderReference);
			String nackNotifReason = parseRjctgPtyRsn(requestPayloadType, senderReference);
			String nackNotifReasonDesc = parseRsnDesc(requestPayloadType, senderReference);

			Query<?> query = HibernateUtil.getSession().createSQLQuery(
					"update NOTIF_LISTS n set n.NOTIF_LIST_REASON = :NOTIF_LIST_REASON and n.NOTIF_STAT = :NOTIF_STAT where n.NOTIF_LIST_REFNO = :NOTIF_LIST_REFNO ");
			query.setParameter("NOTIF_LIST_REASON", nackNotifReason + " : " + nackNotifReasonDesc);
			query.setParameter("NOTIF_STAT", BSConstants.NOTIF_EXCEPTION);
			query.setParameter("NOTIF_LIST_REFNO", nackNotifReference);
			query.executeUpdate();

			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("\n SenderRef : " + senderReference);
			logBuilder.append("\n Purpose : " + spIn.getAsString("PURPOSE"));
			logBuilder.append("\n nackNotifReference : " + nackNotifReference);
			logBuilder.append("\n nackNotifReason : " + nackNotifReason);
			logBuilder.append("\n nackNotifReasonDesc : " + nackNotifReasonDesc);

			MkkLogger.log(MkkLevel.FATAL, logBuilder.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static String parseBizMsgIdr(RequestPayloadType rpt, String senderReference) {
		String value = "";
		try {
			value = rpt.getAppHdr().getBizMsgIdr();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "sender_reference [ " + senderReference + " ] reference not found!");
		}

		return value;
	}

	public static String parseRjctgPtyRsn(RequestPayloadType rpt, String senderReference) {
		String value = "";
		try {
			value = rpt.getDocument6().getAdmi00200101().getRsn().getRjctgPtyRsn();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "sender_reference [ " + senderReference + " ] reason not found!");
		}

		return value;
	}

	public static String parseRsnDesc(RequestPayloadType rpt, String senderReference) {
		String value = "";
		try {
			value = rpt.getDocument6().getAdmi00200101().getRsn().getRsnDesc();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "sender_reference [ " + senderReference + " ] reasonDesc not found!");
		}

		return value;
	}
}