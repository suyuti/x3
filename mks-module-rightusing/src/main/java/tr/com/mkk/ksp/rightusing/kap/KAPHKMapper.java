package tr.com.mkk.ksp.rightusing.kap;

import java.math.BigDecimal;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

public class KAPHKMapper {

	private static final String[] DEFAULT_PARAM_KEYS = {
			KSPConstants.MESSAGE_PARAM_PURPOSE,
			KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE,
			KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES
	};

	public static SP mapSP(String purpose, SP spin, int detailNo) throws KSPException {
		SP spout = new SP();
		try {
			String[] defaultFields = (String[]) ArrayUtils.addAll(DEFAULT_PARAM_KEYS, KAPMessageFieldMappingUtil.getGeneralFields(purpose));

			// Common parameters
			spout.putAll(spin, defaultFields);

			if (spin.existsAndNotBlank(KSPConstants.KAP_GENERAL_FIELD_ISIN)) {
				String isin = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN);
				SP isinMicSP = RightUsingUtil.getIsinMicsFromIsin(isin);
				String mbrIdOid = isinMicSP.getAsString("ISIN_MIC", 0, "ISSUER_MBR_OID");

				spout.put(RightUsingConstants.KAP4_HK_PARAM_ISIN, isin);
				spout.put(RightUsingConstants.KAP4_HK_PARAM_ISIN_MIC_OID, isinMicSP.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));

				Member issuer = CacheHelper.getCacheByOid(mbrIdOid, Member.class);
				spout.put(RightUsingConstants.KAP4_HK_PARAM_MBR_ID_OID, mbrIdOid);
				spout.put(RightUsingConstants.KAP4_HK_PARAM_MBR_ID, issuer.getMbrId());
				spout.put(RightUsingConstants.KAP4_HK_PARAM_MBR_TITLE, issuer.getTitle() != null ? issuer.getTitle() : "");

				spout.putAll(KAPHKUtils.getIsinProcessSP(spin, detailNo));

				if (StringUtils.equals(purpose, KSPConstants.KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP))
					spout.put(RightUsingConstants.KAP4_HK_PARAM_CURR_CODE_OID, isinMicSP.getAsString("ISIN_MIC", 0, "CURR_CODE_OID"));
			}

			spout.put(RightUsingConstants.MESSAGE_PURPOSE, purpose);
			spout.put(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID, spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID));
			spout.put(RightUsingConstants.KAP4_HK_PARAM_INSTALLMENT_NO, detailNo);

			if (KAPHKValidator.checkMandatoryFieldsUpdateToBlankOrZero(spout, purpose))
				spout.put(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME, true);

			if (StringUtils.equals(purpose, KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE)) {
				if (spout.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_BANK_CODE) && spout.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_BANK_BRANCH_CODE)) {
					String bankOid = RightUsingUtil.call_GET_BANK(spout.getAsString(RightUsingConstants.KAP4_HK_PARAM_BANK_CODE), "").getAsString("BANK_OID");
					String bankBranchOid = RightUsingUtil.getBranchOidbyEftCodeOid(spout.getAsString(RightUsingConstants.KAP4_HK_PARAM_BANK_BRANCH_CODE), bankOid).getAsString("BANK_BRANCH_OID");

					spout.put(RightUsingConstants.KAP4_HK_PARAM_BANK_OID, bankOid);
					spout.put(RightUsingConstants.KAP4_HK_PARAM_BANK_BRANCH_OID, bankBranchOid);
				}
			}

			if (spout.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE)) {
				if (StringUtils.equals(purpose, KSPConstants.KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP)) {
					spout.put(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE, spout.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE));
				}
				else {
					String transDate = SettlementCalendarUtil.getSettlementDate(spout.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE), KSPConstants.MICS_XIST,
							KSPConstants.HISSE_SENEDI_PIYASASI);

					spout.put(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE, transDate);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static SP mapSPForCommonParams(SP spIn) throws KSPException {
		SP spout = new SP();
		String[] paramKeys = { KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.MESSAGE_PARAM_MESSAGE_ID, KSPConstants.MESSAGE_PARAM_MESSAGE_OID, KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
				KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE };

		spout.putAll(spIn, paramKeys);

		return spout;
	}

	public static SP mapSPForCancelProcess(SP spIn) throws KSPException {
		SP spout = mapSPForCommonParams(spIn);
		spout.put(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID, spIn.get("EVENT_ID"));
		spout.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES, spIn.getAsStringNotFound(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES));

		return spout;
	}

	public static SP mapSecRuInfoForNotif(SP spIn, RightUsingInfo ruInfo) throws KSPException {
		SP notifSP = mapSPForCommonParams(spIn);

		notifSP.put(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID, ruInfo.getKapEventId());
		notifSP.put(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE, ruInfo.getCapIncDate());
		notifSP.put(RightUsingConstants.KAP4_HK_PARAM_REF_NO, ruInfo.getRefNo());

		Member issuer = CacheHelper.getCacheByOid(ruInfo.getMbrIdOid(), Member.class);
		notifSP.put(RightUsingConstants.KAP4_HK_PARAM_MBR_ID, issuer.getMbrId());
		notifSP.put(RightUsingConstants.KAP4_HK_PARAM_MBR_TITLE, issuer.getTitle() != null ? issuer.getTitle() : "");
		if (spIn.existsAndNotBlank(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES))
			notifSP.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES, spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES));
		else if (spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_PURPOSE))
			notifSP.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES, spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));

		try {
			notifSP.put(RightUsingConstants.KAP4_HK_PARAM_ISIN, ((IsinsMic) HibernateUtil.getSession().get(IsinsMic.class, ruInfo.getIsinMicOid())).getIsin().getIsin());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return notifSP;
	}

	public static void mapSPToRuInfoWP(RightUsingInfo ruInfo, RuInfoWithPrice ruInfoWP, SP spin, String couponNo) throws KSPException {
		try {
			ruInfoWP.setRuRefOid(ruInfo.getObjid());
			ruInfoWP.setOpStat(KSPConstants.OP_STAT_GIRIS);
			ruInfoWP.setRuLastTime(KSPConstants.VAL_MAX_TIME);
			ruInfoWP.setCouponNo(couponNo);

			ruInfoWP.setRuRuchanIsinMicOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RUCHAN_ISIN_MIC_OID));
			ruInfoWP.setRuIsinMicOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RU_ISIN_MIC_OID_WP));
			ruInfoWP.setRuLastDate(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_LAST_DATE));
			ruInfoWP.setBankAccNo(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_BANK_ACC_NO));
			ruInfoWP.setBankBranchOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_BANK_BRANCH_OID));
			ruInfoWP.setBankCodeOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_BANK_OID));
			ruInfoWP.setRuRuchanIsinMicOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RUCHAN_ISIN_MIC_OID));

			ruInfoWP.setIncAmount(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_INC_AMOUNT).toBigDecimalByTR());
			ruInfoWP.setRuPrice(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_PRICE).toBigDecimalByTR());
			ruInfoWP.setRuRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_RATIO).toBigDecimalByTR());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void mapSPToRuInfoWOP(RightUsingInfo ruInfo, RuInfoWOPrice ruInfoWOP, SP spin, String couponNo) throws KSPException {
		try {
			ruInfoWOP.setRuRefOid(ruInfo.getObjid());
			ruInfoWOP.setCouponNo(couponNo);
			ruInfoWOP.setOpStat(KSPConstants.OP_STAT_GIRIS);

			ruInfoWOP.setRuIsinMicOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RU_ISIN_MIC_OID_WOP));

			ruInfoWOP.setWopdProfitForPeriod(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_PROFIT_FOR_PERIOD).toBigDecimalByTR());
			ruInfoWOP.setIncAmount(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_INC_AMOUNT).toBigDecimalByTR());
			ruInfoWOP.setTemettuRuRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO).toBigDecimalByTR());
			ruInfoWOP.setRuRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO).toBigDecimalByTR());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void mapSPToRuInfoWOPII(RightUsingInfo ruInfo, RuInfoWOPrice ruInfoWOPII, SP spin, String couponNo) throws KSPException {
		try {
			ruInfoWOPII.setRuRefOid(ruInfo.getObjid());
			ruInfoWOPII.setOpStat(KSPConstants.OP_STAT_GIRIS);
			ruInfoWOPII.setCouponNo(couponNo);

			ruInfoWOPII.setRuIsinMicOid(spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RU_ISIN_MIC_OID_WOP));

			ruInfoWOPII.setWopdAppreciationProceed(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_APPRECIATION_PROCEED).toBigDecimalByTR());
			ruInfoWOPII.setWopdEmissionPremium(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_EMISSION_PREMIUM).toBigDecimalByTR());
			ruInfoWOPII.setWopdGrowthFunds(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_GROWTH_FUNDS).toBigDecimalByTR());
			ruInfoWOPII.setWopdIncreasedCostFund(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_COST_INCREASED_FUND).toBigDecimalByTR());
			ruInfoWOPII.setWopdInflationEquityAdjust(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_INFLATION_EQUITY_ADJUST).toBigDecimalByTR());
			ruInfoWOPII.setWopdOther(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_OTHER).toBigDecimalByTR());
			ruInfoWOPII.setWopdOtherCapitalReserves(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_OTHER_CAPITAL_RESERVES).toBigDecimalByTR());
			ruInfoWOPII.setWopdOtherProfitReserves(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_OTHER_PROFIT_RESERVES).toBigDecimalByTR());
			ruInfoWOPII.setWopdProfitOfPsRpSold(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_PROFIT_OF_PS_RP_SOLD).toBigDecimalByTR());
			ruInfoWOPII.setWopdRetainedEarnings(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_RETAINED_EARNINGS).toBigDecimalByTR());
			ruInfoWOPII.setWopdRevaluationFund(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_REVALUATION_FUND).toBigDecimalByTR());
			ruInfoWOPII.setWopdSpecialFunds(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_SPECIAL_FUNDS).toBigDecimalByTR());
			ruInfoWOPII.setWorpProfitLastYear(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_PROFIT_LAST_YEAR).toBigDecimalByTR());
			ruInfoWOPII.setIncAmount(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_INTERNAL_INC_AMOUNT).toBigDecimalByTR());
			ruInfoWOPII.setRuRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO).toBigDecimalByTR());
			ruInfoWOPII.setOtherRuRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO).toBigDecimalByTR());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void mapSPToRuInfoCapDecrease(RightUsingInfo ruInfo, RuInfoCapDecrease ruInfoCapDecrease, SP spin) throws KSPException {
		try {
			ruInfoCapDecrease.setRuRefOid(ruInfo.getObjid());
			ruInfoCapDecrease.setOpStat(KSPConstants.OP_STAT_GIRIS);

			ruInfoCapDecrease.setCapDecAmount(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_DEC_AMOUNT).toBigDecimalByTR());
			ruInfoCapDecrease.setCapDecRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_DEC_RATIO).toBigDecimalByTR());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void mapSPToRuInfoDivident(RightUsingInfo ruInfo, RuInfoDivident ruInfoDivident, SP spin, String couponNo) throws KSPException {
		try {
			ruInfoDivident.setRuRefOid(ruInfo.getObjid());
			ruInfoDivident.setOpStat(KSPConstants.OP_STAT_GIRIS);
			ruInfoDivident.setCouponNo(couponNo);

			if (spin.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_CURRENCY_CODE)) {
				Currency currency = new CurrencyModel().findByCurrencyCode(spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_CURRENCY_CODE));
				if (currency != null)
					ruInfoDivident.setCurrCodeOid(currency.getObjid());
			}

			ruInfoDivident.setDividentBrutRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_BRUT_RATIO).toBigDecimalByTR());
			ruInfoDivident.setDividentRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_RATIO).toBigDecimalByTR());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void mapSPToRuSecRuSqueezeOut(RightUsingInfo ruInfo, SecRuSqueezeOut secRuSqueezeOut, SP spin) throws KSPException {
		try {
			secRuSqueezeOut.setRuRefOid(ruInfo.getObjid());
			secRuSqueezeOut.setOpStat(KSPConstants.OP_STAT_GIRIS);

			secRuSqueezeOut.setSquOutAmount(BigDecimal.ZERO);
			secRuSqueezeOut.setSquOutDecreaseRatio(BigDecimal.valueOf(100));
			secRuSqueezeOut.setSquOutNetRatio(spin.getValueNotFound(RightUsingConstants.KAP4_HK_PARAM_SQU_OUT_NET_RATIO).toBigDecimalByTR().multiply(new BigDecimal(100)));
			secRuSqueezeOut.setCurrCodeOid(spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_CURR_CODE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}