package tr.com.mkk.ksp.ecommodity.oi;


import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Ecommodity)
public class US140WS {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_NEW_BLOCKAGE)
	public SP sellOperation(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.ELUS_US140_MAKE_NEW_BLOCKAGE);
			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_CANCEL_BLOCKAGE)
	public SP buyOperation(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.ELUS_US140_MAKE_CANCEL_BLOCKAGE);
			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}