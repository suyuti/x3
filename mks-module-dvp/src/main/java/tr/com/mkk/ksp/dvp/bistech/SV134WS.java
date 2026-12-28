package tr.com.mkk.ksp.dvp.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.SV134;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SV134WS {

	public static SP processMessage(SP spin) throws KSPException {
		try {

			MkkLogger.log(MkkLevel.INFO, "SV134WS emir : MESSAGE_OID : " + spin.getAsString("MESSAGE_OID") + "TX_ID : " + spin.getAsString("TX_ID"));

			SV134.saveBistechMessageDetails(spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}