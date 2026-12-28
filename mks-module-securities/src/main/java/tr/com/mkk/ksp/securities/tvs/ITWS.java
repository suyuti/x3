/*
 * Created on 19.Nis.2004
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
 * İntifa web servis sınıfı, girilen mesaj amacına göre ilgili web servisi(intifa ekleme/intifa iptal) çağrılır
 * 
 * @author Özlem Ataş
 *
 */
@Component(name = MksComponent.Securities)
public class ITWS {

	// IT10 PURPOSE GROUP
	public static final String PURPOSE_NEW_USUFRUCT = "NEW_USUFRUCT";
	public static final String PURPOSE_DELETE_USUFRUCT = "REMOVE_USUFRUCT";

	/**
	 * <b>Servis adi: </b>IT_WS_HANDLER <br>
	 * <b>Amac: </b>İntifa web servisi dispatch metodu <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PURPOSE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IT_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		try {
			if (purpose.equals(PURPOSE_NEW_USUFRUCT)) {
				IT10WS.processMesssage(spIn);
			}
			else if (purpose.equals(PURPOSE_DELETE_USUFRUCT)) {
				IT12WS.processMesssage(spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.");
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}