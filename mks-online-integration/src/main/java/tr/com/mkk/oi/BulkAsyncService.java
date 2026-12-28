package tr.com.mkk.oi;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

@Component(name = MksComponent.Online_Integration)
public class BulkAsyncService {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_BULK_GET_ASYNC_SERVICE_RESULT)
	public SP getAsyncServiceResult(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.OI_GET_BULK_ASYNC_SERVICE_RESULT);
		return ServiceExecuter.execute(spIn);
	}
}