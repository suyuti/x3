package tr.com.mkk.ksp.ecommodity.trade.turib;

import java.util.List;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBlockageOrder;
import tr.com.mkk.ksp.ecommodity.trade.US154;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US154WS extends TuribServiceParamConstants {

	@MksService(serviceName = MksServiceEnum.TURIB_MAKE_CANCEL_SPOT_BLOCKAGE)
	public SP makeCancelSpotBlockage(SP spIn) throws KSPException {
		try {
			String cancelOrderId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_CANCEL_ORDER_ID);
			String mbrId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_MEMBER_CODE);
			String sender = spIn.getAsString(KSPParameterConstants.PARAM_KEY_SENDER);

			TuribTradeUtil.callAccessControlAskForPrivilage(sender, mbrId, spIn.getAsString(KSPParameterConstants.PARAM_KEY_TYPE), spIn.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
			
			List<ECBlockageOrder> list = TuribUtil.getECBlockageOrderByMember(cancelOrderId,mbrId,true,TuribTradeConstants.MARKET_TYPE_SPOT);

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.M031_errorCode, "Aynı emir numarasına ait sistemde kayıt olmamalıdır.");
			
			US154.makeCancelSpotBlockage(spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeCancelSpotBlockage [ " + spIn.getAsString(KSPParameterConstants.PARAM_KEY_CANCEL_ORDER_ID) + " ] Hata olustu >> " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}