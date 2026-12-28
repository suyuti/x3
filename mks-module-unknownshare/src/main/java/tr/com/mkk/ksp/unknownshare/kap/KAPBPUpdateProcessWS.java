package tr.com.mkk.ksp.unknownshare.kap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class KAPBPUpdateProcessWS {

	public static void updateProcess(SP spin) throws KSPException {
		try {
			SP operationSP = new SP();
			operationSP.putAll(spin);
			operationSP.setServiceName(MksServiceEnum.KAP4_LOT_CONVERSION_UPDATE_OPERATION);
			ServiceExecuter.execute(operationSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
