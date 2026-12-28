/*
 * Created on 31.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.tvs;

import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Cash)
public class MBWS {
	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void dispatch_validate(SP spin) throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.MB_WS_HANDLER, validatorMethod = "dispatch_validate")
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		spIn.put("ORDER_INDEX", 0);
		try {

			String purpose = spIn.getAsString("PURPOSE");
			if (purpose.equals(CashConstants.PURPOSE_DVP_CASH_ENTRY)) {
				MB10WS.processMessageDVPCashEntry(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_DIVIDENT_PAYMENT_CONFIRM)) {
				MB10WS.processMessageDividendPaymentConfirm(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_DIVIDENT_PAYMENT_DEPOSIT)) {
				MB10WS.processMessageDividendPaymentDeposit(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_CONFIRM_NPAR_REPAYMENT_CASH_ENTRY)) {
				MB10WS.processMessageDividendPaymentDepositReturn(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_ALLOTMENT_RIGHT_MEMBER)) {
				MB10WS.processMessageAllotmentRightMbr(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_CONFIRM_ALLOTMENT_RIGHT_ENTRY)) {
				MB10WS.processMessageConfirmAllotmentRightEntry(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_CONFIRM_MEMBER_UNUSED_CASH_ENTRY)) {
				MB10WS.processMessageConfirmMemberUnusedCashEntry(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_REDEMPTION_PAYMENT_DEPOSIT)) {
				MB10WS.processMessageRedemptionTrans(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_CONFIRM_REDEMPTION_PAYMENT_ENTRY)) {
				MB10WS.processMessageConfirmRedemptionPaymentEntry(spIn);
			}
			else if (purpose.equals(CashConstants.PURPOSE_INFORM_CORRBANK_ACC_BALANCE)) {
				MB28WS.processMessageInformCorrBankAccBalance(spIn);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			CashUtil.makeNotificationNewTx(new KSPException(e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}