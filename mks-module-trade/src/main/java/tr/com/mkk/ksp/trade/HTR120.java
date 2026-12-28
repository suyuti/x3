package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.BorcKapamaRepo;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Trade)
public class HTR120 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.HTR120_CREDIT_DISTRIBUTION)
	public static SP processCreditDistribution(SP spin) throws KSPException, UnsupportedEncodingException {

		String settlementType = SETTLEMENT_TYPE_REPO;

		// Message Params
		String msgIdOID = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		String sender = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
		String messageType = spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
		String purpose = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

		try {
			Session session = HibernateUtil.getSession();

			String senderMember = "";
			String sdrMbrOid = "";
			String rcvMember = "";
			String rcvMbrOid = "";
			String userType = "";
			String toAccountOid = "";
			String rcvBIC = spin.getAsString("rcvBIC");
			String rcvAccount = spin.getAsString("rcvAccount");
			String isin = spin.getAsString("ISIN");
			String mic = spin.getAsString("MIC");
			String opType = spin.getAsString("OP_TYPE");
			String instCode = spin.getAsString("INST_CODE");
			BigDecimal transferAmount = spin.get("transferAmount").toBigDecimal();
			String fundCode = spin.existsAndNotBlank("FON_KODU") ? spin.getAsString("FON_KODU") : null;
			String orderIndex = spin.existsKey("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "1";
			String rcvSubAccount = spin.getAsString("rcvSubAccount");
			String bpFlag = spin.getAsString("bpFlag");

			String settDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString("settDate")));

			// Sender
			senderMember = KSPConstants.TAKASBANK_CODE;
			sdrMbrOid = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(senderMember, userType, messageType, purpose, SENDER, mic).getAsString("MBR_OID");
			String senderAccOid = TradeUtil.getAccountOidByClassAndMbrOid(sdrMbrOid, TAKASBANK_PAY_REPO_TAKAS_HAVUZ_HESABI);

			// Receiver
			String akMemberID = "";
			if (StringUtils.isNotEmpty(spin.getAsString("rcvMember"))) {
				akMemberID = StringUtils.substring(spin.getAsString("rcvMember"), spin.getAsString("rcvMember").length() - 3);
				rcvMbrOid = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(rcvMember, userType, messageType, purpose, SENDER, mic).getAsString("MBR_OID");
			}
			else if (StringUtils.isNotEmpty(rcvBIC)) {
				rcvMbrOid = TradeUtil.getMbrIdOidFromMbrBicCode(rcvBIC, KSPConstants.BIC_CODE_BRANCH);
				akMemberID = TradeUtil.getMemberId(rcvMbrOid);
			}

			if (StringUtils.equals(spin.getAsString("ID_TYPE"), KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
				rcvMember = KSPConstants.TAKASBANK_CODE;
				rcvMbrOid = TradeUtil.getMemberOid(rcvMember);
				rcvAccount = TradeConstants.BISTECH_RCV_ACC_PREFIX + akMemberID;
			}
			else {
				rcvMember = akMemberID;
				if(!rcvAccount.equals(KSPConstants.HESAP_RPNCH))
					rcvAccount = KSPConstants.HESAP_RPTAH;
			}
			
			spin.put("rcvAccount", rcvAccount);

			SP validateAccSP = new SP();
			validateAccSP.put("USER_TYPE", TradeUtil.getDefinedUser(sender, "").getAsStringNotFound("USER_TYPE"));
			validateAccSP.put("MSG_TYPE", messageType);
			validateAccSP.put("MSG_FUNCTION", purpose);
			validateAccSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			validateAccSP.put("MEMBER_ID", rcvMember);
			validateAccSP.put("ACC_NO", rcvAccount);
			toAccountOid = TradeUtil.call_ACCOUNT_VALIDATE_ACCOUNT(validateAccSP).getAsString("ACC_OID");

			String toSubAccOid = new SubAccountModel().findBySubAccCode(rcvSubAccount).getObjid();

			String isinMicOid = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, messageType, purpose).getAsString("ISIN_MIC_OID");
			String addDefOID = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid();

			String serbestSubAccOID = new SubAccountModel().findBySubAccCode(SERBEST).getObjid();
			BigDecimal balanceAmount = TradeUtil.call_INSTRUCTION_GET_BALANCE(senderAccOid, serbestSubAccOID, isinMicOid, addDefOID);

			if (balanceAmount.compareTo(transferAmount) < 0)
				throw new KSPException(ErrorConstants.B002_errorCode, "İlgili MIC kodu + ISIN kodu + Ek tanıma ait Takasbank Takas havuzunda (TBTAH= hesap sınıfı 14) bakiye olmalıdır. ");

			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);

			BorcKapamaRepo bkr = new BorcKapamaRepo();
			bkr.setSdrMbrIdOid(sdrMbrOid);
			bkr.setSdrAccIdOid(senderAccOid);
			bkr.setSdrSubAccOid(serbestSubAccOID);
			bkr.setRcvMbrIdOid(rcvMbrOid);
			bkr.setRcvAccIdOid(toAccountOid);
			bkr.setRcvSubAccOid(toSubAccOid);
			bkr.setAddDefCodeOid(addDefOID);
			bkr.setIsinOid(isinMic.getIsin().getObjid());
			bkr.setMicOid(isinMic.getMic().getObjid());
			bkr.setIsinsMic(isinMic);
			bkr.setFundCode(fundCode);
			bkr.setAmount(transferAmount);
			bkr.setOpStat(KSPConstants.OP_STAT_ONAY);
			bkr.setOpType(opType);
			bkr.setMsgIdOid(msgIdOID);

			session.save(bkr);
			session.flush();

			String instID = TradeUtil.createInstruction(
					settDate,
					bkr.getSdrMbrIdOid(),
					bkr.getRcvMbrIdOid(),
					bkr.getSdrAccIdOid(),
					bkr.getRcvAccIdOid(),
					bkr.getSdrSubAccOid(),
					bkr.getRcvSubAccOid(),
					isinMicOid,
					bkr.getAddDefCodeOid(),
					bkr.getAmount(),
					instCode,
					bkr.getMsgIdOid(),
					orderIndex,
					KSPConstants.ANLIK,
					new BigDecimal(50),
					KSPConstants.HAYIR).getAsString("MKK_INST_ID");

			if (!StringUtils.equals(spin.getAsString("ID_TYPE"), KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
				IiSettlementDc currentIISettlementDc = TradeUtil.getIISettlementDc(settDate, rcvMbrOid, isinMicOid, addDefOID, ALACAK, settlementType, bpFlag);
				if (currentIISettlementDc != null)
					TradeUtil.decreaseIISettlementDcAmount(currentIISettlementDc, String.valueOf(transferAmount), instID, msgIdOID);
			}

			if (StringUtils.equals(spin.getAsString("ID_TYPE"), KSPConstants.BISTECH_MESSAGE_TYPE_SEMN)) {
				// İlgili Kurum, MIC, ISIN, Ektanıma ait INSTRUCTIONS listesinde
				// INST_DATE=güncel tarih, FROM_CSD_ACC_ID=RPTAH, FROM_SUB_ACC_CODE=SERB,
				// INST_STAT in "BB,BK,BH,GO" olan kayıtlar bulunur, bulunan kayıtların INST_STAT='TB' olarak güncellenir.
				TradeUtil.updateInstructionList(rcvMbrOid, isinMic.getObjid(), addDefOID, serbestSubAccOID, settlementType, msgIdOID);
			}

			TradeUtil.makeSuccessNotification(spin, "", false);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "", e);
			TradeUtil.makeErrorNotification(spin, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}