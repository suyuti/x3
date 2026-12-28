package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Trade)
public class AS120 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.AS_AS120_CREDIT_DISTRIBUTION)
	public static SP processCreditDistribution(SP spin) throws KSPException, UnsupportedEncodingException {

		String msgType = spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
		String msgFunction = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
		String msgIdOID = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

		try {
			String senderMember = "";
			String sdrMbrOid = "";
			String rcvMember = "";
			String rcvMbrOid = "";
			String userType = "";
			String toAccountOid = "";
			String senderBIC = spin.getAsString("senderBIC");
			String senderAccount = spin.getAsString("senderAccount");
			String rcvBIC = spin.getAsString("rcvBIC");
			String rcvAccount = spin.getAsString("rcvAccount");
			String isin = spin.getAsString("ISIN");
			String mic = spin.getAsString("MIC");
			String amount = spin.getAsString("transferAmount");
			String settDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString("settDate")));
			String sender = spin.getAsString("SENDER");
			String idType = spin.getAsString("ID_TYPE");

			// AS019
			if (!StringUtils.equals(TradeConstants.FROM_TVS_TBTAH_BISTECH, senderAccount))
				throw new KSPException(ErrorConstants.AS019_errorCode);

			if (StringUtils.isNotBlank(spin.getAsString("senderMember"))) {
				senderMember = StringUtils.substring(spin.getAsString("senderMember"), spin.getAsString("senderMember").length() - 3);
				sdrMbrOid = TradeUtil
				        .call_ACCOUNT_VALIDATE_MEMBER(senderMember, userType, msgType, msgFunction, SENDER, mic)
				        .getAsString("MBR_OID");
			}
			else if (StringUtils.isNotEmpty(spin.getAsString("senderBIC"))) {
				// AS018
				sdrMbrOid = TradeUtil.getMbrIdOidFromMbrBicCode(senderBIC, KSPConstants.BIC_CODE_BRANCH);
			}

			String serbestSubAccOID = new SubAccountModel().findBySubAccCode(SERBEST).getObjid();
			String senderAccOid = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(sdrMbrOid, TAKASBANK_TAKAS_HAVUZ_HESABI).getAsString("ACC_OID");
			String isinMicOid = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, msgType, msgFunction).getAsString("ISIN_MIC_OID");
			String addDefOID = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid();

			// B002
			BigDecimal balanceAmount = TradeUtil.call_INSTRUCTION_GET_BALANCE(senderAccOid, serbestSubAccOID, isinMicOid, addDefOID);
			if (balanceAmount.compareTo(new BigDecimal(amount)) < 0)
				throw new KSPException(ErrorConstants.B002_errorCode,
				        "İlgili MIC kodu + ISIN kodu + Ek tanıma ait Takasbank Takas havuzunda (TBTAH= hesap sınıfı 14) bakiye olmalıdır. ");

			if (StringUtils.isNotEmpty(spin.getAsString("rcvMember"))) {
				rcvMember = StringUtils.substring(spin.getAsString("rcvMember"), spin.getAsString("rcvMember").length() - 3);
				rcvMbrOid = TradeUtil
				        .call_ACCOUNT_VALIDATE_MEMBER(rcvMember, userType, msgType, msgFunction, SENDER, mic)
						.getAsString("MBR_OID");
			}
			else if (StringUtils.isNotEmpty(spin.getAsString("rcvBIC"))) {
				// AS018
				rcvMbrOid = TradeUtil.getMbrIdOidFromMbrBicCode(rcvBIC, KSPConstants.BIC_CODE_BRANCH);
				rcvMember = CacheHelper.getCacheByOid(rcvMbrOid, Member.class).getMbrId();
			}

			String rcvAcc[] = StringUtils.split(rcvAccount, "-");
			boolean isRecieverAccountAKTAH = rcvAcc[1].equals(KSPConstants.HESAP_AKTAH); // CCP
			boolean isRecieverAccountAKNCH = rcvAcc[1].equals(KSPConstants.HESAP_AKNCH); // NCCP

			if (StringUtils.equals(idType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED) && !StringUtils.equals(TradeConstants.ACC_CLASS_TBCCP, rcvAcc[1])
					&& !StringUtils.equals(TradeConstants.ACC_CLASS_TBNCC, rcvAcc[1]) && !StringUtils.equals(TradeConstants.ACC_CLASS_DEFS, rcvAcc[1])) {

				String preAccNo = isRecieverAccountAKTAH ? TradeConstants.PRE_CH_CCP_MBR_CODE : (isRecieverAccountAKNCH ? TradeConstants.PRE_CH_NCCP_MBR_CODE : "");

				toAccountOid = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo(sdrMbrOid, preAccNo + rcvAcc[0]).getAsString("ACC_OID");

				rcvMbrOid = sdrMbrOid;
			}
			else {
				SP validateAccSP = new SP();
				validateAccSP.put("USER_TYPE", TradeUtil.getDefinedUser(sender, "").getAsStringNotFound("USER_TYPE"));
				validateAccSP.put("MSG_TYPE", msgType);
				validateAccSP.put("MSG_FUNCTION", msgFunction);
				validateAccSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				validateAccSP.put("MEMBER_ID", rcvMember);
				validateAccSP.put("ACC_NO", rcvAcc.length > 3 ? rcvAcc[1] + "-" + rcvAcc[2] : rcvAcc[1]);
				toAccountOid = TradeUtil.call_ACCOUNT_VALIDATE_ACCOUNT(validateAccSP).getAsString("ACC_OID");
			}

			String settlementType = "";
			if (StringUtils.equals(msgFunction, TradeConstants.PURPOSE_DISTRIBUTE_SETTL_RCV))
				settlementType = KSPConstants.SETTLEMENT_TYPE_NET;
			else if (StringUtils.equals(msgFunction, TradeConstants.PURPOSE_DISTRIBUTE_SETTL_RCV_BRUT))
				settlementType = KSPConstants.SETTLEMENT_TYPE_BRUT;

			boolean update = false;
			String instCodeOid = "";
			String toSubAcc = serbestSubAccOID;
			boolean isAraciKurumTakasHavuzu = isRecieverAccountAKTAH || isRecieverAccountAKNCH;

			if (StringUtils.equals(settlementType, KSPConstants.SETTLEMENT_TYPE_BRUT)) {
				if (StringUtils.equals(idType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
					if (isAraciKurumTakasHavuzu) {
						// seed Aktah
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_ALACAK_DAGITIMI).getObjid();
					}
					else {
						// seed tbccp tbncc
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_HESAPLARI_ALACAK_DAGITIMI).getObjid();
						toSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT).getAsString("subAccOid");
					}
				}
				else {
					if (isAraciKurumTakasHavuzu) {
						// !seed Aktah
						instCodeOid = new InstructionCodeModel().findByInstCode(BRUT_TAKAS_ALACAK_DAGITIMI).getObjid();
						toSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT).getAsString("subAccOid");
						update = true;
					}
					else {
						// !seed tbccp tbncc
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_HESAPLARI_ALACAK_DAGITIMI).getObjid();
						toSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT).getAsString("subAccOid");
					}
				}
			}
			else {
				if (StringUtils.equals(idType, KSPConstants.BISTECH_MESSAGE_TYPE_SEED)) {
					if (isAraciKurumTakasHavuzu) {
						// net seed Aktah
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_ALACAK_DAGITIMI).getObjid();
					}
					else {
						// net seed tbccp tbncc
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_HESAPLARI_ALACAK_DAGITIMI).getObjid();
					}
				}
				else {
					if (isAraciKurumTakasHavuzu) {
						// net !seed Aktah
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_ALACAK_DAGITIMI).getObjid();
						update = true;
					}
					else {
						// net !seed tbccp tbncc
						instCodeOid = new InstructionCodeModel().findByInstCode(TAKAS_HESAPLARI_ALACAK_DAGITIMI).getObjid();
					}
				}
			}

			String instId = TradeUtil.getTalimatID();
			String instSeqNo = "1";
			String instDate = settDate;
			String instTime = new MKKDateTime(false).toTimeString();
			String instStatus = ANLIK;
			BigDecimal transferAmount = new BigDecimal(amount);
			BigDecimal remainder = new BigDecimal(amount);
			String pieced = HAYIR;
			BigDecimal priority = new BigDecimal(50);
			String startDate = new MKKDateTime(true).toDateString();
			String endDate = new MKKDateTime(true).toDateString();
			String startTime = new MKKDateTime(0, 0, 0, 0).toTimeString();
			String endTime = new MKKDateTime(23, 59, 0, 0).toTimeString();
			String addDefCode = addDefOID;
			String isinMic = isinMicOid;
			String fromMember = sdrMbrOid;
			String toMember = rcvMbrOid;
			String fromAccount = senderAccOid;
			String toAccount = toAccountOid;
			String fromSubAcc = serbestSubAccOID;

			BigDecimal csdPriority = new BigDecimal(1);
			BigDecimal msgSeq = spin.get("ORDER_INDEX").toBigDecimal();

			TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOid, instDate, addDefCode, instStatus, instTime, transferAmount,
					remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount, isinMic,
					fromSubAcc, toSubAcc, csdPriority, msgSeq, msgIdOID);

			IiSettlementDc currentIISettlementDc = TradeUtil.getIISettlementDc(settDate, rcvMbrOid, isinMicOid, addDefOID, ALACAK, settlementType, null);
			if (currentIISettlementDc != null && update)
				TradeUtil.decreaseIISettlementDcAmount(currentIISettlementDc, amount, instId, msgIdOID);

			TradeUtil.makeSuccessNotification(spin, "", false);
		}
		catch (Exception e) {
			TradeUtil.makeErrorNotification(spin, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}