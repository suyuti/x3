package tr.com.mkk.ksp.rightusing.kap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class KAPHKUpdateProcessWS {

	public static SP updateProcess(SP spin) throws KSPException {
		SP operationSP = new SP();
		try {
			operationSP.putAll(spin);
			operationSP.setServiceName(MksServiceEnum.KAP4_SEC_RIGHT_USING_UPDATE_OPERATION);
			operationSP = ServiceExecuter.execute(operationSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return operationSP;
	}

	public static SP updateBistProcess(SP spin) throws KSPException {
		SP operationSP = new SP();
		try {
			operationSP.putAll(spin);
			operationSP.setServiceName(MksServiceEnum.KAP4_SEC_RIGHT_USING_BIST_UPDATE_OPERATION);
			operationSP = ServiceExecuter.execute(operationSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return operationSP;
	}
}