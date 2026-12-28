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
public class BistechMKTRWS implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.BISTECH_MKTR_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {
			String messagePurpose = spIn.getAsString("PURPOSE");

			// MKTR110
			if (messagePurpose.equals(TradeConstants.MKTR110_PURPOSE_SEND_SETTL_INFO_CSV_MKTR_110)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_MKTR);
				AS110WS.createTradeCSV(spIn);
			}
			// MKTR112
			else if (messagePurpose.equals(TradeConstants.MKTR112_PURPOSE_SEND_SETTL_INFO_CSV_MKTR_112)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_MKTR);
				MKTR112WS.processMktrKtTransfer(spIn);
			}
			// MKTR110 Borç Alacak Dağıtım
			else if (messagePurpose.equals(TradeConstants.MKTR_DEBT_DISTRIBUTION_REFUND)) {
				spIn.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_MKTR);
				MKTR120WS.creditDistribution(spIn);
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