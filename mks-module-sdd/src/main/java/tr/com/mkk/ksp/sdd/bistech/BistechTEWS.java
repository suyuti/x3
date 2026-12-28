package tr.com.mkk.ksp.sdd.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.SDD)
public class BistechTEWS {

	/**
	 * BISTECH_TE_WS_HANDLER
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_TE_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String purpose = spIn.getAsString("PURPOSE");

			if (purpose.equals(SddConstants.PURPOSE_SEND_MBR_SEC_DEFAULTS)) {
				TE100WS.processMesssage(spIn);
			}
			else if (purpose.equals(SddConstants.PURPOSE_SEND_MBR_SEC_DEFAULTS_REPO)) {
				TE110WS.processMesssage(spIn);
			}
			else if (purpose.equals(SddConstants.PURPOSE_NEW_SEC_DEFAULT_CONTRACT)) {
				TE140WS.processMesssage(spIn);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}