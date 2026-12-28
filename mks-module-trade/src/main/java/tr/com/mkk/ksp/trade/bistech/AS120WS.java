package tr.com.mkk.ksp.trade.bistech;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

/**
 * @author aaytar
 *
 */
public class AS120WS implements KSPConstants {

	/** AS120WS_CREDIT_DISTRIBUTION */
	public static SP creditDistribution(SP spin) throws KSPException {
		try {
			SecuritiesSettlementTransactionInstructionV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey("XML"))
				spin.remove("XML");

			spin.put("ORDER_INDEX", 0);
			spin.put("settDate", msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spin.put("senderMember", null != msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId() ? msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId() : "");
			spin.put("senderBIC", null != msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() ? msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() : "");
			spin.put("senderAccount", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spin.put("rcvMember", null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "");
			spin.put("rcvBIC", null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spin.put("rcvAccount", msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId());
			spin.put("MIC", KSPConstants.MICS_XIST);
			spin.put("ISIN", msg.getFinInstrmId().getISIN());
			spin.put("secAddDef", KSPConstants.ADD_DEF_CODE_A);
			spin.put("transferAmount", null != msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() ? msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit()
					: msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spin.put("SETTLEMENT_TYPE",
					StringUtils.equals(spin.getAsString("PURPOSE"), TradeConstants.PURPOSE_DISTRIBUTE_SETTL_RCV) ? KSPConstants.SETTLEMENT_TYPE_NET : KSPConstants.SETTLEMENT_TYPE_BRUT);
			spin.put("ID_TYPE", msg.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			spin.put("MKK_BIC_CODE", TradeUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spin.put("TX_ID", msg.getTxId());


			spin.setServiceName(MksServiceEnum.AS_AS120_CREDIT_DISTRIBUTION);
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}