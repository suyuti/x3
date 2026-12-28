package tr.com.mkk.ksp.generalassembly.kap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class KAPGKCancelProcessWS {

	public static SP cancelProcess(SP spin) throws KSPException {
		SP operationSP = new SP();
		try {
			operationSP.putAll(spin);
			operationSP.setServiceName(MksServiceEnum.GK_CANCEL_GK_INFO);
			operationSP = ServiceExecuter.execute(operationSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return operationSP;
	}

}
