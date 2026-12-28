package tr.com.mkk.ksp.ecommodity.trade.turib;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.EcommodityTrade)
public class US245WS implements KSPConstants {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.TURIB_CANCEL_CONTRACT)
	public SP cancelContract(SP spIn) throws KSPException {
		try {
			spIn.setServiceName(MksServiceEnum.US245_ELUS_CANCEL_CONTRACT);

			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}