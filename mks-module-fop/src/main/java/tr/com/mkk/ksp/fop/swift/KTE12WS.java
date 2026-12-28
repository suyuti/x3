package tr.com.mkk.ksp.fop.swift;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.XmlCursor;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPDocument;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KTE12WS implements KSPConstants {

	public static SP processMT540MT542NewMsg(SP spIn) throws KSPException {
		SP orderSP = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
		orderSP.putAll(spIn);

		try {

			String intExtFlag = FOP_EXTERNAL_FLAG;
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgRef = fopMsg.getDocument().getSctiesSttlmTxInstr().getTxId();
			String accNo = fopMsg.getDocument().getSctiesSttlmTxInstr().getQtyAndAcctDtls().getSfkpgAcct().getId();
			String valorDate = FopUtil.formatDate(fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().getSttlmDt().getDt().getDt().toString());
			String tradeDate = "";
			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().isSetTradDt()) {
				tradeDate = FopUtil.formatDate(fopMsg.getDocument().getSctiesSttlmTxInstr().getTradDtls().getTradDt().getDt().getDt().toString());
			}
			String msgFunction = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmTpAndAddtlParams().getSctiesMvmntTp().toString();
			String isin = fopMsg.getDocument().getSctiesSttlmTxInstr().getFinInstrmId().getISIN();

			BigDecimal transferAmount = fopMsg.getDocument().getSctiesSttlmTxInstr().getQtyAndAcctDtls().getSttlmQty().getQty().getUnit();
			String settlPlace = fopMsg.getDocument().getSctiesSttlmTxInstr().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
			boolean pieced = false;
			if (fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().isSetPrtlSttlmInd())
				if (fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getPrtlSttlmInd().toString().equals("PART"))
					pieced = true;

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
			String settlAmount = "";
			String settlAmtCurCode = "";
			if (fopMsg.getDocument().getSctiesSttlmTxInstr().isSetSttlmAmt()) {
				settlAmount = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmAmt().getAmt().getDomNode().getFirstChild().getNodeValue();
				settlAmtCurCode = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmAmt().getAmt().getCcy();
			}
			String transReasonCode = fopMsg.getDocument().getSctiesSttlmTxInstr().getSttlmParams().getSctiesTxTp().getCd().toString();

			orderSP.put("ORDER_INDEX", "1");
			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("EK_TANIM", secAddDef);
			orderSP.put("ISLEM_TIPI", FopConstants.OP_STAT_GR);
			orderSP.put("ISIN", isin);
			orderSP.put("ADET", transferAmount);
			orderSP.put("GONDEREN_UYE", senderMbrId);
			orderSP.put("GONDEREN_HESAP", senderAccNo);
			orderSP.put("ALAN_UYE", receiverMbrId);
			orderSP.put("ALAN_HESAP", receiverAccNo);
			orderSP.put("VERGI_NO", senderTaxNo);
			orderSP.put("ALIS_MALIYETI", purchasingCost);
			orderSP.put("TRANSFER_NEDENI", transReason);
			orderSP.put("TRANSFER_NEDEN_KODU", transReasonCode);
			orderSP.put("VERGI_ORANI", taxRate);
			orderSP.put("TAKAS_TARIHI", valorDate);
			orderSP.put("ALIS_TARIHI", purchaseDate);
			orderSP.put("ISLEM_TARIHI", tradeDate.toString());
			if (StringUtils.isBlank(priority) && StringUtils.equals(XML_MSG_FUNCTION_DELI, msgFunction)) {
				orderSP.put("ONCELIK", "50");
			}
			else
				orderSP.put("ONCELIK", priority);
			orderSP.put("TRANSFER_TUTAR", settlAmount);
			orderSP.put("TRANSFER_TUTAR_CURCODE", settlAmtCurCode);
			orderSP.put("ISLEM_REF", msgRef);
			orderSP.put("PARCALI", pieced);
			orderSP.put("TAKAS_YERI", settlPlace);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("YATIRIMCI_REF", senderInvRef);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("FOP_MSG_FUNCTION", msgFunction);
			orderSP.put("HESAP_NO", accNo);
			orderSP.put("GOND_AD_SOYAD_UNVAN", gondAdSoyadUnvan);
			orderSP.put("GOND_TCKN_VKN_ADRES", gondTcknVknAdres);
			if (settlPlace.equals("MKKCTRIS") || settlPlace.equals("MKKCTRI0") || settlPlace.equals("MKKCTRISXXX")
					|| settlPlace.equals("MKKCTRI0XXX")) {
				intExtFlag = FOP_INTERNAL_FLAG;
			}
			orderSP.put("INTEXT_FLAG", intExtFlag);
			orderSP.setServiceName(MksServiceEnum.FOP_TRANS_WS);
			return ServiceExecuter.execute(orderSP);

		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spIn, "1", e instanceof KSPException ? ((KSPException) e).getCode() : new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP processMT540MT542CancelMsg(SP spIn) throws KSPException {
		SP orderSP = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FOPDocument) Tools.unmarshal(msgXml)).getFOP();
		orderSP.putAll(spIn);

		try {

			String intExtFlag = FOP_EXTERNAL_FLAG;
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String sendDate = fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().getSttlmDt().getDt().getDt().toString();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgLinkRef = fopMsg.getDocument().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();
			String msgFunction = fopMsg.getDocument().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getSctiesMvmntTp().toString();
			String cancelId = fopMsg.getDocument().getSctiesTxCxlReq().getAcctSvcrTxId();
			String settlPlace = fopMsg.getDocument().getSctiesTxCxlReq().getTxDtls().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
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
			orderSP.put("TAKAS_TARIHI", sendDate);
			orderSP.put("ALIS_TARIHI", purchaseDate);
			orderSP.put("ISLEM_TARIHI", tradeDate);
			orderSP.put("ONCELIK", priority);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("ISLEM_TIPI", FopConstants.OP_STAT_IG);
			orderSP.put("MSG_LINK_REF", msgLinkRef);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("FOP_MSG_FUNCTION", msgFunction);
			orderSP.put("CANCEL_ID", cancelId);
			if (settlPlace.equals("MKKCTRIS") || settlPlace.equals("MKKCTRI0") || settlPlace.equals("MKKCTRISXXX")
					|| settlPlace.equals("MKKCTRI0XXX")) {
				intExtFlag = FOP_INTERNAL_FLAG;
			}
			orderSP.put("INTEXT_FLAG", intExtFlag);

			orderSP.setServiceName(MksServiceEnum.FOP_TRANS_WS);
			return ServiceExecuter.execute(orderSP);

		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spIn, "0", e instanceof KSPException ? ((KSPException) e).getCode() : new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP processMT578NewMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
		orderSP.putAll(spIn);

		try {
			String intExtFlag = FOP_EXTERNAL_FLAG;
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgRef = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getTxId();
			String accNo = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getQtyAndAcctDtls().getSfkpgAcct().getId();
			String valorDate = FopUtil
					.formatDate(fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getTradDtls().getSttlmDt().getDt().getDt().toString());
			String tradeDate = "";
			String fopExtAcc = "";
			if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getTradDtls().isSetTradDt()) {
				tradeDate = FopUtil
						.formatDate(fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getTradDtls().getTradDt().getDt().getDt().toString());
			}
			String msgFunction = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmTpAndAddtlParams().getSctiesMvmntTp().toString();
			String isin = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getFinInstrmId().getISIN();

			BigDecimal transferAmount = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getQtyAndAcctDtls().getSttlmQty().getUnit();
			String settlPlace = "";

			if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getDpstry() != null)
				settlPlace = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
			else
				settlPlace = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getDpstry().getId().getAnyBIC();
			boolean pieced = false;
			if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmParams().isSetPrtlSttlmInd())
				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmParams().getPrtlSttlmInd().toString().equals("PART"))
					pieced = true;

			String senderMbrId = null, senderAccNo = null, senderTaxNo = null, receiverMbrId = null, receiverAccNo = null, senderInvRef = null;
			String secAddDef = KSPConstants.EK_TANIM_ACIK, taxRate = null, purchasingCost = null, purchaseDate = null, priority = null,
					transReason = "1", gondAdSoyadUnvan = null, gondTcknVknAdres = null, bicCode = null;

			if (FopUtil.getFopExtAcc("", "", settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace) == null) {
				throw new KSPException(ErrorConstants.KTE64_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			if (!(senderBicCode.length() > 6 ? senderBicCode.substring(0, 6) : senderBicCode)
					.equals(settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace)) {
				throw new KSPException(ErrorConstants.KTE65_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			priority = "50";
			if (StringUtils.equals(XML_MSG_FUNCTION_DELI, msgFunction)) {

				orderSP.put("GONDERIM_ALIM", FOP_MSG_TYPE_SELLER);
				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().isSetAnyBIC())
					senderMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().getAnyBIC();
				else if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().isSetPrtryId())
					senderMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().getPrtryId().getId();
				else if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().isSetNmAndAdr())
					senderMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getId().getNmAndAdr().getNm();
				senderAccNo = "";
				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().isSetPty1()) {
					if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().isSetAddtlInf() &&
							fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getAddtlInf().isSetDclrtnDtls())
						senderTaxNo = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getAddtlInf()
								.getDclrtnDtls();
					if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().isSetPrcgId())
						senderInvRef = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getPrcgId();
				}

				if (StringUtils.equals(FopConstants.MT578_T2S_TRUE, CacheUtil.getGeneralParamByKeyCode(FopConstants.GENERAL_PARAM_MT578_T2S, "1").getKeyValue()))
					receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty2().getSfkpgAcct().getId().toString();
				else {
					bicCode = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty2().getId().getAnyBIC();
					receiverMbrId = FopUtil.getMbrIdByBicCode(bicCode, FopConstants.CB_FLAG_B);
				}

				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().isSetSfkpgAcct())
					fopExtAcc = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty1().getSfkpgAcct().getId();
				receiverAccNo = "";
			}
			else if (StringUtils.equals(XML_MSG_FUNCTION_RECE, msgFunction)) {

				orderSP.put("GONDERIM_ALIM", FOP_MSG_TYPE_BUYER);

				if (StringUtils.equals(FopConstants.MT578_T2S_TRUE, CacheUtil.getGeneralParamByKeyCode(FopConstants.GENERAL_PARAM_MT578_T2S, "1").getKeyValue()))
					senderMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty2().getSfkpgAcct().getId().toString();
				else {
					bicCode = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getDlvrgSttlmPties().getPty2().getId().getAnyBIC();
					senderMbrId = FopUtil.getMbrIdByBicCode(bicCode, FopConstants.CB_FLAG_B);
				}

				senderAccNo = "";

				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().isSetAnyBIC())
					receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().getAnyBIC();
				else if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().isSetPrtryId())
					receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().getPrtryId().getId();
				else if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().isSetNmAndAdr())
					receiverMbrId = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getId().getNmAndAdr().getNm();
				if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().isSetSfkpgAcct())
					fopExtAcc = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getRcvgSttlmPties().getPty1().getSfkpgAcct().getId();
				receiverAccNo = "";
			}

			String settlAmount = "";
			String settlAmtCurCode = "";
			if (fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().isSetSttlmAmt()) {
				settlAmount = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmAmt().getAmt().getDomNode().getFirstChild().getNodeValue();
				settlAmtCurCode = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmAmt().getAmt().getCcy();
			}
			String transReasonCode = fopMsg.getDocument().getSctiesSttlmTxAllgmtNtfctn().getSttlmParams().getSctiesTxTp().getCd().toString();

			if (intExtFlag.equals(FOP_EXTERNAL_FLAG) && transReasonCode.equals("")) {
				transReasonCode = SWIFT_TRANS_TYPE_TRAD;
			}

			orderSP.put("ORDER_INDEX", "1");
			orderSP.put("INTEXT_FLAG", intExtFlag);
			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("EK_TANIM", secAddDef);
			orderSP.put("ISLEM_TIPI", FopConstants.OP_STAT_GR);
			orderSP.put("ISIN", isin);
			orderSP.put("ADET", transferAmount);
			orderSP.put("GONDEREN_UYE", senderMbrId);
			orderSP.put("GONDEREN_HESAP", senderAccNo);
			orderSP.put("ALAN_UYE", receiverMbrId);
			orderSP.put("ALAN_HESAP", receiverAccNo);
			orderSP.put("VERGI_NO", senderTaxNo);
			orderSP.put("ALIS_MALIYETI", purchasingCost);
			orderSP.put("TRANSFER_NEDENI", transReason);
			orderSP.put("TRANSFER_NEDEN_KODU", transReasonCode);
			orderSP.put("VERGI_ORANI", taxRate);
			orderSP.put("TAKAS_TARIHI", valorDate);
			orderSP.put("ALIS_TARIHI", purchaseDate);
			orderSP.put("ISLEM_TARIHI", tradeDate.toString());
			orderSP.put("ONCELIK", priority);
			orderSP.put("TRANSFER_TUTAR", settlAmount);
			orderSP.put("TRANSFER_TUTAR_CURCODE", settlAmtCurCode);
			orderSP.put("ISLEM_REF", msgRef);
			orderSP.put("PARCALI", pieced);
			orderSP.put("TAKAS_YERI", settlPlace);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("YATIRIMCI_REF", senderInvRef);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("FOP_MSG_FUNCTION", msgFunction);
			orderSP.put("HESAP_NO", accNo);
			orderSP.put("GOND_AD_SOYAD_UNVAN", gondAdSoyadUnvan);
			orderSP.put("GOND_TCKN_VKN_ADRES", gondTcknVknAdres);
			orderSP.put("FOP_EXT_ACC", fopExtAcc);

			orderSP.setServiceName(MksServiceEnum.FOP_TRANS_WS);
			return ServiceExecuter.execute(orderSP);

		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP processMT578RemoOrCanc(SP spIn) throws KSPException {

		SP spOut = new SP();

		String msgFunctionType = spIn.getAsString("SWIFTIN_MSGFUNCTION");
		String msgXml = spIn.getAsString("XML");

		String msgType = "";
		String senderBicCode = "";
		String msgLinkRef = "";

		try {

			String settlPlace = "";

			String intExtFlag = FOP_EXTERNAL_FLAG;
			String fopType = FOP_TYPE_CANCEL;
			if (msgFunctionType.equals("REMO")) {
				tr.com.mkk.ksp.transfer.message.kte.mt578.remo.FOPType fopMsg = null;
				fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt578.remo.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
				msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
				senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
				msgLinkRef = fopMsg.getDocument().getSctiesSttlmAllgmtRmvlAdvc().getMktInfrstrctrTxId().getId();

				if (fopMsg.getDocument().getSctiesSttlmAllgmtRmvlAdvc().getTxDtls().getDlvrgSttlmPties() != null
						&& fopMsg.getDocument().getSctiesSttlmAllgmtRmvlAdvc().getTxDtls().getDlvrgSttlmPties().getDpstry() != null)
					settlPlace = fopMsg.getDocument().getSctiesSttlmAllgmtRmvlAdvc().getTxDtls().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
				else
					settlPlace = fopMsg.getDocument().getSctiesSttlmAllgmtRmvlAdvc().getTxDtls().getRcvgSttlmPties().getDpstry().getId().getAnyBIC();

			}
			else if (msgFunctionType.equals("CANC")) {
				tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.FOPType fopMsg = null;
				fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
				msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
				senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
				msgLinkRef = fopMsg.getDocument().getSctiesMsgCxlAdvc().getRef().getSctiesSttlmTxAllgmtNtfctnTxId().getTxId().toString();

				if (fopMsg.getDocument().getSctiesMsgCxlAdvc().getAcctOwnr().getAnyBIC() != null)
					settlPlace = fopMsg.getDocument().getSctiesMsgCxlAdvc().getAcctOwnr().getAnyBIC();

			}

			if (FopUtil.getFopExtAcc("", "", settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace) == null) {
				throw new KSPException(ErrorConstants.KTE64_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			if (!(senderBicCode.length() > 6 ? senderBicCode.substring(0, 6) : senderBicCode)
					.equals(settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace)) {
				throw new KSPException(ErrorConstants.KTE65_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}
			spOut.put("ORDER_INDEX", "1");
			spOut.put("SENDER_BIC_CODE", senderBicCode);
			spOut.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			spOut.put("HEADER_MSG_TYPE", msgType);
			spOut.put("INTEXT_FLAG", intExtFlag);
			spOut.put("FOP_TYPE", fopType);
			spOut.put("MSG_LINK_REF", msgLinkRef);

			if (spIn.existsKey("SWIFTIN_MSGFUNCTION") && (spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("REMO") || spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("CANC"))) {
				Session session = HibernateUtil.getSession();
				Query fopQuery = session
						.createQuery("select fo from FopOrder fo where fo.fopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag ");
				fopQuery.setParameter("msgLinkRef", msgLinkRef);
				fopQuery.setParameter("intExtFlag", KSPConstants.FOP_EXTERNAL_FLAG);

				List listFopOrd = fopQuery.list();
				if (listFopOrd.size() > 0) {
					FopOrder fopOrd = (FopOrder) listFopOrd.get(0);

					if ((spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("REMO") || spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("CANC"))
							&& (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_MATCH) || fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH))) {
						fopOrd.setFopType(spOut.getAsString("FOP_TYPE"));
						session.update(fopOrd);
						session.flush();
					}
					spOut.put("FOP_ORDER_OID", fopOrd.getObjid());
					spOut.put("FOP_ORDER_MSG_ID_OID", fopOrd.getMsgIdOid());
					spOut.put("FOP_ORDER_ERROR_CODE_OID", fopOrd.getErrorCodeOid());
					spOut.put("FOP_ORDER_SWIFT_PROCESS_REF", fopOrd.getSwiftProcessRef());
				}
				else {
					throw new KSPException(ErrorConstants.KTE62_errorCode, "KTE62");
				}
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP processMT548InstCast(SP spIn) throws KSPException {

		SP spOut = new SP();
		Query fopQuery = null;
		Session session = null;
		String fopType = "";
		try {
			session = HibernateUtil.getSession();

			if (spIn.getAsString("PURPOSE").equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT548INST)) {
				spOut = KTE12WS.processMT548Inst(spIn);
			}
			else if (spIn.getAsString("PURPOSE").equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT548CAST)) {
				spOut = KTE12WS.processMT548Cast(spIn);
			}
			fopType = spOut.getAsString("FOP_TYPE");
			if (spOut.getAsString("FOP_TYPE").equals("")) {
				throw new KSPException(ErrorConstants.KTE63_errorCode, "KTE63");
			}
			if (StringUtils.equals(FopConstants.MT548_T2S_TRUE, CacheUtil.getGeneralParamByKeyCode(FopConstants.GENERAL_PARAM_MT548_T2S, "1").getKeyValue())) {
				if (spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("INST")) {
					fopQuery = session.createQuery(
							"select fo from FopOrder fo where fo.fopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag and fo.fopType in (:fopType1, :fopType2 ) ");
					fopQuery.setParameter("fopType1", "W");
					fopQuery.setParameter("fopType2", "U");
				}
				else if (spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("CAST")) {
					fopQuery = session
							.createQuery("select fo from FopOrder fo where fo.relFopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag ");
				}
			}
			else {
				if (spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("INST") && (StringUtils.equals(FOP_TYPE_IPTAL_YMSK, fopType) || (StringUtils.equals(FOP_TYPE_CANCEL, fopType)))) {
					fopQuery = session.createQuery(
							"select fo from FopOrder fo where fo.fopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag ");
				}
				else {
					fopQuery = session.createQuery(
							"select fo from FopOrder fo where fo.fopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag and fo.fopType in (:fopType1, :fopType2 ) ");
					fopQuery.setParameter("fopType1", "W");
					fopQuery.setParameter("fopType2", "U");
				}

			}

			List listFopOrd = null;

			if (fopQuery != null) {
				fopQuery.setParameter("msgLinkRef", spOut.getAsString("MSG_LINK_REF"));
				fopQuery.setParameter("intExtFlag", spOut.getAsString("INTEXT_FLAG"));
				listFopOrd = fopQuery.list();
			}

			if (listFopOrd != null && listFopOrd.size() > 0) {
				FopOrder fopOrd = (FopOrder) listFopOrd.get(0);
				if ((spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("INST") && !spOut.getAsString("FOP_TYPE").equals(KSPConstants.FOP_TYPE_CANCEL))
						|| ((spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("CAST")
								|| (spIn.getAsString("SWIFTIN_MSGFUNCTION").equals("INST") && spOut.getAsString("FOP_TYPE").equals(KSPConstants.FOP_TYPE_CANCEL)))
								&& (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_MATCH)
										|| fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH) || fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_SUSPEND)))) {
					fopOrd.setFopType(spOut.getAsString("FOP_TYPE"));
					fopOrd.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				}
				session.update(fopOrd);
				session.flush();

				if (fopOrd.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER) && (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_CANCEL)
						|| fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_REJECTED) || fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_IPTAL_YMSK))) {
					FopUtil.createInstruction(KSPConstants.FOP_FPCIK_TALIMAT_KODU, fopOrd, spIn);
				}

				spOut.put("FOP_ORDER_OID", fopOrd.getObjid());
				spOut.put("FOP_ORDER_MSG_ID_OID", fopOrd.getMsgIdOid());
				spOut.put("FOP_ORDER_ERROR_CODE_OID", fopOrd.getErrorCodeOid());
				spOut.put("FOP_ORDER_SWIFT_PROCESS_REF", fopOrd.getSwiftProcessRef());
			}
			else {
				throw new KSPException(ErrorConstants.KTE62_errorCode, "KTE62");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP processMT548Inst(SP spIn) throws KSPException {

		SP spOut = new SP();

		tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();

		try {
			String intExtFlag = FOP_EXTERNAL_FLAG;
			String fopType = FOP_TYPE_UNMATCH; // Default value
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgLinkRef = fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getTxId().getAcctOwnrTxId();

			if (StringUtils.equals(FopConstants.MT548_T2S_TRUE, CacheUtil.getGeneralParamByKeyCode(FopConstants.GENERAL_PARAM_MT548_T2S, "1").getKeyValue())) {
				if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetMtchgSts()
						&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getMtchgSts().isSetUmtchd()) {
					fopType = FOP_TYPE_UNMATCH;
				}
				else if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetPrcgSts()
						&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().isSetCxlReqd()) { // ıprc/cand
					fopType = FOP_TYPE_IPTAL_YMSK;
				}
			}
			else {
				if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetPrcgSts() && fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().isSetAckdAccptd()
						&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().getAckdAccptd().isSetNoSpcfdRsn()) {
					fopType = FOP_TYPE_UNMATCH;
				}
				else if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetPrcgSts() && fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().isSetCanc()
						&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().getCanc().getRsnArray(0).getCd().isSetCd()
						&& StringUtils.equals(FopConstants.CANCEL_INST_VALUE, fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().getCanc().getRsnArray(0).getCd().getCd().toString())) {
					fopType = FOP_TYPE_CANCEL;
				}
				else if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetPrcgSts() && fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().isSetCanc()
						&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().getCanc().getRsnArray(0).getCd().isSetCd()
						&& StringUtils.equals(FopConstants.CANCEL_VALUE, fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().getCanc().getRsnArray(0).getCd().getCd().toString())) {
					fopType = FOP_TYPE_IPTAL_YMSK;
				}
			}
			if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetMtchgSts()
					&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getMtchgSts().isSetMtchd()) {
				fopType = FOP_TYPE_MATCH;
			}
			else if (fopMsg.getDocument().getSctiesSttlmTxStsAdvc().isSetPrcgSts()
					&& fopMsg.getDocument().getSctiesSttlmTxStsAdvc().getPrcgSts().isSetRjctd()) {
				fopType = FOP_TYPE_REJECTED;
			}

			if (senderBicCode.equals("MKKCTRIS") || senderBicCode.equals("MKKCTRI0") || senderBicCode.equals("MKKCTRISXXX")
					|| senderBicCode.equals("MKKCTRI0XXX")) {
				intExtFlag = FOP_INTERNAL_FLAG;
			}

			spOut.put("ORDER_INDEX", "1");
			spOut.put("SENDER_BIC_CODE", senderBicCode);
			spOut.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			spOut.put("HEADER_MSG_TYPE", msgType);
			spOut.put("INTEXT_FLAG", intExtFlag);
			spOut.put("FOP_TYPE", fopType);
			spOut.put("MSG_LINK_REF", msgLinkRef);
		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP processMT548Cast(SP spIn) throws KSPException {

		SP orderSP = new SP();
		SP spOut = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt548.cast.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt548.cast.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
		orderSP.putAll(spIn);

		try {
			String intExtFlag = FOP_EXTERNAL_FLAG;
			String fopType = "";
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgLinkRef = fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxId().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();

			if (fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxDtls() != null) {

				String settlPlace = "";
				if (fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxDtls().getDlvrgSttlmPties() != null
						&& fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxDtls().getDlvrgSttlmPties().getDpstry() != null)
					settlPlace = fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxDtls().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
				else
					settlPlace = fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getTxDtls().getRcvgSttlmPties().getDpstry().getId().getAnyBIC();

				if (FopUtil.getFopExtAcc("", "", settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace) == null)
					throw new KSPException(ErrorConstants.KTE64_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");

				if (!(senderBicCode.length() > 6 ? senderBicCode.substring(0, 6) : senderBicCode).equals(settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace))
					throw new KSPException(ErrorConstants.KTE65_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			if (fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getPrcgSts().isSetCanc()
					&& fopMsg.getDocument().getSctiesTxCxlReqStsAdvc().getPrcgSts().getCanc().getNoSpcfdRsn().toString().equals("NORE")) {
				fopType = FOP_TYPE_CANCEL;
			}

			if (senderBicCode.equals("MKKCTRIS") || senderBicCode.equals("MKKCTRI0") || senderBicCode.equals("MKKCTRISXXX")
					|| senderBicCode.equals("MKKCTRI0XXX")) {
				intExtFlag = FOP_INTERNAL_FLAG;
			}

			spOut.put("ORDER_INDEX", "1");
			spOut.put("SENDER_BIC_CODE", senderBicCode);
			spOut.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			spOut.put("HEADER_MSG_TYPE", msgType);
			spOut.put("INTEXT_FLAG", intExtFlag);
			spOut.put("FOP_TYPE", fopType);
			spOut.put("MSG_LINK_REF", msgLinkRef);

		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP processMT544MT546NewMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		SP spOut = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FOPType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FOPDocument) (Tools.unmarshal(msgXml))).getFOP();
		orderSP.putAll(spIn);

		try {

			String settlPlace = "";
			String intExtFlag = FOP_EXTERNAL_FLAG;
			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgLinkRef = fopMsg.getDocument().getSctiesSttlmTxConf().getTxIdDtls().getAcctOwnrTxId().toString();

			if (fopMsg.getDocument().getSctiesSttlmTxConf().getDlvrgSttlmPties() != null
					&& fopMsg.getDocument().getSctiesSttlmTxConf().getDlvrgSttlmPties().getDpstry() != null)
				settlPlace = fopMsg.getDocument().getSctiesSttlmTxConf().getDlvrgSttlmPties().getDpstry().getId().getAnyBIC();
			else
				settlPlace = fopMsg.getDocument().getSctiesSttlmTxConf().getRcvgSttlmPties().getDpstry().getId().getAnyBIC();

			if (FopUtil.getFopExtAcc("", "", settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace) == null) {
				throw new KSPException(ErrorConstants.KTE64_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			if (!(senderBicCode.length() > 6 ? senderBicCode.substring(0, 6) : senderBicCode)
					.equals(settlPlace.length() > 6 ? settlPlace.substring(0, 6) : settlPlace)) {
				throw new KSPException(ErrorConstants.KTE65_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			spOut.put("ORDER_INDEX", "1");
			spOut.put("SENDER_BIC_CODE", senderBicCode);
			spOut.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			spOut.put("HEADER_MSG_TYPE", msgType);
			spOut.put("INTEXT_FLAG", intExtFlag);
			spOut.put("MSG_LINK_REF", msgLinkRef);

			Session session = HibernateUtil.getSession();

			Query fopQuery = session
					.createQuery("select fo from FopOrder fo where fo.fopMsgRef=:msgLinkRef and fo.intExtFlag=:intExtFlag ");
			fopQuery.setParameter("msgLinkRef", msgLinkRef);
			fopQuery.setParameter("intExtFlag", KSPConstants.FOP_EXTERNAL_FLAG);

			List listFopOrd = fopQuery.list();
			if (listFopOrd.size() > 0) {
				FopOrder fopOrd = (FopOrder) listFopOrd.get(0);
				String instOid = "";

				if (spIn.getAsString("SWIFTIN_MSGTYPE").equals(KSPConstants.MSG_TYPE_544)) {
					instOid = FopUtil.createInstruction(KSPConstants.FOP_FOPGR_TALIMAT_KODU, fopOrd, spIn);
				}
				else if (spIn.getAsString("SWIFTIN_MSGTYPE").equals(KSPConstants.MSG_TYPE_546)) {
					instOid = FopUtil.createInstruction(KSPConstants.FOP_FOPCK_TALIMAT_KODU, fopOrd, spIn);
				}

				fopOrd.setFopType(KSPConstants.FOP_TYPE_OK);
				session.save(fopOrd);
				session.flush();

				SecTransEntry secTrans = new SecTransEntry();
				secTrans.setErrorCode(fopOrd.getErrorCodeOid());
				secTrans.setMsgSeqNo(new BigDecimal(spIn.getAsString("ORDER_INDEX")));
				secTrans.setSdrMbrIdOid(fopOrd.getSdrMbrIdOid()); // Kıymet
																	// Gönderen
																	// Üye
																	// -Hesap
																	// -Alt
																	// Hesap
				secTrans.setSdrInvAccNoOid(fopOrd.getSdrInvAccOid());
				secTrans.setSdrInvSubaccNoOid(fopOrd.getSdrInvSubAccOid());
				secTrans.setRcvMbrIdOid(fopOrd.getRcvMbrIdOid()); // Kıymet
																	// Gönderilen
																	// Üye
																	// -Hesap
																	// -Alt
																	// Hesap
				secTrans.setRcvInvAccNoOid(fopOrd.getRcvInvAccOid());
				secTrans.setRcvInvSubaccNoOid(fopOrd.getRcvInvSubAccOid());
				secTrans.setAddDefCodeOid(fopOrd.getAddDefCodeOid());// Kıymet
																		// Ek
																		// tanım
																		// kodu
				secTrans.setSecTransOpType(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED);
				secTrans.setIsinMicOid(fopOrd.getIsinMicOid());
				secTrans.setTransDate(new MKKDateTime(true).toDateString());
				secTrans.setValorDate(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getValorDate()));
				secTrans.setSdrMbrText("");
				secTrans.setTransAmount(fopOrd.getTransferAmount());
				secTrans.setTransReason((fopOrd.getTransferReason() != null) ? fopOrd.getTransferReason() : "1");
				secTrans.setBlockageCode(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
				secTrans.setParcaliBlokaj(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
				secTrans.setEarliestTime(KSPConstants.VAL_MIN_TIME);
				secTrans.setLatestTime(KSPConstants.VAL_MAX_TIME);
				secTrans.setLatestDate(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getLatestExpiryDate()));
				secTrans.setParcaliTrans(fopOrd.getPieceTransfer());
				secTrans.setGuaranteed(KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
				secTrans.setMbrPriority(
						fopOrd.getMemberPriority() != null ? new BigDecimal(fopOrd.getMemberPriority()) : new BigDecimal("50"));
				secTrans.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
				secTrans.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				secTrans.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
				secTrans.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
				secTrans.setImmediateTransfer(KSPConstants.TRANSFER_IS_IMMEDIATE);
				secTrans.setConfirmMsgIdOid(fopOrd.getMsgIdOid());
				secTrans.setAcceptMsgIdOid(fopOrd.getMsgIdOid());
				secTrans.setSdrRef(fopOrd.getSdrInvRef());
				secTrans.setSdrRefKey("1");
				session.save(secTrans);
				session.flush();

				FopMatchedOrder foMatchOrder = new FopMatchedOrder();
				foMatchOrder.setFopMatchedOrderOid(fopOrd.getObjid());
				foMatchOrder.setFopOrderOid(fopOrd.getObjid());
				foMatchOrder.setMatchedDate(new MKKDateTime().getDateTime());
				foMatchOrder.setOpType(FopConstants.STAT_ACTIVE);
				foMatchOrder.setSettledNotif(FopConstants.FOP_SETTLED_NOTIF_00);
				foMatchOrder.setInstructionOid(instOid);
				foMatchOrder.setSecTransOid(secTrans.getObjid());
				session.save(foMatchOrder);
				session.flush();

				spOut.put("FOP_ORDER_OID", fopOrd.getObjid());
				spOut.put("FOP_ORDER_MSG_ID_OID", fopOrd.getMsgIdOid());
				spOut.put("FOP_ORDER_ERROR_CODE_OID", fopOrd.getErrorCodeOid());
				spOut.put("FOP_ORDER_SWIFT_PROCESS_REF", fopOrd.getSwiftProcessRef());
			}
			else {
				throw new KSPException(ErrorConstants.KTE62_errorCode, "KTE62");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP processMT353NewMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType isinBalMsg = null;

		String msgXml = spIn.getAsString("XML");
		isinBalMsg = ((tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKDocument) (Tools.unmarshal(msgXml))).getMKK();
		orderSP.putAll(spIn);

		try {

			String msgType = isinBalMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = isinBalMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgDateStr = isinBalMsg.getDocument().getSctiesBalCtdyRpt().getStmtGnlDtls().getStmtDtTm().getDt().toString();
			String account = isinBalMsg.getDocument().getSctiesBalCtdyRpt().getSfkpgAcct().getId();
			String isin = isinBalMsg.getDocument().getSctiesBalCtdyRpt().getSubAcctDtlsArray(0).getBalForSubAcctArray(0).getFinInstrmId().getISIN().toString();
			
			String balance = "";
			String msgDate = StringUtils.isNotBlank(msgDateStr)
					? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(msgDateStr)) : "";

			if (isinBalMsg.getDocument().getSctiesBalCtdyRpt().getSubAcctDtlsArray(0).getBalForSubAcctArray(0).getAggtBal().getQty()
					.getQty().getQty().getUnit() != null) {
				balance = isinBalMsg.getDocument().getSctiesBalCtdyRpt().getSubAcctDtlsArray(0).getBalForSubAcctArray(0).getAggtBal()
						.getQty().getQty().getQty().getUnit().toString();
			}
			else {
				balance = isinBalMsg.getDocument().getSctiesBalCtdyRpt().getSubAcctDtlsArray(0).getBalForSubAcctArray(0).getAggtBal()
						.getQty().getQty().getQty().getFaceAmt().toString();
			}

			if (FopUtil.getFopExtAcc("", "", senderBicCode.length() > 6 ? senderBicCode.substring(0, 6) : senderBicCode) == null) {
				throw new KSPException(ErrorConstants.KTE64_errorCode, "External işlemler için Takas yeri external saklamacılardan biri olmalıdır.");
			}

			if (!spIn.getAsString("EXT_MSG_TYPE").equals("NEWM")) {
				throw new KSPException(ErrorConstants.KAP05_errorCode, "Mesaj fonksiyonu NEWM olmalıdır.");
			}

			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_MOM);
			orderSP.put("HEADER_MSG_TYPE", msgType);
			orderSP.put("SWIFT_IN_OID", spIn.getAsString("SWIFT_IN_OID"));
			orderSP.put("MESSAGE_DATE", new MKKDateTime(msgDate).toString());
			orderSP.put("ACCOUNT", account);
			orderSP.put("ISIN", isin);
			orderSP.put("BALANCE", balance);

			orderSP.setServiceName(MksServiceEnum.KTE_PROCESS_MT535_EXT_INCOMING_MSG);
			return ServiceExecuter.execute(orderSP);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			FopUtil.call_NOTIFICATION(spIn, "0", new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}