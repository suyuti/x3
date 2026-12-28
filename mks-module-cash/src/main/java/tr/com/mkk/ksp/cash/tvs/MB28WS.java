package tr.com.mkk.ksp.cash.tvs;

import tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument;
import tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MB28WS {
	/**
	 * MB28 - Muhabir Banka Bakiye Bilgilerini Gönder
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageInformCorrBankAccBalance(SP spIn) throws KSPException {

		try {
			String xmlMessage = spIn.getAsString("XML");
			tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction mess = null;

			try {
				mess = ((CashTransactionDocument) Tools.unmarshal(xmlMessage)).getCashTransaction();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.X001_errorCode, "");
			}

			tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody cashTransactionBody = mess
					.getCashTransactionBody();

			int tradeMessageBodySize = cashTransactionBody.getInformCorrbankAccBalance().sizeOfMKKAccountNoArray();

			SP informCorrbankAccBalanceSP = new SP();

			for (int i = 0; i < tradeMessageBodySize; i++) {
				InformCorrbankAccBalance informCorrbankAccBalance = cashTransactionBody.getInformCorrbankAccBalance();

				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "ORDER_INDEX", i + 1);
				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "MKK_ACCOUNTNO", informCorrbankAccBalance.getMKKAccountNoArray(i));
				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "TOTAL_BALANCE", informCorrbankAccBalance.getTotalBalanceArray(i));
				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "CURRENCY_CODE", informCorrbankAccBalance.getCurrencyArray(i));
				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "BALANCE_DATE", informCorrbankAccBalance.getBalanceDateArray(i));
				informCorrbankAccBalanceSP.put("BALANCE_LIST", i, "BALANCE_TIME", informCorrbankAccBalance.getBalanceTimeArray(i));
			}

			informCorrbankAccBalanceSP.putAll(spIn);
			informCorrbankAccBalanceSP.setServiceName(MksServiceEnum.CACHE_MB28_PROCESS_MESSAGE_INFORM_CORRBANKACC_BALANCE);
			ServiceExecuter.executeInNewTx(informCorrbankAccBalanceSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}