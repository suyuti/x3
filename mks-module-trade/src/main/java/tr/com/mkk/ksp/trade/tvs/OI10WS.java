package tr.com.mkk.ksp.trade.tvs;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument;

public class OI10WS {

	public static SP processMessage(SP spIn) throws KSPException {
		SP orderSP = new SP();
		try {

			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage msg = ((OSBAMessageDocument) Tools.unmarshal(msgXml))
			        .getOSBAMessage();

			// orders
			int orderCount = msg.getOSBABody().getOSBARefundArray().length;

			orderSP.setServiceName(MksServiceEnum.OI10_PROCESS);
			orderSP.putAll(spIn);
			orderSP.remove("XML");

			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund refund = msg.getOSBABody()
				        .getOSBARefundArray(orderIndex);

				String islemTipi = refund.getOSBAOpType();// AD BK BI RD RE HD
				                                          // HR

				orderSP.put("ORDER_INDEX", orderIndex);
				orderSP.put("GON_UYE", refund.getSendInstCode());
				orderSP.put("GON_HESAP", refund.getSendInvsAccNo());
				orderSP.put("GON_ALT_HESAP", refund.getSendInvsSubAccNo());
				orderSP.put("ALAN_UYE", refund.getRcvInstCode());
				orderSP.put("ALAN_HESAP", refund.getRcvInvsAccNo());
				orderSP.put("ALAN_ALT_HESAP", refund.getRcvInvsSubAccNo());
				orderSP.put("ISIN", refund.getISIN());
				orderSP.put("EK_TANIM", refund.getSecAddDef());
				orderSP.put("ADET", refund.getAmount());
				if (refund.isSetInvestmentFundCHMbrCode())
					orderSP.put("FON_KODU", refund.getInvestmentFundCHMbrCode());
				orderSP.put("ISLEM_TIPI", islemTipi);
				orderSP.put("FROM_OI10WS", true);

				if (refund.getAmount().compareTo(new BigDecimal(0)) < 0) {
					throw new KSPException(ErrorConstants.KT114_errorCode, "");
				}

				if (!KSPConstants.SERBEST.equals(refund.getSendInvsSubAccNo())
				        || !KSPConstants.SERBEST.equals(refund.getRcvInvsSubAccNo())) {
					throw new KSPException(ErrorConstants.KT132_errorCode, "");
				}

				if (!new MKKDateTime(true).toDateString().equals(refund.getTransferDate())) {
					throw new KSPException(ErrorConstants.T028_errorCode, "");
				}

				if (!KSPConstants.TAKASBANK_CODE.equals(refund.getSendInstCode())) {
					throw new KSPException(ErrorConstants.Y248_errorCode, "");
				}

				if (refund.getAmount() == null) {// TM06 Adet bilgisi girilmiş
				                                 // olmalıdır.
					throw new KSPException(ErrorConstants.TM06_errorCode, "");
				}

				if ((TradeConstants.ISLEM_ALACAK_DAGITIM.equals(islemTipi) || TradeConstants.ISLEM_BORC_IADE.equals(islemTipi)) && !"OSTH".equals(refund.getRcvInvsAccNo())) {
					throw new KSPException(ErrorConstants.OI02_errorCode, "");
				}

				ServiceExecuter.execute(orderSP);

			}
		}
		catch (Exception e) {
			orderSP.remove("MSG_FUNCTION_OID");
			orderSP.put("PURPOSE", TradeConstants.PURPOSE_OI_DEBT_DISTRIBUTION_REFUND_REPO);
			TradeUtil.makeErrorNotification(orderSP, "", true, e);
		}
		return new SP();
	}
}
