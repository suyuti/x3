package tr.com.mkk.ksp.rightusing.swift;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK24Process {

	@MksService(serviceName = MksServiceEnum.HK24WS_MT565_PROCESS_MESSAGE)
	public SP processMT565NewMsg(SP spIn) throws KSPException {

		SP orderSP = new SP();
		SP spOut = null;

		tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType fopMsg = null;

		String msgXml = spIn.getAsString("XML");
		fopMsg = ((MKKDocument) (Tools.unmarshal(msgXml))).getMKK();

		orderSP.putAll(spIn);

		try {

			if (!fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getOptnTp().getCd().toString().equals("EXER")) {
				throw new KSPException(ErrorConstants.HK173_errorCode, "Üye Kodu tanımlı olmalıdır");
			}

			String msgType = fopMsg.getHeader().getApplicationHeaderBlock().getMessageType();
			String senderBicCode = fopMsg.getHeader().getBasicHeaderBlock().getSenderBicCode();
			String msgRef = fopMsg.getDocument().getCorpActnInstr().getId().getId();
			String swiftProcessRef = fopMsg.getDocument().getCorpActnInstr().getCorpActnGnlInf().getCorpActnEvtId(); // Hak
																														// bildirim
																														// mesaj
																														// ref
																														// .no
			String eventType = fopMsg.getDocument().getCorpActnInstr().getCorpActnGnlInf().getEvtTp().getCd().toString();
			String isin = fopMsg.getDocument().getCorpActnInstr().getCorpActnGnlInf().getUndrlygScty().getSctyId().getId().getISIN();
			String accNo = fopMsg.getDocument().getCorpActnInstr().getAcctDtls().getSfkpgAcct();
			String mbrBicCode = fopMsg.getDocument().getCorpActnInstr().getAcctDtls().getAcctOwnr().getBICOrBEI();
			String identification = fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getOptnNb().getNb();
			String sendBic565 = fopMsg.getDocument().getCorpActnInstr().getAcctDtls().getAcctOwnr().getBICOrBEI();
			BigDecimal financialBalance = new BigDecimal("0");

			if (fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getSctiesQty().getInstdOrQtyToRcv().getQtyToRcv().isSetQty())
				financialBalance = fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getSctiesQty().getInstdOrQtyToRcv().getQtyToRcv()
						.getQty().getUnit();
			else if (fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getSctiesQty().getInstdOrQtyToRcv().getQtyToRcv().getQty()
					.isSetFaceAmt())
				financialBalance = fopMsg.getDocument().getCorpActnInstr().getCorpActnInstr().getSctiesQty().getInstdOrQtyToRcv().getQtyToRcv()
						.getQty().getFaceAmt();

			orderSP.put("ORDER_INDEX", "1");
			orderSP.put("PURPOSE", spIn.getAsString("PURPOSE"));
			orderSP.put("SENDER", spIn.getAsString("SENDER"));
			orderSP.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			orderSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_SWIFT);
			orderSP.put("MSG_TYPE", msgType);
			orderSP.put("SENDER_BIC_CODE", senderBicCode);
			orderSP.put("MSG_REF", msgRef);
			orderSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
			orderSP.put("EVENT_TYPE", eventType);
			orderSP.put("ISIN", isin);
			orderSP.put("MBR_BIC_CODE", mbrBicCode);
			orderSP.put("ACC_NO", accNo);
			orderSP.put("IDENTIFICATION", identification);
			orderSP.put("BALANCE", financialBalance);
			orderSP.put("MT565_SEND_BIC", sendBic565);
			orderSP.setServiceName(MksServiceEnum.HK_HK24_PROCESS_FROM_WS);
			spOut = ServiceExecuter.executeInNewTx(orderSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;

	}

	/**
	 * <b>Servis adi: </b>HK_HK24_PROCESS_FROM_WS <br>
	 * <b>Amac: </b>Hak Kullanım giriş ve Onay işlemlerini swift üzerinden yapar. <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK_HK24_PROCESS_FROM_WS)
	public SP processOrderFromWS(SP spIn) throws KSPException {
		SP spPrcs = new SP();
		String mbrId = "";
		try {

			if (!spIn.getAsString("MBR_BIC_CODE").equals(spIn.getAsString("SENDER_BIC_CODE"))) {
				throw new KSPException(ErrorConstants.HK172_errorCode, "");
			}

			spPrcs.putAll(spIn);
			mbrId = RightUsingUtil.getMbrIdByBicCode(spIn.getAsString("MBR_BIC_CODE"), KSPConstants.BIC_CODE_BRANCH);
			spPrcs.put("ISIN", spIn.getAsString("ISIN"));
			spPrcs.put("MBR_ID", mbrId);
			spPrcs.put("ACC_NO", spIn.getAsString("ACC_NO"));
			spPrcs.put("SUB_ACC_ID", KSPConstants.SERBEST);
			spPrcs.put("COMMENT", "");
			spPrcs.put("ADD_DEF", KSPConstants.ADD_DEF_CODE_A);
			spPrcs.put("BALANCE", spIn.getAsString("BALANCE"));
			spPrcs.put("MSG_CHANNEL", spIn.getAsString("MSG_CHANNEL"));
			spPrcs.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spPrcs.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			spPrcs.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			spPrcs.put("RELATED_REF", spIn.getAsString("RELATED_REF"));
			spPrcs.put("SENDER_BIC_CODE", spIn.getAsString("SENDER_BIC_CODE"));
			spPrcs.put("MT565_SEND_BIC", spIn.getAsString("MT565_SEND_BIC"));
			spPrcs.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));
			spPrcs.put("PROCESS_TYPE", "HK24");

			SP spRuInfos = RightUsingUtil.getRuInfosForWS(spIn.getAsString("ISIN"), new MKKDateTime(true), new MKKDateTime(false));
			spPrcs.put("RU_INFOS_OID", spRuInfos.getAsString("RU_INFOS_OID"));
			spPrcs.put("HAK_KULLANDIRIM_REF_NO", spRuInfos.getAsString("RU_REF_NO"));

			spPrcs.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
			spPrcs = ServiceExecuter.executeInNewTx(spPrcs);

			if (RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spIn.getAsString("SENDER"), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("TYPE"),
			        RightUsingConstants.PURPOSE_HK24_APPROVE).existsKey("AUTH_ID_OID")) {

				SP approveSP = new SP(spIn);
				approveSP.put("AUTO_APPROVE", true);
				approveSP.put("REF_NO", spPrcs.getAsString("REF_NO"));
				approveSP.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));
				approveSP.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL);

				ServiceExecuter.executeInNewTx(approveSP);
			}
		}
		catch (Exception ex) {
			KSPException kex = new KSPException(ex);
			String excDetail = kex.getMessage();
			String excCode = kex.getCode();
			MkkLogger.log(MkkLevel.WARN, null, ex);
			spPrcs.put("ERROR_CODE", excCode);
			spIn.put("MBR_ID", mbrId);
			spIn.put("ERROR_CODE_DETAIL", excDetail);
			spIn.put("ADDTL_RSN_INF", excCode);
			spIn.put("REF_NO", spPrcs.existsAndNotEmpty("REF_NO") ? spPrcs.getAsString("REF_NO") : "");
			RightUsingUtil.makeSwiftNotifForMembers(spIn, RightUsingConstants.PURPOSE_MT567REJT, KSPConstants.SWIFT_NOTIF_PARAM_MT567);
		}

		if (spIn.existsKey("SWIFTIN_OBJID")) {
			MkkLogger.log(MkkLevel.INFO,
			        "SWIFTIN tablosundan " + spIn.getAsString("SWIFTIN_OBJID") + " objidli kayıt işlenirken oluşan FOP_ORDER_OID: "
			                + (spPrcs.existsKey("FOPOID") ? spPrcs.getAsString("FOPOID") : "OLUSMADI") + "HATA: "
			                + (spPrcs.existsAndNotBlank("ERROR_CODE") ? spPrcs.getAsString("ERROR_CODE") : "YOK"));

			if (spPrcs.existsAndNotBlank("ERROR_CODE")) {
				if (new KSPException(spPrcs.getAsString("ERROR_CODE")).getCode().equals(ErrorConstants.SYS0_errorCode))
					throw new KSPException(ErrorConstants.KTE61_errorCode, "FopOrder kaydında hata oluştu. Hata : {0}",
					        new String[] { spPrcs.getAsString("ERROR_CODE") });
				else
					throw new KSPException(spPrcs.getAsString("ERROR_CODE"), "");
			}
		}

		return spPrcs;
	}

}
