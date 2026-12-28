package tr.com.mkk.oi;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

@Component(name = MksComponent.Online_Integration)
public class AccountAsyncService {

	@RemoteService
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ACCOUNT_GET_ASYNC_SERVICE_RESULT)
	public SP getAsyncServiceResult(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.OI_GET_ASYNC_SERVICE_RESULT);
		return ServiceExecuter.execute(spIn);
	}

	@RemoteService
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ACCOUNT_GET_NEXT_ASYNC_SERVICE_RESULT)
	public SP getNextAsyncServiceResult(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.OI_GET_NEXT_ASYNC_SERVICE_RESULT);
		return ServiceExecuter.execute(spIn);
	}

	@RemoteService
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ACCOUNT_GET_PENDING_ASYNC_SERVICE_RESULT_COUNT)
	public SP getPendingAsyncServiceResultCount(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.OI_GET_PENDING_ASYNC_SERVICE_RESULT_COUNT);
		return ServiceExecuter.execute(spIn);
	}

	@RemoteService
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ACCOUNT_GET_MAX_ASYNC_SERVICE_ORDER_ID)
	public SP getMaxOrderId(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.OI_GET_MAX_ASYNC_SERVICE_ORDER_ID);
		return ServiceExecuter.execute(spIn);
	}
}