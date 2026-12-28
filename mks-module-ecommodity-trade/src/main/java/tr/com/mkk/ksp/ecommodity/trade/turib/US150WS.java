package tr.com.mkk.ksp.ecommodity.trade.turib;

import java.util.List;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBlockageOrder;
import tr.com.mkk.ksp.ecommodity.trade.US150;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US150WS extends TuribServiceParamConstants {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.TURIB_MAKE_CANCEL_TEVERRUK_BLOCKAGE)
	public SP makeCancelTeverrukBlockage(SP spIn) throws KSPException {
		try {
			
			String cancelOrderId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_CANCEL_ORDER_ID);
			
			List<ECBlockageOrder> list = TuribUtil.getECBlockageOrder(cancelOrderId,true,TuribTradeConstants.MARKET_TYPE_TEVERRUK);

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.M031_errorCode, "Aynı emir numarasına ait sistemde kayıt olmamalıdır.");
			
			US150.makeCancelTeverrukBlockage(spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeCancelTeverrukBlockage [ " + spIn.getAsString(KSPParameterConstants.PARAM_KEY_CANCEL_ORDER_ID) + " ] Hata olustu >> " + e.getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}