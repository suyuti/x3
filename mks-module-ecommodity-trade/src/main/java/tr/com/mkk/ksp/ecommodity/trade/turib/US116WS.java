package tr.com.mkk.ksp.ecommodity.trade.turib;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.trade.US116;

@Component(name = MksComponent.EcommodityTrade)
public class US116WS extends TuribServiceParamConstants {

	@RestService
	@MksService(serviceName = MksServiceEnum.TURIB_PROCESS_NET_MBR_DEBTS_FOR_ORG_MARKET)
	public SP processDebtPayment(SP spIn) throws KSPException {
		
		// Call service
		US116.processDebtPaymentForOrgMarket(spIn);
		return new SP();
	}

}