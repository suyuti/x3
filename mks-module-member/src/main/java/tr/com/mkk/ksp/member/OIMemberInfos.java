package tr.com.mkk.ksp.member;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

@Component(name = MksComponent.Member)
public class OIMemberInfos {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_GET_MEMBERS_FOR_API_CONNECT)
	public SP getMembersForApi(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.GET_MEMBERS_FOR_WEB_SITE);
		return ServiceExecuter.execute(spIn);
	}

}
