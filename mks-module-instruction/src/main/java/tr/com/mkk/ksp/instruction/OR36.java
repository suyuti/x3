package tr.com.mkk.ksp.instruction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.Instruction)
public class OR36 {

	private static final String BS54_NOTIFTYPE_1 = "BS54_NOTIFTYPE_1";

	private static final String BS54_NOTIFTYPE_2 = "BS54_NOTIFTYPE_2"; // 19

	private static final String NOTIFY_SUCCESS_MESSAGE = KSPConstants.NOTIFY_SUCCESS_MESSAGE;

	/**
	 * <b>Servis adi: </b>INSTRUCTION_OR36_PROCESS_ACCOUNT_NOTIFICATIONS <br>
	 * <b>Amac: </b>ACC_CLASS_BALANCE_CONTROLS</b> tablosundaki sistem zamanının
	 * START_TIME ve END_TIME alanları arasında olan kayıtları alır. Bu
	 * kayıtları <b>MSG_FUNCTION_OID</b> ye göre sıralar ve aynı MSG_FUNCTION
	 * grubundaki kayıtlar için belirtilen hesap sınıflarındaki bakiyeleri
	 * herbir üye için arar ve bakiye miktarı sıfırdan büyük olan üyeler için
	 * bildirimde bulunur. Aynı tabloda ADDITIONAL_ACC_CLASSES alanının değeri
	 * <b>'E'</B> ise bu kayıtlar için MBR_ID yerine saklamacı üyenin MBR_IDsi
	 * (CUST_MBR_ID) üzerinden gidilir. <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=12451959 <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_OR36_PROCESS_ACCOUNT_NOTIFICATIONS)
	public SP process(SP spIn) throws KSPException {
		int orderSum = 0;
		try {

			String accClassList = spIn.getAsString("OR36_ACCOUNT_CLASSES");

			if (StringUtils.equals(accClassList, "19")) {
				orderSum += createNotification(accClassList, "", BS54_NOTIFTYPE_2);
			}
			else {
				orderSum += createNotification(accClassList, "9", BS54_NOTIFTYPE_1);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spIn;
	}

	/**
	 * Bildirim içeğinin oluşturulmasını sağlayan sınıf
	 * 
	 * @param accClasses
	 * @param addAccClasses
	 * @param msgFunction
	 * @throws KSPException
	 */
	@SuppressWarnings("resource")
	private static int createNotification(String accClasses, String addAccClasses, String msgFunction) throws KSPException {
		int orderSum = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet result = null;
		Session session = null;
		String hint = CacheUtil
				.getGeneralParamByKeyCode("ACC_CLASS_BALANCE_QUERY_HINT",
						"/*+leading(ac) index(accs FK_HESAP_CINS)  index(acc_mbr I_ACCSINMBR_CSDACCID) use_nl(accs,acc_mbr) index(bal UNQ_BALANCES_6I) */")
				.getKeyValue();
		String hint2 = CacheUtil
				.getGeneralParamByKeyCode("ACC_CLASS_BALANCE_QUERY_HINT2",
						"/*+leading(ac) index(accs FK_HESAP_CINS)  index(acc_mbr I_ACCSINMBR_CSDACCID) use_nl(accs,acc_mbr) index(bal UNQ_BALANCES_6I) */")
				.getKeyValue();

		StringBuilder sb = new StringBuilder("");

		String sqlStr = " SELECT  " + hint +
				" DISTINCT mem.mbr_id, acc_mbr.mbr_acc_no, (SELECT acc_class from account_classes acs where acs.objid = accs.acc_class_oid), " +
				" (SELECT DISTINCT mbr_id " +
				" FROM members " +
				" WHERE objid = acc_mbr.custd_mbr_id_oid " +
				" AND record_status = 'A') custd_mbr, acc_mbr.ch_mbr_code " +
				" FROM accounts accs, accs_in_mbrs acc_mbr, members mem, account_classes ac, " +
				" balances bal  " +
				" WHERE accs.acc_class_oid = ac.objid and ac.acc_class IN " +
				" (";

		String[] classList = accClasses.split(",");
		String[] classList2 = addAccClasses.split(",");

		for (int i = 0; i < classList.length; i++) {
			sb.append("?,");
		}

		sqlStr += StringUtils.removeEnd(sb.toString(), ",") + ") " +
				" AND ac.record_status = 'A' " +
				" AND acc_mbr.csd_acc_id_oid = accs.objid " +
				" AND acc_mbr.mbr_id_oid = mem.objid " +
				" AND mem.mbr_id = ? " +
				" AND accs.record_status = 'A' " +
				" AND mem.record_status = 'A' " +
				" AND acc_mbr.record_status = 'A' " +
				" AND bal.is_last = 'E' " +
				" AND bal.csd_acc_id_oid = acc_mbr.csd_acc_id_oid " +
				" AND bal.balance > 0 " +
				" ORDER BY mem.mbr_id ASC ";

		String sqlStrForAccClass9 = " SELECT  " + hint2 +
				" DISTINCT mem.mbr_id, acc_mbr.mbr_acc_no, (SELECT acc_class from account_classes acs where acs.objid = accs.acc_class_oid), " +
				" (SELECT DISTINCT mbr_id " +
				" FROM members " +
				" WHERE objid = acc_mbr.custd_mbr_id_oid " +
				" AND record_status = 'A') custd_mbr, acc_mbr.ch_mbr_code " +
				" FROM accounts accs, accs_in_mbrs acc_mbr, members mem,account_classes ac, " +
				" balances bal   " +
				" WHERE accs.acc_class_oid = ac.objid and ac.acc_class IN " +
				" (";

		sb = new StringBuilder("");
		classList2 = addAccClasses.split(",");

		for (int i = 0; i < classList2.length; i++) {
			sb.append("?,");
		}

		sqlStrForAccClass9 += StringUtils.removeEnd(sb.toString(), ",") + ") " +
				" AND ac.record_status = 'A' " +
				" AND acc_mbr.csd_acc_id_oid = accs.objid " +
				" AND acc_mbr.mbr_id_oid = mem.objid " +
				" AND accs.record_status = 'A' " +
				" AND mem.record_status = 'A' " +
				" AND acc_mbr.record_status = 'A' " +
				" AND bal.is_last = 'E' " +
				" AND bal.csd_acc_id_oid = acc_mbr.csd_acc_id_oid " +
				" AND bal.balance > 0 " +
				" AND ACC_MBR.CUSTD_MBR_ID_OID = ?" +
				" ORDER BY mem.mbr_id ASC ";

		String mbrQueryString = "from Member mem order by mem.mbrId asc";

		String[] BS54_MBR_EXCEPTIONS = CacheUtil.getGeneralParamByKeyCode("BS54_MBR_EXCEPTIONS", "5,TVS").getKeyValue().split(",");

		SP notifSP = new SP();
		try {
			session = HibernateUtil.getSession();
			SP messageSP = processMessage(new SP()
					.put("SENDER", KSPConstants.MKK_BATCH_USER)
					.put("SENDER_MEMBER", KSPConstants.MKK_CODE)
					.put("TYPE", "XB"),
					msgFunction);
			Query<?> queryInner = session.createQuery(mbrQueryString);
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt2 = conn.prepareStatement(sqlStrForAccClass9);
			List mbrList = queryInner.list();

			int paramIndex1 = 1;
			int paramIndex2 = 1;
			for (Iterator iterator = mbrList.iterator(); iterator.hasNext();) {
				orderSum++;
				Member mbr = (Member) iterator.next();
				paramIndex1 = 1;
				for (int i = 0; i < classList.length; i++) {
					pstmt.setString(paramIndex1++, classList[i]);
				}
				pstmt.setString(paramIndex1++, mbr.getMbrId());
				result = pstmt.executeQuery();
				int index = 0;
				while (result.next()) {
					if (!(!StringUtils.equals("19", accClasses) && StringUtils.equals(result.getString(3), BS54_MBR_EXCEPTIONS[0]) && StringUtils.equals(mbr.getMbrId(), BS54_MBR_EXCEPTIONS[1]))) {
						notifSP.put("BAL_LIST", index, "MBR_ID", result.getString(1));
						notifSP.put("BAL_LIST", index, "ACC_NO", result.getString(2));
						notifSP.put("BAL_LIST", index, "ACC_CLASS", result.getString(3));
						notifSP.put("BAL_LIST", index, "CUST_MBR_ID", result.getString(4));
						notifSP.put("BAL_LIST", index, "CH_MBR_CODE", result.getString(5));
						index++;
					}
				}
				// hesap sınıfı 9 varsa çalıştır
				if (StringUtils.isNotEmpty(addAccClasses)) {
					paramIndex2 = 1;
					for (int i = 0; i < classList2.length; i++) {
						pstmt2.setString(paramIndex2++, classList2[i]);
					}

					pstmt2.setString(paramIndex2++, mbr.getObjid());
					result = pstmt2.executeQuery();
					while (result.next()) {
						if (!(!StringUtils.equals("19", accClasses) && StringUtils.equals(result.getString(3), BS54_MBR_EXCEPTIONS[0]) && StringUtils.equals(mbr.getMbrId(), BS54_MBR_EXCEPTIONS[1]))) {
							if (!result.getString(1).equals(result.getString(4))) {
								notifSP.put("BAL_LIST", index, "MBR_ID", result.getString(1));
								notifSP.put("BAL_LIST", index, "ACC_NO", result.getString(2));
								notifSP.put("BAL_LIST", index, "ACC_CLASS", result.getString(3));
								notifSP.put("BAL_LIST", index, "CUST_MBR_ID", result.getString(4));
								notifSP.put("BAL_LIST", index, "CH_MBR_CODE", result.getString(5));
								index++;
							}
						}
					}
				}
				if (index > 0) {
					notifSP.putAll(messageSP);
					notifSP.put("RECEIVER", mbr.getMbrId());
					// UYEYE BİLDİRİM
					call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					// MKKYA BİLDİRİM
					notifSP.put("RECEIVER", KSPConstants.MKK_CODE);
					call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					notifSP.clear();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(pstmt2);
			JdbcUtil.close(conn);

		}
		return orderSum;
	}

	/**
	 * MESAJ kaydını oluşturur
	 * 
	 * @param inSP
	 * @param msgPurpose
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	private static SP processMessage(SP inSP, String msgPurpose) throws CSException, KSPException {
		SP message = new SP();
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", inSP.getAsString("SENDER"));
		message.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));

		// check the SmartCard ....
		if (inSP.existsKey("CORE_RC")) {
			// SmartCard present
			message.put("XML", inSP.get("CORE_RC").toString());
			message.put("SIGN", inSP.get("CORE_SIGN").toString());
		}
		else {
			// No Smartcard
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", msgPurpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", inSP.existsKey("TYPE") ? inSP.getAsString("TYPE") : KSPConstants.BATCH_MSG_TYPE);
		message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_INTERNAL));
		message = ServiceExecuter.executeInNewTx(message);
		return message;
	}

	/**
	 * Bildirim servisini çağırır
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDesc
	 * @throws KSPException
	 */
	private static final void call_NOTIFICATION_MAKE_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDesc)
			throws KSPException {
		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		if (!"".equals(orderIndex))
			spNotification.put("ORDER_INDEX", orderIndex);
		else
			spNotification.put("ORDER_INDEX", "1");

		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDesc);

		try {
			ServiceExecuter.execute(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}