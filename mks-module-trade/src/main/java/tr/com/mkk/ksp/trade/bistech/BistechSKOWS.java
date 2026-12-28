package tr.com.mkk.ksp.trade.bistech;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_TYPE;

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
public class BistechSKOWS implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.BISTECH_SKO_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { PARAM_KEY_SENDER_REFERENCE, PARAM_KEY_SENDER_REF });

		MkkLogger.log(MkkLevel.INFO, PARAM_KEY_SENDER_REFERENCE + ": " + reference + " için WS işlemi başladı.");

		try {
			String messagePurpose = spIn.getAsString(PARAM_KEY_PURPOSE);

			// SKO110WS - Alım Satım Dosyası
			if (messagePurpose.equals(TradeConstants.SKO110_PURPOSE_SEND_SETTL_INFO_CSV_SKO_110)) {
				spIn.put(PARAM_KEY_SETTLEMENT_TYPE, KSPConstants.SETTLEMENT_TYPE_SKO);
				AS110WS.createTradeCSV(spIn);
			}
			// Borç Alacak Dağıtım
			else if (messagePurpose.equals(TradeConstants.SKO_DEBT_DISTRIBUTION_REFUND)) {
				SKO120WS.creditDistribution(spIn);
			}			
			// SKP112WS - Transfer Dosyası
			else if (messagePurpose.equals(TradeConstants.SKO112_PURPOSE_SEND_SETTL_INFO_CSV_SKO_112)) {
				SKO112WS.processSkoKtTransfer(spIn);
			}
			else
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, PARAM_KEY_SENDER_REFERENCE + ": " + reference + " için WS işlemi hatali bitti.", e);
		}

		MkkLogger.log(MkkLevel.INFO, PARAM_KEY_SENDER_REFERENCE + ": " + reference + " için WS işlemi bitti.");

		return new SP();
	}
}