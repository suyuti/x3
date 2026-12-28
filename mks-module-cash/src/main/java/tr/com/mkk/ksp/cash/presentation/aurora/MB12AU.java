package tr.com.mkk.ksp.cash.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.MB12;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccTrans;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.cash.orm.CorrBankDividendTransEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

public class MB12AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB12_GET_CONF_DIV_TRANS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB12_GET_CONF_DIV_TRANS)
 public static CSBag getConfirmedDividentTransactions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String input = inBag.get("INPUT").toString();
			String cancel = inBag.get("CANCEL").toString();
			String isin = inBag.get("ISIN").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String isinOid = null;
			String whereClause = "";

			if (cancel.equals("1")) {
				isinOid = CashUtil.getIsin(isin);
				whereClause = whereClause.concat(" and corrBankAccTrans.parentTransOid is null");
			}

			String str = ("select corrBankAccTrans  "
					+ " from CorrBankAccTrans corrBankAccTrans, Message msg, MsgFunction mf "
					+ " where (corrBankAccTrans.transType = :transType1"
					+ " 	 or corrBankAccTrans.transType = :transType2)"
					+ "   and corrBankAccTrans.opType = :opType"
					+ "   and corrBankAccTrans.opStat = :opStat" +
					whereClause + "   and corrBankAccTrans.issuerMbrIdOid is null"
					+ (isinOid != null ? " and corrBankAccTrans.isinOid = :isinOid" : "")
					+ (!accNo.equals("") ? " and corrBankAccTrans.corrBankAccount.accountNo =:accountNo" : "")
					+ "	 and corrBankAccTrans.msgIdOid = msg.objid "
					+ "	 and msg.msgFunctionOid = mf.objid "
					+ "   and mf.msgFunction != :msgFunction ");
			if (cancel.equals("1"))
				str += "and corrBankAccTrans.eftInquiryCode is not null  ";
			Query<?> query = session.createQuery(str);
			query.setParameter("transType1", CashConstants.TEMETTU);
			query.setParameter("transType2", CashConstants.ITFALI);
			query.setParameter("opType", KSPConstants.INPUT);
			query.setParameter("opStat", KSPConstants.ORDER_STATUE_CONFIRM);
			if (isinOid != null)
				query.setParameter("isinOid", isinOid);
			if (!accNo.equals(""))
				query.setParameter("accountNo", accNo);
			query.setParameter("msgFunction", CashConstants.PURPOSE_REDEMPTION_PAYMENT_DEPOSIT);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) list.get(i);
				String corrTransType = corrBankAccTrans.getTransType();

				if (corrTransType.equals(CashConstants.TEMETTU)) {
					if (input.equals("1") && corrBankAccTrans.getIssuerMbrIdOid() == null && corrBankAccTrans.getRuOid() == null
							&& corrBankAccTrans.getIsinOid() == null) {
						outBag.put("TABLE", i, "ISSUER_MBR_ID", "");
						outBag.put("TABLE", i, "ISIN", "");
						outBag.put("TABLE", i, "RU_REFNO", "");
					}
					else if (cancel.equals("1") && corrBankAccTrans.getIssuerMbrIdOid() != null && corrBankAccTrans.getRuOid() != null
							&& corrBankAccTrans.getIsinOid() != null) {

						String issuerMbrId = null;
						SP issuerMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getIssuerMbrIdOid());
						if (issuerMbrIdSP.existsKey("MBR_ID"))
							issuerMbrId = issuerMbrIdSP.getAsString("MBR_ID");

						outBag.put("TABLE", i, "ISSUER_MBR_ID", issuerMbrId);
						outBag.put("TABLE", i, "ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
						outBag.put("TABLE", i, "RU_REFNO", CashUtil.getRUInfo(corrBankAccTrans.getRuOid()).getAsString("RU_REFNO"));
					}

				}
				else if (corrTransType.equals(CashConstants.ITFALI)) {

					if (input.equals("1") && corrBankAccTrans.getIssuerMbrIdOid() == null && corrBankAccTrans.getIsinOid() == null
							&& corrBankAccTrans.getDipsPaymentIsinOid() == null) {
						outBag.put("TABLE", i, "ISSUER_MBR_ID", "");
						outBag.put("TABLE", i, "ISIN", "");
						outBag.put("TABLE", i, "PAY_REFNO", "");

					}
					else if (cancel.equals("1") && corrBankAccTrans.getIssuerMbrIdOid() != null && corrBankAccTrans.getIsinOid() != null
							&& corrBankAccTrans.getDipsPaymentIsinOid() != null) {

						String issuerMbrId = null;
						SP issuerMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTrans.getIssuerMbrIdOid());
						if (issuerMbrIdSP.existsKey("MBR_ID"))
							issuerMbrId = issuerMbrIdSP.getAsString("MBR_ID");

						outBag.put("TABLE", i, "ISSUER_MBR_ID", issuerMbrId);
						outBag.put("TABLE", i, "ISIN", CashUtil.getIsinCode(corrBankAccTrans.getIsinOid()));
						outBag.put("TABLE", i, "PAY_REF_NO", CashUtil.getDibsRefNo(corrBankAccTrans.getDipsPaymentIsinOid()));

					}
				}

				CorrBankAccount corrBankAccount = corrBankAccTrans.getCorrBankAccount();
				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());

				outBag.put("TABLE", i, "CORR_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "CORR_BANK_ACC", corrBankAccount.getAccountNo());
				outBag.put("TABLE", i, "TRANS_DATE", corrBankAccTrans.getValorDate());
				outBag.put("TABLE", i, "DESCRIPTION", corrBankAccTrans.getTransDesc());
				outBag.put("TABLE", i, "AMOUNT", corrBankAccTrans.getAmount().toString());
				if (cancel.equals("1"))
					outBag.put("TABLE", i, "TRANS_AMOUNT", corrBankAccTrans.getAmount().toString());
				outBag.put("TABLE", i, "CURRENCY", CashUtil.getCurrCodeFromOid(corrBankAccTrans.getCurrCodeOid()));
				outBag.put("TABLE", i, "TRANS_OID", corrBankAccTrans.getObjid());
				outBag.put("TABLE", i, "DIBS_PAY_REFNO_OID", corrBankAccTrans.getDipsPaymentIsinOid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB12_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String purpose = inBag.get("PURPOSE").toString();

			String msgFunction = "";
			if (purpose.equals("1"))
				msgFunction = CashConstants.PURPOSE_DIVIDENT_DETAIL_ENTRY_INPUT;
			else if (purpose.equals("2"))
				msgFunction = CashConstants.PURPOSE_NPAR_REPAYMENT_DETAIL_ENTRY;

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SP authBag = CashUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.CASH, msgFunction);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının üye üzerinde adres değiştirme yetkisi olmalıdır.");
			}

			SP spMessOut = null;
			try {
				spMessOut = CashUtil.accessControlProcessMessage(spIn, KSPConstants.CASH, msgFunction, sender, senderMember, "");
				spIn.putAll(spMessOut);
				spIn.put("ORDER_INDEX", "1");
			}
			catch (KSPException e) {
				ExceptionHandler.throwException(e);
			}

			SP tmpSP = new SP();
			boolean checked = false;

			if (purpose.equals("1")) {
				BigDecimal zero = new BigDecimal(0);
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1")) {
						checked = true;

						if (spIn.get("TABLE", i, "TRANS_AMOUNT").toBigDecimal().compareTo(zero) != 1)
							ExceptionHandler.throwCSException("Lütfen tutar giriniz.");
						tmpSP.clear();
						tmpSP.put("TRANS_OID", spIn.getAsString("TABLE", i, "TRANS_OID"));
						tmpSP.put("ISSUER_MBR_ID", spIn.getAsString("TABLE", i, "ISSUER_MBR_ID"));
						tmpSP.put("RU_REFNO", spIn.getAsString("TABLE", i, "RU_REFNO"));
						tmpSP.put("ISIN", spIn.getAsString("TABLE", i, "ISIN"));
						tmpSP.put("TRANS_AMOUNT", spIn.getAsString("TABLE", i, "TRANS_AMOUNT"));
						tmpSP.put("DIBS_PAY_REFNO_OID", spIn.getAsString("TABLE", i, "DIBS_PAY_REFNO_OID"));
						tmpSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
						tmpSP.put("ENTRY", spIn.getAsString("TABLE", i, "ENTRY"));
						if (spIn.getAsString("TABLE", i, "ENTRY").equals("1") &&
								(!spIn.getAsString("TABLE", i, "RU_REFNO").equals("") || !spIn.getAsString("TABLE", i, "PAY_REF_NO").equals(""))) {
							ExceptionHandler.throwCSException("Hatalı kayıt seçildi ise referans numarası girilemez.");
						}
						MB12.insertDividentDetail(tmpSP);
					}
				}
			}
			else if (purpose.equals("2")) {
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1")) {
						checked = true;
						tmpSP.clear();
						tmpSP.put("TRANS_OID", spIn.getAsString("TABLE", i, "TRANS_OID"));
						tmpSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
						tmpSP.put("ISIN", spIn.getAsString("TABLE", i, "ISIN"));
						tmpSP.put("TRANS_AMOUNT", spIn.getAsString("TABLE", i, "TRANS_AMOUNT"));
						tmpSP.put("ISSUER_MBR_ID", spIn.getAsString("TABLE", i, "ISSUER_MBR_ID"));
						MB12.cancelDividentDetail(tmpSP);
					}
				}
			}

			if (!checked)
				ExceptionHandler.throwCSException("İşleminizin gerçekleşmesi için en az bir kaydı ekranın sol tarafından işaretleyiniz");

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			createScreenMessage(outBag, "Mesajınız " + spMessOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB12_GET_DIV_TRANS_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB12_GET_DIV_TRANS_ENTRIES)
 public static CSBag getDividentTransactionsEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String processType = inBag.get("PROCESS_TYPE").toString();
			String accNo = inBag.get("ACC_NO").toString();

			String sqlStr = "select corrBankAccTrans ,corrBankAccTransEntries  " +
					"from CorrBankDividendTransEntries corrBankAccTransEntries, CorrBankAccTrans corrBankAccTrans " +
					"where corrBankAccTransEntries.corrbankAccTransOid = corrBankAccTrans.objid " +
					"and corrBankAccTransEntries.opStat =:opStat " +
					"and corrBankAccTransEntries.processType =:processType " +
					"and corrBankAccTransEntries.apFlag =:apFlag " +
					(!accNo.equals("") ? " and corrBankAccTrans.corrBankAccount.accountNo =:accountNo" : "");

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("opStat", CashConstants.OP_STAT_GR);
			query.setParameter("apFlag", CashConstants.AP_FLAG_A);
			query.setParameter("processType", processType);
			if (!accNo.equals(""))
				query.setParameter("accountNo", accNo);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {

				Object[] row = (Object[]) list.get(i);

				CorrBankAccTrans corrBankAccTrans = (CorrBankAccTrans) row[0];
				CorrBankDividendTransEntries corrBankAccTransEntries = (CorrBankDividendTransEntries) row[1];

				outBag.put("TABLE", i, "TRANS_ENTRIES_OID", corrBankAccTransEntries.getObjid());
				if (corrBankAccTransEntries.getIssuerMbrIdOid() == null)
					outBag.put("TABLE", i, "ISSUER_MBR_ID", "");
				else {
					String issuerMbrId = null;
					SP issuerMbrIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", corrBankAccTransEntries.getIssuerMbrIdOid());
					if (issuerMbrIdSP.existsKey("MBR_ID"))
						issuerMbrId = issuerMbrIdSP.getAsString("MBR_ID");

					outBag.put("TABLE", i, "ISSUER_MBR_ID", issuerMbrId);
				}
				if (corrBankAccTransEntries.getIsinOid() == null)
					outBag.put("TABLE", i, "ISIN", "");
				else
					outBag.put("TABLE", i, "ISIN", CashUtil.getIsinCode(corrBankAccTransEntries.getIsinOid()));

				if (corrBankAccTransEntries.getRuOid() == null)
					outBag.put("TABLE", i, "RU_REFNO", "");
				else
					outBag.put("TABLE", i, "RU_REFNO", CashUtil.getRUInfo(corrBankAccTransEntries.getRuOid()).getAsString("RU_REFNO"));

				if (corrBankAccTransEntries.getDipsPaymentIsinOid() == null)
					outBag.put("TABLE", i, "PAY_REF_NO", "");
				else
					outBag.put("TABLE", i, "PAY_REF_NO", CashUtil.getDibsRefNo(corrBankAccTransEntries.getDipsPaymentIsinOid()));

				CorrBankAccount corrBankAccount = corrBankAccTrans.getCorrBankAccount();
				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());

				outBag.put("TABLE", i, "CORR_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "CORR_BANK_ACC", corrBankAccount.getAccountNo());
				outBag.put("TABLE", i, "TRANS_DATE", corrBankAccTrans.getValorDate());
				outBag.put("TABLE", i, "DESCRIPTION", corrBankAccTrans.getTransDesc());
				outBag.put("TABLE", i, "AMOUNT", corrBankAccTrans.getAmount().toString());
				outBag.put("TABLE", i, "TRANS_AMOUNT", corrBankAccTransEntries.getAmount().toString());
				outBag.put("TABLE", i, "CURRENCY", CashUtil.getCurrCodeFromOid(corrBankAccTrans.getCurrCodeOid()));
				outBag.put("TABLE", i, "TRANS_OID", corrBankAccTrans.getObjid());
				outBag.put("TABLE", i, "DIBS_PAY_REFNO_OID", corrBankAccTrans.getDipsPaymentIsinOid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB12_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String processType = inBag.get("PROCESS_TYPE").toString();
			String opStat = inBag.get("OP_STAT").toString();
			String purpose = "";
			if (processType.equals(CashConstants.PROCESS_TYPE_E) && opStat.equals(CashConstants.OP_STAT_ON))
				purpose = CashConstants.PURPOSE_APPROVE_DIVIDEND_DETAIL_ENTRY_INPUT;
			else if (processType.equals(CashConstants.PROCESS_TYPE_C) && opStat.equals(CashConstants.OP_STAT_ON))
				purpose = CashConstants.PURPOSE_NPAR_REPAYMENT_DETAIL_APPROVE;
			else if (processType.equals(CashConstants.PROCESS_TYPE_E) && opStat.equals(CashConstants.OP_STAT_IP))
				purpose = CashConstants.PURPOSE_REFUSE_DIVIDEND_DETAIL_ENTRY_INPUT;
			else if (processType.equals(CashConstants.PROCESS_TYPE_C) && opStat.equals(CashConstants.OP_STAT_IP))
				purpose = CashConstants.PURPOSE_NPAR_REPAYMENT_DETAIL_CANCEL;

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SP authBag = CashUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.CASH, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının üye üzerinde adres değiştirme yetkisi olmalıdır.");
			}

			SP spMessOut = null;
			try {
				spMessOut = CashUtil.accessControlProcessMessage(spIn, KSPConstants.CASH, purpose, sender, senderMember, "");
				spIn.putAll(spMessOut);
				spIn.put("ORDER_INDEX", "1");
			}
			catch (KSPException e) {
				ExceptionHandler.throwException(e);
			}

			SP tmpSP = new SP();
			boolean checked = false;

			for (int i = 0; i < spIn.getSize("TABLE"); i++) {
				if (spIn.getAsString("TABLE", i, "CHECK").equals("1")) {
					checked = true;

					tmpSP.clear();
					tmpSP.put("TRANS_ENTRIES_OID", spIn.getAsString("TABLE", i, "TRANS_ENTRIES_OID"));
					tmpSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
					tmpSP.put("ENTRY", spIn.getAsString("TABLE", i, "ENTRY"));
					if (spIn.getAsString("TABLE", i, "ENTRY").equals("0") &&
							(spIn.getAsString("TABLE", i, "RU_REFNO").equals("") && spIn.getAsString("TABLE", i, "PAY_REF_NO").equals(""))) {
						if (processType.equals(CashConstants.PROCESS_TYPE_E))
							ExceptionHandler.throwCSException(
									"Hak Kullanım veya Ödeme Yapılacak Kıymet Refarans Numarası boş ise hatalı kayıt seçilmesi gerekmektedir.");
					}
					if (spIn.getAsString("TABLE", i, "ENTRY").equals("1")) {
						if (!(spIn.getAsString("TABLE", i, "RU_REFNO").equals("")) ^ !(spIn.getAsString("TABLE", i, "PAY_REF_NO").equals(""))) {
							ExceptionHandler.throwCSException("Hatalı kayıt seçilmiş ise referans alanlarının boş olması gerekmektedir.");
						}
					}
					tmpSP.put("PURPOSE", purpose);
					if (processType.equals(CashConstants.PROCESS_TYPE_E))
						MB12.approveInsertDividendDetail(tmpSP);
					else
						MB12.approveCancelDividentDetail(tmpSP);
				}
			}

			if (!checked)
				ExceptionHandler.throwCSException("İşleminizin gerçekleşmesi için en az bir kaydı ekranın sol tarafından işaretleyiniz");

			CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			outBag.put("CORE_MESSAGE", "Mesajınız " + spMessOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
