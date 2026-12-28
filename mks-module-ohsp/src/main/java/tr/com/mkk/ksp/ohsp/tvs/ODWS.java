package tr.com.mkk.ksp.ohsp.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.OHSP)
public class ODWS {

	@MksService(serviceName = MksServiceEnum.OD_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String purpose = spIn.getAsString("PURPOSE");

			if (purpose.equals(OhspConstants.PURPOSE_PRE_OFFER_OD))
				OD10WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_PRE_OFFER_CANCEL_OD))
				OD12WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_PRE_OFFER_CONTROL_OD))
				OD14WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_MAKE_CONTRACT_OD))
				OD16WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_CLOSE_OD))
				OD18WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_RENEWAL_CONTRACT_OD))
				OD19WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_INFO_INCREASE))
				OD20WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_INFO_INCREASE_CANCEL))
				OD22WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_CANCEL))
				OD28WS.processMesssage(spIn);
			else if (purpose.equals(OhspConstants.PURPOSE_OD_ACC_REG_INFOS))
				OD30WS.processMesssage(spIn);
			else
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Unknown purpose");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}