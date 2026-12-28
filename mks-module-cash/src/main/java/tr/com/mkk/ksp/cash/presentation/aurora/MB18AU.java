/*
 * Created on 21.Şub.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.cash.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.MB18;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.cash.orm.CorrBankBalance;
import tr.com.mkk.ksp.cash.orm.UnusedCashOutput;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * @author osenkal
 *
 */
public class MB18AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB18_GET_UNUSED_CASH_OUTPUTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB18_GET_UNUSED_CASH_OUTPUTS)
 public static CSBag getUnusedCashOutputs(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrId = inBag.get("MBR_ID").toString();
			String mbrOid = "";

			if (!mbrId.equals(KSPConstants.MKK_CODE)) {
				mbrOid = null;
				SP mbrOidSP = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");
			}
			Query<?> query = session.createQuery("select uco from UnusedCashOutput uco "
					+ " where uco.opStat=:opStat"
					+ "   and uco.mbrIdOid like :mbrIdOid");

			query.setParameter("opStat", KSPConstants.ORDER_STATUE_ENTER);
			query.setParameter("mbrIdOid", mbrOid + "%");

			List<?> list = query.list();

			if (list.size() == 0)
				outBag.put("TABLE", 0, "MBR_ID", "");

			for (int i = 0; i < list.size(); i++) {
				UnusedCashOutput unusedCashOutput = (UnusedCashOutput) list.get(i);

				CorrBankAccount corrBankAccount = unusedCashOutput.getCorrBankAccount();
				String mbrIdOid = unusedCashOutput.getMbrIdOid();
				String currCodeOid = unusedCashOutput.getCurrCodeOid();
				String currCode = CashUtil.getCurrCodeFromOid(currCodeOid);

				CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccount.getObjid(), mbrIdOid, currCodeOid);
				BigDecimal corrbalance = new BigDecimal(0);

				if (inBag.get("ORG_CLASS").toString().equals(KSPConstants.IHRACCI)) {
					if (StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccount.getAccountNo())) {
						corrbalance = CashUtil.getNetBalance(corrBankAccount.getObjid(), mbrIdOid);
					}
				}
				else {
					corrbalance = corrBankBalance.getBalance();
				}

				String memberId = null;
				SP memberIdSP = CashUtil.call_ACCOUNT_GET_MEMBER("", mbrIdOid);
				if (memberIdSP.existsKey("MBR_ID"))
					memberId = memberIdSP.getAsString("MBR_ID");

				outBag.put("TABLE", i, "MBR_ID", memberId);

				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());

				outBag.put("TABLE", i, "CORR_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "CORR_BANK_ACC", corrBankAccount.getAccountNo());
				outBag.put("TABLE", i, "BALANCE", corrbalance.toString());
				outBag.put("TABLE", i, "BAL_CURRENCY", currCode);

				outBag.put("TABLE", i, "VALOR_DATE", unusedCashOutput.getValorDate());
				outBag.put("TABLE", i, "AMOUNT", unusedCashOutput.getAmount().toString());
				outBag.put("TABLE", i, "CURRENCY", currCode);

				spCorrBank = CashUtil.getBranchInfo(unusedCashOutput.getRcvBankBranchOid());
				outBag.put("TABLE", i, "RCV_BANK", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("TABLE", i, "RCV_BANK_CODE", spCorrBank.getAsString("BANK_CODE"));
				outBag.put("TABLE", i, "RCV_BANK_BRANCH", spCorrBank.getAsString("BANK_BRANCH_NAME"));
				outBag.put("TABLE", i, "RCV_BANK_BRANCH_CODE", spCorrBank.getAsString("BANK_BRANCH_CODE"));

				outBag.put("TABLE", i, "RCV_ACCOUNT", unusedCashOutput.getRcvAccountNo());
				outBag.put("TABLE", i, "DESCRIPTION", unusedCashOutput.getDescription());
				outBag.put("TABLE", i, "OBJID", unusedCashOutput.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB18_GET_MEMBER_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MB18_GET_MEMBER_BALANCE)
 public static CSBag getMemberBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String mbrId = inBag.get("MBR_ID").toString();
			String corrBank = "", corrBankBranchCode = "", corrBankAccNo = "";

			if (inBag.existsBagKey("CORRBANK"))
				corrBank = inBag.get("CORRBANK").toString();

			if (inBag.existsBagKey("CORRBANK_BRANCH_CODE"))
				corrBankBranchCode = inBag.get("CORRBANK_BRANCH_CODE").toString();

			if (inBag.existsBagKey("CORRBANK_ACCOUNT"))
				corrBankAccNo = inBag.get("CORRBANK_ACCOUNT").toString();

			String corrBankAccOid = "";
			CorrBankAccount corrBankAccount = null;

			if (corrBankAccNo.equals("")) {
				Query<?> query = session
						.createQuery("select cba from CorrBankAccount cba where cba.corrBankAccType.corrBankAccTypeCode =:corrBankAccTypeCode");
				query.setParameter("corrBankAccTypeCode", inBag.get("ORG_CLASS").toString().equals(KSPConstants.IHRACCI)
						? CashConstants.temettuCorrBankAccTypeCode : CashConstants.bedelliCorrBankAccTypeCode);
				List<?> list = query.list();
				if (list.size() > 0) {
					corrBankAccOid = ((CorrBankAccount) list.get(0)).getObjid();
					corrBankAccNo = ((CorrBankAccount) list.get(0)).getAccountNo();
				}
			}

			if (!corrBank.equals("") && !corrBankBranchCode.equals("")) {
				String bankBranchOid = CashUtil.getBranchOid(corrBank, corrBankBranchCode);
				corrBankAccount = CashUtil.getCorrBankAcc(bankBranchOid, corrBankAccNo);

				if (corrBankAccount != null) {
					corrBankAccOid = corrBankAccount.getObjid();
					corrBankAccNo = corrBankAccount.getAccountNo();
				}
			}
			SP spMember = CashUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");

			outBag.put("MBR_TITLE", spMember.getAsString("MBR_TITLE"));

			CorrBankBalance corrBankBalance = CashUtil.getCorrBankBalance(corrBankAccOid, spMember.getAsString("MBR_OID"), "");

			BigDecimal corrbalance = new BigDecimal(0);

			if (StringUtils.equals(KSPConstants.MKK_CODE, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString())) {
				corrbalance = corrBankBalance.getBalance();
			}
			else {
				if (inBag.get("ORG_CLASS").toString().equals(KSPConstants.IHRACCI) &&
						StringUtils.contains(CashConstants.CORRBANK_IHRACCI_HESAP, corrBankAccNo)) {
					corrbalance = CashUtil.getNetBalance(corrBankAccOid, spMember.getAsString("MBR_OID"));

				}
				else
					corrbalance = corrBankBalance.getBalance();
			}

			if (corrBankBalance.getCorrBankAccount() != null)
				corrBankAccount = corrBankBalance.getCorrBankAccount();

			if (corrbalance.compareTo(new BigDecimal(0)) == 1) {
				corrBankAccount = corrBankBalance.getCorrBankAccount();

				SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());

				outBag.put("CORRBANK", spCorrBank.getAsString("BANK_CODE"));
				outBag.put("CORRBANK_NAME", spCorrBank.getAsString("BANK_NAME"));
				outBag.put("CORRBANK_BRANCH_CODE", spCorrBank.getAsString("BANK_BRANCH_CODE"));
				outBag.put("CORRBANK_BRANCH_NAME", spCorrBank.getAsString("BANK_BRANCH_NAME"));
				outBag.put("CORRBANK_ACCOUNT", corrBankAccount.getAccountNo());
				outBag.put("BALANCE", corrbalance.toString());
				outBag.put("CURR_CODE", CashUtil.getCurrCodeFromOid(corrBankBalance.getCurrCodeOid()));
			}
			else {
				if (corrBankAccount == null) {
					corrBankAccount = CashUtil.getCorrBankAcc("", "");
				}

				if (corrBankAccount != null) {
					SP spCorrBank = CashUtil.getBranchInfo(corrBankAccount.getBankBranchCodeOid());
					outBag.put("CORRBANK", spCorrBank.getAsString("BANK_CODE"));
					outBag.put("CORRBANK_NAME", spCorrBank.getAsString("BANK_NAME"));
					outBag.put("CORRBANK_BRANCH_CODE", spCorrBank.getAsString("BANK_BRANCH_CODE"));
					outBag.put("CORRBANK_BRANCH_NAME", spCorrBank.getAsString("BANK_BRANCH_NAME"));
					outBag.put("CORRBANK_ACCOUNT", corrBankAccount.getAccountNo());
					outBag.put("CURR_CODE", CashUtil.getCurrCodeFromOid(corrBankAccount.getCurrCodeOid()));
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e.getMessage());
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MB18_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);

			String purpose = inBag.get("PURPOSE").toString();

			spIn.put("RECEIVER", KSPConstants.MKK_CODE);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spIn.put("TYPE", KSPConstants.CASH);

			if (purpose.equals("1"))
				spIn.put("PURPOSE", CashConstants.PURPOSE_UNUSED_CASH_OUTPUT_ENTRY);
			else if (purpose.equals("2"))
				spIn.put("PURPOSE", CashConstants.PURPOSE_UNUSED_CASH_OUTPUT_APPROVE);
			else if (purpose.equals("3"))
				spIn.put("PURPOSE", CashConstants.PURPOSE_UNUSED_CASH_OUTPUT_CANCEL);

			SP spMessOut = createMessage(inBag, KSPConstants.CASH, spIn.getAsString("PURPOSE"));

			spIn.put("MESSAGE_ID", spMessOut.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", spMessOut.getAsString("MESSAGE_OID"));
			spIn.put("ORDER_INDEX", "1");

			SP orderResult = new SP();
			String msgId = spMessOut.getAsString("MESSAGE_ID");
			if (purpose.equals("1")) {
				// Giriş işlemleri
				if (spIn.get("AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) != 1)
					ExceptionHandler.throwCSException("Lütfen tutar giriniz!");

				String rcvAccount = spIn.getAsString("RCV_ACCOUNT_NO");
				String rcvBankCode = spIn.getAsString("RCV_BANK_CODE");

				if (rcvBankCode.equals("0132") && !rcvAccount.equals("") && rcvAccount.trim().substring(0, 4).equals("4084"))
					ExceptionHandler.throwCSException("Alıcı hesap numarası '4084' ile başlayamaz!");

				MB18.insertUnusedCashOutput(spIn);
			}
			else if (purpose.equals("2")) {
				// Onay İşlemleri
				boolean checked = false;
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1")) {
						checked = true;
						spIn.setServiceName(MksServiceEnum.CASH_APPROVE_UNUSED_CASH_OUTPUT);
						spIn.put("ROWNUM", i);
						try {
							ServiceExecuter.executeInNewTx(spIn);
							orderResult.put("LIST", i + 1, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", i + 1, "MESSAGE_ID", msgId);
							orderResult.put("LIST", i + 1, "ORDER_NO", i);
							orderResult.put("LIST", i + 1, "ERROR_DETAILS", KSPConstants.NOTIFY_SUCCESS_MESSAGE);
						}
						catch (KSPException e) {
							try {
								CashUtil.makeNotificationNewTx(e.getCode(), spIn);
								orderResult.put("LIST", i + 1, "ERROR_CODE", e.getCode());
								orderResult.put("LIST", i + 1, "MESSAGE_ID", msgId);
								orderResult.put("LIST", i + 1, "ORDER_NO", i);
								orderResult.put("LIST", i + 1, "ERROR_DETAILS", e.getMessage());
							}
							catch (KSPException e1) {
								orderResult.put("LIST", i + 1, "ERROR_CODE", e.getCode());
								orderResult.put("LIST", i + 1, "MESSAGE_ID", msgId);
								orderResult.put("LIST", i + 1, "ORDER_NO", i);
								orderResult.put("LIST", i + 1, "ERROR_DETAILS", e.getMessage());
							}
						}
					}
					else {
						orderResult.put("LIST", i + 1, "ERROR_CODE", "");
						orderResult.put("LIST", i + 1, "MESSAGE_ID", "");
						orderResult.put("LIST", i + 1, "ORDER_NO", "");
						orderResult.put("LIST", i + 1, "ERROR_DETAILS", "Emir işlenmemiştir");
					}
				}

				if (!checked)
					ExceptionHandler.throwCSException("Onay işleminin gerçekleşmesi için en az bir kaydı ekranın sol tarafından işaretleyiniz");
			}
			else if (purpose.equals("3")) {
				// İptal İşlemleri
				boolean checked = false;
				for (int i = 0; i < spIn.getSize("TABLE"); i++) {
					if (spIn.getAsString("TABLE", i, "CHECK").equals("1")) {
						checked = true;
						spIn.setServiceName(MksServiceEnum.CASH_APPROVE_UNUSED_CASH_OUTPUT);
						spIn.put("ROWNUM", i);
						MB18.cancelUnusedCashOutput(spIn);
					}
				}

				if (!checked)
					ExceptionHandler.throwCSException("İptal işleminin gerçekleşmesi için en az bir kaydı ekranın sol tarafından işaretleyiniz");
			}

			StringBuilder message = new StringBuilder(
					"Mesajınız " + spMessOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir. \n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") + "   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DETAILS") + "\n");
			}

			createScreenMessage(outBag, message.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
