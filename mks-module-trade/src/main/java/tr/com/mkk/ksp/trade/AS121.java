package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

/**
 * Takasbank, Ak tarafından yanlış veya fazla yapılan borçların iadesini burdan yapacaktir.
 */
@Component(name = MksComponent.Trade)
public class AS121 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.AS_AS121_RETURN_DEBIT)
	public static SP processReturnDebitClearing(SP spin) throws KSPException {
		try {
			SP srvOut = null;
			String purpose = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			String msgType = spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String msgIdOID = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			String rcvMbrCode = spin.getAsString("rcvMbrCode");
			String rcvAccount = spin.getAsString("rcvAccount");
			String secAddDef = spin.getAsString("secAddDef");
			String transferAmount = spin.getAsString("transferAmount");

			String takasBankMbrOID = TradeUtil.call_ACCOUNT_GET_MEMBER("", TAKAS).getAsString("MBR_OID");
			String fromAccountOID = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasBankMbrOID, TAKASBANK_TAKAS_HAVUZ_HESABI).getAsString("ACC_OID");
			String addDefOID = TradeUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(secAddDef).getAsString("ADD_DEF_OID");
			String fromSubAccOID = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST).getAsString("subAccOid");
			String isinMicOID = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(spin.getAsString("ISIN"), spin.getAsString("MIC"), spin.getAsString("USER_TYPE"), msgType, purpose)
			        .getAsString("ISIN_MIC_OID");

			if (TradeUtil.call_INSTRUCTION_GET_BALANCE(fromAccountOID, fromSubAccOID, isinMicOID, addDefOID).compareTo(new BigDecimal(transferAmount)) < 0)
				throw new KSPException(ErrorConstants.B002_errorCode, "İlgili MIC kodu + ISIN kodu + Ek tanıma ait Takasbank Takas havuzunda (TBTAH= hesap sınıfı 14) bakiye olmalıdır. ");

			if (StringUtils.isNotEmpty(spin.getAsString("rcvMbrCode")))
				rcvMbrCode = StringUtils.substring(spin.getAsString("rcvMbrCode"), spin.getAsString("rcvMbrCode").length() - 3);
			else if (StringUtils.isNotEmpty(spin.getAsString("rcvBIC")))
				rcvMbrCode = CacheHelper.getCacheByOid(TradeUtil.getMbrIdOidFromMbrBicCode(spin.getAsString("rcvBIC"), KSPConstants.BIC_CODE_BRANCH), Member.class).getMbrId();

			spin.put("rcvMbrCode", rcvMbrCode);

			String rcvAcc[] = StringUtils.split(rcvAccount, "-");
			rcvAccount = rcvAcc[1];
			
			String rcvMbrOID = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(rcvMbrCode, spin.getAsString("USER_TYPE"), msgType, purpose, RECEIVER, spin.getAsString("MIC")).getAsString("MBR_OID");
			String toAccountOID = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(rcvMbrCode, rcvAccount).getAsString("ACC_OID");

			String toSubAccOID = "";
			if (purpose.equals(TradeConstants.PURPOSE_DISTRIBUTE_SETTL_SEMN_BRUT) || purpose.equals(TradeConstants.AS51_PURPOSE_RETURN_DEBIT_CLEARING_BRUT))
				toSubAccOID = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT).getAsString("subAccOid");
			else
				toSubAccOID = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST).getAsString("subAccOid");

			String instCode = "";
			if (purpose.equals(TradeConstants.PURPOSE_RETURN_DEBIT_CLEARING))
				instCode = KSPConstants.TAKAS_BORC_KAPATMA_IPTALI;
			else if (purpose.equals(TradeConstants.AS51_PURPOSE_RETURN_DEBIT_CLEARING_BRUT))
				instCode = KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI;
			else
				instCode = KSPConstants.TAKAS_HESAPLARI_ALACAK_DAGITIMI;

			srvOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(instCode);

			srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(TradeUtil.getTalimatID(), "1", srvOut.getAsString("MKK_INST_CODE_OID"), new MKKDateTime(true).toDateString(), addDefOID, ANLIK,
					new MKKDateTime(false).toTimeString(), new BigDecimal(transferAmount),
					new BigDecimal(transferAmount), new MKKDateTime(true).toDateString(), new MKKDateTime(0, 0, 0, 0).toTimeString(), new MKKDateTime(true).toDateString(),
					new MKKDateTime(23, 59, 0, 0).toTimeString(), HAYIR, new BigDecimal("50"),
					takasBankMbrOID, rcvMbrOID, fromAccountOID, toAccountOID, isinMicOID,
					fromSubAccOID, toSubAccOID, new BigDecimal(1), spin.get("ORDER_INDEX").toBigDecimal(), msgIdOID);

			// İlgili Kurum, Mic, Isin, Ektanıma ait INSTRUCTIONS listesinde INST_DATE=güncel tarih, FROM_CSD_ACC_ID=AKTAH, INST_STAT in "BB,BK,BH,GO" olan kayıtlar bulunur,
			// bulunan kayıtların INST_STAT='TB' olarak güncellenir.
			if (purpose.equals(TradeConstants.PURPOSE_RETURN_DEBIT_CLEARING))
				TradeUtil.updateInstructionList(rcvMbrOID, isinMicOID, addDefOID, toSubAccOID, KSPConstants.SETTLEMENT_TYPE_NET, msgIdOID);

			if (purpose.equals(TradeConstants.AS51_PURPOSE_RETURN_DEBIT_CLEARING_BRUT))
				TradeUtil.updateInstructionList(rcvMbrOID, isinMicOID, addDefOID, toSubAccOID, KSPConstants.SETTLEMENT_TYPE_BRUT, msgIdOID);

			TradeUtil.makeSuccessNotification(spin, "", false);
		}
		catch (Exception e) {
			TradeUtil.makeErrorNotification(spin, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}