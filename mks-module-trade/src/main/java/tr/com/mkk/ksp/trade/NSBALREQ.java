package tr.com.mkk.ksp.trade;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

@Component(name = MksComponent.Trade)
public class NSBALREQ {

	/**
	 * <b>Servis adi: </b>BISTECH_BALANCE_REQUEST <br>
	 * <b>Amac: </b>Bakiye İstek Periyodik İşlemi <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=47126436 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_BALANCE_REQUEST)
	public SP processBalanceRequest(SP spIn) throws KSPException {

		if (spIn.existsAndNotEmpty("ACCOUNT"))
			spIn.put("NASDAQ_ACCOUNT", spIn.getAsString("ACCOUNT"));
		spIn.put("NOTIF_NSD_TIME", new MKKDateTime(false).toTimeString());
		spIn.put("NOTIF_NSD_DATE", new MKKDateTime(true).toDateString());
		spIn.put("MSG_FUNCTION_OID",
				TradeUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(TradeConstants.PURPOSE_XB_BALANCE_REQUEST_BISTECH).getAsString("MSG_FUNC_OID"));
		spIn.put("MSG_FUNCTION", TradeConstants.PURPOSE_XB_BALANCE_REQUEST_BISTECH);
		TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spIn);
		return null;
	}

}