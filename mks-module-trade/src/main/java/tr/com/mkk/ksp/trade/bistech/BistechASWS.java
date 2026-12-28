package tr.com.mkk.ksp.trade.bistech;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class BistechASWS implements KSPConstants {

	/**
	 * BISTECH_AS_WS_HANDLER
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.BISTECH_AS_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String messagePurpose = spIn.getAsString("PURPOSE");

			if (messagePurpose.equals(TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV)) {
				// AS110 Alım Satım Net Dosya Bilgilerinin Aktarımı Nasdaq
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_NET);
				AS110WS.createTradeCSV(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)) {
				// AS112 Alım Satım Net Düzeltme Bilgilerinin Alınması - Nasdaq
				AS112WS.tradeCorrectionCSV(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV_BRUT)) {
				// AS140 Alım Satım Brüt Dosya Bilgilerinin Aktarımı Nasdaq
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_BRUT);
				AS110WS.createTradeCSV(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT)) {
				// //AS142 Alım Satım Brüt Düzeltme Bilgilerinin Alınması -
				// Nasdaq
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_BRUT);
				AS112WS.tradeCorrectionCSV(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_DISTRIBUTE_SETTL_RCV)) {
				// AS120 TAKASBANK NET ALACAK DAĞITIMI
				AS120WS.creditDistribution(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_DISTRIBUTE_SETTL_RCV_BRUT)) {
				// AS150 TAKASBANK BRUT ALACAK DAĞITIMI
				AS120WS.creditDistribution(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_BISTECH_BALANCE_INFOS)) {
				// NSDQ04 - Bakiye Bilgilerinin Alınması - Nasdaq
				BalanceQueryWS.bistechBalanceQuery(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_RETURN_DEBIT_CLEARING)) {

				AS121WS.process(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_DISTRIBUTE_SETTL_SEMN)) {

				AS121WS.process(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.PURPOSE_DISTRIBUTE_SETTL_SEMN_BRUT)) {

				AS121WS.process(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.AS151_PURPOSE_RETURN_DEBIT_CLEARING_BRUT)) {

				AS121WS.process(spIn);
			}
			else if (messagePurpose.equals(TradeConstants.BISTECH_ACK_NACK_ERROR_NOTIF) || messagePurpose.equals(TradeConstants.BISTECH_ACK_NACK_SUCCESS_NOTIF)) {

				AS122WS.process(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}
