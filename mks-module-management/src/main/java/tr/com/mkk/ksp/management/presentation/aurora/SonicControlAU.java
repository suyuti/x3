package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;

/**
 * @author vdogan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class SonicControlAU extends AuroraScreenUI {

	/**
	 * AURORA Service:MKK_MANAGEMENT_JMSQUEUELIST Ekrana SONIC_JMS_QUEUE tablosunda flag i F olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_JMSQUEUELIST)
 public static CSBag jmsQueueMessageList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sjm1Hint = "", sjm2Hint = "", sjm3Hint = "";
		String list_type = "", list_date = "", refno = "";
		int i = 0;
		StringBuilder sqlStr = new StringBuilder();
		try {
			sjm1Hint = CacheUtil.getGeneralParamByKeyCode("SJM1_HINT", "/*+index(sjm I_SONIC_JMS_MESSAGES_PREP_DAT)*/").getKeyValue();
			sjm2Hint = CacheUtil.getGeneralParamByKeyCode("SJM2_HINT", "/*+leading(sjm)*/").getKeyValue();
			sjm3Hint = CacheUtil.getGeneralParamByKeyCode("SJM3_HINT", "/*+leading(sjm)*/").getKeyValue();

			list_type = inBag.get("LIST_TYPE").toString();
			list_date = inBag.get("LIST_DATE").toString();
			Date date = new MKKDateTime().getDateTime();
			java.sql.Date sqlDate = convertUtilToSql(date);

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.SJMS_QUEUE_OPER_CTRL);

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (list_type.equals("1")) {

				sqlStr.append(" SELECT " + sjm1Hint + " SJM.OBJID, ");
				sqlStr.append("       SJM.SENDER_REFERENCE, ");
				sqlStr.append("       SJM.MSG_TYPE, ");
				sqlStr.append("       SJM.MSG_PURPOSE, ");
				sqlStr.append("       SJM.PREPARATION_DATE, ");
				sqlStr.append("       SJM.JMS_DESTINATION, ");
				sqlStr.append("       SJM.JMS_MSG_RCV_TIME, ");
				sqlStr.append("       SJM.JMS_FLAG ");
				sqlStr.append("   FROM SONIC_JMS_MESSAGES SJM ");
				sqlStr.append("  WHERE SJM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND SJM.JMS_FLAG = 'F' ");
				sqlStr.append("    AND SJM.PREPARATION_DATE = TO_DATE (?, 'YYYYMMDD') ");
				sqlStr.append("    AND TRUNC (SJM.LAST_CHANGE_DATE) = ? ");
				sqlStr.append("    AND NOT EXISTS ");
				sqlStr.append("             (SELECT 1 ");
				sqlStr.append("                FROM MESSAGES M ");
				sqlStr.append("               WHERE M.RECORD_STATUS = 'A' ");
				sqlStr.append("                 AND M.RECEIVED_DATE = SJM.PREPARATION_DATE ");
				sqlStr.append("                 AND M.SDR_MBR_ID_OID = (SELECT OBJID FROM MEMBERS WHERE MBR_ID = 'TVS') ");
				sqlStr.append("                 AND SJM.SENDER_REFERENCE = M.SENDER_REF) ");
				sqlStr.append("   ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				pstmt.setDate(2, sqlDate);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("2")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				sqlStr.append(" SELECT " + sjm2Hint + "    SJM.OBJID, ");
				sqlStr.append("     SJM.SENDER_REFERENCE, ");
				sqlStr.append("     SJM.MSG_TYPE, ");
				sqlStr.append("     SJM.MSG_PURPOSE, ");
				sqlStr.append("     SJM.PREPARATION_DATE, ");
				sqlStr.append("     SJM.JMS_DESTINATION, ");
				sqlStr.append("     SJM.JMS_MSG_RCV_TIME, ");
				sqlStr.append("     SJM.JMS_FLAG  ");
				sqlStr.append(" FROM SONIC_JMS_MESSAGES SJM, MESSAGES M ");
				sqlStr.append(" WHERE     SJM.RECORD_STATUS = 'A' ");
				sqlStr.append("     AND M.RECORD_STATUS = 'A' ");
				sqlStr.append("     AND SJM.JMS_FLAG = 'F' ");
				sqlStr.append("     AND SJM.MSG_TYPE <> 'BS' ");
				sqlStr.append("     AND M.MSG_CHANNEL='3' ");
				sqlStr.append("     AND SJM.SENDER_REFERENCE = M.SENDER_REF ");
				sqlStr.append("     AND SJM.PREPARATION_DATE = TO_DATE (?, 'YYYYMMDD')  ");
				sqlStr.append("     AND M.SDR_MBR_ID_OID = (SELECT MBR.OBJID FROM MEMBERS MBR WHERE MBR.MBR_ID = 'TVS' AND MBR.RECORD_STATUS = 'A')  ");
				sqlStr.append("     AND SJM.PREPARATION_DATE = M.RECEIVED_DATE ");
				sqlStr.append("	    AND TRUNC(SJM.LAST_CHANGE_DATE) = ? ");
				sqlStr.append("     AND NOT EXISTS  ");
				sqlStr.append("            (SELECT 1 ");
				sqlStr.append("               FROM NOTIFICATIONS N ");
				sqlStr.append("              WHERE N.RECORD_STATUS = 'A' AND M.OBJID = N.MSG_ID_OID) ");
				sqlStr.append("   ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				pstmt.setDate(2, sqlDate);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("3")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;

				sqlStr.append(" SELECT " + sjm3Hint + " SJM.OBJID, ");
				sqlStr.append("      SJM.SENDER_REFERENCE, ");
				sqlStr.append("      SJM.MSG_TYPE, ");
				sqlStr.append("      SJM.MSG_PURPOSE, ");
				sqlStr.append("      SJM.PREPARATION_DATE, ");
				sqlStr.append("      SJM.JMS_DESTINATION, ");
				sqlStr.append("      SJM.JMS_MSG_RCV_TIME, ");
				sqlStr.append("      SJM.JMS_FLAG ");
				sqlStr.append("   FROM SONIC_JMS_MESSAGES SJM, NOTIFICATIONS N ");
				sqlStr.append("  WHERE SJM.JMS_FLAG = 'F' ");
				sqlStr.append("    AND SJM.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND N.RECORD_STATUS = 'A' ");
				sqlStr.append("    AND SJM.PREPARATION_DATE = TO_DATE (?, 'YYYYMMDD') ");
				sqlStr.append("    AND TRUNC (SJM.LAST_CHANGE_DATE) = ? ");
				sqlStr.append("    AND SJM.SENDER_REFERENCE = N.SENDER_NOTIF_REFNO ");
				sqlStr.append("    AND SJM.PREPARATION_DATE = N.NOTIF_CREATE_DATE ");
				sqlStr.append("    AND NOT EXISTS ");
				sqlStr.append("           (SELECT 1 ");
				sqlStr.append("              FROM MESSAGES M ");
				sqlStr.append("             WHERE M.RECORD_STATUS = 'A' ");
				sqlStr.append("               AND M.RECEIVED_DATE = SJM.PREPARATION_DATE ");
				sqlStr.append("               AND M.SDR_MBR_ID_OID = (SELECT OBJID FROM MEMBERS WHERE MBR_ID = 'TVS') ");
				sqlStr.append("               AND SJM.SENDER_REFERENCE = M.SENDER_REF) ");
				sqlStr.append("  ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, list_date);
				pstmt.setDate(2, sqlDate);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("4")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;

				sqlStr.append(
						" SELECT  SJM.OBJID, SJM.SENDER_REFERENCE , SJM.MSG_TYPE, SJM.MSG_PURPOSE, SJM.PREPARATION_DATE, SJM.JMS_DESTINATION, SJM.JMS_MSG_RCV_TIME ,SJM.JMS_FLAG ");
				sqlStr.append(" FROM SONIC_JMS_MESSAGES SJM ");
				sqlStr.append(" WHERE SJM.JMS_FLAG = 'T' ");
				sqlStr.append(" AND SJM.RECORD_STATUS = 'A' ");
				sqlStr.append(" AND TRUNC(SJM.CREATION_DATE) = ? ");
				sqlStr.append(" ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setDate(1, sqlDate);
				result = pstmt.executeQuery();
				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("5")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				sqlStr.append(
						" SELECT SJM.OBJID, SJM.SENDER_REFERENCE , SJM.MSG_TYPE, SJM.MSG_PURPOSE, SJM.PREPARATION_DATE, SJM.JMS_DESTINATION, SJM.JMS_MSG_RCV_TIME ,SJM.JMS_FLAG ");
				sqlStr.append(" FROM SONIC_JMS_MESSAGES SJM ");
				sqlStr.append(" WHERE SJM.JMS_FLAG = 'C' ");
				sqlStr.append(" AND SJM.RECORD_STATUS = 'A' ");
				sqlStr.append(" AND TRUNC(SJM.CREATION_DATE) > ?");
				sqlStr.append(" ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setDate(1, sqlDate);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
					}
					i++;
				}
			}
			else if (list_type.equals("6")) {
				sqlStr.delete(0, sqlStr.length());
				i = 0;
				refno = inBag.get("REFNO").toString();
				sqlStr.append(
						" SELECT SJM.OBJID, SJM.SENDER_REFERENCE , SJM.MSG_TYPE, SJM.MSG_PURPOSE, SJM.PREPARATION_DATE, SJM.JMS_DESTINATION, SJM.JMS_MSG_RCV_TIME ,SJM.JMS_FLAG ");
				sqlStr.append(" FROM SONIC_JMS_MESSAGES SJM ");
				sqlStr.append(" WHERE SJM.RECORD_STATUS = 'A' ");
				sqlStr.append(" AND SJM.SENDER_REFERENCE = ? ");
				sqlStr.append(" ORDER BY SJM.CREATION_DATE ASC ");

				pstmt = conn.prepareStatement(sqlStr.toString());
				pstmt.setString(1, refno);
				result = pstmt.executeQuery();

				while (result.next()) {
					outBag.put("SJQ", i, "OBJID", result.getString(1));
					outBag.put("SJQ", i, "SENDER_REFERENCE", result.getString(2));
					outBag.put("SJQ", i, "MSG_TYPE", result.getString(3));
					outBag.put("SJQ", i, "MSG_PURPOSE", result.getString(4));
					outBag.put("SJQ", i, "PREPARATION_DATE", result.getString(5));
					outBag.put("SJQ", i, "JMS_DESTINATION", result.getString(6));
					outBag.put("SJQ", i, "JMS_MSG_RCV_TIME", result.getString(7));
					outBag.put("SJQ", i, "JMS_FLAG", result.getString(8));
					outBag.put("SJQ", i, "MESSAGE_EXIST", messageExist(result.getString(2)) == true ? "1" : "0");
					String notifOid = notificationExist(result.getString(2));
					if (notifOid == null) {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "0");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", "0");
					}
					else {
						outBag.put("SJQ", i, "NOTIFICATION_EXIST", "1");
						outBag.put("SJQ", i, "NOTIFLIST_EXIST", notifListExist(notifOid) == true ? "1" : "0");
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
	 * AURORA Service: MKK_MANAGEMENT_DELETE_SONIC_JMS_QUEUE_MESSAGES
	 * 
	 * Ekrana SONIC_JMS_QUEUE tablosunda flag i T olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_DELETE_SONIC_JMS_QUEUE_MESSAGES)
 public static CSBag jmsQueueMessageDelete(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		boolean sel = false;
		String listType = "";

		try {
			listType = inBag.get("LIST_TYPE").toString();

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.PURPOSE_SJMS_QUEUE_DELETE);
			spOut.put("LIST_TYPE", listType);
			if (!(listType.equals("1") || !listType.equals("2") || !listType.equals("3")))
				ExceptionHandler.throwCSException("Sadece 1., 2. ve 3. tipteki kayıtlar onaylanabilir! ");

			for (int i = 0; i < inBag.getSize("SJQ"); i++) {
				if (inBag.get("SJQ", i, "SELECTION").toString().equals("1")) {
					sel = true;
					spOut.put("OBJID", inBag.get("SJQ", i, "OBJID").toString());
					spOut.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_DELETE_SONIC_JMS_QUEUE_MESSAGES);
					ServiceExecuter.execute(spOut);

				}
			}

			if (!sel)
				createScreenMessage(outBag, "Onay işlemi için en az bir veri seçilmelidir.");
			else
				createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA Service: MKK_MANAGEMENT_JMSQUEUEMESSAGE_UPDATE
	 * 
	 * Ekrana SONIC_JMS_QUEUE tablosunda flag i T olan, ancak işlemi yapılamamış kayıtları getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_JMSQUEUEMESSAGE_UPDATE)
 public static CSBag jmsQueueMessageUpdate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		boolean sel = false;
		String listType = "";

		try {
			listType = inBag.get("LIST_TYPE").toString();

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.SJMS_QUEUE_PURPOSE_APPROVE);
			spOut.put("LIST_TYPE", listType);
			if (!(listType.equals("1") || !listType.equals("2") || !listType.equals("3")))
				ExceptionHandler.throwCSException("Sadece 1., 2. ve 3. tipteki kayıtlar onaylanabilir! ");

			for (int i = 0; i < inBag.getSize("SJQ"); i++) {
				if (inBag.get("SJQ", i, "SELECTION").toString().equals("1")) {

						sel = true;
						spOut.put("OBJID", inBag.get("SJQ", i, "OBJID").toString());
						spOut.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_SONIC_JMS_QUEUE_MESSAGES);
						ServiceExecuter.execute(spOut);

				}
			}

			if (!sel)
				createScreenMessage(outBag, "Onay işlemi için en az bir veri seçilmelidir.");
			else
				createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA Service: MKK_MANAGEMENT_BRING_JMS_MESSAGE_DETAIL Ekranda üzerine çift tıklanan mesajın detaylarını döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BRING_JMS_MESSAGE_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_BRING_JMS_MESSAGE_DETAIL)
 public static CSBag sonicJmsQueueMessageDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String objId = inBag.get("OBJID").toString();
			SonicJmsMessages sjm = session.get(SonicJmsMessages.class, objId);

			outBag.put("JMS_MESSAGE", HibernateUtil.clobToString(sjm.getMessageText()));
			outBag.put("JMS_MESSAGE_ID", sjm.getJmsMessageId());
			outBag.put("JMS_DESTINATION", sjm.getJmsDestination());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static boolean messageExist(String jmsMessageId) throws Exception {
		Session session = null;
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select m from Message m where m.jmsMessageId =:jmsMessageId");
			query.setParameter("jmsMessageId", jmsMessageId);
			if (query.list().size() > 0)
				exist = true;
		}
		catch (Exception e) {
			handleException(e);
		}

		return exist;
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
}