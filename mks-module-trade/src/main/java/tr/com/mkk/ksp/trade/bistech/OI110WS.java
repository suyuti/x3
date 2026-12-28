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

public class OI110WS implements KSPConstants {

	public static SP processMessage(SP spin) throws KSPException {

		try {

			SecuritiesSettlementTransactionInstructionV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML")))
					.getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey("XML"))
				spin.remove("XML");

			String accNo = null != msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId() ? msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId() : "";
			String senderAccNo = "";
			String rcvAccNo = "";
			String rcvMbr = "";
			String instCode = "";
			String sfKpAccount = "";
			String opType = "";
			String msgType = msg.getSttlmParams().getSctiesTxTp().getPrtry().getId();

			if (accNo.contains(KSPConstants.HESAP_NO_OSTHNC)) {
				senderAccNo = KSPConstants.HESAP_NO_OTHNC;
				instCode = KSPConstants.OZEL_SEKTOR_TAKAS_ALACAK_DAGITIM_TALIMATI;
				if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB)) {
					rcvAccNo = KSPConstants.HESAP_NO_OSTH;
					rcvMbr = null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "";
					opType = ISLEM_ALACAK_DAGITIM;
				}
				else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
					sfKpAccount = msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
					String rcvAcc[] = StringUtils.split(sfKpAccount, "-");
					rcvAccNo = TradeConstants.PRE_OSBA_ACC_CODE_NCCP + rcvAcc[0];
					rcvMbr = KSPConstants.TAKASBANK_CODE;
					opType = ISLEM_OSBA_TEMERRUT;
				}
				else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEMN)) {
					instCode = KSPConstants.OZEL_SEKTOR_BORC_IADE_TALIMATI;
					rcvAccNo = KSPConstants.HESAP_NO_OSTH;
					rcvMbr = null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "";
					opType = ISLEM_BORC_IADE;
				}
			}
			else if (accNo.contains(KSPConstants.HESAP_NO_OSTH)) {
				senderAccNo = KSPConstants.HESAP_NO_OTH;
				instCode = KSPConstants.OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI;
				if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEEB)) {
					rcvAccNo = KSPConstants.HESAP_NO_OSTH;
					rcvMbr = null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "";
					opType = ISLEM_ALACAK_DAGITIM;
				}
				else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
					sfKpAccount = msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
					String rcvAcc[] = StringUtils.split(sfKpAccount, "-");
					rcvAccNo = TradeConstants.PRE_OSBA_ACC_CODE_CCP + rcvAcc[0];
					rcvMbr = KSPConstants.TAKASBANK_CODE;
					opType = ISLEM_OSBA_TEMERRUT;
				}
				else if (StringUtils.equals(msgType, KSPConstants.BISTECH_MESSAGE_TYPE_SEMN)) {
					instCode = KSPConstants.OZEL_SEKTOR_BORC_IADE_TALIMATI;
					rcvAccNo = KSPConstants.HESAP_NO_OSTH;
					rcvMbr = null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId() ? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "";
					opType = ISLEM_BORC_IADE;
				}
			}

			spin.put("ORDER_INDEX", 0);

			spin.put("GON_UYE", null != msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId() ? msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId() : "");
			spin.put("GON_HESAP", senderAccNo);
			spin.put("GON_BIC", null != msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() ? msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() : "");
			spin.put("GON_ALT_HESAP", KSPConstants.SERBEST);
			spin.put("ALAN_UYE", rcvMbr);
			spin.put("ALAN_HESAP", rcvAccNo);
			spin.put("ALAN_BIC", null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spin.put("ALAN_ALT_HESAP", KSPConstants.SERBEST);
			spin.put("ISIN", null != msg.getFinInstrmId().getISIN() ? msg.getFinInstrmId().getISIN() : "");
			spin.put("ADET", msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spin.put("EK_TANIM", KSPConstants.ADD_DEF_CODE_A);
			spin.put("FROM_OI110WS", true);
			spin.put("ISLEM_TIPI", opType);
			spin.put("INST_CODE", instCode);
			spin.put("TX_ID", msg.getTxId());
			spin.put("ID_TYPE", msg.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			spin.put("senderMember", null != msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId() ? msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId() : "");
			spin.put("MKK_BIC_CODE", TradeUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spin.put("MSG_TYPE", msgType);
			spin.put("senderAccount", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());

			spin.setServiceName(MksServiceEnum.OI110_GIRIS_KAYDET);
			ServiceExecuter.executeInNewTx(spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}
