package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class NotifControlAU extends AuroraScreenUI {

	/**
	 * SERVICE_NAME = MKK_MANAGEMENT_NOTIF_CONTROL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_NOTIF_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_NOTIF_CONTROL)
 public static CSBag notifCountWatch(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> it = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String serviceType = inBag.get("SERVICE_TYPE").toString();
			if (serviceType.equals("CHECK_NEW_SYSTEM"))
				return outBag.put("CHECK_NEW_SYSTEM", KSPConstants.EVET);

			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.NOTIF_CONTROL_PURPOSE);

			session = HibernateUtil.getSession();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (serviceType.equals("COUNT")) {
				String date = inBag.get("COUNT_DATE").toString();
				String notifChannel = inBag.get("CHANNEL").toString();
				String channel = inBag.get("ALL_CHANNEL").toString();

				if (inBag.get("NOTIF_G").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'G' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_G_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_O").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where ((n.notifStat = 'O' and trunc(n.opDate) = to_date(:date,'yyyymmdd')) or (n.notifStat = 'P' and trunc(n.opDate) = to_date(:date,'yyyymmdd'))) ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_O_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_N").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'N' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_N_COUNT", count);
					}

				}
				if (inBag.get("NOTIF_E").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'E' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_E_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_Q").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'Q' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_Q_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_D").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'D' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_D_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_A").toString().equals("1")) {
					String count = "";
					String hql = "select count(n.objid) from NotifOperation n where n.notifStat = 'A' and trunc(n.opDate) = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and n.notifChannel =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_A_COUNT", count);
					}
				}
				if (inBag.get("NOTIF_LIST_U").toString().equals("1")) {
					String count = "";
					String hql = "select count(nl.objid) from NotificationList nl " +
							"where nl.notifStat =  'U' " +
							"and nl.sendStartDate = to_date(:date1,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and nl.toNotifType =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date1", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_LIST_U_COUNT", count);
					}
				}

				if (inBag.get("NOTIF_LIST_E").toString().equals("1")) {
					String count = "";
					String hql = "select count(nl.objid) from NotificationList nl " +
							"where nl.notifStat =  'E' " +
							"and nl.sendStartDate = to_date(:date1,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and nl.toNotifType =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date1", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_LIST_E_COUNT", count);
					}
				}

				if (inBag.get("NOTIF_LIST_S").toString().equals("1")) {
					String count = "";
					String hql = "select count(nl.objid) from NotificationList nl " +
							"where nl.notifStat = 'S' " +
					        "and nl.sendStartDate = to_date(:date,'yyyymmdd') ";
					if (!channel.equals(KSPConstants.HEPSI))
						hql = hql + "and nl.toNotifType =:notifChannel ";
					Query<?> query = session.createQuery(hql);
					query.setParameter("date", date);
					if (!channel.equals(KSPConstants.HEPSI))
						query.setParameter("notifChannel", notifChannel);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("NOTIF_LIST_S_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_G").toString().equals("1")) {
					String count = "";
					String sql = "select count(ipn.objid) from InvNotifOperation ipn " +
						        "where ipn.invNotifStat = 'G' " +
					        "and trunc(ipn.opDate) = to_date(:date,'yyyymmdd') ";
					
					Query<?> query = session.createQuery(sql);							
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_G_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_O").toString().equals("1")) {
					String count = "";
					String sql = "select count(ipn.objid) from InvNotifOperation ipn " +
						        "where ipn.invNotifStat = 'O' " +
					        "and trunc(ipn.opDate) = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_O_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_C").toString().equals("1")) {
					String count = "";
					String sql = "select count(ipn.objid) from InvNotifOperation ipn " +
						        "where ipn.invNotifStat = 'N' " +
					        "and trunc(ipn.opDate) = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);

					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_C_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_E").toString().equals("1")) {
					String count = "";
					String sql = "select count(ipn.objid) from InvNotifOperation ipn " +
						        "where ipn.invNotifStat = 'E' " +
					        "and trunc(ipn.opDate) = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);

					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_E_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_LIST_U").toString().equals("1")) {
					String count = "";
					String sql = "select count(inl.objid) from InvNotificationList inl " +
						        "where inl.notifStat = 'U' " +
						        "and inl.sendStartDate = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);
							
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_LIST_U_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_LIST_S").toString().equals("1")) {
					String count = "";
					String sql = "select count(inl.objid) from InvNotificationList inl " +
						        "where inl.notifStat = 'S' " +
						        "and inl.sendStartDate = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);
							
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_LIST_S_COUNT", count);
					}
				}

				if (inBag.get("INV_NOTIF_LIST_E").toString().equals("1")) {
					String count = "";
					String sql = "select count(inl.objid) from InvNotificationList inl " +
						        "where inl.notifStat = 'E' " +
						        "and inl.sendStartDate = to_date(:date,'yyyymmdd') ";

					Query<?> query = session.createQuery(sql);
							
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("INV_NOTIF_LIST_E_COUNT", count);
					}
				}

				if (inBag.get("SWIFT_PE").toString().equals("1")) {
					String count = "";
					Query<?> query = session.createQuery(
							"select count(so.objid) from SwiftOut so " +
									"where so.msgState = 'PE' and so.read ='1' " +
									"and so.mkkSendDate = to_date(:date,'yyyymmdd') ");
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("SWIFT_HATALI_COUNT", count);
					}
				}

				if (inBag.get("SWIFT_M").toString().equals("1")) {
					String count = "";
					Query<?> query = session.createQuery(
							"select count(so.objid) from SwiftOut so " +
									"where so.msgState = 'M' and so.read ='1' " +
									"and so.mkkSendDate = to_date(:date,'yyyymmdd') ");
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("SWIFT_HATALI_M_COUNT", count);
					}
				}

				if (inBag.get("SWIFT_ACK").toString().equals("1")) {
					String count = "";
					Query<?> query = session.createQuery(
							"select count(so.objid) from SwiftOut so " +
									"where so.msgState = 'S' and so.read ='1' " +
									"and so.mkkSendDate = to_date(:date,'yyyymmdd') ");
					query.setParameter("date", date);
					it = query.iterate();
					if (it.hasNext()) {
						count = it.next().toString();
						outBag.put("SWIFT_ACK_COUNT", count);
					}
				}
			}
			else if (serviceType.equals("WATCH")) {
				String date = inBag.get("COUNT_DATE").toString();
				String notifChannel = inBag.get("CHANNEL").toString();
				String channel = inBag.get("ALL_CHANNEL").toString();

				if (inBag.existsBagKey("NOTIF_G") && inBag.get("NOTIF_G").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_E") && inBag.get("NOTIF_E").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_Q") && inBag.get("NOTIF_Q").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_D") && inBag.get("NOTIF_D").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_A") && inBag.get("NOTIF_A").toString().equals("1")) {
					String sqlStr = "SELECT M.MESSAGE_ID, N.SENDER_NOTIF_REFNO, MF.MSG_FUNCTION, " +
							"MF.FUNC_DESC, TO_CHAR(NO.OP_DATE,'DD/MM/YYYY'), NO.NOTIF_ERROR_DESC, NO.OBJID,  NC.NOTIF_CHANNEL_DESC TIP , NO.PACKAGE_ID " +
							"FROM NOTIFICATIONS N, MESSAGES M, MSG_FUNCTIONS MF, NOTIF_OPERATIONS NO, NOTIF_CHANNELS NC  " +
							"WHERE N.RECORD_STATUS = 'A' " +
							"AND M.RECORD_STATUS(+) = 'A' " +
							"AND MF.RECORD_STATUS = 'A' " +
							"AND NO.RECORD_STATUS = 'A' " +
							"AND NC.RECORD_STATUS = 'A' " +
							"AND NO.NOTIF_STAT = ? " +
							"AND NO.NOTIFICATION_OID = N.OBJID " +
							"AND NO.NOTIF_CHANNEL = NC.NOTIF_CHANNEL_CODE " +
							"AND N.MSG_FUNCTION_OID = MF.OBJID " +
							"AND N.MSG_ID_OID = M.OBJID(+) " +
							"AND TRUNC(NO.OP_DATE) = TO_DATE(?,'YYYYMMDD') ";
					if (!channel.equals(KSPConstants.HEPSI))
						sqlStr = sqlStr + "AND NO.NOTIF_CHANNEL = ? ";
					sqlStr = sqlStr + "ORDER BY NO.OP_DATE ASC ";

					pstmt = conn.prepareStatement(sqlStr);
					if (inBag.get("NOTIF_G").toString().equals("1"))
						pstmt.setString(1, "G");
					else if (inBag.get("NOTIF_E").toString().equals("1"))
						pstmt.setString(1, "E");
					else if (inBag.get("NOTIF_Q").toString().equals("1"))
						pstmt.setString(1, "Q");
					else if (inBag.get("NOTIF_D").toString().equals("1"))
						pstmt.setString(1, "D");
					else if (inBag.get("NOTIF_A").toString().equals("1"))
						pstmt.setString(1, "A");
					pstmt.setString(2, date);
					if (!channel.equals(KSPConstants.HEPSI))
						pstmt.setString(3, notifChannel);
					result = pstmt.executeQuery();
					int j = 0;
					while (result.next()) {
						outBag.put("NOTIF_TABLE", j, "COL1", result.getString(1));
						outBag.put("NOTIF_TABLE", j, "COL2", result.getString(2));
						outBag.put("NOTIF_TABLE", j, "COL3", result.getString(3));
						outBag.put("NOTIF_TABLE", j, "COL4", result.getString(4));
						outBag.put("NOTIF_TABLE", j, "COL5", result.getString(5));
						outBag.put("NOTIF_TABLE", j, "COL6", result.getString(6));
						outBag.put("NOTIF_TABLE", j, "COL7", result.getString(7));
						outBag.put("NOTIF_TABLE", j, "COL8", result.getString(8));
						outBag.put("NOTIF_TABLE", j, "COL9", result.getString(9));
						j++;
					}
					outBag.put("ROW_COUNT", String.valueOf(j));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}

				if (inBag.existsBagKey("NOTIF_LIST_U") && inBag.get("NOTIF_LIST_U").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_LIST_E") && inBag.get("NOTIF_LIST_E").toString().equals("1")
						|| inBag.existsBagKey("NOTIF_LIST_S") && inBag.get("NOTIF_LIST_S").toString().equals("1")) {
					int i = 1;
					String notifStat = "";
					if (inBag.get("NOTIF_LIST_E").toString().equals("1"))
						notifStat = "E";
					else if (inBag.get("NOTIF_LIST_U").toString().equals("1"))
						notifStat = "U";
					else
						notifStat = "S";

					StringBuilder queryBuilder = new StringBuilder("");
					queryBuilder.append("SELECT M.MESSAGE_ID, ");
					queryBuilder.append("       N.SENDER_NOTIF_REFNO,");
					queryBuilder.append("       MF.MSG_FUNCTION,");
					queryBuilder.append("       MF.FUNC_DESC,");
					queryBuilder.append("       TO_CHAR (NL.CREATION_DATE, 'DD/MM/YYYY HH24:MI'),");
					queryBuilder.append("       NL.OBJID,");
					queryBuilder.append("       CONCAT (CONCAT (TO_CHAR (NL.SEND_START_DATE, 'DD/MM/YYYY'), ' '), TO_CHAR (TO_DATE (NL.SEND_START_TIME, 'HH24MISS'), 'HH24:MI:SS')),");
					queryBuilder.append("       TO_CHAR (NL.SEND_END_DATE, 'DD/MM/YYYY'),");
					queryBuilder.append("       NL.NOTIF_LIST_REASON,");
					queryBuilder.append("       NL.PACKAGE_ID");
					queryBuilder.append("  FROM NOTIF_LISTS    NL,");
					queryBuilder.append("       NOTIFICATIONS  N,");
					queryBuilder.append("       MESSAGES       M,");
					queryBuilder.append("       MSG_FUNCTIONS  MF");
					queryBuilder.append(" WHERE NL.RECORD_STATUS = 'A'");
					queryBuilder.append("   AND N.RECORD_STATUS = 'A'");
					queryBuilder.append("   AND M.RECORD_STATUS(+) = 'A'");
					queryBuilder.append("   AND MF.RECORD_STATUS = 'A'");
					queryBuilder.append("   AND NL.NOTIF_STAT = ?");
					queryBuilder.append("   AND NL.NOTIFICATIONS_OID = N.OBJID");
					queryBuilder.append("   AND N.MSG_FUNCTION_OID = MF.OBJID");
					queryBuilder.append("   AND N.MSG_ID_OID = M.OBJID(+)");
					queryBuilder.append("   AND NL.SEND_START_DATE = TO_DATE (?, 'YYYYMMDD')");

					if (!channel.equals(KSPConstants.HEPSI))
						queryBuilder.append(" AND NL.TO_NOTIF_TYPE = ? ");

					if (inBag.existsBagKey("SENDER_REF_NO") && !inBag.get("SENDER_REF_NO").toString().equals(""))
						queryBuilder.append(" AND M.SENDER_REF = ? ");

					queryBuilder.append("ORDER BY NL.CREATION_DATE ASC ");

					pstmt = conn.prepareStatement(queryBuilder.toString());
					pstmt.setString(i++, notifStat);
					pstmt.setString(i++, date);

					if (!channel.equals(KSPConstants.HEPSI))
						pstmt.setString(i++, notifChannel);
					if (inBag.existsBagKey("SENDER_REF_NO") && !inBag.get("SENDER_REF_NO").toString().equals(""))
						pstmt.setString(i++, inBag.get("SENDER_REF_NO").toString());

					result = pstmt.executeQuery();
					int j = 0;
					while (result.next()) {

						outBag.put("NOTIF_LIST_U_TABLE", j, "COL1", result.getString(1));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL2", result.getString(2));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL3", result.getString(3));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL4", result.getString(4));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL5", result.getString(5));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL6", result.getString(6));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL7", result.getString(7));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL8", result.getString(8));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL9", result.getString(9));
						outBag.put("NOTIF_LIST_U_TABLE", j, "COL10", result.getString(10));
						j++;
					}
					outBag.put("ROW_COUNT", String.valueOf(j));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}

				if ((inBag.existsBagKey("INV_NOTIF_P") && inBag.get("INV_NOTIF_P").toString().equals("1")) ||
						(inBag.existsBagKey("INV_NOTIF_G") && inBag.get("INV_NOTIF_G").toString().equals("1")) ||
						(inBag.existsBagKey("INV_NOTIF_C") && inBag.get("INV_NOTIF_C").toString().equals("1")) ||
						(inBag.existsBagKey("INV_NOTIF_E") && inBag.get("INV_NOTIF_E").toString().equals("1")) ||
						(inBag.existsBagKey("INV_NOTIF_Q") && inBag.get("INV_NOTIF_Q").toString().equals("1"))) {

					StringBuilder sb = new StringBuilder("");
					sb.append("SELECT I.INST_ID, ");
					sb.append("       IC.INST_CODE,");
					sb.append("       (SELECT MBR.MBR_ID");
					sb.append("          FROM MEMBERS MBR");
					sb.append("         WHERE MBR.RECORD_STATUS = 'A' AND MBR.OBJID = I.FROM_MBR_ID_OID),");
					sb.append("       (SELECT AIM.MBR_ACC_NO");
					sb.append("          FROM ACCS_IN_MBRS AIM");
					sb.append("         WHERE AIM.RECORD_STATUS = 'A' AND AIM.CSD_ACC_ID_OID = I.FROM_CSD_ACC_ID_OID AND AIM.MBR_ID_OID = I.FROM_MBR_ID_OID),");
					sb.append("       (SELECT MBR.MBR_ID");
					sb.append("          FROM MEMBERS MBR");
					sb.append("         WHERE MBR.RECORD_STATUS = 'A' AND MBR.OBJID = I.TO_MBR_ID_OID),");
					sb.append("       (SELECT AIM.MBR_ACC_NO");
					sb.append("          FROM ACCS_IN_MBRS AIM");
					sb.append("         WHERE AIM.RECORD_STATUS = 'A' AND AIM.CSD_ACC_ID_OID = I.TO_CSD_ACC_ID_OID AND AIM.MBR_ID_OID = I.TO_MBR_ID_OID),");
					sb.append("       (INO.INV_NOTIF_ERROR_DESC),");
					sb.append("       INO.OBJID,");
					sb.append("       INO.PACKAGE_ID,");
					sb.append("       INV.REGISTRY_NO");
					sb.append("  FROM INV_NOTIF_OPERATIONS  INO,");
					sb.append("       INV_NOTIFICATIONS     N,");
					sb.append("       INSTRUCTIONS          I,");
					sb.append("       INVESTORS             INV,");
					sb.append("       INST_CODES            IC");
					sb.append(" WHERE INO.RECORD_STATUS = 'A'");
					sb.append("   AND I.RECORD_STATUS = 'A'");
					sb.append("   AND IC.RECORD_STATUS = 'A'");
					sb.append("   AND INO.INV_NOTIF_STAT = ?");
					sb.append("   AND N.INST_OID = I.OBJID");
					sb.append("   AND IC.OBJID = N.INST_CODE_OID");
					sb.append("   AND N.OBJID = INO.INV_NOTIFICATION_OID");
					sb.append("   AND INO.REGISTRY_NO_OID = INV.OBJID");
					sb.append("   AND INO.CORP_ACL_OID IS NULL");
					sb.append("   AND TRUNC (INO.OP_DATE) = TO_DATE (?, 'YYYYMMDD')");
					sb.append("   AND INO.CORP_ACL_OID IS NULL");

					sb.append(" UNION ALL ");

					sb.append("SELECT 0, '', '', '', '', '',");
					sb.append("       INO.INV_NOTIF_ERROR_DESC,");
					sb.append("       INO.OBJID,");
					sb.append("       INO.PACKAGE_ID,");
					sb.append("       0");
					sb.append("  FROM INV_NOTIF_OPERATIONS INO");
					sb.append(" WHERE INO.RECORD_STATUS = 'A' ");
					sb.append("   AND INO.INV_NOTIF_STAT = ? ");
					sb.append("   AND TRUNC (INO.OP_DATE) = TO_DATE (?, 'YYYYMMDD') ");
					sb.append("   AND INO.CORP_ACL_OID IS NOT NULL");
					
					String invNotifStat = (inBag.existsBagKey("INV_NOTIF_P") && inBag.get("INV_NOTIF_P").toString().equals("1")) ? "P"
							: (inBag.existsBagKey("INV_NOTIF_C") && inBag.get("INV_NOTIF_C").toString().equals("1")) ? "C"
									: (inBag.existsBagKey("INV_NOTIF_G") && inBag.get("INV_NOTIF_G").toString().equals("1")) ? "G"
									: (inBag.existsBagKey("INV_NOTIF_E") && inBag.get("INV_NOTIF_E").toString().equals("1")) ? "E"
											: (inBag.existsBagKey("INV_NOTIF_Q") && inBag.get("INV_NOTIF_Q").toString().equals("1")) ? "Q" : "";

					pstmt = conn.prepareStatement(sb.toString());
					pstmt.setString(1, invNotifStat);
					pstmt.setString(2, date);
					pstmt.setString(3, invNotifStat);
					pstmt.setString(4, date);

					result = pstmt.executeQuery();
					int j = 0;
					while (result.next()) {
						outBag.put("NOTIF_TABLE", j, "COL1", result.getString(1));
						outBag.put("NOTIF_TABLE", j, "COL2", result.getString(2));
						outBag.put("NOTIF_TABLE", j, "COL3", result.getString(3));
						outBag.put("NOTIF_TABLE", j, "COL4", result.getString(4));
						outBag.put("NOTIF_TABLE", j, "COL5", result.getString(5));
						outBag.put("NOTIF_TABLE", j, "COL6", result.getString(6));
						outBag.put("NOTIF_TABLE", j, "COL7", result.getString(7));
						outBag.put("NOTIF_TABLE", j, "COL8", result.getString(8));
						outBag.put("NOTIF_TABLE", j, "COL9", result.getString(9));
						outBag.put("NOTIF_TABLE", j, "REGISTRY", result.getString(10));
						j++;
					}
					outBag.put("ROW_COUNT", String.valueOf(j));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}
				if ((inBag.existsBagKey("INV_NOTIF_LIST_U") && inBag.get("INV_NOTIF_LIST_U").toString().equals("1")) ||
						(inBag.existsBagKey("INV_NOTIF_LIST_E") && inBag.get("INV_NOTIF_LIST_E").toString().equals("1"))) {

					StringBuilder sb = new StringBuilder();
					sb.append("SELECT IL.TO_NOTIF_ADDRESS,");
					sb.append("       NC.CHANNEL,");
					sb.append("       INV.REGISTRY_NO,");
					sb.append("       IL.ERROR_CODE,");
					sb.append("       IL.OBJID");
					sb.append("  FROM INV_NOTIFICATION_LISTS IL, INV_NOTIFICATION_CHOICES NC, INVESTORS INV");
					sb.append(" WHERE IL.RECORD_STATUS = 'A'");
					sb.append("   AND NC.RECORD_STATUS = 'A'");
					sb.append("   AND INV.RECORD_STATUS = 'A'");
					sb.append("   AND INV.OBJID = IL.REGISTRY_NO_OID");
					sb.append("   AND IL.INV_NOTIF_CHOICE_OID = NC.OBJID");
					sb.append("   AND IL.NOTIF_STAT = ?");
					sb.append("   AND IL.SEND_START_DATE = TO_DATE (?, 'YYYYMMDD')");

					String invNotifStat = (inBag.existsBagKey("INV_NOTIF_LIST_U") && inBag.get("INV_NOTIF_LIST_U").toString().equals("1")) ? "U"
							: (inBag.existsBagKey("INV_NOTIF_LIST_E") && inBag.get("INV_NOTIF_LIST_E").toString().equals("1")) ? "E" : "";

					pstmt = conn.prepareStatement(sb.toString());
					pstmt.setString(1, invNotifStat);
					pstmt.setString(2, date);
					result = pstmt.executeQuery();
					int j = 0;
					while (result.next()) {
						outBag.put("NOTIF_LIST_TABLE", j, "COL1", result.getString(1));
						outBag.put("NOTIF_LIST_TABLE", j, "COL2", result.getString(2));
						outBag.put("NOTIF_LIST_TABLE", j, "COL3", result.getString(3));
						outBag.put("NOTIF_LIST_TABLE", j, "COL4", result.getString(4));
						outBag.put("NOTIF_LIST_TABLE", j, "COL5", result.getString(5));
						j++;
					}
					outBag.put("ROW_COUNT", String.valueOf(j));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}

				if (inBag.existsBagKey("SWIFT_PE") && inBag.get("SWIFT_PE").toString().equals("1")) {
					StringBuilder sb = new StringBuilder("");
					sb.append("select so.MSG_BODY_MX, so.MSG_BODY_MT, so.MSG_TYPE, so.SEND_REF, so.MSG_STATE, so.READ, so.RESULT_CODE, so.NOTIF_LIST_OID, so.OBJID from Swift_Out so ");
					sb.append("WHERE so.MSG_STATE = ? AND so.MKK_SEND_DATE = TO_DATE (?, 'YYYYMMDD')");

					pstmt = conn.prepareStatement(sb.toString());
					pstmt.setString(1, KSPConstants.FOP_MSG_TYPE_PENDING);
					pstmt.setString(2, date);
					result = pstmt.executeQuery();
					int i = 0;
					while (result.next()) {
						outBag.put("SWIFT_HATALI_TABLE", i, "MX", result.getString(1));
						outBag.put("SWIFT_HATALI_TABLE", i, "MT", result.getString(2));
						outBag.put("SWIFT_HATALI_TABLE", i, "MSG_TYPE", result.getString(3));
						outBag.put("SWIFT_HATALI_TABLE", i, "SENDER_REF", result.getString(4));
						outBag.put("SWIFT_HATALI_TABLE", i, "MSG_STATE", result.getString(5));
						outBag.put("SWIFT_HATALI_TABLE", i, "READ", result.getString(6));
						outBag.put("SWIFT_HATALI_TABLE", i, "RESULT_CODE", result.getString(7));
						outBag.put("SWIFT_HATALI_TABLE", i, "NOTIF_LIST_OID", result.getString(8));
						outBag.put("SWIFT_HATALI_TABLE", i, "OBJID", result.getString(9));
						i++;
					}
					outBag.put("ROW_COUNT", String.valueOf(i));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}

				if (inBag.existsBagKey("SWIFT_M") && inBag.get("SWIFT_M").toString().equals("1")) {
					StringBuilder sb = new StringBuilder("");
					sb.append("select so.MSG_BODY_MX, so.MSG_BODY_MT, so.MSG_TYPE, so.SEND_REF, so.MSG_STATE, so.READ, so.RESULT_CODE, so.NOTIF_LIST_OID, so.OBJID from Swift_Out so ");
					sb.append("WHERE so.MSG_STATE = ? AND so.MKK_SEND_DATE = TO_DATE (?, 'YYYYMMDD')");

					pstmt = conn.prepareStatement(sb.toString());
					pstmt.setString(1, KSPConstants.FOP_MSG_TYPE_M);
					pstmt.setString(2, date);
					result = pstmt.executeQuery();
					int i = 0;
					while (result.next()) {
						outBag.put("SWIFT_HATALI_TABLE", i, "MX", result.getString(1));
						outBag.put("SWIFT_HATALI_TABLE", i, "MT", result.getString(2));
						outBag.put("SWIFT_HATALI_TABLE", i, "MSG_TYPE", result.getString(3));
						outBag.put("SWIFT_HATALI_TABLE", i, "SENDER_REF", result.getString(4));
						outBag.put("SWIFT_HATALI_TABLE", i, "MSG_STATE", result.getString(5));
						outBag.put("SWIFT_HATALI_TABLE", i, "READ", result.getString(6));
						outBag.put("SWIFT_HATALI_TABLE", i, "RESULT_CODE", result.getString(7));
						outBag.put("SWIFT_HATALI_TABLE", i, "NOTIF_LIST_OID", result.getString(8));
						outBag.put("SWIFT_HATALI_TABLE", i, "OBJID", result.getString(9));
						i++;
					}
					outBag.put("ROW_COUNT", String.valueOf(i));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}

				if (inBag.existsBagKey("SWIFT_ACK") && inBag.get("SWIFT_ACK").toString().equals("1")) {
					StringBuilder sb = new StringBuilder("");
					sb.append("select so.MSG_BODY_MX, so.MSG_BODY_MT, so.MSG_TYPE, so.SEND_REF, so.MSG_STATE, so.READ, so.RESULT_CODE, so.NOTIF_LIST_OID ,so.OBJID from Swift_Out so ");
					sb.append("WHERE so.READ = ? and so.MSG_STATE = ? AND so.MKK_SEND_DATE = TO_DATE (?, 'YYYYMMDD') and so.RESULT_CODE IS NULL");

					pstmt = conn.prepareStatement(sb.toString());
					pstmt.setString(1, KSPConstants.FOP_NOTIF_PARAM_YES);
					pstmt.setString(2, KSPConstants.FOP_MSG_TYPE_SELLER);
					pstmt.setString(3, date);
					result = pstmt.executeQuery();
					int i = 0;
					while (result.next()) {
						outBag.put("SWIFT_ACK_TABLE", i, "MX", result.getString(1));
						outBag.put("SWIFT_ACK_TABLE", i, "MT", result.getString(2));
						outBag.put("SWIFT_ACK_TABLE", i, "MSG_TYPE", result.getString(3));
						outBag.put("SWIFT_ACK_TABLE", i, "SENDER_REF", result.getString(4));
						outBag.put("SWIFT_ACK_TABLE", i, "MSG_STATE", result.getString(5));
						outBag.put("SWIFT_ACK_TABLE", i, "READ", result.getString(6));
						outBag.put("SWIFT_ACK_TABLE", i, "RESULT_CODE", result.getString(7));
						outBag.put("SWIFT_ACK_TABLE", i, "NOTIF_LIST_OID", result.getString(8));
						outBag.put("SWIFT_ACK_TABLE", i, "OBJID", result.getString(9));
						i++;
					}
					outBag.put("ROW_COUNT", String.valueOf(i));

					JdbcUtil.close(result);
					JdbcUtil.close(pstmt);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	/**
	 * SERVICE_NAME = MKK_MANAGEMENT_UPDATE_NOTIF
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_UPDATE_NOTIF)
 public static CSBag updateNotif(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.NOTIF_CONTROL_UPDATE_NOTIF_PURPOSE);

			StringBuilder updateSql = new StringBuilder("");
			int count = inBag.getSize("TABLE") > 1000 ? 1000 : inBag.getSize("TABLE");
			int uIndex = 0;
			String column = null;
			String table = "";
			int countCheck = 0;

			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "CHECKED").toString().equals("1"))
					countCheck++;
			}

			if (count > 0 && countCheck == 0)
				ExceptionHandler.throwCSException("En az bir kayıt seçmelisiniz!");

			if (inBag.existsBagKey("IS_INV") && inBag.get("IS_INV").toString().equals("1")) {

				if (inBag.existsBagKey("NOTIF_Q") && inBag.get("NOTIF_Q").toString().equals("1")) {
					table = "NOTIF_OPERATIONS";
					column = "COL7";
				}
				else if (inBag.existsBagKey("NOTIF_E") && inBag.get("NOTIF_E").toString().equals("1")) {
					table = "NOTIF_OPERATIONS";
					column = "COL7";
				}
				else if (inBag.existsBagKey("NOTIF_G") && inBag.get("NOTIF_G").toString().equals("1")) {
					table = "NOTIF_OPERATIONS";
					column = "COL7";
				}
				else if (inBag.existsBagKey("NOTIF_A") && inBag.get("NOTIF_A").toString().equals("1")) {
					table = "NOTIF_OPERATIONS";
					column = "COL7";
				}
				// bu kısım incelenecek
				else if (inBag.existsBagKey("INV_NOTIF_Q") && inBag.get("INV_NOTIF_Q").toString().equals("1")) {
					table = "INV_PROC_NOTIFICATIONS";
					column = "COL8";
				}
				else if ((inBag.existsBagKey("INV_NOTIF_E") && inBag.get("INV_NOTIF_E").toString().equals("1"))
				        || (inBag.existsBagKey("INV_NOTIF_G") && inBag.get("INV_NOTIF_G").toString().equals("1"))) {

						table = "INV_NOTIF_OPERATIONS";
						column = "COL8";

				}
				else if (inBag.existsBagKey("SWIFT_TYPE") && inBag.get("SWIFT_TYPE").toString().equals("PE")) {
					column = "OBJID";
				}
				else if (inBag.existsBagKey("SWIFT_TYPE") && inBag.get("SWIFT_TYPE").toString().equals("ACK")) {
					column = "OBJID";
				}
				else if (inBag.existsBagKey("SWIFT_TYPE") && inBag.get("SWIFT_TYPE").toString().equals("M")) {
					column = "OBJID";
				}
			}

			if (count > 0 && StringUtils.isNotEmpty(inBag.get("TABLE", 0, column).toString())) {

				if (!inBag.existsBagKey("SWIFT_TYPE")) {
					/*
					 * if (inBag.existsBagKey("IS_INV") && !inBag.get("IS_INV").toString().equals("1")) { updateSql.append("UPDATE " + table +
					 * " SET NOTIF_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " + "WHERE NOTIF_STAT = 'E' " + "AND RECORD_STATUS = 'A' " + "AND OBJID IN ("); }
					 */
					if (inBag.existsBagKey("NOTIF_Q") && inBag.get("NOTIF_Q").toString().equals("1")) {
						updateSql.append("UPDATE " + table + " SET NOTIF_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
								"WHERE NOTIF_STAT = 'Q' " +
								"AND RECORD_STATUS = 'A' " +
								"AND OBJID IN (");
					}
					else if (inBag.existsBagKey("NOTIF_E") && inBag.get("NOTIF_E").toString().equals("1")) {
						updateSql.append("UPDATE " + table + " SET NOTIF_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
								"WHERE NOTIF_STAT = 'E' " +
								"AND RECORD_STATUS = 'A' " +
								"AND OBJID IN (");
					}
					else if (inBag.existsBagKey("NOTIF_A") && inBag.get("NOTIF_A").toString().equals("1")) {
						updateSql.append("UPDATE " + table + " SET NOTIF_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
								"WHERE NOTIF_STAT = 'A' " +
								"AND RECORD_STATUS = 'A' " +
								"AND OBJID IN (");
					}
					else if (inBag.existsBagKey("NOTIF_G") && inBag.get("NOTIF_G").toString().equals("1")) {
						updateSql.append("UPDATE " + table + " SET NOTIF_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
								"WHERE NOTIF_STAT = 'G' " +
								"AND RECORD_STATUS = 'A' " +
								"AND OBJID IN (");
					}
					// INV_NOTIF_Q
					else if (inBag.existsBagKey("INV_NOTIF_Q") && inBag.get("INV_NOTIF_Q").toString().equals("1")) {
						updateSql.append("UPDATE " + table + " SET NOTIF_RCV_STAT = 'G', NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
								"WHERE NOTIF_RCV_STAT = 'Q' " +
								"AND RECORD_STATUS = 'A' " +
								"AND OBJID IN (");
					}
					else if (inBag.existsBagKey("INV_NOTIF_E") && inBag.get("INV_NOTIF_E").toString().equals("1")) {
							updateSql.append("UPDATE " + table + " SET INV_NOTIF_STAT = 'G', INV_NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
							        "WHERE INV_NOTIF_STAT = 'E' " +
							        "AND RECORD_STATUS = 'A' " +
							        "AND OBJID IN (");

					}
					// INV_NOTIF_G
					else if (inBag.existsBagKey("INV_NOTIF_G") && inBag.get("INV_NOTIF_G").toString().equals("1")) {

							updateSql.append("UPDATE " + table + " SET INV_NOTIF_STAT = 'G', INV_NOTIF_ERROR_DESC = NULL, PACKAGE_ID = NULL " +
							        "WHERE INV_NOTIF_STAT = 'G' " +
							        "AND RECORD_STATUS = 'A' " +
							        "AND OBJID IN (");

					}

				}
				else {
					// column = "OBJID";
					updateSql.append("UPDATE swift_out SET MSG_STATE = 'R', READ = '0' " +
							"WHERE  RECORD_STATUS = 'A' " +
							"AND OBJID IN (");

				}
				for (int i = 0; i < count; i++) {
					if (inBag.get("TABLE", i, "CHECKED").toString().equals("1") && StringUtils.isNotEmpty(inBag.get("TABLE", i, column).toString())) {
						updateSql.append("? , ");
					}
				}

				updateSql.deleteCharAt(updateSql.lastIndexOf(","));
				updateSql.append(")");

				conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
				pstmt = conn.prepareStatement(updateSql.toString());
				uIndex = 0;
				for (int i = 0; i < count; i++) {
					if (inBag.get("TABLE", i, "CHECKED").toString().equals("1") && StringUtils.isNotEmpty(inBag.get("TABLE", i, column).toString()))
						pstmt.setString(++uIndex, inBag.get("TABLE", i, column).toString());
				}

				pstmt.executeUpdate();

				createScreenMessage(outBag,
						"Bildirim Güncelleme İşleminiz başarıyla yapılmıştır.\r\nGüncellenen kayıt sayısı : " + String.valueOf(uIndex) + " / " + String.valueOf(inBag.getSize("TABLE")));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Bildirim Güncelleme İşleminiz Başarılamamıştır.\nAlınan Hata: " + e.getMessage());
		}
		finally {
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	/**
	 * SERVICE_NAME = MKK_MANAGEMENT_SEND_NOTIF
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_SEND_NOTIF)
 public static CSBag sendNotifications(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			String tomorrow = MKKDateTimeUtil.addDays(new MKKDateTime(true), 1).toDateString();
			String date = new MKKDateTime(true).toDateString();
			createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.NOTIF_CONTROL_SEND_NOTIF_PURPOSE);
			StringBuilder updateSql = new StringBuilder("");
			int count = inBag.getSize("TABLE") > 1000 ? 1000 : inBag.getSize("TABLE");
			int countCheck = 0;
			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, 0).toString().equals("1"))
					countCheck++;
			}

			if (count > 0 && countCheck == 0)
				ExceptionHandler.throwCSException("En az bir kayıt seçmelisiniz!");
			if (count > 0 && inBag.getSize("TABLE") > 0) {
				String table = "NOTIF_LISTS";
				String senEndDate = "SEND_END_DATE=to_date(?,'yyyymmdd'),";
				int column = 6;
				if (inBag.existsBagKey("IS_INV") && inBag.get("IS_INV").toString().equals("1")) {
						table = "INV_NOTIFICATION_LISTS";
					column = 5;
					senEndDate = "";
				}

				updateSql.append(" UPDATE " + table + " ");
				if (StringUtils.equals(table, "NOTIF_LISTS"))
					updateSql.append(" SET SEND_START_DATE=to_date(?,'yyyymmdd'), SEND_START_TIME='000001', " + senEndDate + " NOTIF_STAT='U' ,PACKAGE_ID = NULL, NOTIF_LIST_REASON = NULL ");
				else
					updateSql.append(" SET SEND_START_DATE=to_date(?,'yyyymmdd'), " + senEndDate + " NOTIF_STAT='U' ,PACKAGE_ID = NULL, ERROR_CODE = NULL ");

				updateSql.append(" WHERE OBJID IN ( ");

				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, 0).toString().equals("1") && StringUtils.isNotEmpty(inBag.get("TABLE", i, column).toString())) {
						updateSql.append("? , ");
					}
				}

				updateSql.deleteCharAt(updateSql.lastIndexOf(","));
				updateSql.append(")");

				conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
				pstmt = conn.prepareStatement(updateSql.toString());
				int uIndex = 0;
				pstmt.setString(1, date);
				if (!senEndDate.equals("")) {
					pstmt.setString(2, tomorrow);
					uIndex = 2;
				}
				else
					uIndex = 1;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, 0).toString().equals("1") && StringUtils.isNotEmpty(inBag.get("TABLE", i, column).toString()))
						pstmt.setString(++uIndex, inBag.get("TABLE", i, column).toString());
				}

				pstmt.executeUpdate();

			}

			outBag.put("MESSAGE", "Mesajlarınız gönderilmek üzere güncellenmiştir.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Bildirim Gönderme İşleminiz Başarılamamıştır.\nAlınan Hata: " + e.getMessage());
		}
		finally {
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	/**
	 * SERVICE_NAME = MKK_MANAGEMENT_DELETE_AND_SEND_NOTIF_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_DELETE_AND_SEND_NOTIF_LIST)
 public static CSBag deleteAndSendNotifList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
		createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.NOTIF_CONTROL_DELETE_NOTIF_PURPOSE);

		if (inBag.getSize("TABLE") > 0) {

			List<String> errorList = new ArrayList<>();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_DELETE_AND_SEND_NOTIF_LIST);
			int notifListOidColumnNo = 6;

			if (inBag.existsBagKey("IS_INV") && inBag.get("IS_INV").toString().equals("1")) {
				serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_DELETE_AND_SEND_INV_NOTIF_LIST);
				notifListOidColumnNo = 5;
			}

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, 0).toString().equals("1") && StringUtils.isNotEmpty(inBag.get("TABLE", i, notifListOidColumnNo).toString())) {
					try {
						serviceSP.put("NOTIF_LIST_OID", inBag.get("TABLE", i, notifListOidColumnNo).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
					catch (Exception e) {
						errorList.add(i + ". kayıt : " + e.getLocalizedMessage());
					}
				}
			}

			if (errorList.size() == 0)
				outBag.put("MESSAGE", "Mesajlarınız gönderilmek üzere silinmiştir.");
			else {
				StringBuilder errorBuilder = new StringBuilder();
				errorBuilder.append("Bildirim gönderme işleminde bazı kayıtlar hata almıştır. \nAlınan Hatalar:\n");
				for (String errorStr : errorList)
					errorBuilder.append(errorStr);

				ExceptionHandler.throwCSException(errorBuilder.toString());
			}
		}
		else
			ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen kayıt seçiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}