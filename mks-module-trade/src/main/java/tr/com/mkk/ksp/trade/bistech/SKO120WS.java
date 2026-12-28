package tr.com.mkk.ksp.trade.bistech;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ID_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_XTK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_BIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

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


public class SKO120WS implements KSPConstants {
	
	private SKO120WS() {}

	// SKP120WS_CREDIT_DISTRIBUTION
	
	public static SP creditDistribution(SP spin) throws KSPException {		
		try {
			String instCode 	= "";
			String opType 		= "";
			String instCodeXtk 	= "";
			
			SecuritiesSettlementTransactionInstructionV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString(PARAM_KEY_XML))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey(PARAM_KEY_XML))
				spin.remove(PARAM_KEY_XML);
			
			String msgType = msg.getSttlmParams().getSctiesTxTp().getPrtry().getId();
			
			if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB)) {
				instCodeXtk = KSPConstants.SUKUK_PAY_ALACAK_DAGITIM_TALIMATI_XTK;
				instCode = KSPConstants.SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI;
				opType = ISLEM_SKO;
			}
			else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEMN)) {
				instCode = KSPConstants.SUKUK_OZEL_SEKTOR_BORC_IADE_TALIMATI;
				opType = ISLEM_SKO_IADE;
			}
			
			spin.put(PARAM_KEY_ORDER_INDEX, 0);
			spin.put("settDate", msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spin.put("senderAccount", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spin.put("rcvMember", null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "");
			spin.put("rcvBIC", null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spin.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST);
			spin.put(PARAM_KEY_ISIN, msg.getFinInstrmId().getISIN());
			spin.put("secAddDef", KSPConstants.ADD_DEF_CODE_A);
			spin.put("transferAmount", null != msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() ? msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() : msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spin.put(PARAM_KEY_ID_TYPE, msg.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			spin.put(PARAM_KEY_MKK_BIC_CODE, TradeUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spin.put(PARAM_KEY_TX_ID, msg.getTxId());
			spin.put(PARAM_KEY_INST_CODE, instCode);
			spin.put(PARAM_KEY_INST_CODE_XTK, instCodeXtk);
			spin.put(PARAM_KEY_OP_TYPE, opType);
			spin.put(PARAM_KEY_MSG_TYPE, msgType);

			String[] accArr = StringUtils.split(msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId(), "-");
			
			spin.put("rcvAccount", accArr.length > 3 ? accArr[1] + "-" + accArr[2] : accArr[1]);
			
			spin.put("rcvSubAccount", accArr[2]);
			
			if(accArr[2].equals(KSPConstants.SKO_TAKAS_BLOKE_ALT_HESAP))
				spin.put("bpFlag", TradeConstants.BLOCK);
			else
				spin.put("bpFlag", TradeConstants.POOL);

			if(StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB) && spin.getAsString("rcvAccount").equals(KSPConstants.HESAP_TKNCH)) {
				instCode = KSPConstants.SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI_NCCP;
				spin.put(PARAM_KEY_INST_CODE, instCode);
			}

			spin.setServiceName(MksServiceEnum.SKO120_CREDIT_DISTRIBUTION);
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
