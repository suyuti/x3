/*
 * Created on 19.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class BSWS {
	public static void dispatch_validate(SP spIn) throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.BS_WS_HANDLER, validatorMethod = "dispatch_validate")
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");
		SP spOut = null;

		try {
			if (purpose.equals(BSConstants.PURPOSE_BS40)) {
				spOut = BS40WS.processMessage(spIn);
				spOut = null;
			}
			else if (purpose.equals(BSConstants.PURPOSE_BS42)) {
				spOut = BS42WS.processMessage(spIn);
				spOut = null;
			}
			else if (purpose.equals(BSConstants.PURPOSE_NACK_BISTECH)) {
				spOut = BS52WS.processMessage(spIn);
				spOut = null;
			}
			else
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Unknown purpose");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return spOut;
	}
}