package tr.com.mkk.ksp.etf.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.etf.internal.ETFConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * BF_WS_HANDLER
 * 
 *
 * WebService üzerinden gelen mesajların mesaj işlevine göre uygun service lere yönlendirilmesi için yazılmış sınıf.
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BFWS {

	/**
	 * Gelen Purpose Bilgisine Göre Yönlendirme İşlemini Yapması İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BF_WS_HANDLER)
	public SP dispatch(SP inSp) throws KSPException {

		String reference = inSp.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {
			String purpose = inSp.getAsString("PURPOSE");

			if (purpose.equals(ETFConstants.BF10_PURPOSE) || purpose.equals(ETFConstants.BF10_PURPOSE_2)) {
				BF10WS.processMessage(inSp);
			}
			else if (purpose.equals(ETFConstants.BF12_PURPOSE)) {
				BF12WS.processMessage(inSp);
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");
		return null;
	}

}