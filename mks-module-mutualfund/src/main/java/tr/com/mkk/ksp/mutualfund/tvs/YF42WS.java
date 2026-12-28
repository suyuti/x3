package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument;

/**
 * YF42WS
 * 
 * @author cparlak
 *
 */
@Component(name = MksComponent.MutualFund)
public class YF42WS {

	@MksService(serviceName = MksServiceEnum.SERVICE_YF42WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {

		try {
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund msgMFund = ((MutualFundDocument) Tools.unmarshal(msgXml))
					.getMutualFund();
			tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody msgMFundBody = msgMFund
					.getMutualFundBody();
			spIn.remove("XML");

			// -------------------------------------
			// Mesajdaki emir numarası güncellenir.
			// -------------------------------------
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOid, "1");

			// -------------------------------------
			// Yetki kontrolü işlemleri yapılır.
			// -------------------------------------
			String senderUserCode = spIn.getAsString(MutualFundConstants.LBL_SENDER);
			String senderMember = spIn.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String msgType = KSPConstants.YATIRIM_FONU;
			String msgPurpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);
			MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(senderUserCode, senderMember, msgType, msgPurpose);

			int orderSize = msgMFundBody.getTEFASSecArray().length;
			SP orderSP = new SP();
			SP notifSP = new SP();
			orderSP.putAll(spIn);
			orderSP.setServiceName(MksServiceEnum.YF42_PROCESS_ISIN_NOTIFY);
			for (int orderIndex = 0; orderIndex < orderSize; orderIndex++) {
				try {
					orderSP.put("INDEX", orderIndex);
					orderSP.put("ORDER_INDEX", msgMFundBody.getTEFASSecArray(orderIndex).getOrderSeqNo().toString());
					orderSP.put("ISIN", msgMFundBody.getTEFASSecArray(orderIndex).getISIN());
					orderSP.put("VALUE_DATE", msgMFundBody.getTEFASSecArray(orderIndex).getValueDate());
					ServiceExecuter.execute(orderSP);
				}
				catch (KSPException e) {
					notifSP.putAll(orderSP);
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					notifSP.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
					notifSP.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
						ServiceExecuter.executeInNewTx(notifSP);
				}
				MutualFundUtil.makeNotification(orderSP, "0", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}