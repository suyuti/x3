/*
 * Created on 26.Oca.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.internal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.transfer.orm.DirectTransException;
import tr.com.mkk.ksp.transfer.orm.InstructionAuth;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * Transfer İşlemleri Servislerinin bulunduğu sınıf.
 */
@Component(name = MksComponent.Transfer)
public final class TransferUtil {

	/**
	 * KT84 batch işlemi için Valörü geçmiş emirleri iptal eder.
	 * 
	 * @param accOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 * @throws KSPException
	 */
	public static void updateOutdatedKTOrders() throws KSPException {
		Session session = null;
		try {
			String sysDate = MKKDateTimeUtil.addDays(-1).toString();
			String strOpStatList = "'" + KSPConstants.ORDER_STATUE_CONFIRM + "','" + KSPConstants.ORDER_STATUE_FIRST_ACCEPT + "','"
					+ KSPConstants.ORDER_STATUE_FIRST_REFUSE + "','" + KSPConstants.ORDER_STATUE_COUNTER_PARTY_ACC_ENTERY_COMPLETED + "','"
					+ KSPConstants.ORDER_STATUE_ISSUER_CONFIRM + "'";
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ste from SecTransEntry as ste "
					+ " where ste.opStat in (" + strOpStatList + ") and "
					+ " ste.valorDate = to_date('" + sysDate + "', 'yyyymmdd') and  "
					+ " ste.orderType=:orderType");

			query.setParameter("orderType", TransferConstants.KT_NEW_ORDER);

			List list = query.list();
			SecTransEntry row;
			SP relatedInstructionSP;
			for (int i = 0; i < list.size(); i++) {
				row = (SecTransEntry) list.get(i);
				row.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
				session.update(row);
				// Emirle ilgili KTBLK talimatları bulunur ve kalanı iptal
				// edilir
				relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(row.getMsgIdOid(),
						row.getMsgSeqNo().toString());

				for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
					if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
							.equals(call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
									.getAsString("MKK_INST_CODE_OID"))) {
						TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_OID"), row.getMsgIdOid(),
								KSPConstants.KALAN_IPTAL);
					}
				}
				relatedInstructionSP = null;
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * KT84 Batch işlemi için valörü henüz geçmemiş toplam kıymet adedini bulur.
	 * 
	 * @param msgIdOid
	 * @param msgSeqNo
	 * @return
	 * @throws KSPException
	 * @throws KSPException
	 */
	public static BigDecimal getKTBLKamount(String accOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		BigDecimal totalAmount = new BigDecimal(0);
		Session session = null;
		SP instSP;

		try {
			String strOpStatList = "'" + KSPConstants.ORDER_STATUE_CONFIRM + "','" + KSPConstants.ORDER_STATUE_FIRST_ACCEPT + "','"
					+ KSPConstants.ORDER_STATUE_FIRST_REFUSE + "'";
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ste from SecTransEntry ste "
					+ "where ste.opStat in (" + strOpStatList + ") and "
					+ "ste.valorDate >= to_date('" + new MKKDateTime(true).toDateString() + "', 'YYYYMMDD') and "
					+ "ste.orderType=:orderType and ste.isinMicOid=:isinMicOid "
					+ "and ste.addDefCodeOid=:addDefCodeOid and ste.sdrInvAccNoOid=:senderAccNo");

			query.setParameter("orderType", TransferConstants.KT_NEW_ORDER);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("senderAccNo", accOid);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				SecTransEntry sec = (SecTransEntry) list.get(i);
				instSP = call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(sec.getMsgIdOid(), sec.getMsgSeqNo().toString());
				if (instSP.existsKey("INST_TABLE", 0, "INST_OID")) {
					if (instSP.getAsString("INST_TABLE", 0, "INST_CODE_OID")
							.equals(call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
									.getAsString("MKK_INST_CODE_OID")))
						totalAmount = totalAmount.add(instSP.get("INST_TABLE", 0, "INST_AMOUNT").toBigDecimal()
								.subtract(instSP.get("INST_TABLE", 0, "INST_REMAINDER").toBigDecimal()));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalAmount;
	}

	public static String call_COMMON_GET_MESSAGE(String msgIdOid) throws KSPException {
		SP messageSP = new SP();
		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		messageSP.put("MESSAGE_OID", msgIdOid);
		messageSP = ServiceExecuter.execute(messageSP);
		return messageSP.getAsString("MESSAGE_ID");
	}

	public static String call_ACCOUNT_GET_MBR_ACCNO(String mbrId, String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.getAsString("ACC_NO");
	}

	public static String call_ACCOUNT_GET_MBR_ACCNO(String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.getAsString("ACC_NO");
	}

	public static String call_ACCOUNT_GET_MBRID_ACCNO(String mbrId, String accNo) throws KSPException {
		String accNoOid = "";
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_NO", accNo);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		accNoOid = mbrAccNoSp.isEmpty() ? "" : mbrAccNoSp.getAsString("ACC_OID");
		return accNoOid;
	}

	public static String call_ACCOUNT_GET_MBRIDOID_ACCNO(String mbrIdOid, String accNo) throws KSPException {
		String accNoOid = "";
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_OID", mbrIdOid);
		mbrAccNoSp.put("ACC_NO", accNo);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		accNoOid = mbrAccNoSp.isEmpty() ? "" : mbrAccNoSp.getAsString("ACC_OID");
		return accNoOid;
	}

	/**
	 * REQUEST_TRANSFER ve REQUEST_CANCEL_TRANSFER bildirimleri için gerekli bilgilerin hazırlandığı servis
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getIssuerInfoForIssConfirmRequest(String isinMicOid) throws KSPException {
		SP spout = new SP();
		try {

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", isinMicOid);
			securitySP.putAll(ServiceExecuter.execute(securitySP));

			// Transfer yapılan İhraççı Üye Bilgileri
			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			issuerMemberSP.put("OID", securitySP.getAsString("ISSUER_MBR_OID"));
			issuerMemberSP.putAll(ServiceExecuter.execute(issuerMemberSP));

			spout.put("ISSUER_MBR_ID", issuerMemberSP.get("MBR_ID"));
			spout.put("ISSUER_MBR_TITLE", issuerMemberSP.get("MBR_TITLE"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * REQUEST_TRANSFER ve REQUEST_CANCEL_TRANSFER bildirimleri için gerekli bilgilerin hazırlandığı servis
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getNotifiInfoForRequestTransfer(String msgIdOid, String msgSeqNo) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sqlStr = "select sc from SecTransEntry as sc where sc.msgIdOid=:msgIdOid and sc.msgSeqNo=:msgSeqNo";
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("msgSeqNo", new BigDecimal(msgSeqNo));
			List list = query.list();
			query.setMaxResults(1);
			SecTransEntry secView = (SecTransEntry) list.get(0);

			SP isinSp = new SP();
			isinSp.put("ISIN_MIC_OID", secView.getIsinMicOid());
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinSp = ServiceExecuter.execute(isinSp);

			spout.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE,
					call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(secView.getAddDefCodeOid()).getAsString("ADD_DEF_CODE"));
			spout.put(TransferConstants.KT_SECURITY_ISIN_CODE, isinSp.getAsString("ISIN"));
			spout.put(TransferConstants.KT_SECURITY_ISIN_DESC, isinSp.getAsString("ISIN_DESC"));
			spout.put(TransferConstants.KT_SECURITY_MIC_CODE, isinSp.getAsString("MIC"));
			spout.put(TransferConstants.KT_TRANSFER_DATE, secView.getTransDate().toString());
			spout.put(TransferConstants.KT_VALOR_DATE, secView.getValorDate().toString());
			spout.put(TransferConstants.KT_FIRST_EXECUTION_TIME, secView.getEarliestTime().toString());
			spout.put(TransferConstants.KT_LAST_EXECUTION_TIME, secView.getLatestTime());
			spout.put(TransferConstants.KT_TRANSFER_EXPIRY_DATE, secView.getLatestDate().toString());
			spout.put(TransferConstants.KT_GUARANTEE_TRANSFER, secView.getGuaranteed().toString());
			spout.put(TransferConstants.KT_IMMEDIATE_TRANSFER, secView.getImmediateTransfer().toString());

			SP senderMemberSP = new SP();
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderMemberSP.put("OID", secView.getSdrMbrIdOid());
			senderMemberSP = ServiceExecuter.execute(senderMemberSP);

			spout.put(TransferConstants.KT_SECURITY_SENDER_MEMBER, senderMemberSP.getAsString("MBR_ID"));
			spout.put(TransferConstants.KT_SECURITY_SDR_MEMBER_ID, senderMemberSP.getAsString("MBR_ID"));
			spout.put(TransferConstants.KT_SECURITY_SDR_MEMBER_TITLE, senderMemberSP.getAsString("MBR_TITLE"));

			spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER,
					call_ACCOUNT_GET_MBR_ACCNO(senderMemberSP.getAsString("MBR_ID"), secView.getSdrInvAccNoOid()));
			spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER,
					call_GET_SUBACCOUNT_SERVICE_BY_OID(secView.getSdrInvSubaccNoOid()).getAsString("subAccCode"));

			if (secView.getSdrRef() != null)
				spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, secView.getSdrRef().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, "");

			if (secView.getSdrInvText() != null)
				spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, secView.getSdrInvText().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, "");

			if (secView.getSdrMbrText() != null)
				spout.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, secView.getSdrMbrText().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, "");

			SP receiverMemberSP = new SP();
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			receiverMemberSP.put("OID", secView.getRcvMbrIdOid());
			receiverMemberSP = ServiceExecuter.execute(receiverMemberSP);

			spout.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID, receiverMemberSP.getAsString("MBR_ID"));
			spout.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_TITLE, receiverMemberSP.getAsString("MBR_TITLE"));

			if (secView.getRcvInvAccNoOid() != null)
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO,
						call_ACCOUNT_GET_MBR_ACCNO(receiverMemberSP.getAsString("MBR_ID"), secView.getRcvInvAccNoOid()));
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, "");

			if (secView.getRcvInvSubaccNoOid() != null)
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO,
						call_GET_SUBACCOUNT_SERVICE_BY_OID(secView.getRcvInvSubaccNoOid()).getAsString("subAccCode"));
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, "");

			if (secView.getRcvFname() != null)
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, secView.getRcvFname().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, "");

			if (secView.getRcvLname() != null)
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, secView.getRcvLname().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, "");

			if (secView.getRcvTitle() != null)
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, secView.getRcvTitle().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, "");

			if (secView.getRcvRegNo() != null && !secView.getRcvRegNo().toString().equals("-1"))
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER, secView.getRcvRegNo().toString());
			else
				spout.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER, "0");

			spout.put(TransferConstants.KT_TRANSFER_AMOUNT, secView.getTransAmount().toString());
			spout.put(TransferConstants.KT_TRANSFER_REASON, secView.getTransReason().toString());
			spout.put(TransferConstants.KT_TRANSFER_TYPE, secView.getSecTransOpType().toString());
			spout.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, secView.getParcaliTrans().toString());

			spout.put(TransferConstants.KT_RELATED_MESSAGE_ID, call_COMMON_GET_MESSAGE(secView.getMsgIdOid()));
			spout.put(TransferConstants.KT_RELATED_MESSAGE_ORDER_NO, secView.getMsgSeqNo().toString());

			// talimatın executedAmount'u bulunur
			// İlgili talimatlar bulunuyor
			SP relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(msgIdOid, msgSeqNo.toString());
			BigDecimal executedAmount = new BigDecimal(0);
			for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
				if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
						.equals(call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))) {
					BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
					BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

					executedAmount = executedAmount.add(totalAmount.subtract(remainder));
				}

			}
			SecTransEntry sec = new SecTransEntry();
			if (secView.getCanceledSecTransOid() != null) {
				sec = session.get(SecTransEntry.class, secView.getCanceledSecTransOid().toString());
				if (sec.getPartialCompleted() != null) {
					spout.put(TransferConstants.KT_PARTIAL_COMPLETED, sec.getPartialCompleted().toString());
				}
			}
			spout.put(TransferConstants.KT_EXECUTED_AMOUNT, executedAmount.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.CALCULATE_SECURITIES_PRICE)
	public SP getSecuritiesPriceSQL(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		StringBuilder sqlBuffer = new StringBuilder("");
		ArrayList params = new ArrayList();
		SP spout = new SP();
		try {

			sqlBuffer.append("SELECT SUM ( ");
			sqlBuffer.append("ste.trans_amount * NVL (sp.closing_price_s2, sp.closing_price_s1)) amount ");
			sqlBuffer.append("FROM sec_trans_entries ste, ");
			sqlBuffer.append("messages m, ");
			sqlBuffer.append("isins_mics im, ");
			sqlBuffer.append("isins i, ");
			sqlBuffer.append("sec_types st, ");
			sqlBuffer.append("security_prices sp ");
			sqlBuffer.append("WHERE     ste.record_status = 'A' ");
			sqlBuffer.append("AND m.record_status = 'A' ");
			sqlBuffer.append("AND im.record_status = 'A' ");
			sqlBuffer.append("AND i.record_status = 'A' ");
			sqlBuffer.append("AND st.record_status = 'A' ");
			sqlBuffer.append("AND sp.record_status = 'A' ");
			sqlBuffer.append("AND ste.sdr_mbr_id_oid = ? ");
			params.add(spin.getAsString("SDR_MBR_ID_OID"));
			sqlBuffer.append("AND ste.valor_Date = TO_DATE (?, 'yyyyMMdd') ");
			params.add(spin.getAsString("VALOR_DATE"));
			sqlBuffer.append("AND ste.order_type = ? ");
			params.add(spin.getAsString("ORDER_TYPE"));
			sqlBuffer.append("AND (   ste.op_stat = ? ");
			params.add(spin.getAsString("OP_STAT1"));
			sqlBuffer.append("OR ste.op_stat = ? ");
			params.add(spin.getAsString("OP_STAT2"));
			sqlBuffer.append("OR ste.op_stat = ? ");
			params.add(spin.getAsString("OP_STAT3"));
			sqlBuffer.append("OR ste.op_stat = ?) ");
			params.add(spin.getAsString("OP_STAT4"));
			sqlBuffer.append("AND ste.msg_id_oid = m.objid ");
			sqlBuffer.append("AND m.sdr_usercode_oid = ? ");
			params.add(spin.getAsString("SDR_USERCODE_OID"));
			sqlBuffer.append("AND ste.isin_mic_oid = im.objid ");
			sqlBuffer.append("AND im.isin_oid = i.objid ");
			sqlBuffer.append("AND i.det_class_code = st.sec_type_code ");
			if (spin.existsKey("SEC_CLASS_CODE_OID")) {
				sqlBuffer.append("AND st.sec_class_code_oid = ? ");
				params.add(spin.getAsString("SEC_CLASS_CODE_OID"));
			}
			sqlBuffer.append("AND sp.isin_mic_oid = im.objid ");
			sqlBuffer.append("AND sp.EXCH_PRICE_DATE =  TO_DATE (?, 'YYYYMMDD') ");
			params.add(MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).toDateString());

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlBuffer.toString());
			for (int i = 0; i < params.size(); i++) {
				stmt.setString(i + 1, params.get(i).toString());
			}
			result = stmt.executeQuery();
			BigDecimal amount = new BigDecimal(0);
			if (result.next())
				amount = result.getBigDecimal("amount");
			spout.put("AMOUNT", amount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

	/**
	 * Alan ve gönderen hesapların kontrolleri yapılır.
	 * 
	 * @param sdrAccClass
	 * @param rcvAccClass
	 * @param transferReason
	 * @throws KSPException
	 */
	public static void checkSenderAndReceiverAccountClassesForKT(String sdrAccClass, String rcvAccClass, String transferReason, String userType, boolean secClassCodeIsFon) throws KSPException {

		try {
			// gönderen 1 veya 33 nolu hesap sınıfı ise alan 5 olmamalıdır.
			if ((sdrAccClass.equals(KSPConstants.YTRMC_SKLM_HSB) || sdrAccClass.equals(KSPConstants.IHRACCI_VARANT_SAKLAMA_HESABI)
			        || sdrAccClass.equals(KSPConstants.YMSK_GLOBAL_HESAP)) && rcvAccClass.equals(KSPConstants.HALKA_ARZ) && !KSPConstants.TRANSFER_REASON_HALKA_ARZ.equals(transferReason)) {
				throw new KSPException(ErrorConstants.TM339_errorCode, "gönderen 1 nolu hesap sınıfı ise alan 5 olmamalıdır.");
			}

			// gönderen hesap sınıfı 6 ise alan hesap sınıfı 5,7,8,9,11,19 olmamalıdır.
			if (sdrAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI) &&
			        (rcvAccClass.equals(KSPConstants.HALKA_ARZ) || rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)
			                || rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
				throw new KSPException(ErrorConstants.TM345_errorCode, "gönderen hesap sınıfı 6 ise alan hesap sınıfı 5,7,8,9,11,19 olmamalıdır.");
			}

			// TM901 Alan hesap sınıfı 31 olmamalıdır.
			if (rcvAccClass.equals(KSPConstants.FON_DEPO_HESABI))
				throw new KSPException(ErrorConstants.TM901_errorCode, "Alan hesap sınıfı 31 olmamalıdır. ");

			// TM902 Gönderen hesap sınıfı 31 olmamalıdır.
			boolean fonDepoHesabindanGonderebilir = KSPConstants.YTRMC_SKLM_HSB.equals(rcvAccClass)// alan hesap sınıfı 1 ise,
			        || (KSPConstants.MKK_KULLANICISI.equals(userType) && KSPConstants.IHRACCI_STLBLR_PYLR_HSB.equals(rcvAccClass)); // alan hesap sınıfı 18, kullanici MKK ise hata almaz.

			if (!fonDepoHesabindanGonderebilir && sdrAccClass.equals(KSPConstants.FON_DEPO_HESABI))
				throw new KSPException(ErrorConstants.TM902_errorCode, "Gönderen hesap sınıfı 31 olmamalıdır. ");

			// TM904 Alan hesap sınıfı 41 olmamalıdır.
			if ((rcvAccClass.equals(KSPConstants.TAKASBANK_TERS_REPO_BLOKE_HESABI) && !KSPConstants.MKK_KULLANICISI.equals(userType)) && !secClassCodeIsFon)
				throw new KSPException(ErrorConstants.TM904_errorCode, "Alan hesap sınıfı 41 olmamalıdır. ");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}


	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static SecTransEntry getTransferInformation(String messageId, int orderNo) throws KSPException {
		if (messageId == null) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Message numarası boş....");
		}
		SecTransEntry transferDetail;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<SecTransEntry> query = session.createQuery("select sc from SecTransEntry as sc, Message as ms where sc.msgIdOid=ms.objid and ms.messageId=:messageId and sc.msgSeqNo=:orderno");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", new BigDecimal(orderNo));
			query.setMaxResults(1);
			List<SecTransEntry> list = query.list();
			if (list.isEmpty()) {
				throw new KSPException(ErrorConstants.M040_errorCode,
						"Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
			}

			if (list.size() == 1) {
				transferDetail = list.get(0);
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(transferDetail);
					session.refresh(transferDetail);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				if (transferDetail != null) {
					return transferDetail;
				}
				else {
					throw new KSPException(ErrorConstants.M008_errorCode,
							"Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static MsgOrderTaxInfos getMsgOrderTaxInfos(String messageId, int orderNo) throws KSPException {
		MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<MsgOrderTaxInfos> query = session
			        .createQuery("select sc from MsgOrderTaxInfos as sc, Message as ms  where sc.msgIdOid=ms.objid and ms.messageId=:messageId and sc.msgSeqNo=:orderno ");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", new BigDecimal(orderNo));

			query.setMaxResults(1);
			List<MsgOrderTaxInfos> list = query.list();
			if (!list.isEmpty()) {
				msgOrderTaxInfos = list.get(0);
				if (msgOrderTaxInfos != null) {
					return msgOrderTaxInfos;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return msgOrderTaxInfos;
	}

	@MksService(serviceName = MksServiceEnum.TRANSFER_SET_MSGORDER_TAX_INFOS)
	public SP setMsgOrderTaxInfo(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();

		// gelir vergisi değişkenleri
		String purchasingDate = null;
		BigDecimal purchasingCost = null;
		BigDecimal taxRate = null;
		String sdrInvsTaxNo = null;

		String msgIdOid = "";
		BigDecimal messageSequenceNumber;

		try {

			session = HibernateUtil.getSession();

			if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_DATE))
				purchasingDate = spin.getAsString(TransferConstants.KT_PURCHASING_DATE);
			if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_COST))
				purchasingCost = new BigDecimal(spin.getAsString(TransferConstants.KT_PURCHASING_COST));
			if (spin.existsAndNotBlank(TransferConstants.KT_TAX_RATE))
				taxRate = new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE));
			if (spin.existsAndNotBlank(TransferConstants.KT_SENDER_INV_TAX_NO))
				sdrInvsTaxNo = spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO);

			msgIdOid = spin.getAsString("MSG_ID_OID");
			messageSequenceNumber = new BigDecimal(spin.getAsString("MSG_SEQ_NO"));

			if (purchasingCost != null || purchasingDate != null || sdrInvsTaxNo != null || taxRate != null) {
				if (purchasingCost != null)
					msgOrderTaxInfos.setPurchasingCost(purchasingCost);
				if (purchasingDate != null)
					if (!purchasingDate.equals(""))
						msgOrderTaxInfos.setPurchasingDate(purchasingDate);
				if (sdrInvsTaxNo != null)
					msgOrderTaxInfos.setSenderInvsTaxNo(sdrInvsTaxNo);
				if (taxRate != null)
					msgOrderTaxInfos.setTaxRate(taxRate);
				msgOrderTaxInfos.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgOrderTaxInfos.setMsgIdOid(msgIdOid);
				msgOrderTaxInfos.setMsgSeqNo(messageSequenceNumber);

				session.save(msgOrderTaxInfos);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>TRANSFER_GET_MSGORDER_TAX_INFOS <br>
	 * <b>Amac: </b>Verilen messageId ve orderNo'ya göre MsgOrderTaxInfo listesini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MSG_ID,MSG_SEQ_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>PURCHASING_COST,PURCHASING_DATE,TAX_RATE,SEND_INVS_TAX_NO
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TRANSFER_GET_MSGORDER_TAX_INFOS)
	public SP getMsgOrderTaxInfo(SP spin) throws KSPException {
		SP spout = new SP();
		String messageId = spin.getAsString("MSG_ID");
		int orderNo = Integer.parseInt(spin.getAsString("MSG_SEQ_NO"));

		if (messageId == null) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Message numarası boş....");
		}
		MsgOrderTaxInfos msgOrderTaxInfos;
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<MsgOrderTaxInfos> query = session
			        .createQuery("select sc from MsgOrderTaxInfos as sc, Message as ms  where sc.msgIdOid=ms.objid and ms.messageId=:messageId and sc.msgSeqNo=:orderno ");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", new BigDecimal(orderNo));

			query.setMaxResults(1);
			List<MsgOrderTaxInfos> list = query.list();
			if (!list.isEmpty()) {
				msgOrderTaxInfos = list.get(0);
				if (msgOrderTaxInfos != null) {
					if (msgOrderTaxInfos.getPurchasingCost() != null)
						spout.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
					if (msgOrderTaxInfos.getPurchasingDate() != null)
						spout.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
					if (msgOrderTaxInfos.getTaxRate() != null)
						spout.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
					if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
						spout.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {
		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
		spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);

		try {
			if (errorCode.equals(ErrorConstants._0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param receiverMemberCode
	 * @param receiverInvestorAccNo
	 * @param receiverTitle
	 * @param receiverInvestorRegRecordNumber
	 * @param receiverInvestorName
	 * @param receiverInvestorSurname
	 * @param throwException
	 * @return
	 * @throws KSPException
	 */
	public static String findMatchInvestorToMessage(String receiverMemberCode, String receiverInvestorAccNo, String receiverTitle,
			BigDecimal receiverInvestorRegRecordNumber,
			String receiverInvestorName, String receiverInvestorSurname, boolean throwException, boolean forF072) throws KSPException {
		String investorMatch = "0";

		MKKDateTime dogLastExecutionTime = new MKKDateTime(
				CacheUtil.getGeneralParamByKeyCode(TransferConstants.DIRECT_TRANS_LAST_EXECUTION_TIME).getKeyValue());

		// yatırımcı bilgilerini bulmak lazım..
		SP investorSP = new SP();
		SP investorSPout;
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		investorSP.put("MEMBER_ID", receiverMemberCode);
		investorSP.put("ACC_NO", receiverInvestorAccNo);
		investorSPout = ServiceExecuter.execute(investorSP);
		if (investorSP.isEmpty()) {
			investorMatch = "1";
		}
		for (int inv = 0; inv < investorSPout.getSize("LIST"); inv++) {
			if (investorMatch.equals("0")) {
				// Title bilgisi gelmiş mi?
				if ((receiverTitle != null) && !receiverTitle.equals("")) {
					// Title bilgisi tanımlı mı?
					if (!(investorSPout.get("LIST", inv, "TITLE") == null)) {
						if (receiverTitle.equals(investorSPout.getAsString("LIST", inv, "TITLE"))) {
							investorMatch = "2";
						}
					}
				}
				if (!(receiverInvestorRegRecordNumber.compareTo(new BigDecimal(
						-1)) == 0)) {
					if (!(investorSPout.get("LIST", inv, "REG_NO") == null)) {
						if (receiverInvestorRegRecordNumber.compareTo(new BigDecimal(investorSPout.getAsString("LIST", inv, "REG_NO"))) == 0) {
							investorMatch = "2";
						}
					}
				}
				if (((receiverInvestorName != null) && !receiverInvestorName.equals(""))
						&& ((receiverInvestorSurname != null) && !receiverInvestorSurname.equals(""))) {
					if (!(investorSPout.get("LIST", inv, "FIRST_NAME") == null || investorSPout.get("LIST", inv, "LAST_NAME") == null)) {
						if (receiverInvestorName.equals(investorSPout.getAsString("LIST", inv, "FIRST_NAME"))
								&& receiverInvestorSurname.equals(investorSPout.getAsString("LIST", inv, "LAST_NAME"))) {
							investorMatch = "2";
						}
					}
				}
			}
		} // for döngüsünün sonu
		if (throwException) {
			if (investorMatch.equals("0") || investorMatch.equals("1")) {
				if (forF072)
					throw new KSPException(ErrorConstants.F072_errorCode, " Alan  Yatırımcı Ad/Soyad/Ünvan veya MKK Sicil No bilgisi uyumlu olmalıdır.");
				else
					throw new KSPException(ErrorConstants.Y079_errorCode, " Hesaba tanımlı yatırımcılardan hiçbirinin kimliği tutmuyor.");
			}
		}
		else {
			if ((investorMatch.equals("0") || investorMatch.equals("1") || MKKDateTimeUtil.isBeforeTime(dogLastExecutionTime, new MKKDateTime(false)))
					&& !receiverInvestorAccNo.equals(KSPConstants.HESAP_UPAK_TEMERRUT)) {
				investorMatch = "Y079";
			}
		}

		return investorMatch;
	}

	/**
	 * Member bilgilerini almak için kullanılacak servis çağırılır.
	 * 
	 * @param memberCode
	 * @param accountNo
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO(String memberCode, String accountNo) throws KSPException {
		SP investorSP = new SP();
		SP investorSPout;
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		investorSP.put("MEMBER_ID", memberCode);
		investorSP.put("ACC_NO", accountNo);
		investorSPout = ServiceExecuter.execute(investorSP);
		if (investorSPout.isEmpty()) {
			throw new KSPException(ErrorConstants.Y080_errorCode,
					"Gönderen ve Alan alt hesap numaraları Yatırımcı blokaj alt hesabı ise gönderen yatırımcı hesap numarasına ait sicil numara(lar)sı alan yatırımcı hesap numasına ait sicil numara(lar)ı ile aynı olmalıdır.");
		}
		return investorSPout;
	}

	public static boolean isInvestorOfTwoAccountsDifferent(String firstMemberCode, String firstAccNo, String secondMemberCode, String secondAccNo)
			throws KSPException {

		SP firstInvestorSP = TransferUtil.call_ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO(firstMemberCode, firstAccNo);
		SP secondInvestorSP = TransferUtil.call_ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO(secondMemberCode, secondAccNo);
		if (!(firstInvestorSP.getSize("LIST") == secondInvestorSP.getSize("LIST"))) {
			return true;
		}

		for (int i = 0; i < firstInvestorSP.getSize("LIST"); i++) {
			if (!firstInvestorSP.get("LIST", i, "REG_NO").toString().equals(secondInvestorSP.get("LIST", i, "REG_NO").toString())) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Mesaj bilgilerini almak için kullanılacak service için kullanılır.
	 * 
	 * @param messageInfo
	 * @return
	 * @throws KSPException
	 */

	public static SP call_GET_MESSAGE(SP messageInfo) throws KSPException {
		SP messageSP = new SP();
		SP messageSPout;
		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);

		if (messageInfo.existsKey("MESSAGE_ID")) {
			messageSP.put("MESSAGE_ID", messageInfo.getAsString("MESSAGE_ID"));
		}
		else if (messageInfo.existsKey("MESSAGE_OID")) {
			messageSP.put("MESSAGE_OID", messageInfo.getAsString("MESSAGE_OID"));
		}
		messageSPout = ServiceExecuter.execute(messageSP);

		if (messageSPout.isEmpty()) {
			if (messageInfo.existsKey("MESSAGE_ID")) {
				throw new KSPException(ErrorConstants.M002_errorCode,
						messageInfo.getAsString("MESSAGE_ID") + " mesaj numarası ile tanımlı mesaj sistemde bulunamamıştır");
			}
			else {
				throw new KSPException(ErrorConstants.M002_errorCode, " İlgili mesaj sistemde bulunamamıştır");
			}
		}
		return messageSPout;
	}

	/**
	 * Talimat iptal işlemlerini çağırır.
	 * 
	 * @param instructionOid
	 * @param msgIdOid
	 * @param cancelType
	 * @throws KSPException
	 */
	public static void call_CANCEL_INSTRUCTION(String instructionOid, String msgIdOid, String cancelType) throws KSPException {
		SP instructionSP = new SP();
		instructionSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		instructionSP.put("MKK_INST_CANCEL_OID", instructionOid);
		instructionSP.put("MKK_INST_MSG_ID_OID", msgIdOid);
		instructionSP.put("MKK_INST_CANCEL_TYPE", cancelType);
		ServiceExecuter.execute(instructionSP);
	}

	public static String getSecClassCodeByIsin(String isin) throws KSPException {

		SP tmp = new SP();
		tmp.put("ISIN", isin);
		tmp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		tmp = ServiceExecuter.execute(tmp);
		return tmp.isEmpty() ? null : tmp.getAsString("SEC_CLASS_CODE");
	}

	public static boolean isTransReasonOdunc(String transReason) {
		return KSPConstants.TRANSFER_REASON_ODUNC.equals(transReason) || KSPConstants.TRANSFER_REASON_ODUNC_IADESI.equals(transReason);
	}

	/**
	 * Verilen talimat koduna karşılık oid'yi döner.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		SP instructionCodeOutSP;
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);

		instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);

		if (instructionCodeOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM258_errorCode, "instcode+ ile tanımlı talimat tipi tanımlı değil.");
		}
		return instructionCodeOutSP;
	}

	/**
	 * Althesap kodunu bulmak için kullanılan servis.
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);

		subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		}
		return subAccountOutSP;
	}

	/**
	 * Althesap Oid bulmak için kullanılan servis.
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountCodeOid(String subAccountCode) throws KSPException {
		SP spOut = call_GET_SUBACCOUNT_SERVICE_BY_CODE(subAccountCode);
		return spOut.getAsString("subAccOid");
	}

	/**
	 * Althesap kodunu oid ile bulmak için kulanılan servis.
	 * 
	 * @param subAccountOid
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_OID(String subAccountOid) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccountSP.put("subAccOid", subAccountOid);

		subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM44_errorCode, "Alt hesap türü tanımlı değil.");
		}
		return subAccountOutSP;
	}

	/**
	 * Talimatların mesajoid ve sıra no ile bulunduğu servisi çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @return
	 * @throws KSPException
	 */
	public static SP call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(String msgOid, String msgSeqNo) throws KSPException {
		SP instructionSP = new SP();
		SP instructionOutSP;
		instructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
		instructionSP.put("MKK_INST_MSG_OID", msgOid);
		instructionSP.put("MKK_INST_SEQ_NO", msgSeqNo);

		instructionOutSP = ServiceExecuter.execute(instructionSP);

		if (instructionOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM258_errorCode, "Talimat bulunamadı.");
		}
		return instructionOutSP;
	}

	/**
	 * Ektanımı oid bulan servisi çağırır.
	 * 
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(String addDefCodeOid) throws KSPException {
		SP senderMemberSP = new SP();
		SP secAddDefOutSP;
		senderMemberSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		senderMemberSP.put("ADD_DEF_OID", addDefCodeOid);

		secAddDefOutSP = ServiceExecuter.execute(senderMemberSP);

		if (secAddDefOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım tanımlı değil.");
		}
		return secAddDefOutSP;
	}

	/**
	 * Fiyat bilgilerini almak için kullanılır.
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	private static final BigDecimal call_SECURITIES_GET_PRICE(String isinMicOid) throws KSPException {
		SP securitySP = new SP();
		SP securityOutSP;
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_PRICE);
		securitySP.put("ISIN_MIC_OID", isinMicOid);

		securityOutSP = ServiceExecuter.execute(securitySP);

		if (securityOutSP.isEmpty()) {
			return new BigDecimal(0);
		}
		return new BigDecimal(securityOutSP.getAsString("SECURITY_PRICE"));
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static SecTransEntry getTransferInformation(String messageId, String orderNo) throws KSPException {
		SecTransEntry transferDetail;
		if (messageId == null) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Message numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<SecTransEntry> query = session.createQuery("select sc from SecTransEntry as sc, Message as ms where sc.msgIdOid=ms.objid and ms.messageId=:messageId and sc.msgSeqNo=:orderno ");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", new BigDecimal(orderNo));
			query.setMaxResults(1);
			List<SecTransEntry> it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.M008_errorCode,
						"Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
			}
			if (it.size() == 1) {
				transferDetail = it.get(0);
				if (!(transferDetail == null)) {
					return transferDetail;
				}
				else {
					throw new KSPException(ErrorConstants.M008_errorCode,
							"Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param secTransEntryOid
	 * @return SecTransEntry
	 * @throws CSException
	 */
	public static SecTransEntry getTransferInformation(String secTransEntryOid) throws KSPException {
		SecTransEntry transferDetail;
		Iterator it = null;
		if (secTransEntryOid == null) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Message numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc from SecTransEntry as sc " + "where sc.objid=:secTransEntryOid ");
			query.setParameter("secTransEntryOid", secTransEntryOid);
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.KT47_errorCode, "emrin sistemde kaydı bulunamadı");
			}
			while (it.hasNext()) {
				transferDetail = (SecTransEntry) it.next();
				if (!(transferDetail == null)) {
					return transferDetail;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	/**
	 * Transfer nedeninin öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param transferReasonType
	 * @return String
	 */
	public static String getTransferReasonDescription(String transferReasonType) {
		if (transferReasonType.equals(KSPConstants.TRANSFER_REASON_DEVIR)) {
			return "Devir";
		}
		else {
			if (transferReasonType.equals(KSPConstants.TRANSFER_REASON_HIBE)) {
				return "Hibe";
			}
			else {
				if (transferReasonType.equals(KSPConstants.TRANSFER_REASON_HALKA_ARZ)) {
					return "Halka Arz";
				}
				else {
					if (transferReasonType.equals(KSPConstants.TRANSFER_REASON_OUT_OF_STOCK_EXCHANGE_TRADE)) {
						return "Borsa Dışı Lot Altı Alım/Satım";
					}
				}
			}
		}
		return null;
	}

	/**
	 * Transfer tipinin öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param transferReasonType
	 * @return String
	 */
	public static String getTransferTypeDescription(String transferType) {
		if (transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
			return "Doğrudan";
		}
		else {
			if (transferType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
				return "Karşı Üye Onaylı";
			}
			else if (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX)) {
				return "Karma";
			}
		}

		return null;
	}

	/**
	 * Transfer blokaj nedeninin öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param transferReasonType
	 * @return String
	 */
	public static String getTransferBlockageDescription(String transferBlockageType) {
		if (transferBlockageType.equals("1")) {
			return "Transfer Tarihinde";
		}
		else {
			if (transferBlockageType.equals("2")) {
				return "Valör Tarihi-Geçerlilik Tarihi";
			}
			else {
				if (transferBlockageType.equals("3")) {
					return "Valör Tarihinden Sonra";
				}
			}
		}
		return null;
	}

	/**
	 * Transfer tipinin uygun olup olmadığının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param transferType
	 * @return String
	 */
	private static boolean isTransferTypeValid(String transferType) {
		// Gelen transfer tipinin tanımlı transfer tiplerinden biri olup
		// olmadığının kontrolü
		if (!((transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)) || (transferType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED))
		        || (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX)))) {
			return false;
		}
		return true;
	}

	/**
	 * İki kurum arasında ilgili günde tüm hisselerden ilk onay, onay, kabul onay statüsünde olan emir toplam (TL) bilgisinin öğrenilmesinde kullanılacak
	 * 
	 * @param sdrMemberOid
	 * @param rcvMemberOid
	 * @return
	 * @throws KSPException
	 */
	private static BigDecimal getTodayDirectSecurityTransferAmount(String sdrMemberOid, String rcvMemberOid) throws KSPException {
		Session session = null;
		BigDecimal transferAmount = new BigDecimal(0);
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ste from SecTransEntry ste where ste.sdrMbrIdOid=:sdrMemberOid and ste.rcvMbrIdOid=:rcvMemberOid and ste.secTransOpType=:opType and ( ste.opStat=:firstAccept or ste.opStat=:Accept or ste.opStat=:Confirm or ste.opStat=:firstRefuse ) and ste.transDate=:today");
			query.setParameter("sdrMemberOid", sdrMemberOid);
			query.setParameter("rcvMemberOid", rcvMemberOid);
			query.setParameter("opType", KSPConstants.TRANSFER_TYPE_DIRECT);
			query.setParameter("today", new java.util.Date());
			query.setParameter("firstAccept", KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
			query.setParameter("Accept", KSPConstants.ORDER_STATUE_COMPLETED);
			query.setParameter("Confirm", KSPConstants.ORDER_STATUE_CONFIRM);
			query.setParameter("firstRefuse", KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			it = query.iterate();
			while (it.hasNext()) {
				SecTransEntry transferOrder = (SecTransEntry) it.next();
				SP balanceIn = new SP();
				SP balanceOut;
				balanceIn.put("ISIN_MIC_OID", transferOrder.getIsinMicOid());
				balanceIn.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_PRICE);

				balanceOut = ServiceExecuter.execute(balanceIn);

				if (balanceOut.isEmpty()) {
					transferAmount = transferAmount.add(transferOrder.getTransAmount().multiply(new BigDecimal("0")));
				}
				else {
					transferAmount = transferAmount
							.add(transferOrder.getTransAmount().multiply(new BigDecimal(balanceOut.getAsString("SECURITY_PRICE"))));
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return transferAmount;
	}

	/**
	 * Yatırımcı Bilgileri kontrol edilir.
	 * 
	 * @param receiverTitle
	 * @param receiverInvestorRegRecordNumber
	 * @param receiverInvestorName
	 * @param receiverInvestorSurname
	 * @return
	 * @throws KSPException
	 */
	public static boolean isInvestorInfoEmpty(String receiverTitle, BigDecimal receiverInvestorRegRecordNumber, String receiverInvestorName,
			String receiverInvestorSurname) throws KSPException {
		boolean isEmpty = true;
		// Title bilgisi gelmiş mi?
		if (!(receiverTitle == null)) {
			if (receiverTitle.equals("")) {
				isEmpty = true;
			}
			else {
				isEmpty = false;
			}
		}
		if (isEmpty) {
			if ((receiverInvestorRegRecordNumber.compareTo(new BigDecimal(-1)) == 0)) {
				isEmpty = true;
			}
			else {
				isEmpty = false;
			}
		}
		if (isEmpty) {
			if (!(receiverInvestorName == null || receiverInvestorSurname == null)) {
				if (receiverInvestorName.equals("") || receiverInvestorSurname.equals("")) {
					isEmpty = true;
				}
				else {
					isEmpty = false;
				}
			}
			else {
				isEmpty = true;
			}
		}
		return isEmpty;
	}
	/**
	 * Doğrudan transferin en azından bir yatırımcı tarafından kabul edilip edilmediği bilgisini döndürecek
	 * 
	 * @param memberOid
	 * @param forMemberOid
	 * @return
	 * @throws KSPException
	 */
	public static boolean isDirectTransferAcceptableAtLeastOneInvestorWhenDirectTransferNotAcceptableByMember(String memberOid, String forMemberOid)
			throws KSPException {
		Session session = null;
		boolean answer = false;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			Query qtLoc = session.createQuery("select dirExcp from DirectTransException as dirExcp, Member as memBy , Member as memFor " +
					"where dirExcp.memberByMbrIdOid = memBy.objid and dirExcp.memberByForMbrIdOid = memFor.objid " +
					"and memBy.mbrId=:memberOid and memFor.mbrId=:forMemberOid");
			qtLoc.setParameter("memberOid", memberOid);
			qtLoc.setParameter("forMemberOid", forMemberOid);
			it = qtLoc.iterate();
			DirectTransException dirExcp;
			while (it.hasNext() && !answer) {
				dirExcp = (DirectTransException) it.next();
				HibernateUtil.closeIterator(it);
				if (dirExcp.getDirectTransAccpt().equals(KSPConstants.OTO_TRANSFER) == true)
					answer = true;
				else
					answer = false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return answer;
	}

	/**
	 * Transfer tipinin karşı üye tarafından kabul edilip edilmediğini kabul edilmiyorsa notAccept gönderiyor kabul ediliyorsa kabul yöntemini gönderirir.
	 */
	public static String isTransferTypeAcceptableByReceivingMember(String transferType, String senderMember, String receiverMember,
			String receiverAccNo) throws KSPException {
		String acceptedMethod = "notAccept";
		Session session = null;
		DirectTransException dirExcp = null;
		try {
			if (senderMember.equals("")) {
				throw new KSPException("Gönderen Üye tanımlı değil...");
			}
			if (receiverMember.equals("")) {
				throw new KSPException("Alan Üye tanımlı değil...");
			}
			if (!TransferUtil.isTransferTypeValid(transferType)) {
				throw new KSPException("Transfer Tipi tanımlı değil");
			}
			MKKDateTime today = new MKKDateTime(true);
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
					"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
					"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap," +
					"Member as mbr1, Member as mbr2 " +
					"where sap.memberByForMbrIdOid = mbr2.objid and sap.memberByMbrIdOid = mbr1.objid " +
					"and mbr1.mbrId=:nameDef and mbr2.mbrId =:nameFor " +
					"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
			query.setParameter("nameDef", receiverMember);
			query.setParameter("nameFor", senderMember);
			query.setParameter("today", today.toString());
			query.setMaxResults(1);
			List list = query.list();

			if (receiverAccNo != null) {
				Query<?> queryDirExcp = session.createQuery("select dirExcp from DirectTransException as dirExcp, " +
						"Member as memBy , Member as memFor " +
						"where dirExcp.memberByMbrIdOid = memBy.objid " +
						"and dirExcp.memberByForMbrIdOid = memFor.objid " +
						"and memBy.mbrId=:memberOid and memFor.mbrId=:forMemberOid " +
						"and dirExcp.account=:receiverAccNo");
				queryDirExcp.setParameter("memberOid", receiverMember);
				queryDirExcp.setParameter("forMemberOid", senderMember);
				queryDirExcp.setParameter("receiverAccNo", receiverAccNo);
				Iterator it = queryDirExcp.iterate();
				if (it.hasNext())
					dirExcp = (DirectTransException) it.next();
			}

			if (list.size() == 1) {
				SecAcceptancePolicy tranPolicy = (SecAcceptancePolicy) list.get(0);
				// Yapılacak transfer Direkt transfer tipindeyse
				if (transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
					// Direkt transfer üye tarafından kabul ediliyor mu ?

					if ((tranPolicy.getDirectSecTrans().equalsIgnoreCase(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE) && dirExcp == null) ||
							tranPolicy.getDirectSecTrans().equalsIgnoreCase(KSPConstants.TRANSFER_NOT_ACCEPTED) && dirExcp != null) {
						// Direkt transferi kabul etme yöntemi
						if (tranPolicy.getDirectApproval().equalsIgnoreCase(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH)) {
							// sadece hesap kontrolü yeterli
							acceptedMethod = KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH;
						}
						else {
							// hesap + ad soyad sicil kontrolü gerekli
							acceptedMethod = KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED;
						}
					}
				}
				// Yapılacak transfer Karşı Üye Onaylı transfer tipindeyse
				if (transferType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
					// Karşı Üye Onaylı transfer üye tarafından kabul ediliyor
					// mu ?
					if (tranPolicy.getCaTransAccpt().equals(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE)) {
						// Karşı Üye Onaylı transferi kabul etme yöntemi
						if (tranPolicy.getKuoBorcKabul()
								.equalsIgnoreCase(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED)) {
							// sadece hesap kontrolü yeterli
							acceptedMethod = KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED;
						}
						else {
							// hesap + ad soyad sicil kontrolü gerekligedız
							acceptedMethod = KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH;
						}
					}
				}
				// Yapılacak transfer Karma transfer tipindeyse
				if (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX)) {
					// Karma transfer üye tarafından kabul ediliyor mu ?
					if (tranPolicy.getMixTransAccpt().equalsIgnoreCase(KSPConstants.mixTransApp)) {
						acceptedMethod = KSPConstants.mixTransApp;
					}
				}

				// İlgili işlem tipi, Alıcı Üye tarafından kabul edilmiş
				// olmalıdır. Hata Kodu “TM56”
				if (acceptedMethod.equals("notAccept")) {
					if (transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)
							&& tranPolicy.getDirectSecTrans().equals(KSPConstants.TRANSFER_NOT_ACCEPTED) && dirExcp == null)
						throw new KSPException(ErrorConstants.TM56_errorCode, "");
					else if (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX)
							&& tranPolicy.getMixTransAccpt().equals(KSPConstants.MIX_TRANSFER_ACCEPTANCE) && dirExcp != null)
						throw new KSPException(ErrorConstants.KT07_errorCode, "");
					else if (transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)
							&& tranPolicy.getDirectSecTrans().equals(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE) && dirExcp != null)
						throw new KSPException(ErrorConstants.KT28_errorCode, "");
					else if (transferType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
							&& tranPolicy.getCaTransAccpt().equals(KSPConstants.TRANSFER_NOT_ACCEPTED))
						throw new KSPException(ErrorConstants.KT49_errorCode, " ");
				}
			}
			if (acceptedMethod.equals("notAccept")) {
				if (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX))
					throw new KSPException(ErrorConstants.KT07_errorCode, "");
				else
					throw new KSPException(ErrorConstants.KT28_errorCode, " İlgili işlem tipi, Alıcı Üye tarafından kabul edilmiyor.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return acceptedMethod;
	}

	/**
	 * Yetki kontrolünü çağıran servis.
	 * 
	 * @param orderSP
	 * @throws KSPException
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		SP message = new SP();
		SP spout;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			spout = ServiceExecuter.execute(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgPurpose);
			privilage.put("MBR_ID", mbrId);

			call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Kıymet transferini EKRANLARDAN onaylamada kullanılır.
	 * 
	 * @param spout
	 * @param orderIndex
	 * @param relatedMessageId
	 * @param relatedOrderNo
	 * @param description
	 * @param serviceName
	 * @param orderResult
	 * @param checkFlag
	 * @throws KSPException
	 */
	public static void call_SERVICE_KT(SP spout, int orderIndex, String relatedMessageId, String relatedOrderNo, String description,
			MksServiceEnum serviceName, SP orderResult, String checkFlag, String recoveryFlag) throws KSPException {
		SP orderSP = new SP();
		try {
			orderSP.putAll(spout);

			orderSP.put(TransferConstants.KT_RELATED_MESSAGE_ID, relatedMessageId);
			orderSP.put("ORDER_NO", relatedOrderNo);
			orderSP.put("ORDER_INDEX", orderIndex);
			orderSP.put("DESCRIPTION", description);
			orderSP.put(TransferConstants.CHECK_FLAG, checkFlag);

			orderSP.setServiceName(serviceName);

			// sadece onay işlemi yapılıyorsa emirler ayrı transactionlarda
			// işlenecek
			// giriş aşamasından gelen emirler için aynı transaction
			// kullanılacak
			if (recoveryFlag.equals(TransferConstants.KT_IN_NEW_TX))
				ServiceExecuter.executeInNewTx(orderSP);
			else if (recoveryFlag.equals(TransferConstants.KT_IN_EXISTING_TX))
				ServiceExecuter.execute(orderSP);

			// ekrana bilgi göndermek için
			orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
			orderResult.put("LIST", orderIndex, "MESSAGE_ID", relatedMessageId);
			orderResult.put("LIST", orderIndex, "ORDER_NO", relatedOrderNo);
			orderResult.put("LIST", orderIndex, "ERROR_DETAILS", KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
			orderResult.put("LIST", orderIndex, "MESSAGE_ID", relatedMessageId);
			orderResult.put("LIST", orderIndex, "ORDER_NO", relatedOrderNo);
			orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());

			throw e;
		}
	}

	/**
	 * <b>Servis adi: </b>KT_GET_MEMBER_TRANSFER_POLICY <br>
	 * <b>Amac: </b>Ekran tarafından gönderen yatırımcı hesap numarası focus kaybettikten sonra çağrılan service Member transfer policy hakkında bilgileri döndürüyor. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SENDER_MEMBER,RECEIVER_MEMBER, <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ISIM_GORUNTULENSIN_MI
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_GET_MEMBER_TRANSFER_POLICY)
	public SP getMemberTransferPolicy(SP spin) throws KSPException {
		SP spOut = new SP();
		String senderMember = null;
		String receiverMember = null;
		Session session = null;

		try {
			spOut.put("ISIM_GORUNTULENSIN_MI", "0");
			if (spin.existsKey("SENDER_MEMBER") && spin.existsKey("RECEIVER_MEMBER")) {
				senderMember = spin.get("SENDER_MEMBER").toString();
				receiverMember = spin.get("RECEIVER_MEMBER").toString();

				// Eğer iki üye birbirinden farklı ise...
				if (!senderMember.equals(receiverMember)) {
					MKKDateTime today = new MKKDateTime(true);
					session = HibernateUtil.getSession();

					Query<?> query = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
							"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
							"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap," +
							"Member as mbr1, Member as mbr2 " +
							"where sap.memberByForMbrIdOid = mbr2.objid and sap.memberByMbrIdOid = mbr1.objid " +
							"and mbr1.mbrId=:receiverMember and mbr2.mbrId =:senderMember " +
							"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
					query.setParameter("receiverMember", receiverMember);
					query.setParameter("senderMember", senderMember);
					query.setParameter("today", today.toString());

					query.setMaxResults(1);

					List it = query.list();
					// Sorgulamadan sonuç gelmediyse
					// Kıymet alacak üye gönderen üye için politika tanımı
					// yapmadıysa..
					if (it.size() == 1) {
						SecAcceptancePolicy tranPolicy = (SecAcceptancePolicy) it.get(0);
						if (tranPolicy.getInvVisible().equals(KSPConstants.transferPolicyInvestorVisible)) {
							spOut.put("ISIM_GORUNTULENSIN_MI", "1");
						}
					}
				}
				else {
					spOut.put("ISIM_GORUNTULENSIN_MI", "1");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Kullanıcı Kodu, Gönderen ve Alan üye için Kullanıcının transfer yetkisi olup olmadığı bilgisini döner.
	 * 
	 * @param userCode
	 * @param sdrMemberIdOid
	 * @param rcvMemberIdOid
	 * @return boolean
	 * @throws Exception
	 */
	public static boolean isUserAuthorizedForThisVirman(String userCode, String sdrMemberIdOid, String rcvMemberIdOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", userCode);
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);

			Query<?> query = session.createQuery("select 1 from InstructionAuth as auth where " + " auth.mbrUserCodeOid =:mbrUsercode  and"
					+ " auth.sdrMemberIdOid =:sdrMemberIdOid and " + "  auth.rcvMemberIdOid =:rcvMemberIdOid");

			query.setParameter("mbrUsercode", senderUserSP.getAsString("USER_OID"));
			query.setParameter("sdrMemberIdOid", sdrMemberIdOid);
			query.setParameter("rcvMemberIdOid", rcvMemberIdOid);

			List list = query.list();

			if (list.size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * Kullanıcı Kodu, Gönderen ve Alan Üye için INSTRUCTION_AUTH listesinden varsa ilgili kaydı getirir.
	 * 
	 * @param userCode
	 * @param sdrMemberIdOid
	 * @param rcvMemberIdOid
	 * @return InstructionAuth
	 * @throws Exception
	 */
	public static InstructionAuth getInstructionAuth(String userCode, String sdrMemberIdOid, String rcvMemberIdOid) throws Exception {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", userCode);
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);

			Query<?> query = session.createQuery("select auth from InstructionAuth as auth where auth.mbrUserCodeOid =:mbrUsercode and"
					+ " auth.sdrMemberIdOid =:sdrMemberIdOid and auth.rcvMemberIdOid =:rcvMemberIdOid");

			query.setParameter("mbrUsercode", senderUserSP.getAsString("USER_OID"));
			query.setParameter("sdrMemberIdOid", sdrMemberIdOid);
			query.setParameter("rcvMemberIdOid", rcvMemberIdOid);

			List list = query.list();

			if (list.size() > 0) {
				return (InstructionAuth) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Verilen Kullanıcı Kodunun INSTRUCTION_AUTH tablosundaki kayıtlarını döner.
	 * 
	 * @param userCode
	 * @return List
	 * @throws Exception
	 */
	public static List getInstructionAuths(String userCode, String senderMbr) throws Exception {

		Session session = null;
		List authList = null;
		try {
			session = HibernateUtil.getSession();
			SP senderUserSP = new SP();
			String sdrMbrOid = "";
			senderUserSP.put("USER_CODE", userCode);
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);
			if (!senderUserSP.existsKey("USER_OID"))
				throw new KSPException(ErrorConstants.MY17_errorCode, "kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmalıdır.");

			if (!senderMbr.equals("")) {
				SP sdrMbrSP = new SP();
				sdrMbrSP.put("MEMBER_ID", senderMbr);
				sdrMbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				sdrMbrSP = ServiceExecuter.execute(sdrMbrSP);
				if (!sdrMbrSP.existsKey("MBR_OID"))
					throw new KSPException(ErrorConstants.MY17_errorCode, "kullanıcı kodu,gönderen alan üye bazında sistemde kayıt olmalıdır.");

				sdrMbrOid = sdrMbrSP.getAsString("MBR_OID");
			}

			Query<?> query = session.createQuery("select auth from InstructionAuth as auth ," +
					"Member as mbrSnd , Member as mbrRcv " +
					"where auth.mbrUserCodeOid =:mbrUsercode " +
					"and auth.sdrMemberIdOid=mbrSnd.objid " +
					"and auth.rcvMemberIdOid=mbrRcv.objid " +
					"and auth.sdrMemberIdOid like :sdrMbrOid ");

			query.setParameter("mbrUsercode", senderUserSP.getAsString("USER_OID"));
			query.setParameter("sdrMbrOid", sdrMbrOid + "%");
			authList = query.list();
			return authList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return authList;
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static SP call_ACCOUNT_GET_MEMBER(String memberId, String memberIdOid) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(memberId))
		memberSP.put("MEMBER_ID", memberId);
		if (StringUtils.isNotEmpty(memberIdOid))
			memberSP.put("OID", memberIdOid);
		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * <b>Servis adi: </b>TRANSFER_GET_SECTRANSENTRIES_BY_ACCOID <br>
	 * <b>Amac: </b>hesap noya göre sectransentries listesini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ACCOUNT_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TRANSFER_GET_SECTRANSENTRIES_BY_ACCOID)
	public SP getSecTransEntriesByAccNo(SP spin) throws KSPException {
		SP spout = new SP();
		String accOid = spin.getAsString("ACCOUNT_OID");

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "select sc from SecTransEntry as sc where sc.sdrInvAccNoOid=:accOid and rownum=1 ";
			Query<?> query = session.createQuery(sql);

			query.setParameter("accOid", accOid);
			List list = query.list();
			if (!list.isEmpty())
				spout.put("EXIST", true);
			else {
				sql = "select sc from SecTransEntry as sc where sc.rcvInvAccNoOid=:accOid and rownum=1 ";

				query = session.createQuery(sql);

				query.setParameter("accOid", accOid);
				list = query.list();
				if (!list.isEmpty())
					spout.put("EXIST", true);
				else
					spout.put("EXIST", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>TRANSFER_FIND_PUBLIC_OFFERING_AUTH_FOR_TRANSFER <br>
	 * <b>Amac: </b>transfer için halka arz yetkisi bulmak <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>OP_DATE,MBR_ID_OID,AUTHORIZATION_TYPE,EXPLANATION
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TRANSFER_FIND_PUBLIC_OFFERING_AUTH_FOR_TRANSFER)
	public SP findPublicOfferingAuthForTransfer(SP inSp) throws KSPException {
		Session session = null;
		SP sdrMbrSp = new SP();
		SP rcvMbrSp = new SP();

		SP outSp = new SP();
		boolean exist = false;
		try {

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct sec.sdrMbrIdOid, sec.rcvMbrIdOid from SecTransEntry sec " +
					"where sec.valorDate = to_date(:valorDate,'YYYYMMDD') and sec.transReason=:transReason and " +
					"sec.opStat=:opStat  ");
			query.setParameter("valorDate", MKKDateTimeUtil.addDays(-1).toString());
			query.setParameter("transReason", "4");
			query.setParameter("opStat", "KO");

			List list = query.list();
			if (!list.isEmpty()) {
				int sdrIndex = 0;
				int rcvIndex = 0;
				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					sdrMbrSp.put("MBR_ID_OID_LIST", sdrIndex, "MBR_ID_OID", row[0].toString());
					sdrMbrSp.put("MBR_ID_OID_LIST", sdrIndex++, "DIRECT", "SENDER");
					for (int j = 0; j < sdrIndex; j++) {
						if (sdrMbrSp.getAsString("MBR_ID_OID_LIST", j, "MBR_ID_OID").equals(row[1].toString()))
							exist = true;
					}
					if (!exist) {
						rcvMbrSp.put("MBR_ID_OID_LIST", rcvIndex, "MBR_ID_OID", row[1].toString());
						rcvMbrSp.put("MBR_ID_OID_LIST", rcvIndex++, "DIRECT", "RECEIVER");
					}
					exist = false;
				}
				rcvMbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_PUB_OFFER_AUTH);
				ServiceExecuter.execute(rcvMbrSp);

				sdrMbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_PUB_OFFER_AUTH);
				sdrMbrSp = ServiceExecuter.execute(sdrMbrSp);

				int index = 0;
				for (int i = 0; i < sdrMbrSp.getSize("MBR_MIC_DEF_LIST"); i++) {
					query = session.createQuery("select mbr.objid, mbr.mbrId, i.isin " +
							"from SecTransEntry sec, Member mbr, Isin i, Mic m, IsinsMic im  " +
							"where sec.rcvMbrIdOid=mbr.objid " +
							"and im.objid = sec.isinMicOid " +
							"and im.mic.objid = m.objid " +
							"and im.isin.objid = i.objid " +
							"and sec.sdrMbrIdOid=:sdrMbrIdOid " +
							"and sec.valorDate = to_date(:valorDate,'YYYYMMDD') " +
							"and sec.transReason=:transReason and " +
							"sec.opStat=:opStat  " +
							" and mbr.memberClass.mbrClassCode <> :mbrClassCode ");

					query.setMaxResults(1);
					query.setParameter("sdrMbrIdOid", sdrMbrSp.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"));
					query.setParameter("valorDate", MKKDateTimeUtil.addDays(-1).toString());
					query.setParameter("transReason", "4");
					query.setParameter("opStat", "KO");
					query.setParameter("mbrClassCode", KSPConstants.mbrClass_Ihrac);

					list = query.list();
					if (list.size() != 0) {
						Object[] row = (Object[]) list.get(0);

						outSp.put("TABLE", index, "OP_DATE", MKKDateTimeUtil.addDays(-1).toString());
						outSp.put("TABLE", index, "MBR_ID_OID", sdrMbrSp.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"));
						outSp.put("TABLE", index, "AUTHORIZATION_TYPE", "PUBLIC_OFFERING_AUTH");
						outSp.put("TABLE", index++, "EXPLANATION", "KT/" + row[1].toString() + "/" + row[2].toString());
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * calss ACCOUNT_VALIDATE_ACCOUNT service OR46 Hesap Geçerlilik kontrolu.
	 * 
	 * @throws KSPException
	 */
	public static SP validateAccount(String memberId, String accNo, String micCode, String userType, String msgType, String msgFunction,
			String senderOrReceiver, MKKDateTime date) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put("MEMBER_ID", memberId);
		accountSP.put("ACC_NO", accNo);
		accountSP.put("MIC_CODE", micCode);
		accountSP.put("USER_TYPE", userType);
		accountSP.put("MSG_TYPE", msgType);
		accountSP.put("MSG_FUNCTION", msgFunction);
		accountSP.put("SEND_OR_RECEIVE", senderOrReceiver);
		if (null != date)
			accountSP.put("DATE", date.toString());

		return ServiceExecuter.execute(accountSP);

	}

	public static boolean hasAutomaticTransfer(String memberOid, String forMemberOid) throws KSPException {
		return ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.AS_HAS_AUTOMATIC_TRANSFER)
				.put("memberOid", memberOid).put("forMemberOid", forMemberOid)).get("EXISTS").toBoolean();
	}

	// Instruction ID generator
	public static String getTalimatID() throws KSPException {
		try {
			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			return talimatId;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP senderMemberSP = new SP();
		SP secAddDefOutSP;
		senderMemberSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		senderMemberSP.put("ADD_DEF_CODE", addDefCode);

		secAddDefOutSP = ServiceExecuter.execute(senderMemberSP);

		if (secAddDefOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
		}
		return secAddDefOutSP.getAsString("ADD_DEF_OID");
	}

	public static SP getIsinMicOid(String isin, String mic) throws KSPException {
		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tmp.put("ISIN", isin);
		SP spOut = new SP();

		if (mic == null || "".equals(mic)) {
			tmp = ServiceExecuter.execute(tmp);
			if (!tmp.isEmpty()) {
				spOut.put("ISIN_MIC_OID", tmp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
				spOut.put("MIC", tmp.getAsString("ISIN_MIC", 0, "MIC"));
				return spOut;
			}
		}
		else {
			tmp.put("MIC", mic);
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp;
		}
		return spOut;
	}

	public static String getDefinedUserCode(String userCodeOid) throws KSPException {
		SP userSP = new SP();
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP.put("USER_OID", userCodeOid);
		userSP = ServiceExecuter.execute(userSP);
		if (!userSP.existsKey("USER_OID")) {
			throw new KSPException(ErrorConstants.TM162_errorCode, "Kullanıcı kodu tanımlı olmalıdır.");
		}
		return userSP.getAsString("USERCODE");
	}

	public static SP call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(String msgFunc) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spTemp.put("MSG_FUNC_CODE", msgFunc);
		return ServiceExecuter.execute(spTemp);
	}

	@MksService(serviceName = MksServiceEnum.CONTROL_ACCOUNT_REGISTRY_NO)
	public SP controlInvestorRegNo(SP spIn) throws KSPException {
		SP spOut = new SP();

		if (!spIn.existsKey("SDR_MBR_ID")) { // mbrid yoksa mbr_id_oid olmalı
			SP senderMemberSP = new SP();
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderMemberSP.put("OID", spIn.getAsString("SDR_MBR_ID_OID"));
			senderMemberSP = ServiceExecuter.execute(senderMemberSP);
			spIn.put("SDR_MBR_ID", senderMemberSP.getAsString("MBR_ID"));
		}

		if (!spIn.existsKey("RCV_MBR_ID")) { // mbrid yoksa mbr_id_oid olmalı
			SP receiverMemberSP = new SP();
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			receiverMemberSP.put("OID", spIn.getAsString("RCV_MBR_ID_OID"));
			receiverMemberSP = ServiceExecuter.execute(receiverMemberSP);
			spIn.put("RCV_MBR_ID", receiverMemberSP.getAsString("MBR_ID"));
		}

		if (!spIn.existsKey("SDR_MBR_ACC_NO")) { // acc_no yoksa acc_no_oid
													// olmalı
			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccountSP.put("OID", spIn.getAsString("SDR_INV_ACC_NO_OID"));
			senderAccountSP = ServiceExecuter.execute(senderAccountSP);
			spIn.put("SDR_MBR_ACC_NO", senderAccountSP.getAsString("ACC_NO"));
		}

		if (!spIn.existsKey("RCV_MBR_ACC_NO")) {
			SP receiverAccountSP = new SP();
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			receiverAccountSP.put("OID", spIn.getAsString("RCV_INV_ACC_NO_OID"));
			receiverAccountSP = ServiceExecuter.execute(receiverAccountSP);
			spIn.put("RCV_MBR_ACC_NO", receiverAccountSP.getAsString("ACC_NO"));
		}

		// Gönderen yatırımcı(lar) bilgileri
		SP senderInvestorSP = new SP();
		senderInvestorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		senderInvestorSP.put("MEMBER_ID", spIn.getAsString("SDR_MBR_ID"));
		senderInvestorSP.put("ACC_NO", spIn.getAsString("SDR_MBR_ACC_NO"));
		senderInvestorSP = ServiceExecuter.execute(senderInvestorSP);

		// Alan yatırımcı(lar) bilgileri
		SP receiverInvestorSP = new SP();
		receiverInvestorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		receiverInvestorSP.put("MEMBER_ID", spIn.getAsString("RCV_MBR_ID"));
		receiverInvestorSP.put("ACC_NO", spIn.getAsString("RCV_MBR_ACC_NO"));
		receiverInvestorSP = ServiceExecuter.execute(receiverInvestorSP);

		for (int i1 = 0; i1 < senderInvestorSP.getSize("LIST"); i1++) {
			for (int j = 0; j < receiverInvestorSP.getSize("LIST"); j++) {
				if (senderInvestorSP.get("LIST", i1, "REG_NO").toString().equals(receiverInvestorSP.get("LIST", j, "REG_NO").toString())) {
					spOut.put("IS_REG_NO_MATCHED", "true");
					return spOut;
				}
			}
		}

		spOut.put("IS_REG_NO_MATCHED", "false");
		return spOut;
	}

	public static SP call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(String csdAccIdOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		spAcc.put("ACC_OID", csdAccIdOid);
		return ServiceExecuter.execute(spAcc);
	}

	public static SP call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(String isinMicOid) throws KSPException {
		SP spIsinMic = new SP();
		spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		spIsinMic.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIsinMic);
	}

	public static void cancelInstructionsRelatedSecTransEntries(String relatedMessageId, int relatedOrderRowNo) throws KSPException {
		// ilgili talimatların bulunup iptal edilmesi gerekiyor.....
		// ilgili order bilgileri alınıyor....
		SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo);
		SecTransEntry relatedSecTransEntry;
		SP relatedInstructionSP;

		if (cancelledOrder.getOrderType().toString().equals(KSPConstants.ORDER_TYPE_CANCEL)) {
			relatedSecTransEntry = TransferUtil.getTransferInformation(cancelledOrder.getRelatedSecTransEntry());

			// İlgili talimatlar bulunuyor
			relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedSecTransEntry.getMsgIdOid(),
					relatedSecTransEntry.getMsgSeqNo().toString());
		}
		else {
			relatedSecTransEntry = cancelledOrder;
			// İlgili talimatlar bulunuyor
			relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(cancelledOrder.getMsgIdOid(),
					cancelledOrder.getMsgSeqNo().toString());

		}

		BigDecimal executedAmount = new BigDecimal(0);
		// Red edilen Mesaj Tipi=KT10 ise;
		// i. Gerçekleşen adet =0 ise KTBLK talimatının durum kodu IT(Tümü
		// İptal) olarak güncellenir.
		// ii. Alıcıya aktarım talimatı>Gerçekleşen Adet>0 ise KTBLK talimatının
		// durum kodu IK(Kalan İptal) olarak güncellenir.
		if (cancelledOrder.getOrderType().toString().equals(KSPConstants.ORDER_TYPE_NEW_ENTER)) {
			for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
				if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
						.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
								.getAsString("MKK_INST_CODE_OID"))) {
					if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"))
							.equals(new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT")))) {
						TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_OID"),
								relatedSecTransEntry.getMsgIdOid(), KSPConstants.TUMU_IPTAL);
					}
					else if (new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER")).compareTo(new BigDecimal(0)) > 0) {
						TransferUtil.call_CANCEL_INSTRUCTION(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_OID"),
								relatedSecTransEntry.getMsgIdOid(), KSPConstants.KALAN_IPTAL);
					}
				}
			}
		}

		// İptal Transfer Adedi =
		// Devredilecek Kıymetler Hesabına Aktarımla ilgili talimat gerçekleşen
		// adedi –
		// İlgili alıcaya aktarım talimatının gerçekleşen adedi ( bu talimat
		// yoksa sıfır kabul edilecek )

		for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
			if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
					.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
							.getAsString("MKK_INST_CODE_OID"))
					|| relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
							.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
									.getAsString("MKK_INST_CODE_OID"))) {
				if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
						.equals(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
								.getAsString("MKK_INST_CODE_OID"))) {
					BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
					BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

					executedAmount = executedAmount.add(totalAmount.subtract(remainder));
				}
				if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID").equals(TransferUtil
						.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))) {
					BigDecimal remainder = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
					BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

					executedAmount = executedAmount.subtract(totalAmount.subtract(remainder));
				}
			}
		}

		// iade talimatları oluşturulur
		if (executedAmount.compareTo(new BigDecimal(0)) > 0) {
			SP instruction2 = new SP();
			String instId = TransferUtil.getTalimatID();
			String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid");

			instruction2.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction2.put("MKK_INST_ID", instId);
			instruction2.put("MKK_INST_SEQ_NO", "1");
			if (cancelledOrder.getOrderType().toString().equals(KSPConstants.ORDER_TYPE_CANCEL))
				instruction2.put("MKK_INST_CODE_OID",
						(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI_IPTAL_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			else
				instruction2.put("MKK_INST_CODE_OID",
						(TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFERI_RED_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			instruction2.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction2.put("MKK_INST_ADD_DEF_CODE_OID", relatedSecTransEntry.getAddDefCodeOid().toString());
			instruction2.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction2.put("MKK_INST_AMOUNT", executedAmount);
			instruction2.put("MKK_INST_REMAINDER", executedAmount);
			instruction2.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction2.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction2.put("MKK_INST_END_DATE", cancelledOrder.getLatestDate());
			instruction2.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			instruction2.put("MKK_INST_PIECED", relatedSecTransEntry.getParcaliTrans());
			instruction2.put("MKK_INST_PRIORITY", relatedSecTransEntry.getMbrPriority());
			instruction2.put("MKK_INST_FROM_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
			instruction2.put("MKK_INST_TO_MEMBER_OID", relatedSecTransEntry.getSdrMbrIdOid());
			instruction2.put("MKK_INST_FROM_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
			instruction2.put("MKK_INST_TO_ACC_OID", relatedSecTransEntry.getSdrInvAccNoOid());
			instruction2.put("MKK_INST_ISINMIC_OID", relatedSecTransEntry.getIsinMicOid());
			instruction2.put("MKK_INST_FROM_SUB_OID", tekaOid);
			instruction2.put("MKK_INST_TO_SUB_OID", relatedSecTransEntry.getSdrInvSubaccNoOid());
			instruction2.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
			instruction2.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
			instruction2.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());
			instruction2.put("MKK_INST_STATUS", KSPConstants.ANLIK);

			ServiceExecuter.execute(instruction2);
		}
	}

	public static boolean notifSecTransBetweenDifferentInvs(String RcvInvAccNoOid, String SdrInvAccNoOid) throws KSPException {

		boolean notif = false;
		try {

			SP sdrAccSP = new SP();
			sdrAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			sdrAccSP.put("ACC_OID", SdrInvAccNoOid);
			sdrAccSP = ServiceExecuter.execute(sdrAccSP);

			SP rcvAccSP = new SP();
			rcvAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			rcvAccSP.put("ACC_OID", RcvInvAccNoOid);
			rcvAccSP = ServiceExecuter.execute(rcvAccSP);

			boolean isEqual = false;
			String registry = "";
			for (int i = 0; i < rcvAccSP.getSize("LIST"); i++) {
				registry = rcvAccSP.getAsString("LIST", i, "INV_OID");
				for (int k = 0; k < sdrAccSP.getSize("LIST"); k++) {
					if (StringUtils.equals(registry, sdrAccSP.getAsString("LIST", k, "INV_OID"))) {
						isEqual = true;
						break;
					}
				}
			}
			if ((rcvAccSP.getSize("LIST") == 0 || sdrAccSP.getSize("LIST") == 0
					|| (rcvAccSP.getSize("LIST") > 0 && sdrAccSP.getSize("LIST") > 0 && !isEqual))) {
				notif = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return notif;
	}

	public static boolean isIdentifyAccount(String mbrAccNo, String memberByMbrIdOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select accIdentity.objid " +
					"from AccountIdentity accIdentity  " +
					"where accIdentity.account.objid = (select  aim.account.objid from " +
					"AccsInMbr aim where aim.mbrAccNo = :mbrAccNo and aim.memberByMbrIdOid.objid=:memberByMbrIdOid) ");

			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("memberByMbrIdOid", memberByMbrIdOid);

			List outList = query.list();

			if (outList.size() > 0)
				return true;
			return false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	@SuppressWarnings("unchecked")
	public static List<AccountIdentity> isPartnershipAccount(String mbrAccNo, String memberByMbrIdOid) throws KSPException {
		Session session = null;
		List<AccountIdentity> outList = null;
		try {
			session = HibernateUtil.getSession();

			Query<AccountIdentity> query = session.createQuery("select accIdentity " +
					"from AccountIdentity accIdentity  " +
					"where accIdentity.account.objid = (select  aim.account.objid from " +
					"AccsInMbr aim where aim.mbrAccNo = :mbrAccNo and aim.memberByMbrIdOid.objid=:memberByMbrIdOid) ");

			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("memberByMbrIdOid", memberByMbrIdOid);

			outList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outList;
	}

	public static boolean hasAccountInvestor(String mbrId, String accNo, boolean forKt213) throws KSPException {
		Session session = null;
		boolean hasAccount = false;
		try {
			session = HibernateUtil.getSession();

			Account account = null;
			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim, Member mbr " +
					"where 	 aim.mbrAccNo 	= :accNo and " +
					"aim.memberByMbrIdOid.objid	= mbr.objid and mbr.mbrId = :mbrId ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId);

			List<?> list = query.list();

			if (list.size() != 0) {
				hasAccount = true;
				account = (Account) list.get(0);
			}
			else {
				throw new KSPException(ErrorConstants.Y001_errorCode,
						"membercode+ üye kodunda tanımlı olan + accountNo  hesaba tanımlı yatırımcı bulunamamıştır.");
			}

			if (account != null) {
				query = session.createQuery("select accIdentity  from AccountIdentity as accIdentity " +
						"where accIdentity.account.objid = :accObjId order by accIdentity.investor.registryNo");
				query.setParameter("accObjId", account.getObjid());
				list = query.list();
				if (list.size() > 0) {
					if (forKt213)
						hasAccount = true;
					else
						hasAccount = false;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return hasAccount;
	}

	public final static MbrUser getDefinedUser(String userCode) throws KSPException {
		Session session = null;
		MbrUser mbrUser = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:mbrUsercode");
			query.setParameter("mbrUsercode", userCode);

			List list = query.list();
			if (list.size() == 1) {
				mbrUser = (MbrUser) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrUser;
	}

	public static boolean hasAccountBannedInvestor(String mbrId, String accNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Account account = null;
			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim, Member mbr " +
					"where 	 aim.mbrAccNo 	= :accNo and " +
					"aim.memberByMbrIdOid.objid	= mbr.objid and mbr.mbrId = :mbrId ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId);

			List<?> list = query.list();

			if (list.size() != 0) {
				account = (Account) list.get(0);
				if (account.getAccBannedStat().equals(KSPConstants.GECICI_ISLEM_YAPAMAZ))
					return true;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * description : Ekran tarafindan gelen bir genel parametre keyine karşılık gelen value değerini doner. <br>
	 * Service name: MKK_TRANSFER_GET_SEC_CLASSES_BY_KEY
	 * 
	 * @param inBag
	 * @data KEY_CODE : OI10_SEC_CLASS_PARAM
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRANSFER_GET_SEC_CLASSES_BY_KEY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRANSFER_GET_SEC_CLASSES_BY_KEY)
 public static CSBag getSecClassesByKey(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String keyCode = inBag.get("KEY_CODE").toString();
			StringBuilder sb = new StringBuilder();
			String[] valueArray;
			valueArray = CacheUtil.getGeneralParamByKeyCode(keyCode, KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL).getKeyValue().split(",");

			if (valueArray.length > 0) {
				sb.append(valueArray[0]);
			}
			for (int i = 1; i < valueArray.length; i++) {
				sb.append(",").append(valueArray[i]);
			}
			outBag.put("SEC_CLASSES", sb.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	public static void makeTVSNotif(SP spIn, String orderIndex, String tvsPurpose, String notifPurpose, String errorCode, String errorDesc) throws KSPException {
		try {
			// Sadece standart şablon icin gerekli olan parametreler ile bildirim cikiliyor
			SP tvsNotif = new SP();
			tvsNotif.putAll(spIn, new String[] {
			        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			        KSPConstants.MESSAGE_PARAM_TYPE,
			        KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			        KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE
			});

			tvsNotif.put("TVS_PURPOSE", tvsPurpose);
			tvsNotif.put(KSPConstants.MESSAGE_PARAM_PURPOSE, notifPurpose);

			TransferUtil.call_NOTIFICATION(tvsNotif, orderIndex, errorCode, errorDesc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void controlOmniBus(String sender, String sdrAccOid, String rcvaccOid, String isin, boolean isMkk) throws KSPException {
		String omniBusSecType = CacheUtil.getGeneralParamByKeyCode(KSPConstants.OMNIBAS_SEC_TYPES,"").getKeyValue();
		List<String> secTypeList = Arrays.asList(omniBusSecType.split(","));
		
		
		Member mkkMember = new MemberModel().findByMbrId(KSPConstants.MKK_CODE);
		
		SP userSP = new SP();
		
		userSP.put("USER_CODE", sender);
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP = ServiceExecuter.execute(userSP);
		
		
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN", isin);
		isinSP = ServiceExecuter.execute(isinSP);
		
		SP accSP = new SP();
		
		if(StringUtils.isNotBlank(sdrAccOid)) {
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", sdrAccOid);
			accSP = ServiceExecuter.execute(accSP);
	
			if((!mkkMember.getObjid().equals(userSP.getAsString("MBR_ID_OID"))  || !isMkk) && KSPConstants.YMSK_GLOBAL_HESAP.equals(accSP.getAsString("ACC_CLASS")) && !secTypeList.contains(isinSP.getAsString("DET_CLASS_CODE")))
				throw new KSPException(ErrorConstants.KT300_errorCode,"Gönderen veya alan hesabın sınıfı 46 (YMSK Global Hesap) ise kıymet tipi {0} olmalıdır.", new String[] {omniBusSecType});
		}
		
		if(StringUtils.isNotBlank(rcvaccOid)) {
			accSP.clear();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", rcvaccOid);
			accSP = ServiceExecuter.execute(accSP);
	
			if((!mkkMember.getObjid().equals(userSP.getAsString("MBR_ID_OID"))  || !isMkk) && KSPConstants.YMSK_GLOBAL_HESAP.equals(accSP.getAsString("ACC_CLASS")) && !secTypeList.contains(isinSP.getAsString("DET_CLASS_CODE")))
				throw new KSPException(ErrorConstants.KT300_errorCode,"Gönderen veya alan hesabın sınıfı 46 (YMSK Global Hesap) ise kıymet tipi {0} olmalıdır.", new String[] {omniBusSecType});
		}
	}
	
	@MksService(serviceName = MksServiceEnum.CONTROL_OMNIBUS_ACCOUNT)
	public SP controlOmniBus(SP spin) throws KSPException {
		try {
			controlOmniBus(spin.getAsString("SENDER"), spin.getAsStringNotFound("SENDER_ACC_OID"), spin.getAsStringNotFound("RECEIVER_ACC_OID"), spin.getAsString("ISIN"), spin.get("IS_MKK").toBoolean());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}
	
	public static String getTransferReasonDescForReports(String columnName, String descriptor) {
		StringBuilder transferReasonBuilder = new StringBuilder();
		transferReasonBuilder.append(" DECODE(").append(columnName).append(",");
		transferReasonBuilder.append(" 1,'DEVIR',");
		transferReasonBuilder.append(" 2,'HİBE',");
		transferReasonBuilder.append(" 3,'BİST İŞLEMLERİ',");
		transferReasonBuilder.append(" 4,'HALKA ARZ',");
		transferReasonBuilder.append(" 5,'BORSA DIŞI',");
		transferReasonBuilder.append(" 6,'MİRAS',");
		transferReasonBuilder.append(" 7,'ÖDÜNÇ',");
		transferReasonBuilder.append(" 8,'TEMİNAT AMAÇLI TEMLİK',");
		transferReasonBuilder.append(" 9,'TEMİNAT',");
		transferReasonBuilder.append(" 10,'TEMINAT İADE',");
		transferReasonBuilder.append(" 11,'MEVZUAT NEDENİYLE AKTARIM',");
		transferReasonBuilder.append(" 12,'ÖDÜNÇ İADESİ',");
		transferReasonBuilder.append(" 13,'YATIRIMCI-TPP TEMİNAT AMAÇLI TEMLİK',");
		transferReasonBuilder.append(" 14,'PAY REPO BLOKAJ KOYMA',");
		transferReasonBuilder.append(" 15,'PAY REPO BLOKAJ ÇÖZME',");
		transferReasonBuilder.append(" 16,'MENKUL KIYMET TERCİHLİ REPO BLOKAJ KOYMA - TAKAS İÇİ',");
		transferReasonBuilder.append(" 17,'MENKUL KIYMET TERCİHLİ REPO BLOKAJ ÇÖZME - TAKAS İÇİ',");
		transferReasonBuilder.append(" 18,'MENKUL KIYMET TERCİHLİ REPO BLOKAJ KOYMA - TAKAS DIŞI',");
		transferReasonBuilder.append(" 19,'MENKUL KIYMET TERCİHLİ REPO BLOKAJ ÇÖZME - TAKAS DIŞI',");
		transferReasonBuilder.append(" 20,'TAAHHÜTLÜ İŞLEM PAZARI PAY BLOKAJ KOYMA',");
		transferReasonBuilder.append(" 21,'TAAHHÜTLÜ İŞLEM PAZARI ÖSBA BLOKAJ KOYMA',");
		transferReasonBuilder.append(" 22,'TAAHHÜTLÜ İŞLEM PAZARI PAY BLOKAJ ÇÖZME',");
		transferReasonBuilder.append(" 23,'TAAHHÜTLÜ İŞLEM PAZARI ÖSBA BLOKAJ ÇÖZME',");
		transferReasonBuilder.append(" 'TANIMSIZ') ");
		transferReasonBuilder.append(descriptor).append(",");
		
		return transferReasonBuilder.toString();
	}
	
	public static void collectInstructionsDetailsForYTM(SP notifSPforYTM, SP instruction, SP returnInstruction) throws KSPException {
		  try {
			  Session session = HibernateUtil.getSession();
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE, CacheHelper.getCacheByOid(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID), InstructionCode.class).getInstCode());
			  Message instMessage = session.get(Message.class,instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID)); 
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID, instMessage.getMessageId());
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SENDER_REF, instMessage.getSenderReference());
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ, instruction.get(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, instruction.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MKK_INST_ID));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_TRANS_ID, returnInstruction.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MKK_INST_TRANS_ID));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ, instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TRANSFER_DATE, instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TRANSFER_TIME, instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MBR_CODE, StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID)) ? session.get(Member.class,instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID)).getMbrId() : "");
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MBR_ACC, StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID)) ? TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID)) : "");
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MBR_CODE, StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID)) ? session.get(Member.class,instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID)).getMbrId() : "");
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MBR_ACC, StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID)) ? TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID)) : "");
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MBR_SUB_ACC,StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID)) ? TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID)).getAsString("subAccCode"):"");
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MBR_SUB_ACC, StringUtils.isNotEmpty(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID)) ? TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID)).getAsString("subAccCode"):"");
			  IsinsMic instIsinsMic = session.get(IsinsMic.class,instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MIC, instIsinsMic.getMic().getMic());
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISIN, instIsinsMic.getIsin().getIsin());
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE, TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(instruction.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID)).getAsString(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TRANSFER_AMOUNT, instruction.get(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, instruction.get(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER));
			  notifSPforYTM.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STAT, KSPConstants.GERCEKLESTI);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}		
	}
	
	/**
	 * Talimat id üretir.
	 * 
	 * @param
	 * @return talimatId
	 * @throws KSPException
	 */
	public static String getTalimatIDwithService() throws KSPException {
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.CREATE_INSTRUCTION_ID);
			return ServiceExecuter.execute(spIn).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static boolean checkKSPErrorForYTM(String sdrMember, String rcvMember, String sdrAccount, String rcvAccount, String transferReason, boolean withOid, KSPException e) throws KSPException {

		MkkLogger.log(MkkLevel.INFO,  String.format("checkKSPErrorForYTM >> sdrMember: %s rcvMember: %s sdrAccount: %s rcvAccount: %s transferReason: %s error: ",
				sdrMember,rcvMember,sdrAccount,rcvAccount,transferReason), e);

		if (e != null) {
			if (e.getCode().equals(ErrorConstants.SYS0_errorCode) || e.getCode().equals(ErrorConstants.SP001_errorCode)) {
				throw e;
			}
			else
				MkkLogger.log(MkkLevel.ERROR, "checkKSPErrorForYTM >> Error : ", e);
		}
		
		boolean condition = true;
		boolean sdrMbrYtm = StringUtils.equals(KSPConstants.YTM_MEMBER_CODE, withOid ? CacheHelper.getCacheByOid(sdrMember, Member.class).getMbrId() : sdrMember);
		boolean rcvMbrYtm = StringUtils.equals(KSPConstants.YTM_MEMBER_CODE, withOid ? CacheHelper.getCacheByOid(rcvMember, Member.class).getMbrId() :rcvMember);
		boolean hasSdrInvestor = false;
		boolean hasRcvInvestor = false;
		boolean isRule = StringUtils.equals(transferReason, KSPConstants.TRANSFER_REASON_MEVZUAT);
		
		MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> mevzuat: " + isRule +" sdrMbrYtm: " + sdrMbrYtm + " rcvMbrYtm: " + rcvMbrYtm);
		
		if(sdrMbrYtm || rcvMbrYtm) {
			
			hasSdrInvestor = withOid ? hasAccountInvestorWithInvStatWithOid(sdrMember, sdrAccount, "") :  hasAccountInvestorWithInvStat(sdrMember, sdrAccount, "");
			hasRcvInvestor = withOid ?  hasAccountInvestorWithInvStatWithOid(rcvMember, rcvAccount, "") :  hasAccountInvestorWithInvStat(rcvMember, rcvAccount, "");
		
			
			if((!sdrMbrYtm && hasSdrInvestor && !hasRcvInvestor) || (!rcvMbrYtm && hasSdrInvestor && !hasRcvInvestor))
				throw new KSPException(ErrorConstants.Y180_errorCode, "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
			
			
			if((!sdrMbrYtm && !hasSdrInvestor && hasRcvInvestor) || (!rcvMbrYtm && !hasSdrInvestor && hasRcvInvestor)) {
				
				boolean isYtmInvestor = false;
			
				if(!sdrMbrYtm) {
					List<AccountIdentity> receiverAccountIdentityList = withOid ?  getAccountInvestorWithInvStatWithOid(rcvMember, rcvAccount, "") :  getAccountInvestorWithInvStat(rcvMember, rcvAccount, "");
					for(AccountIdentity receiverIdentity : receiverAccountIdentityList) {
						if(StringUtils.equals(String.valueOf(receiverIdentity.getInvestor().getRegistryNo()), CacheUtil.getGeneralParamValue(TransferConstants.GP_YTM_REGISTRY_NO, "40574970")))
						{	isYtmInvestor = true;
							break;
						}
						HibernateUtil.evict(receiverIdentity);
					}
				}
				
				if(!isYtmInvestor)
					throw new KSPException(ErrorConstants.Y078_errorCode, "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
			}
			
			if (!isRule) {
				// MKS3-461, 3.grup ; 1, 2
				MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 3.grup ; 3 ");
				throw new KSPException(ErrorConstants.KT155_errorCode, "Gönderen veya Alan Üye YTM ise Transfer Nedeni Mevzuat seçilmelidir.");
			}
		
			// MKS3-461, 2.grup
			boolean hasSdrPassiveInvestor = withOid ? hasAccountInvestorWithInvStatWithOid(sdrMember, sdrAccount, KSPConstants.PASSIVE) : hasAccountInvestorWithInvStat(sdrMember, sdrAccount, KSPConstants.PASSIVE);
			boolean hasRcvPassiveInvestor = withOid ? hasAccountInvestorWithInvStatWithOid(rcvMember, rcvAccount, KSPConstants.PASSIVE) : hasAccountInvestorWithInvStat(rcvMember, rcvAccount, KSPConstants.PASSIVE);
			
			MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 2.grup >> hasSdrPassiveInvestor: " + hasSdrPassiveInvestor + " hasRcvPassiveInvestor: " + hasRcvPassiveInvestor);

			if (hasSdrPassiveInvestor && hasRcvPassiveInvestor) {
				MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 2.grup ");
				return false;
			}
			
			MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> hasSdrInvestor: " + hasSdrInvestor + " hasRcvInvestor: " + hasRcvInvestor);
			
			// MKS3-461, 3.grup ; 1,2
			if (!sdrMbrYtm || !rcvMbrYtm) {
				boolean sameInvestor = withOid ? hasAccountSameInvestorWithOid(sdrMember, sdrAccount, rcvMember, rcvAccount) : hasAccountSameInvestor(sdrMember, sdrAccount, rcvMember, rcvAccount);
				
				MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> sameInvestor:" + sameInvestor+" hasSdrInvestor: " + hasSdrInvestor + " hasRcvInvestor: " + hasRcvInvestor);

				if (!sdrMbrYtm && !sameInvestor && hasSdrInvestor && hasRcvInvestor) {
					MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 3.grup ; 1,2 ");
					throw new KSPException(ErrorConstants.KT154_errorCode, "Gönderen ve alan hesapların sicili aynı olmalıdır.");
				}
				else
					MkkLogger.log(MkkLevel.WARN, "checkKSPErrorForYTM >> 3.grup 1,2 >> continue");
			}
			

			// MKS3-461, 1.grup
			
			condition = (rcvMbrYtm && !sdrMbrYtm && hasRcvInvestor) ||
					(rcvMbrYtm && !sdrMbrYtm && !hasSdrInvestor && !hasRcvInvestor) || 
					(!rcvMbrYtm && sdrMbrYtm && !hasSdrInvestor && !hasRcvInvestor) ||
					(!rcvMbrYtm && sdrMbrYtm && hasSdrInvestor) ||
					(rcvMbrYtm && sdrMbrYtm);
			
			MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 1.grup >> condition: " + condition );
							
			if (condition) {
				MkkLogger.log(MkkLevel.INFO, "checkKSPErrorForYTM >> 1.grup ");

				if(e != null) {
					MkkLogger.log(MkkLevel.WARN, "checkKSPErrorForYTM >> 1.grup  existed error: "+ e.getLocalizedMessage());
					if(StringUtils.equals(e.getCode(), ErrorConstants.Y078_errorCode) || 
							StringUtils.equals(e.getCode(), ErrorConstants.KT151_errorCode)||
							StringUtils.equals(e.getCode(), ErrorConstants.Y180_errorCode))
						return false;
					else
						MkkLogger.log(MkkLevel.WARN, "checkKSPErrorForYTM >> 1.grup >> continue");

				}
				else {
					return false;
				}
			}	
		}
		
		if(e != null) {
			MkkLogger.log(MkkLevel.WARN, "checkKSPErrorForYTM >> no condition ", e);
			throw e;
		}
		
		return true;
	}
	
	@SuppressWarnings("unchecked")
	public static List<AccountIdentity> getAccountInvestorWithInvStat(String mbrId, String accNo, String invStat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Account account = null;
			Query<Account> query = session.createQuery("select aim.account from AccsInMbr aim, Member mbr " +
					"where aim.mbrAccNo = :accNo and aim.memberByMbrIdOid.objid = mbr.objid and mbr.mbrId = :mbrId");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ACC_NO, accNo);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID, mbrId);

			List<Account> list = query.list();

			if (!list.isEmpty()) {
				account = list.get(0);
				Query<AccountIdentity> queryIdentity = session.createQuery("select accIdentity  from AccountIdentity as accIdentity " +
						"where accIdentity.account.objid = :accObjId and accIdentity.investor.invStat LIKE :invStat");
				queryIdentity.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ACC_OBJID, account.getObjid());
				queryIdentity.setParameter(KSPQueryParameterConstants.QUERY_PARAM_INV_STAT, '%'+invStat);
				return queryIdentity.list();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static List<AccountIdentity> getAccountInvestorWithInvStatWithOid(String mbrOid, String accNoOid, String invStat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select accIdentity  from AccountIdentity as accIdentity ");
			queryBuilder.append("where accIdentity.member.objid =:mbrOid ");
			queryBuilder.append("and accIdentity.account.objid = :accObjId ");
			queryBuilder.append("and accIdentity.investor.invStat LIKE :invStat");

			Query<AccountIdentity> query = session.createQuery(queryBuilder.toString());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_OID, mbrOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ACC_OBJID, accNoOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_INV_STAT, '%'+invStat);
				return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}
	
	public static boolean hasAccountInvestorWithInvStat(String mbrId, String accNo, String invStat) throws KSPException {
		List<AccountIdentity> list = getAccountInvestorWithInvStat(mbrId, accNo, invStat);
		return !list.isEmpty();
	}
	
	
	public static boolean hasAccountInvestorWithInvStatWithOid(String mbrOid, String accNoOid, String invStat) throws KSPException {
		List<AccountIdentity> list = getAccountInvestorWithInvStatWithOid(mbrOid, accNoOid, invStat);
		return !list.isEmpty();
	}
	
	public static boolean hasAccountSameInvestor(String sdrMbrId, String sdrAccNo, String rcvMbrId, String rcvAccNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("select 1 from ");
			queryBuilder.append("AccountIdentity as accIdentity1, AccsInMbr aim1, ");
			queryBuilder.append("Member mbr1, AccountIdentity as accIdentity2, ");
			queryBuilder.append("AccsInMbr aim2, Member mbr2 ");
			queryBuilder.append("where aim1.mbrAccNo = :sdrAccNo ");
			queryBuilder.append("and aim1.memberByMbrIdOid.objid = mbr1.objid ");
			queryBuilder.append("and mbr1.mbrId = :sdrMbrId and accIdentity1.account.objid = aim1.account.objid ");
			queryBuilder.append("and aim2.mbrAccNo = :rcvAccNo and aim2.memberByMbrIdOid.objid = mbr2.objid ");
			queryBuilder.append("and mbr2.mbrId = :rcvMbrId ");
			queryBuilder.append("and accIdentity2.account.objid = aim2.account.objid ");
			queryBuilder.append("and accIdentity1.investor.objid = accIdentity2.investor.objid ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID, sdrMbrId);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SDR_ACC_NO, sdrAccNo);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID, rcvMbrId);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_NO, rcvAccNo);
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
	
	public static boolean hasAccountSameInvestorWithOid(String sdrMbrIdOid, String sdrAccOid, String rcvMbrIdOid, String rcvAccOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select 1 from ");
			queryBuilder.append("AccountIdentity as accIdentity1, AccountIdentity as accIdentity2 ");
			queryBuilder.append("where accIdentity1.member.objid = :sdrMbrIdOid ");
			queryBuilder.append("and accIdentity1.account.objid = :sdrAccOid ");
			queryBuilder.append("and accIdentity2.member.objid = :rcvMbrIdOid ");
			queryBuilder.append("and accIdentity2.account.objid = :rcvAccOid ");
			queryBuilder.append("and accIdentity1.investor.objid = accIdentity2.investor.objid");

			Query<?> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID, sdrMbrIdOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID, rcvMbrIdOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SDR_ACC_OID, sdrAccOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_OID, rcvAccOid);
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
	
	public static void sendYTMNotification(SP notifSPforYTM, String orderIndex) throws KSPException {
		notifSPforYTM.put(KSPConstants.TVS_NOTIF_PARAM, KSPConstants.TAKASBANK_CODE);
		notifSPforYTM.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
		notifSPforYTM.put(KSPConstants.MESSAGE_PARAM_PURPOSE, TransferConstants.PURPOSE_NOTIFY_SEC_TRANS_FOR_YTM);
		TransferUtil.call_NOTIFICATION(notifSPforYTM, orderIndex,ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
	}
	
}