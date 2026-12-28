/*
 * Created on 28.Nis.2004
 *
 */
package tr.com.mkk.ksp.securities.tvs;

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
 * @author bsavurur
 * @author Özlem Ataş
 *
 */

@Component(name = MksComponent.Securities)
public class SecuritiesWS {

	public static final String PURPOSE_NEW_PRICE = "NEW_PRICE";
	public static final String PURPOSE_DELETE_PRICE = "DELETE_PRICE";

	/**
	 * <b>Servis adi: </b>SECURITIES_WS_HANDLER <br>
	 * <b>Amac: </b>Kıymet Fitar giris/cıkıs web servisleri dispatch metodudur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PURPOSE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {
			String purpose = spIn.getAsString("PURPOSE");

			if (purpose.equals(PURPOSE_NEW_PRICE)) {
				TM48WS.processPURPOSE_NEW_PRICE(spIn);
			}
			else if (purpose.equals(PURPOSE_DELETE_PRICE)) {
				TM48WS.processPURPOSE_DELETE_PRICE(spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}