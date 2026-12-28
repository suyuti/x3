package tr.com.mkk.ksp.pon.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * WebService Dispatcher Class
 * 
 * @author vdogan
 * 
 */
@Component(name = MksComponent.Pon)
public class HAWS {

	@MksService(serviceName = MksServiceEnum.HA_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {
		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(PonConstants.PURPOSE_NEW_PON) || purpose.equals(PonConstants.PURPOSE_CONFIRM_PON)
				|| purpose.equals(PonConstants.PURPOSE_CANCEL_PON)) {
			HA10WS.processMesssage(spIn);
		}
		else if (purpose.equals(PonConstants.PURPOSE_NEW_PON_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CONFIRM_PON_TRANSFER)
				|| purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER)) {
			HA14WS.processMesssage(spIn);
		}
		else if (purpose.equals(PonConstants.PURPOSE_NEW_UNKNOWN_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CONFIRM_UNKNOWN_TRANSFER)
				|| purpose.equals(PonConstants.PURPOSE_CANCEL_UNKNOWN_TRANSFER)) {
			HA18WS.processMesssage(spIn);
		}
		else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY)
				|| purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM)
				|| purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CANCEL)) {
			HA16WS.processMesssage(spIn);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}