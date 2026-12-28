package tr.com.mkk.ksp.trade.bistech;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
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
public class HTR120WS implements KSPConstants {

	/** HTR120WS_CREDIT_DISTRIBUTION */
	public static SP creditDistribution(SP spin) throws KSPException {
		String instCode = "";
		String opType = "";
		try {
			SecuritiesSettlementTransactionInstructionV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey("XML"))
				spin.remove("XML");
			String msgType = msg.getSttlmParams().getSctiesTxTp().getPrtry().getId();
			if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB)) {
				instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI;
				opType = ISLEM_HISSE_TERCIHLI_REPO_WS;
			}
			else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
				instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI;
				opType = ISLEM_HISSE_TERCIHLI_REPO_TEMERRUT;
			}
			else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEMN)) {
				instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI;
				opType = ISLEM_HISSE_TERCIHLI_REPO_HI_WS;
			}
			
			spin.put("ORDER_INDEX", 0);
			spin.put("settDate", msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spin.put("senderAccount", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spin.put("rcvMember", null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "");
			spin.put("rcvBIC", null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spin.put("MIC", KSPConstants.MICS_XIST);
			spin.put("ISIN", msg.getFinInstrmId().getISIN());
			spin.put("secAddDef", KSPConstants.ADD_DEF_CODE_A);
			spin.put("transferAmount", null != msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() ? msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit()
					: msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spin.put("ID_TYPE", msg.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			spin.put("MKK_BIC_CODE", TradeUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spin.put("TX_ID", msg.getTxId());
			spin.put("INST_CODE", instCode);
			spin.put("OP_TYPE", opType);

			String accArr[] = StringUtils.split(msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId(), "-");
			spin.put("rcvAccount", accArr.length > 3 ? accArr[1] + "-" + accArr[2] : accArr[1]);
			
			spin.put("rcvSubAccount", accArr[2]);
			
			if(accArr[2].equals(KSPConstants.REPO_PAY_BLOKAJ_ALT_HESABI))
				spin.put("bpFlag", TradeConstants.BLOCK);
			else
				spin.put("bpFlag", TradeConstants.POOL);

			if(StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB) && spin.getAsString("rcvAccount").equals(KSPConstants.HESAP_RPNCH)) {
				instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_NCCP_TALIMATI;
				spin.put("INST_CODE", instCode);
			}

			spin.setServiceName(MksServiceEnum.HTR120_CREDIT_DISTRIBUTION);
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}