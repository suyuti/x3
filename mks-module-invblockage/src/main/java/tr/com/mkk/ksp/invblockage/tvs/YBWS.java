/*
 * Created on 11.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YBWS {
	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void dispatch_validate(SP spIn) throws KSPException {
	}

	/**
	 * Web Servis: YB_WS_HANDLER
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.YB_WS_HANDLER, validatorMethod = "dispatch_validate")
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(YBConstants.PURPOSE_YB10))
			YB10WS.processMesssage(spIn);
		else if (purpose.equals(YBConstants.PURPOSE_YB22))
			YB22WS.processMesssage(spIn);
		else if (purpose.equals(YBConstants.PURPOSE_YB26))
			YB26WS.processMesssage(spIn);

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}