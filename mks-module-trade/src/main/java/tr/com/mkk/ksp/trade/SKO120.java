package tr.com.mkk.ksp.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ID_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_XTK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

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
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.BorcKapamaRepo;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class SKO120 implements KSPConstants {
	
	private SKO120() {}

	public static final String PARAM_KEY_RCV_MEMBER 	= "rcvMember";

	@MksService(serviceName = MksServiceEnum.SKO120_CREDIT_DISTRIBUTION)
	public static SP processCreditDistribution(SP spin) throws KSPException {
		// Message Params
		String msgIdOID    = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String sender      = spin.getAsString(MESSAGE_PARAM_SENDER_USER);
		String messageType = spin.getAsString(MESSAGE_PARAM_TYPE);
		String purpose 	   = spin.getAsString(MESSAGE_PARAM_PURPOSE);
		
		String settlementType 	= SETTLEMENT_TYPE_SKO;
		
		try {
			String rcvMember 	      = "";
			String rcvMbrOid 	      = "";
			String userType 	      = "";
			String toAccountOid       = "";
			String akMemberID 	      = "";
			String senderMember       = TAKASBANK_CODE;
			String bpFlag		      = spin.getAsString("bpFlag");
			String rcvBIC 		      = spin.getAsString("rcvBIC");
			String rcvAccount 	      = spin.getAsString("rcvAccount");
			String isin 		      = spin.getAsString(PARAM_KEY_ISIN);
			String mic 			      = spin.getAsString(PARAM_KEY_MIC);
			String rcvSubAccount      = spin.getAsString("rcvSubAccount");
			String opType 		      = spin.getAsString(PARAM_KEY_OP_TYPE);
			String msgType 		      = spin.getAsString(PARAM_KEY_MSG_TYPE);
			String instCode 	      = spin.getAsString(PARAM_KEY_INST_CODE);
			String instCodeXtk 		  = spin.getAsString(PARAM_KEY_INST_CODE_XTK);
			BigDecimal transferAmount = spin.get("transferAmount").toBigDecimal();
			String serbestSubAccOid   = new SubAccountModel().findBySubAccCode(SERBEST).getObjid();
			String subAccOid 		  = new SubAccountModel().findBySubAccCode(rcvSubAccount).getObjid();
			String fundCode 		  = spin.existsAndNotBlank(PARAM_KEY_FON_KODU) ? spin.getAsString(PARAM_KEY_FON_KODU) : null;
			String settDate 		  = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString("settDate")));
			String sdrMbrOid 		  = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(senderMember, userType, messageType, purpose, SENDER, mic).getAsString(PARAM_KEY_MBR_OID);			
			String senderAccOidTvs	  = TradeUtil.getAccountOidByClassAndMbrOid(sdrMbrOid, SK_TVS_TAKAS_HAVUZ_HESABI);
			String accOidXtk		  = TradeUtil.getAccountOidByClassAndMbrOid(sdrMbrOid, SK_TVS_XTK_TAKAS_HAVUZ_HESABI);
			String isinMicOid 		  = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, messageType, purpose).getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefOID 		  = new SecAdditionalDefModel().findByAddDefCode(EK_TANIM_ACIK).getObjid();
			BigDecimal balanceAmount  = TradeUtil.call_INSTRUCTION_GET_BALANCE(senderAccOidTvs, serbestSubAccOid, isinMicOid, addDefOID);
			
			if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_RCV_MEMBER))) {
				akMemberID = StringUtils.substring(spin.getAsString(PARAM_KEY_RCV_MEMBER), spin.getAsString(PARAM_KEY_RCV_MEMBER).length() - 3);
				rcvMbrOid  = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(rcvMember, userType, messageType, purpose, SENDER, mic).getAsString(PARAM_KEY_MBR_OID);
			}
			else if (StringUtils.isNotEmpty(rcvBIC)) {
				rcvMbrOid  = TradeUtil.getMbrIdOidFromMbrBicCode(rcvBIC, BIC_CODE_BRANCH);
				akMemberID = TradeUtil.getMemberId(rcvMbrOid);
			}
			
			rcvMember 		 = akMemberID;
			Session session  = HibernateUtil.getSession();
			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			
			if (balanceAmount.compareTo(transferAmount) < 0)
				throw new KSPException(ErrorConstants.B002_errorCode, "İlgili MIC kodu + ISIN kodu + Ek tanıma ait Takasbank Takas havuzunda (TBTAH = hesap sınıfı 14) bakiye olmalıdır.");

			if(!rcvAccount.equals(HESAP_TKNCH))
				rcvAccount = HESAP_TKTAH;
			
			spin.put("rcvAccount", rcvAccount);

			SP validateAccSP = new SP();
			validateAccSP.put(PARAM_KEY_USER_TYPE, TradeUtil.getDefinedUser(sender, "").getAsStringNotFound(PARAM_KEY_USER_TYPE));
			validateAccSP.put(PARAM_KEY_MSG_TYPE, messageType);
			validateAccSP.put(PARAM_KEY_MSG_FUNCTION, purpose);
			validateAccSP.put(PARAM_KEY_SEND_OR_RECEIVE, RECEIVER);
			validateAccSP.put(PARAM_KEY_MEMBER_ID, rcvMember);
			validateAccSP.put(PARAM_KEY_ACC_NO, rcvAccount);
			toAccountOid = TradeUtil.call_ACCOUNT_VALIDATE_ACCOUNT(validateAccSP).getAsString(PARAM_KEY_ACC_OID);

			if(rcvSubAccount.equals(SERBEST) && !StringUtils.equals(msgType, BISTECH_MESSAGE_TYPE_SEMN)) {
				BorcKapamaRepo bkr = new BorcKapamaRepo();
				bkr.setSdrMbrIdOid(sdrMbrOid);
				bkr.setSdrAccIdOid(senderAccOidTvs);
				bkr.setSdrSubAccOid(subAccOid);
				bkr.setRcvMbrIdOid(rcvMbrOid);
				bkr.setRcvAccIdOid(toAccountOid);
				bkr.setRcvSubAccOid(subAccOid);
				bkr.setAddDefCodeOid(addDefOID);
				bkr.setIsinOid(isinMic.getIsin().getObjid());
				bkr.setMicOid(isinMic.getMic().getObjid());
				bkr.setIsinsMic(isinMic);
				bkr.setFundCode(fundCode);
				bkr.setAmount(transferAmount);
				bkr.setOpStat(OP_STAT_ONAY);
				bkr.setOpType(opType);
				bkr.setMsgIdOid(msgIdOID);

				session.save(bkr);
				session.flush();
				
				TradeUtil.createInstruction(settDate, sdrMbrOid, sdrMbrOid, senderAccOidTvs, accOidXtk, subAccOid, subAccOid, isinMicOid, addDefOID, transferAmount, 
															 instCodeXtk, msgIdOID, "1", ANLIK, new BigDecimal(50), HAYIR);
				
				String instId2 = TradeUtil.createInstruction(settDate, sdrMbrOid, rcvMbrOid, accOidXtk, toAccountOid, subAccOid, subAccOid, isinMicOid, addDefOID, transferAmount, 
															 instCode, msgIdOID, "2", ANLIK, new BigDecimal(50), HAYIR).getAsString(PARAM_KEY_MKK_INST_ID);
				
				if (!StringUtils.equals(spin.getAsString(PARAM_KEY_ID_TYPE), BISTECH_MESSAGE_TYPE_SEED)) {
					IiSettlementDc currentIISettlementDc = TradeUtil.getIISettlementDc(settDate, rcvMbrOid, isinMicOid, addDefOID, ALACAK, settlementType, bpFlag);
					if (currentIISettlementDc != null)
						TradeUtil.decreaseIISettlementDcAmount(currentIISettlementDc, String.valueOf(transferAmount), instId2, msgIdOID);
				}

				// INST_STAT in "BB,BK,BH,GO" olan kayıtlar bulunur, bulunan kayıtların INST_STAT='TB' olarak güncellenir.
				if (StringUtils.equals(spin.getAsString(PARAM_KEY_ID_TYPE), BISTECH_MESSAGE_TYPE_SEMN))
					TradeUtil.updateInstructionList(rcvMbrOid, isinMic.getObjid(), addDefOID, subAccOid, settlementType, msgIdOID);

				TradeUtil.makeSuccessNotification(spin, "", false);
			}
			else {	
				BorcKapamaRepo bkr = new BorcKapamaRepo();
				bkr.setSdrMbrIdOid(sdrMbrOid);
				bkr.setSdrAccIdOid(senderAccOidTvs);
				bkr.setSdrSubAccOid(serbestSubAccOid);
				bkr.setRcvMbrIdOid(rcvMbrOid);
				bkr.setRcvAccIdOid(toAccountOid);
				bkr.setRcvSubAccOid(subAccOid);
				bkr.setAddDefCodeOid(addDefOID);
				bkr.setIsinOid(isinMic.getIsin().getObjid());
				bkr.setMicOid(isinMic.getMic().getObjid());
				bkr.setIsinsMic(isinMic);
				bkr.setFundCode(fundCode);
				bkr.setAmount(transferAmount);
				bkr.setOpStat(OP_STAT_ONAY);
				bkr.setOpType(opType);
				bkr.setMsgIdOid(msgIdOID);

				session.save(bkr);
				session.flush();

				String instId = TradeUtil.createInstruction(settDate, bkr.getSdrMbrIdOid(), bkr.getRcvMbrIdOid(), bkr.getSdrAccIdOid(), bkr.getRcvAccIdOid(), bkr.getSdrSubAccOid(), bkr.getRcvSubAccOid(),
															isinMicOid, bkr.getAddDefCodeOid(), bkr.getAmount(), instCode, bkr.getMsgIdOid(), "0", ANLIK, new BigDecimal(50), HAYIR).getAsString(PARAM_KEY_MKK_INST_ID);

				if (!StringUtils.equals(spin.getAsString(PARAM_KEY_ID_TYPE), BISTECH_MESSAGE_TYPE_SEED)) {
					IiSettlementDc currentIISettlementDc = TradeUtil.getIISettlementDc(settDate, rcvMbrOid, isinMicOid, addDefOID, ALACAK, settlementType, bpFlag);
					if (currentIISettlementDc != null)
						TradeUtil.decreaseIISettlementDcAmount(currentIISettlementDc, String.valueOf(transferAmount), instId, msgIdOID);
				}

				// INST_STAT in "BB,BK,BH,GO" olan kayıtlar bulunur, bulunan kayıtların INST_STAT='OB' olarak güncellenir.
				if (StringUtils.equals(spin.getAsString(PARAM_KEY_ID_TYPE), BISTECH_MESSAGE_TYPE_SEMN))
					TradeUtil.updateInstructionList(rcvMbrOid, isinMic.getObjid(), addDefOID, subAccOid, settlementType, msgIdOID);
				
				TradeUtil.makeSuccessNotification(spin, "", false);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "", e);
			TradeUtil.makeErrorNotification(spin, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}