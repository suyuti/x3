package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;

/**
 * @author ABESLER
 *
 */
public class BistechControlAU extends AuroraScreenUI {

	/**
	 * AURORA MKK_MANAGEMENT_BISTECH_MESSAGE_LIST
	 * 
	 * Ekrana NASDAQ_MESSAGES tablosunda msg_state i F olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BISTECH_MESSAGE_LIST)
	public static CSBag bistechMessageList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String NM1Hint = "", NM2Hint = "", NM3Hint = "";
		String list_type = "", list_date = "", refno = "";
		int i = 0;
		StringBuilder sqlStr = new StringBuilder();
		try {
			NM1Hint = CacheUtil.getGeneralParamByKeyCode("NM1_HINT", "/*+index(NM I_NASDAQ_MESSAGES_PREPRTN_DATE)*/").getKeyValue();
			NM2Hint = CacheUtil.getGeneralParamByKeyCode("NM2_HINT", "/*+leading(NM)*/").getKeyValue();
			NM3Hint = CacheUtil.getGeneralParamByKeyCode("NM3_HINT", "/*+leading(NM)*/").getKeyValue();

			list_type = inBag.get("LIST_TYPE").toString();
			list_date = inBag.get("LIST_DATE").toString();
			Date date = new MKKDateTime().getDateTime();
			java.sql.Date sqlDate = convertUtilToSql(date);

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MESSAGES_OPER_CTRL);

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (list_type.equals("1")) {

				sqlStr.append(" SELECT " + NM1Hint + " NM.OBJID, ");
				sqlStr.append("       NM.SENDER_REF, ");
				sqlStr.append(
						"       (SELECT MSG_TYPE FROM MSG_TYPES MT,MSG_FUNCTIONS MF WHERE MT.OBJID = MF.MSG_TYPE_OID AND MF.RECORD_STATUS = 'A' AND MT.RECORD_STATUS = 'A' AND  MF.OBJID = NM.MSG_FUNCTION_OID ) MSG_TYPE, ");
				sqlStr.append("       (SELECT MSG_FUNCTION FROM MSG_FUNCTIONS MF WHERE MF.OBJID = NM.MSG_FUNCTION_OID AND MF.RECORD_STATUS = 'A') MSG_PURPOSE, ");
				sqlStr.append("       NM.PREPARATION_DATE, ");
				sqlStr.append("       NM.MSG_RCV_TIME, ");
				sqlStr.append("       NM.MSG_STATE ");
				sqlStr.append("   FROM BISTECH_MESSAGES NM ");
				sqlStr.append("  WHERE NM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND NM.MSG_STATE = 'F' ");
				sqlStr.append("    AND TRUNC(NM.MSG_RCV_TIME) = TO_DATE (?, 'YYYYMMDD') ");
				sqlStr.append("    AND NOT EXISTS ");
				sqlStr.append("             (SELECT 1 ");
				sqlStr.append("                FROM MESSAGES M ");
				sqlStr.append("               WHERE M.RECORD_STATUS = 'A' ");
				sqlStr.append("                 AND M.RECEIVED_DATE = TRUNC(NM.MSG_RCV_TIME) ");
				sqlStr.append("                 AND NM.SENDER_REF = M.SENDER_REF) ");
				sqlStr.append("   ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_STATE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("2")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				sqlStr.append(" SELECT " + NM2Hint + "    NM.OBJID, ");
				sqlStr.append("     NM.SENDER_REF, ");
				sqlStr.append("     MT.MSG_TYPE, ");
				sqlStr.append("     MF.MSG_FUNCTION MSG_PURPOSE, ");
				sqlStr.append("     NM.PREPARATION_DATE, ");
				sqlStr.append("     NM.MSG_RCV_TIME, ");
				sqlStr.append("     NM.MSG_STATE   ");
				sqlStr.append(" FROM BISTECH_MESSAGES NM, MESSAGES M, MSG_FUNCTIONS MF, MSG_TYPES MT ");
				sqlStr.append(" WHERE     NM.RECORD_STATUS = 'A' ");
				sqlStr.append("     AND M.RECORD_STATUS = 'A' ");
				sqlStr.append("     AND NM.MSG_FUNCTION_OID = MF.OBJID ");
				sqlStr.append("     AND MF.MSG_TYPE_OID = MT.OBJID ");
				sqlStr.append("     AND NM.MSG_STATE = 'F' ");
				sqlStr.append("     AND MT.MSG_TYPE <> 'BS' ");
				sqlStr.append("     AND NM.SENDER_REF = M.SENDER_REF ");
				sqlStr.append("     AND TRUNC(NM.MSG_RCV_TIME) = TO_DATE (?, 'YYYYMMDD')  ");
				sqlStr.append("	    AND TRUNC (NM.MSG_RCV_TIME) = M.RECEIVED_DATE ");
				sqlStr.append("	    AND MF.MSG_FUNCTION <> 'BORCKPT_ACK_SUCCESS_NASDAQ' ");
				sqlStr.append("	    AND NM.FILE_NAME IS NULL ");
				sqlStr.append("     AND NOT EXISTS  ");
				sqlStr.append("            (SELECT 1 ");
				sqlStr.append("               FROM NOTIFICATIONS N ");
				sqlStr.append("              WHERE N.RECORD_STATUS = 'A' AND M.SENDER_REF = N.SENDER_NOTIF_REFNO AND M.RECEIVED_DATE=N.NOTIF_CREATE_DATE) ");
				sqlStr.append("   ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_STATE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("3")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;

				sqlStr.append(" SELECT " + NM3Hint + " NM.OBJID, ");
				sqlStr.append("      NM.SENDER_REF, ");
				sqlStr.append(
						"       (SELECT MSG_TYPE FROM MSG_TYPES MT,MSG_FUNCTIONS MF WHERE MT.OBJID = MF.MSG_TYPE_OID AND MF.RECORD_STATUS = 'A' AND MT.RECORD_STATUS = 'A' AND  MF.OBJID = NM.MSG_FUNCTION_OID ) MSG_TYPE, ");
				sqlStr.append("       (SELECT MSG_FUNCTION FROM MSG_FUNCTIONS MF WHERE MF.OBJID = NM.MSG_FUNCTION_OID AND MF.RECORD_STATUS = 'A') MSG_PURPOSE, ");
				sqlStr.append("      NM.PREPARATION_DATE, ");
				sqlStr.append("      NM.MSG_RCV_TIME, ");
				sqlStr.append("      NM.MSG_STATE ");
				sqlStr.append("   FROM BISTECH_MESSAGES NM, NOTIFICATIONS N ");
				sqlStr.append("  WHERE NM.MSG_STATE = 'F' ");
				sqlStr.append("    AND NM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND N.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND TRUNC(NM.MSG_RCV_TIME) = TO_DATE (?, 'YYYYMMDD') ");

				sqlStr.append("    AND NM.SENDER_REF = N.SENDER_NOTIF_REFNO ");
				sqlStr.append("    AND TRUNC(NM.MSG_RCV_TIME) = N.NOTIF_CREATE_DATE ");
				sqlStr.append("    AND NOT EXISTS ");
				sqlStr.append("           (SELECT 1 ");
				sqlStr.append("              FROM MESSAGES M ");
				sqlStr.append("             WHERE M.RECORD_STATUS = 'A' ");
				sqlStr.append("               AND M.RECEIVED_DATE = TRUNC(NM.MSG_RCV_TIME) ");
				sqlStr.append("               AND NM.SENDER_REF = M.SENDER_REF) ");
				sqlStr.append("  ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_STATE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("4")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;

				sqlStr.append(" SELECT NM.OBJID, ");
				sqlStr.append("        NM.SENDER_REF, ");
				sqlStr.append(
						"       (SELECT MSG_TYPE FROM MSG_TYPES MT,MSG_FUNCTIONS MF WHERE MT.OBJID = MF.MSG_TYPE_OID AND MF.RECORD_STATUS = 'A' AND MT.RECORD_STATUS = 'A' AND  MF.OBJID = NM.MSG_FUNCTION_OID ) MSG_TYPE, ");
				sqlStr.append("       (SELECT MSG_FUNCTION FROM MSG_FUNCTIONS MF WHERE MF.OBJID = NM.MSG_FUNCTION_OID AND MF.RECORD_STATUS = 'A') MSG_PURPOSE, ");
				sqlStr.append("        NM.PREPARATION_DATE, ");
				sqlStr.append("        NM.MSG_RCV_TIME, ");
				sqlStr.append("        NM.MSG_STATE ");
				sqlStr.append("   FROM BISTECH_MESSAGES NM ");
				sqlStr.append("  WHERE NM.MSG_STATE = 'T' ");
				sqlStr.append("    AND NM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND TRUNC(NM.MSG_RCV_TIME) = ? ");
				sqlStr.append("  ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setDate(1, sqlDate);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("5")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				sqlStr.append(" SELECT NM.OBJID, ");
				sqlStr.append("        NM.SENDER_REF, ");
				sqlStr.append(
						"       (SELECT MSG_TYPE FROM MSG_TYPES MT,MSG_FUNCTIONS MF WHERE MT.OBJID = MF.MSG_TYPE_OID AND MF.RECORD_STATUS = 'A' AND MT.RECORD_STATUS = 'A' AND  MF.OBJID = NM.MSG_FUNCTION_OID ) MSG_TYPE, ");
				sqlStr.append("       (SELECT MSG_FUNCTION FROM MSG_FUNCTIONS MF WHERE MF.OBJID = NM.MSG_FUNCTION_OID AND MF.RECORD_STATUS = 'A') MSG_PURPOSE, ");
				sqlStr.append("        NM.PREPARATION_DATE, ");
				sqlStr.append("        NM.MSG_RCV_TIME, ");
				sqlStr.append("        NM.MSG_STATE ");
				sqlStr.append("   FROM BISTECH_MESSAGES NM ");
				sqlStr.append("  WHERE NM.MSG_STATE = 'C' ");
				sqlStr.append("    AND NM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND TRUNC(NM.MSG_RCV_TIME) = ? ");
				sqlStr.append("  ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setDate(1, sqlDate);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_STATE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("6")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				refno = inBag.get("REFNO").toString();
				sqlStr.append(" SELECT NM.OBJID, ");
				sqlStr.append("        NM.SENDER_REF, ");
				sqlStr.append(
						"       (SELECT MSG_TYPE FROM MSG_TYPES MT,MSG_FUNCTIONS MF WHERE MT.OBJID = MF.MSG_TYPE_OID AND MF.RECORD_STATUS = 'A' AND MT.RECORD_STATUS = 'A' AND  MF.OBJID = NM.MSG_FUNCTION_OID ) MSG_TYPE, ");
				sqlStr.append("       (SELECT MSG_FUNCTION FROM MSG_FUNCTIONS MF WHERE MF.OBJID = NM.MSG_FUNCTION_OID AND MF.RECORD_STATUS = 'A') MSG_PURPOSE, ");
				sqlStr.append("        NM.PREPARATION_DATE, ");
				sqlStr.append("        NM.MSG_RCV_TIME, ");
				sqlStr.append("        NM.MSG_STATE ");
				sqlStr.append("   FROM BISTECH_MESSAGES NM ");
				sqlStr.append("  WHERE NM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND NM.SENDER_REF = ? ");
				sqlStr.append("  ORDER BY NM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, refno);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("NMSG", i, "OBJID", result.getString(1));
					outBag.put("NMSG", i, "SENDER_REF", result.getString(2));
					outBag.put("NMSG", i, "MSG_TYPE", result.getString(3));
					outBag.put("NMSG", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("NMSG", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("NMSG", i, "MSG_RCV_TIME", result.getString(6));
					outBag.put("NMSG", i, "MSG_STATE", result.getString(7));
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "0");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("NMSG", i, "NOTIFICATION_EXIST", "1");
						outBag.put("NMSG", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}

			if (i == 0)
				createScreenMessage(outBag, "Aradığınız kriterlere uygun kayıt bulunamadı.");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	private static java.sql.Date convertUtilToSql(java.util.Date uDate) {
		java.sql.Date sDate = new java.sql.Date(uDate.getTime());
		return sDate;
	}

	/**
	 * AURORA Service: MKK_MANAGEMENT_BISTECH_MESSAGE_DELETE
	 * 
	 * Ekrana NASDAQ_MESSAGES tablosunda flag i T olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BISTECH_MESSAGE_DELETE)
	public static CSBag bistechMessageDelete(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		boolean sel = false;
		String listType = "";
		try {
			listType = inBag.get("LIST_TYPE").toString();
			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MESSAGES_DELETE);
			spOut.put("LIST_TYPE", listType);
			if (!(listType.equals("1") || !listType.equals("2") || !listType.equals("3")))
				ExceptionHandler.throwCSException("Sadece 1., 2. ve 3. tipteki kayıtlar onaylanabilir! ");
			for (int i = 0; i < inBag.getSize("NMSG"); i++) {
				if (inBag.get("NMSG", i, "SELECTION").toString().equals("1")) {
					String senderRef = inBag.get("NMSG", i, "SENDER_REF").toString();
					if (isInstructionCodeNotAvailable(senderRef))
						throw new KSPException(ErrorConstants.AS021_errorCode, senderRef + " Referans numaralı talimatı oluşmuş paket ile ilgili işlem yapılamaz. ");

					sel = true;
					spOut.put("OBJID", inBag.get("NMSG", i, "OBJID").toString());
					spOut.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_DELETE_BISTECH_MESSAGES);
					ServiceExecuter.execute(spOut);
				}
			}

			if (!sel)
				ExceptionHandler.throwCSException("Onay işlemi için en az bir veri seçilmelidir.");
			else
				createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA Service: MKK_MANAGEMENT_BISTECH_MESSAGES_UPDATE
	 * 
	 * Ekrana NASDAQ_MESSAGES tablosunda flag i T olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BISTECH_MESSAGES_UPDATE)
	public static CSBag bistechMessageUpdate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		boolean sel = false;
		String listType = "";

		try {
			listType = inBag.get("LIST_TYPE").toString();

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MESSAGES_PURPOSE_APPROVE);
			spOut.put("LIST_TYPE", listType);
			if (!(listType.equals("1") || !listType.equals("2") || !listType.equals("3")))
				ExceptionHandler.throwCSException("Sadece 1., 2. ve 3. tipteki kayıtlar onaylanabilir! ");

			for (int i = 0; i < inBag.getSize("NMSG"); i++) {
				if (inBag.get("NMSG", i, "SELECTION").toString().equals("1")) {

					String senderRef = inBag.get("NMSG", i, "SENDER_REF").toString();
					if (isInstructionCodeNotAvailable(senderRef))
						throw new KSPException(ErrorConstants.AS021_errorCode, senderRef + " Referans numaralı talimatı oluşmuş paket ile ilgili işlem yapılamaz. ");

					sel = true;
					spOut.put("OBJID", inBag.get("NMSG", i, "OBJID").toString());
					spOut.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_BISTECH_MESSAGES);
					ServiceExecuter.execute(spOut);

				}
			}

			if (!sel)
				ExceptionHandler.throwCSException("Onay işlemi için en az bir veri seçilmelidir.");
			else
				createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA Service: MKK_MANAGEMENT_BRING_NASDAQ_MESSAGE_DETAIL Ekranda üzerine çift tıklanan mesajın detaylarını döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BRING_BISTECH_MESSAGE_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_BRING_NASDAQ_MESSAGE_DETAIL)
	public static CSBag bistechMessageDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String objId = inBag.get("OBJID").toString();
			BistechMessages NM = session.get(BistechMessages.class, objId);

			outBag.put("NASDAQ_MESSAGE", NM.getMsgLobStr());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static String notificationExist(String refno) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select n.objid from Notification n where n.senderReference =:refno");
			query.setParameter("refno", refno);
			if (query.list().size() > 0)
				return query.list().get(0).toString();
		}
		catch (Exception e) {
			handleException(e);
		}

		return null;
	}

	public static boolean notifListExist(String notificationOid) throws Exception {
		Session session = null;
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select n from NotificationList n where n.notification.objid =:notificationOid and n.notifStat = 'S' ");
			query.setParameter("notificationOid", notificationOid);
			if (query.list().size() > 0)
				exist = true;
		}
		catch (Exception e) {
			handleException(e);
		}

		return exist;
	}

	public static boolean isInstructionCodeNotAvailable(String senderRef) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			String strSql = " SELECT 1 FROM INSTRUCTIONS INST WHERE INST.MSG_ID_OID=( SELECT MSG.OBJID FROM MESSAGES MSG  WHERE  MSG.SENDER_REF =:senderRef AND RECORD_STATUS = 'A')";
			NativeQuery<?> sQuery = session.createSQLQuery(strSql);
			sQuery.setParameter("senderRef", senderRef);
			return (sQuery.list().size() > 0);
		}
		catch (Exception e) {
			handleException(e);
		}
		return false;

	}

}