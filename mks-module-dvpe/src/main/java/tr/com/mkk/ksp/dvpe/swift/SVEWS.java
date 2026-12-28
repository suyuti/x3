package tr.com.mkk.ksp.dvpe.swift;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SVEWS {
	/**
	 * SVE_WS_HANDLER
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		SP spOut = new SP();

		try {
			if (purpose.equals(DVPEConstants.PURPOSE_SVE10_NEW_ENTRY)) {
				spOut = SVE12WS.processMT541MT543NewMsg(spIn);
			}
			else if (purpose.equals(DVPEConstants.PURPOSE_SVE18_CANCEL_FOP_ENTRY)) {
				spOut = SVE12WS.processMT541MT543CancelMsg(spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		return spOut;
	}
}