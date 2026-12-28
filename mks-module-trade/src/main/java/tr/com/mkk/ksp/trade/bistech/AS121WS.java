package tr.com.mkk.ksp.trade.bistech;

import java.io.UnsupportedEncodingException;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

/**
 * @author merden
 * @ex-author kgungor
 */
public class AS121WS implements KSPConstants {

	public static SP process(SP spin) throws KSPException, UnsupportedEncodingException {
		try {
			spin.put("ORDER_INDEX", 0);

			SecuritiesSettlementTransactionInstructionV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			String userType = TradeUtil.getDefinedUser("SENDER", "").getAsStringNotFound("USER_TYPE");
			spin.put("USER_TYPE", userType);

			String settDate = msg.getTradDtls().getSttlmDt().getDt().getDt().toString(); // Takas(Settling) Tarihi
			String mic = KSPConstants.MICS_XIST;

			spin.put("ID_TYPE", msg.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			spin.put("TX_ID", msg.getTxId());
			spin.put("ORDER_INDEX", 0);
			spin.put("settDate", settDate);
			spin.put("rcvMbrCode", null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "");
			spin.put("rcvBIC", null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spin.put("MIC", mic);
			spin.put("ISIN", msg.getFinInstrmId().getISIN());
			spin.put("secAddDef", KSPConstants.ADD_DEF_CODE_A);
			spin.put("transferAmount", null != msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() ? msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit()
					: msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spin.put("rcvAccount", msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId());
			spin.put("SPDL_VALUE", msg.getSttlmParams().getSttlmTxCondArray().length != 0 ? msg.getSttlmParams().getSttlmTxCondArray(0).getCd().toString() : "");

			spin.setServiceName(MksServiceEnum.AS_AS121_RETURN_DEBIT);
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}// end of class AS21WS
