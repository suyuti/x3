package tr.com.mkk.ksp.dvpe.swift;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.XmlCursor;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SVE12WS implements KSPConstants {

	public static SP processMT541MT543NewMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		SP spOut = null;
		tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
		orderSP.putAll(spIn);

		try {

			String tradeDate = "", settlAmount = "", settlAmtCurCode = "";
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgRef = fopMsg.getDocument().getSctiesSttlmTxInstr().getTxId();
			String accNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getQtyAndAcctDtls().getSfkpgAcct().getId();
			String valorDate = DVPEUtil.formatDate(fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().getSttlmDt().getDt().getDt().toString());
			String msgFunction = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmTpAndAddtlParams().getSctiesMvmntTp().toString();
			String isin = fopMsg.getDocument().getSctiesSttlmTxInstr().getFinInstrmId().getISIN();
			BigDecimal transferAmount = fopMsg.getDocument().getSctiesSttlmTxInstr().getQtyAndAcctDtls().getSttlmQty().getQty().getUnit();
			String settlPlace = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
			String emktUye = "";
			String emktHesap = "";
			String emktSube = "";
			String emktDepo = "";
			String tlrnFlag = "";
			String expln = "";

			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties() != null
					&& fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties().getTrptyAgt() != null) {
				emktUye = fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties().getTrptyAgt().getId().getPrtryId().getId();
				emktHesap = fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties().getTrptyAgt().getSfkpgAcct();
			}

			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties() != null
					&& fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties().getTrptyAgt().getAddtlInf() != null) {

				XmlCursor cursorAddtlInf = fopMsg.getDocument().getSctiesSttlmTxInstr().getOthrBizPties().getTrptyAgt().getAddtlInf().newCursor();
				String addtlInf = cursorAddtlInf.getTextValue();
				cursorAddtlInf.dispose();
				try {
					String[] paramArray = addtlInf.split(PATTERN);
					for (int i = 1; i < paramArray.length; i++) {
						if (paramArray[i].trim().equals(PARAM_BRCH)) {
							emktSube = paramArray[i + 1].trim();
							i++;
						}
						else if (paramArray[i].trim().equals(PARAM_DEPO)) {
							emktDepo = paramArray[i + 1].trim();
							i++;
						}
					}
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, null, ex);
				}
			}

			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().isSetTradDt()) {
				tradeDate = DVPEUtil.formatDate(fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().getTradDt().getDt().getDt().toString());
			}

			boolean pieced = false;
			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().isSetPrtlSttlmInd()
					&& (fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getPrtlSttlmInd().toString().equals("PART"))) {
				pieced = true;
			}

			String senderMbrId = null, senderAccNo = null, senderTaxNo = null, receiverMbrId = null, receiverAccNo = null, senderInvRef = null;
			String secAddDef = null, taxRate = null, purchasingCost = null, purchaseDate = null, priority = null, transReason = null,
					gondAdSoyadUnvan = null, gondTcknVknAdres = null;

			XmlCursor cursor = fopMsg.getDocument().getSctiesSttlmTxInstr().getSplmtryDataArray(0).getEnvlp().newCursor();
			String xtnsnEnvlp = cursor.getTextValue();
			cursor.dispose();

			try {
				String[] paramArray = xtnsnEnvlp.split(PATTERN);
				for (int i = 1; i < paramArray.length; i++) {
					if (paramArray[i].trim().equals(PARAM_EKTN)) {
						secAddDef = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_TAXR)) {
						taxRate = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_BOOK)) {
						purchasingCost = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_VALU)) {
						purchaseDate = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_PRIO)) {
						priority = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_TRSN)) {
						transReason = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_MAS1)) {
						gondAdSoyadUnvan = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_MAS2)) {
						gondTcknVknAdres = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_TLRN)) {
						tlrnFlag = paramArray[i + 1].trim();
						i++;
					}
					else if (paramArray[i].trim().equals(PARAM_EXPL)) {
						expln = paramArray[i + 1].trim();
						i++;
					}
				}
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}

			if (StringUtils.equals(XML_MSG_FUNCTION_DELI, msgFunction)) {

				orderSP.put("GONDERIM_ALIM", FOP_MSG_TYPE_SELLER);

				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId() != null) {
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().isSetAnyBIC()) {
						senderMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().getAnyBIC();
					}
					else if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().isSetPrtryId()) {
						senderMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().getPrtryId().getId();
					}
				}

				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId() != null) {
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().isSetAnyBIC()) {
						receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getAnyBIC();
					}
					else if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().isSetPrtryId()) {
						receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getPrtryId().getId();
					}
				}

				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getSfkpgAcct() != null) {
					senderAccNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getSfkpgAcct().getId();
				}
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getSfkpgAcct() != null) {
					receiverAccNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
				}

				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().isSetPty1()) {
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().isSetAddtlInf() &&
							fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getAddtlInf().isSetDclrtnDtls())
						senderTaxNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getAddtlInf().getDclrtnDtls();
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().isSetPrcgId())
						senderInvRef = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getPrcgId();
				}
			}
			else if (StringUtils.equals(XML_MSG_FUNCTION_RECE, msgFunction)) {

				orderSP.put("GONDERIM_ALIM", FOP_MSG_TYPE_BUYER);
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId() != null) {
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().isSetAnyBIC()) {
						senderMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().getAnyBIC();
					}
					else if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().isSetPrtryId()) {
						senderMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getId().getPrtryId().getId();
					}
				}
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId() != null) {
					if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().isSetAnyBIC()) {
						receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getAnyBIC();
					}
					else if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().isSetPrtryId()) {
						receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getId().getPrtryId().getId();
					}
				}
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getSfkpgAcct() != null) {
					senderAccNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getPty1().getSfkpgAcct().getId();
				}
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getSfkpgAcct() != null) {
					receiverAccNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
				}
			}

			if (fopMsg.getDocument().getSctiesSttlmTxInstr().isSetSttlmAmt()) {
				settlAmount = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmAmt().getAmt().getDomNode().getFirstChild().getNodeValue();
				settlAmtCurCode = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmAmt().getAmt().getCcy();
			}
			String transReasonCode = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getSctiesTxTp().getCd().toString();

			orderSP.put("ORDER_INDEX", "1");
			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("EK_TANIM", secAddDef);
			orderSP.put("ISLEM_TIPI", DVPEConstants.OP_STAT_GR);
			orderSP.put("ISIN", isin);
			orderSP.put("ADET", transferAmount);
			orderSP.put("GONDEREN_UYE", senderMbrId);
			orderSP.put("GONDEREN_HESAP", senderAccNo);
			orderSP.put("ALAN_UYE", receiverMbrId);
			orderSP.put("ALAN_HESAP", receiverAccNo);
			orderSP.put("VERGI_NO", senderTaxNo);
			orderSP.put("ALIS_MALIYETI", purchasingCost == null ? "0" : purchasingCost);
			orderSP.put("VERGI_ORANI", taxRate == null ? "0" : taxRate);
			orderSP.put("VALOR_TARIHI", valorDate);
			orderSP.put("ALIS_TARIHI", purchaseDate);
			orderSP.put("ISLEM_TARIHI", tradeDate.toString());
			orderSP.put("ONCELIK", (StringUtils.isBlank(priority) && StringUtils.equals(XML_MSG_FUNCTION_DELI, msgFunction)) ? "50" : priority);
			orderSP.put("TRANSFER_TUTAR", settlAmount);
			orderSP.put("PARA_BIRIMI", settlAmtCurCode);
			orderSP.put("ISLEM_REF", msgRef);
			orderSP.put("PARCALI", pieced);
			orderSP.put("TAKAS_YERI", settlPlace);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("YATIRIMCI_REF", senderInvRef);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("FOP_MSG_FUNCTION", msgFunction);
			orderSP.put("HESAP_NO", accNo);
			orderSP.put("EMKT_UYE", emktUye);
			orderSP.put("EMKT_SUBE", emktSube);
			orderSP.put("EMKT_DEPO", emktDepo);
			orderSP.put("EMKT_HESAP", emktHesap);
			orderSP.put("TRANSFER_NEDENI", transReason);
			orderSP.put("TRANSFER_NEDEN_KODU", transReasonCode);
			orderSP.put("GOND_AD_SOYAD_UNVAN", gondAdSoyadUnvan);
			orderSP.put("GOND_TCKN_VKN_ADRES", gondTcknVknAdres);
			orderSP.put("TLRN_FLAG", tlrnFlag);
			orderSP.put("EXPLAIN", expln);

			orderSP.setServiceName(MksServiceEnum.SVE_PROCESS_FOP_ORDER_WS);
			spOut = ServiceExecuter.executeInNewTx(orderSP);

		}
		catch (Exception e) {
			DVPEUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP processMT541MT543CancelMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		SP spOut = null;
		tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FOPDocument) Tools.unmarshal(msgXml)).getFOP();
		orderSP.putAll(spIn);

		try {

			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String valorDate = fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().getSttlmDt().getDt().getDt().toString();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgLinkRef = fopMsg.getDocument().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();
			String msgFunction = fopMsg.getDocument().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getSctiesMvmntTp().toString();
			String cancelId = fopMsg.getDocument().getSctiesTxCxlReq().getAcctSvcrTxId();
			String rawTradeDate = null;
			String tradeDate = null;
			if (fopMsg.getDocument().getSctiesTxCxlReq().isSetTxDtls() && fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().isSetTradDt()
					&& fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().getTradDt().isSetDt()) {
				rawTradeDate = fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().getTradDt().getDt().getDt().toString();
				tradeDate = rawTradeDate.substring(0, 4) + rawTradeDate.substring(5, 7) + rawTradeDate.substring(8);
			}

			String senderMbrId = null, senderAccNo = null, senderTaxNo = null, receiverMbrId = null, receiverAccNo = null;
			String taxRate = null, purchasingCost = null, purchaseDate = null, priority = null, transReason = null;

			orderSP.put("ORDER_INDEX", "0");
			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("GONDEREN_UYE", senderMbrId);
			orderSP.put("GONDEREN_HESAP", senderAccNo);
			orderSP.put("ALAN_UYE", receiverMbrId);
			orderSP.put("ALAN_HESAP", receiverAccNo);
			orderSP.put("VERGI_NO", senderTaxNo);
			orderSP.put("ALIS_MALIYETI", purchasingCost);
			orderSP.put("TRANSFER_NEDENI", transReason);
			orderSP.put("VERGI_ORANI", taxRate);
			orderSP.put("VALOR_TARIHI", valorDate);
			orderSP.put("ALIS_TARIHI", purchaseDate);
			orderSP.put("ISLEM_TARIHI", tradeDate);
			orderSP.put("ONCELIK", priority);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("ISLEM_TIPI", DVPEConstants.OP_STAT_IG);
			orderSP.put("MSG_LINK_REF", msgLinkRef);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("FOP_MSG_FUNCTION", msgFunction);
			orderSP.put("CANCEL_ID", cancelId);

			orderSP.setServiceName(MksServiceEnum.SVE_PROCESS_FOP_ORDER_WS);
			spOut = ServiceExecuter.execute(orderSP);

		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			DVPEUtil.call_NOTIFICATION(spIn, "0", kex.getCode(), kex.getMessage());
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}