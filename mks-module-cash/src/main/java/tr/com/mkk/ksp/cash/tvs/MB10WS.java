/*
 * Created on 17.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.tvs;

import tr.com.mkk.ksp.cash.MB10;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class MB10WS {
	/**
	 * MB10 - ŞARTLI VİRMAN GİRİŞ
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageDVPCashEntry(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry dvpCashEntry = mess
				.getCashTransactionBody().getDVPCashEntry();

		try {
			spIn.put("INST_REF_NO", dvpCashEntry.getInstRefNo().toString());
			spIn.put("TRANSFER_DATE", dvpCashEntry.getTransferDate().toString());
			spIn.put("TRANSFER_TIME", dvpCashEntry.getTransferTime().toString());
			spIn.put("AMOUNT", dvpCashEntry.getAmount());
			spIn.put("CURR_CODE", dvpCashEntry.getCurrencyCode().toString());
			spIn.put("RCV_MBR_ID", dvpCashEntry.getRcvInstCode().toString());
			spIn.put("CONTRACT_NO", dvpCashEntry.getDVPContractNo().toString());
			spIn.put("VALOR_DATE", dvpCashEntry.getValueDate().toString());
			spIn.put("PROCESS_TYPE", KSPConstants.DVP_DUECASH_OP_STAT_GIRIS);
			spIn.put("REASON_CODE", KSPConstants.DVP_REASON_BORC_KAPATMA);
			spIn.put("ORDER_INDEX", "1");

			MB10.processOrderDVPCashEntry(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MB10 - BEDELLİ KARŞILIKLARINI YATIRAN ÜYELERİ İLET
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageAllotmentRightMbr(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr allotRightMbr = mess
				.getCashTransactionBody().getAllotmentRightMbr();

		try {
			spIn.put("VALOR_DATE", allotRightMbr.getValueDate().toString());
			spIn.put("CORRBANK_CODE", allotRightMbr.getCorrespondentBankCode().toString());
			spIn.put("CORRBANK_BRANCH_CODE", allotRightMbr.getCorrespondentBankBranchCode().toString());
			spIn.put("MKK_ACCOUNT_NO", allotRightMbr.getMKKAccountNo().toString());
			spIn.put("INST_CODE", allotRightMbr.getInstCode().toString());
			spIn.put("CURRENCY_CODE", allotRightMbr.getCurrency().toString());
			spIn.put("AMOUNT", allotRightMbr.getAmount().toString());
			spIn.put("TAKAS_FISNO", allotRightMbr.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", allotRightMbr.getTakasbankFisTarihi().toString());
			spIn.put("ORDER_INDEX", "1");

			MB10.processOrderAllotmentRightMbr(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MB10 - BEDELLİ KARŞILIKLARINI YATIRAN ÜYELERİ İLET
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageConfirmAllotmentRightEntry(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry confirmAllotmentRightEntry = mess
				.getCashTransactionBody().getConfirmAllotmentRightEntry();

		try {
			spIn.put("PAYMENT_REFNO", confirmAllotmentRightEntry.getMKKPaymentRefNo().toString());
			spIn.put("ERROR_CODE", confirmAllotmentRightEntry.getHataKodu().toString());
			spIn.put("TAKAS_FISNO", confirmAllotmentRightEntry.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", confirmAllotmentRightEntry.getTakasbankFisTarihi().toString());
			spIn.put("ORDER_INDEX", "1");

			MB10.processOrderConfirmAllotmentRightEntry(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * MB10 - TEMETTÜ İÇİN YATIRILAN
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageDividendPaymentDeposit(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit dividendPaymentDeposit = mess
				.getCashTransactionBody().getDividendPaymentDeposit();

		try {

			spIn.put("VALOR_DATE", dividendPaymentDeposit.getValueDate().toString());
			spIn.put("CORRBANK_CODE", dividendPaymentDeposit.getCorrespondentBankCode().toString());
			spIn.put("CORRBANK_BRANCH_CODE", dividendPaymentDeposit.getCorrespondentBankBranchCode().toString());
			spIn.put("MKK_ACCOUNT_NO", dividendPaymentDeposit.getMKKAccountNo().toString());
			spIn.put("CURRENCY_CODE", dividendPaymentDeposit.getCurrency().toString());
			spIn.put("AMOUNT", dividendPaymentDeposit.getAmount().toString());
			spIn.put("TAKAS_FISNO", dividendPaymentDeposit.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", dividendPaymentDeposit.getTakasbankFisTarihi().toString());
			spIn.put("SENDER_BANK_CODE", dividendPaymentDeposit.getSenderBankCode().toString());
			spIn.put("SENDER_BANK_BRANCH_CODE", dividendPaymentDeposit.getSenderBankBranchCode().toString());
			spIn.put("EFT_INQUIRY_NO", dividendPaymentDeposit.isSetEFTInquiryNo() ? dividendPaymentDeposit.getEFTInquiryNo().toString() : "");
			spIn.put("EFT_EXPLANATION", dividendPaymentDeposit.getEFTExplanation().toString());
			spIn.put("ORDER_INDEX", 1);

			MB10.processOrderDividendPaymentDeposit(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static SP processMessageDividendPaymentDepositReturn(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry dividendPaymentDepositReturn = mess
				.getCashTransactionBody().getConfirmNparRepaymentCashEntry();

		try {

			spIn.put("VALOR_DATE", dividendPaymentDepositReturn.getValueDate().toString());
			spIn.put("EFT_INQUIRY_NO", dividendPaymentDepositReturn.getEFTInquiryNo().toString());
			spIn.put("ERROR_CODE", dividendPaymentDepositReturn.getHataKodu().toString());
			spIn.put("ORDER_INDEX", 1);

			MB10.processOrderDividendPaymentDepositReturn(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MB10 - TEMETTÜ ÖDEME ONAY
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageDividendPaymentConfirm(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm dividendPaymentConfirm = mess
				.getCashTransactionBody().getDividendPaymentConfirm();
		try {
			spIn.put("PAYMENT_REFNO", dividendPaymentConfirm.getMKKPaymentRefNo().toString());
			spIn.put("TAKAS_FISNO", dividendPaymentConfirm.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", dividendPaymentConfirm.getTakasbankFisTarihi().toString());
			spIn.put("ERROR_CODE", dividendPaymentConfirm.getHataKodu().toString());
			spIn.put("ORDER_INDEX", 1);

			MB10.processOrderDividendPaymentConfirm(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * MB10 - BEDELLİ KARŞILIKLARINI YATIRAN ÜYELERİ İLET
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageConfirmMemberUnusedCashEntry(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		try {

			tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry confirmMemberUnusedCashEntry = mess
					.getCashTransactionBody().getConfirmMemberUnusedCashEntry();

			spIn.put("PAYMENT_REFNO", confirmMemberUnusedCashEntry.getMKKPaymentRefNo().toString());
			spIn.put("ERROR_CODE", confirmMemberUnusedCashEntry.getHataKodu().toString());
			spIn.put("TAKAS_FISNO", confirmMemberUnusedCashEntry.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", confirmMemberUnusedCashEntry.getTakasbankFisTarihi().toString());
			spIn.put("ORDER_INDEX", "1");

			MB10.processOrderConfirmMemberUnusedCashEntry(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MB10 - DIBS ITFA/KUPON BEDELLERİNİ İLET
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageRedemptionTrans(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit paymentDeposit = mess
				.getCashTransactionBody().getRedemptionPaymentDeposit();

		try {
			spIn.put("VALOR_DATE", paymentDeposit.getValueDate());
			spIn.put("CORRBANK_CODE", paymentDeposit.getCorrespondentBankCode());
			spIn.put("CORRBANK_BRANCH_CODE", paymentDeposit.getCorrespondentBankBranchCode());
			spIn.put("MKK_ACCOUNT_NO", paymentDeposit.getMKKAccountNo());
			spIn.put("CURRENCY_CODE", paymentDeposit.getCurrency());
			spIn.put("ISIN", paymentDeposit.getISIN());
			spIn.put("AMOUNT", paymentDeposit.getAmount().toString());
			spIn.put("TAKAS_FISNO", paymentDeposit.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", paymentDeposit.getTakasbankFisTarihi());
			spIn.put("EFTExplanation", paymentDeposit.getEFTExplanation());
			spIn.put("ORDER_INDEX", "1");

			// 6. İhraçcı üye kodu = Muhabir banka hesabının hesap tipi 14 ise
			// TCMB; 15 ise MKK

			String accTypeCode = CashUtil.getCorrbankAccountTypeByAccountNo(new SP().put("ACCOUNT_NO", paymentDeposit.getMKKAccountNo().toString()))
					.getAsString("ACCOUNT_TYPE");

			String insCode = "";
			if (accTypeCode.equals(CashConstants.itfaBankAccTypeCode)) {
				insCode = CashConstants.MERKEZ_BANKASI_UYE_KODU;

			}
			else if (accTypeCode.equals(CashConstants.hczItfaCorrBankAccTypeCode)) {
				insCode = KSPConstants.MKK_CODE;
			}

			spIn.put("INST_CODE", insCode);
			MB10.processRedemptionTrans(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * MB10 - BEDELLİ KARŞILIKLARINI YATIRAN ÜYELERİ İLET
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageConfirmRedemptionPaymentEntry(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

		try {
			mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		try {

			tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment paymentDeposit = mess
					.getCashTransactionBody().getConfirmRedemptionPayment();
			spIn.put("PAYMENT_REFNO", paymentDeposit.getMKKPaymentRefNo().toString());
			spIn.put("TAKAS_FISNO", paymentDeposit.getTakasbankFisNo().toString());
			spIn.put("TAKAS_FIS_TARIH", paymentDeposit.getTakasbankFisTarihi().toString());
			spIn.put("ERROR_CODE", paymentDeposit.getHataKodu().toString());
			spIn.put("ORDER_INDEX", "1");
			MB10.redemptionPaymentEntryConfirm(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}