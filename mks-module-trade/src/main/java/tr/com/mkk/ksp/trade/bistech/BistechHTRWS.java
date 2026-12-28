package tr.com.mkk.ksp.trade.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class BistechHTRWS implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.BISTECH_HTR_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {
			String messagePurpose = spIn.getAsString("PURPOSE");

			// HTR10
			if (messagePurpose.equals(TradeConstants.HTR110_PURPOSE_CREATE_CSV_REPO)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_REPO);
				AS110WS.createTradeCSV(spIn);
			}	
			// HTR120
			else if (messagePurpose.equals(TradeConstants.HTR120_PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_REPO);
				HTR120WS.creditDistribution(spIn);
			}
			// HTR210
			else if (messagePurpose.equals(TradeConstants.HTR210_PURPOSE_SEND_SETTL_INFO_CSV_REPO_NEW)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_REPO);
				AS110WS.createTradeCSV(spIn);
			}
			// HTR212
			else if (messagePurpose.equals(TradeConstants.HTR212_PURPOSE_SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW)) {
				HTR212WS.processHtrKtTransfer(spIn);
			}
			else
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}