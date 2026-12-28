package tr.com.mkk.ksp.ecommodity.trade.turib;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.trade.US120;

@Component(name = MksComponent.EcommodityTrade)
public class US120WS extends TuribServiceParamConstants {

	@RestService
	@MksService(serviceName = MksServiceEnum.TURIB_PROCESS_CREDIT_DISTRIBUTION_FOR_ORG_MARKET)
	public SP processCreditDistribution(SP spIn) throws KSPException {
		
		// Call service
		US120.processCreditDistributionForOrgMarket(spIn);
		return new SP();
	}

}