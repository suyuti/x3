package tr.com.mkk.ksp.rightusing.kap;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.GeneralParamUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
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

public class KAPHKNotifUtils {

	public static void makeNotification(SP spIn, String purpose) throws KSPException {
		spIn.remove(RightUsingConstants.MESSAGE_MSG_FUNCTION_OID);

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID))
			spIn.put("EVENT_ID", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID));

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_REF_NO))
			spIn.put("RU_REFNO", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_REF_NO));

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_MBR_ID))
			spIn.put("IHRACCI_UYE_KODU", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_MBR_ID));

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_MBR_TITLE))
			spIn.put("IHRACCI_UYE_UNVANI", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_MBR_TITLE));

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE))
			spIn.put("KAYIT_TARIHI", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE));

		if (spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_ISIN))
			spIn.put("ISIN", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN));

		if (spIn.existsKey(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES))
			spIn.put("HAK_KULLANIM_TIPI", spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES));

		RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "",
				spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID),
				spIn.getAsString(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE),
				purpose, KSPConstants.KAP, "", true);
	}

	public static void makeNotification(SP spIn, String purpose, Throwable t) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		if (t != null) {
			errorCode = new KSPException(t).getCode();
			spIn.put("EXCEPTION_DETAIL", new KSPException(t).getMessage());
		}

		spIn.remove(RightUsingConstants.MESSAGE_MSG_FUNCTION_OID);

		RightUsingUtil.makeNotification(spIn, errorCode, "", spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spIn.getAsString(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE), purpose,
				KSPConstants.KAP, "", true);
	}

	/*
	 * Bildirim sistemine gönderilecek olan bilgileri Database'ten alıp uygun formata getirdikten sonra RightUsingUtil'deki makeNotification metodunu çağırır.
	 * 
	 * @param ruRefNo
	 * 
	 * @param purpose
	 * 
	 * @param msgOid
	 * 
	 * @param orderIndex
	 * 
	 * @param senderMember
	 * 
	 * @param messageId
	 * 
	 * @param session
	 * 
	 * @throws KSPException
	 */
	public static SP makeHKNotification(RightUsingInfo ruInfo, String purpose, String msgOid, int orderIndex, String senderMember, String messageId, String logNote, boolean executeInNewTx,
			String refuseReason, SP paramSP) throws KSPException {
		SP notificationSp = null;
		String islemTuru = "";

		try {
			Session session = HibernateUtil.getSession();

			IsinsMic isinsMic = ((IsinsMic) session.get(IsinsMic.class, ruInfo.getIsinMicOid()));
			Member member = CacheHelper.getCacheByOid(ruInfo.getMbrIdOid(), Member.class);

			notificationSp = new SP();
			notificationSp.put("RU_MBR_ID", member.getMbrId());
			notificationSp.put("RU_MBR_ID_TITLE", member.getTitle());
			notificationSp.put("RU_ISIN", isinsMic.getIsin().getIsin());
			notificationSp.put("RU_ISIN_DESC", isinsMic.getIsin().getIsinDesc());
			notificationSp.put("RU_MIC", isinsMic.getMic().getMic());
			notificationSp.put("RU_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
			notificationSp.put("RU_DATE", ruInfo.getCapIncDate());
			notificationSp.put("TRANSACTION_DATE", ruInfo.getTransDate());
			// EVET - HAYIR olarak gönderilmemesi gerektiği ile ilgili Issue TTP-756
			notificationSp.put("MAHSUP", StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET) ? "Y" : "N");

			if (StringUtils.isNotEmpty(refuseReason))
				notificationSp.put("REFUSE_REASON", refuseReason);

			if (StringUtils.equals(RightUsingConstants.PURPOSE_APPROVE_RU_INFO, purpose)
					|| StringUtils.equals(RightUsingConstants.PURPOSE_UPDATE_RU_INFO, purpose)
					|| StringUtils.equals(RightUsingConstants.PURPOSE_CANCEL_APPROVED_RIGHT_USING_INFO, purpose)) {

				SP groupCodeSP = RightUsingUtil.getGroupCode(isinsMic.getGroupCode());

				notificationSp.put("ISIN_IVR_CODE", StringUtils.isNotEmpty(isinsMic.getIsin().getIvrCode()) ? isinsMic.getIsin().getIvrCode() : "");
				notificationSp.put("EXCH_CODE", isinsMic.getExchCode());
				notificationSp.put("GROUP_CODE", isinsMic.getGroupCode());
				notificationSp.put("GROUP_DESC", groupCodeSP.getAsString("DESC"));
				notificationSp.put("MBR_TITLE", member.getTitle());
				notificationSp.put("MBR_IVR_CODE", member.getIvrCode());
			}

			// Detay bilgileri cekiliyor.
			HashMap<String, Object> ruInfoDetailMap = KAPHKUtils.getRuInfoDetails(ruInfo.getObjid());

			// ------------------------------------------------------------- Bedelli Sermaye Arttirimi -------------------------------------------------------------
			if (ruInfoDetailMap.containsKey(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_WITH_PRICE)) {
				RuInfoWithPrice ruInfoWithPrice = (RuInfoWithPrice) ruInfoDetailMap.get(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_WITH_PRICE);
				islemTuru = islemTuru.concat("BEDELLI").concat(",");
				notificationSp.put("BEDELLI_INC_AMOUNT", ruInfoWithPrice.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				notificationSp.put("BEDELLI_LAST_DATE", ruInfoWithPrice.getRuLastDate());

				if (StringUtils.isNotBlank(ruInfoWithPrice.getRuIsinMicOid())) {
					IsinsMic ruIsinMic = ((IsinsMic) session.get(IsinsMic.class, ruInfoWithPrice.getRuIsinMicOid()));
					if (ruIsinMic != null)
						notificationSp.put("BEDELLI_ISIN", ruIsinMic.getIsin().getIsin());
				}

				if (StringUtils.isNotBlank(ruInfoWithPrice.getRuRuchanIsinMicOid())) {
					IsinsMic ruRuchanIsinMic = ((IsinsMic) session.get(IsinsMic.class, ruInfoWithPrice.getRuRuchanIsinMicOid()));
					if (ruRuchanIsinMic != null)
						notificationSp.put("BEDELLI_RUCHAN_ISIN", ruRuchanIsinMic.getIsin().getIsin());
				}

				notificationSp.put("BEDELLI_COUPON_NO", ruInfoWithPrice.getCouponNo());
				notificationSp.put("BEDELLI_RATIO", ruInfoWithPrice.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("BEDELLI_LAST_TIME", ruInfoWithPrice.getRuLastTime());
				notificationSp.put("BEDELLI_PRICE", ruInfoWithPrice.getRuPrice().setScale(RightUsingConstants.decimalPointsForCash, BigDecimal.ROUND_DOWN));

				if (ruInfoWithPrice.getBankCodeOid() != null) {
					SP bankSP = RightUsingUtil.call_GET_BANK("", ruInfoWithPrice.getBankCodeOid());

					notificationSp.put("BEDELLI_BANK_CODE", bankSP.getAsString("BANK_CODE"));
					notificationSp.put("BEDELLI_BANK_NAME", bankSP.getAsString("BANK_NAME"));
				}
				else {
					notificationSp.put("BEDELLI_BANK_CODE", "0");
					notificationSp.put("BEDELLI_BANK_NAME", "0");
				}

				if (ruInfoWithPrice.getBankBranchOid() != null) {
					SP branchSP = RightUsingUtil.getBranch(ruInfoWithPrice.getBankBranchOid());

					notificationSp.put("BEDELLI_BANK_BRANCH", branchSP.getAsString("BANK_BRANCH_CODE"));
					notificationSp.put("BEDELLI_BANK_BRANCH_NAME", branchSP.getAsString("BANK_BRANCH_NAME"));
				}
				else {
					notificationSp.put("BEDELLI_BANK_BRANCH", "0");
					notificationSp.put("BEDELLI_BANK_BRANCH_NAME", "0");
				}

				notificationSp.put("BEDELLI_BANK_ACC_NO", StringUtils.isEmpty(ruInfoWithPrice.getBankAccNo()) ? "0" : ruInfoWithPrice.getBankAccNo());
			}
			else {
				notificationSp.put("BEDELLI_INC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("BEDELLI_LAST_DATE", "00000000");
				notificationSp.put("BEDELLI_ISIN", "000000000000");
				notificationSp.put("BEDELLI_COUPON_NO", "0");

				notificationSp.put("BEDELLI_RUCHAN_ISIN", "000000000000");
				notificationSp.put("BEDELLI_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELLI_LAST_TIME", "000000");
				notificationSp.put("BEDELLI_PRICE", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForCash));
				notificationSp.put("BEDELLI_BANK_CODE", "0");
				notificationSp.put("BEDELLI_BANK_BRANCH", "0");
				notificationSp.put("BEDELLI_BANK_NAME", "0");
				notificationSp.put("BEDELLI_BANK_BRANCH_NAME", "0");
				notificationSp.put("BEDELLI_BANK_ACC_NO", "0");
			}

			// ------------------------------------------------------------- Bedelsiz Sermaye Arttirimi -------------------------------------------------------------
			RuInfoWOPrice ruInfoWithOutPrice = null;
			BigDecimal ruWopRuRatio = new BigDecimal(0);
			BigDecimal temettuRuRatio = new BigDecimal(0);
			BigDecimal otherRuRatio = new BigDecimal(0);

			List<RuInfoWOPrice> listWop = null;
			if (ruInfo.hasInfoWop() || ruInfo.hasInfoWopII())
				listWop = RightUsingUtil.getRuInfoDetails(ruInfo.getObjid(), RuInfoWOPrice.class);

			if (listWop != null && listWop.size() > 0) {
				for (RuInfoWOPrice tempRuInfoWithOutPrice : listWop) {
					ruWopRuRatio = ruWopRuRatio.add(tempRuInfoWithOutPrice.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
					ruInfoWithOutPrice = tempRuInfoWithOutPrice;
				}
			}

			if (ruInfoWithOutPrice != null) {
				temettuRuRatio = ruInfoWithOutPrice.getTemettuRuRatio() != null ? ruInfoWithOutPrice.getTemettuRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN)
						: temettuRuRatio;
				otherRuRatio = ruInfoWithOutPrice.getOtherRuRatio() != null ? ruInfoWithOutPrice.getOtherRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN)
						: otherRuRatio;

				islemTuru = islemTuru.concat("BEDELSIZ").concat(",");
				notificationSp.put("BEDELSIZ_COUPON_NO", ruInfoWithOutPrice.getCouponNo());
				notificationSp.put("BEDELSIZ_INC_AMOUNT", ruInfoWithOutPrice.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				notificationSp.put("BEDELSIZ_RATIO", ruWopRuRatio);
				notificationSp.put("BEDELSIZ_TEMETTU_RATIO", temettuRuRatio);
				notificationSp.put("BEDELSIZ_OTHER_RATIO", otherRuRatio);

				if (StringUtils.isNotBlank(ruInfoWithOutPrice.getRuIsinMicOid())) {
					IsinsMic ruInfoWithOutPriceIsinMic = ((IsinsMic) session.get(IsinsMic.class, ruInfoWithOutPrice.getRuIsinMicOid()));
					if (ruInfoWithOutPriceIsinMic != null)
						notificationSp.put("BEDELSIZ_ISIN", ruInfoWithOutPriceIsinMic.getIsin().getIsin());
				}
			}
			else {
				notificationSp.put("BEDELSIZ_COUPON_NO", "0");
				notificationSp.put("BEDELSIZ_INC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("BEDELSIZ_ISIN", "000000000000");
				notificationSp.put("BEDELSIZ_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELSIZ_OTHER_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELSIZ_TEMETTU_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
			}

			// ------------------------------------------------------------- Sermaye Azaltimi -------------------------------------------------------------
			if (ruInfoDetailMap.containsKey(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_CAP_DECREASE)) {
				RuInfoCapDecrease ruInfoCapDecrease = (RuInfoCapDecrease) ruInfoDetailMap.get(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_CAP_DECREASE);

				islemTuru = islemTuru.concat("SERMAYE AZALTIM").concat(",");
				notificationSp.put("CAP_DEC_AMOUNT", ruInfoCapDecrease.getCapDecAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				notificationSp.put("CAP_DEC_RATIO", ruInfoCapDecrease.getCapDecRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
			}
			else {
				notificationSp.put("CAP_DEC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("CAP_DEC_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
			}

			// ------------------------------------------------------------- Temettü -----------------------------------------------------------------------
			if (ruInfoDetailMap.containsKey(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_DIVIDENT)) {
				RuInfoDivident ruInfoDividend = (RuInfoDivident) ruInfoDetailMap.get(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_DIVIDENT);

				islemTuru = islemTuru.concat("TEMETTU").concat(",");
				notificationSp.put("DIVIDENT_RATIO", ruInfoDividend.getDividentRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("DIVIDENT_BRUT_RATIO", ruInfoDividend.getDividentBrutRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("TEMETTU_COUPON_NO", ruInfoDividend.getCouponNo());
				notificationSp.put("CURR_CODE", RightUsingUtil.getCurrencyCode(ruInfoDividend.getCurrCodeOid()));
			}
			else {
				notificationSp.put("DIVIDENT_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("DIVIDENT_BRUT_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("TEMETTU_COUPON_NO", "0");
				notificationSp.put("CURR_CODE", "");
			}

			// ------------------------------------------------------------- Ortakliktan Cikarma -------------------------------------------------------------
			if (ruInfoDetailMap.containsKey(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_SQUEEZE_OUT)) {
				SecRuSqueezeOut secRuSqueezeOut = (SecRuSqueezeOut) ruInfoDetailMap.get(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_SQUEEZE_OUT);

				islemTuru = islemTuru.concat("ORTAKLIKTAN CIKARMA").concat(",");
				notificationSp.put("SQU_OUT_AMOUNT", secRuSqueezeOut.getSquOutAmount().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("SQU_OUT_NET_RATIO", secRuSqueezeOut.getSquOutNetRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("SQU_OUT_DECREASE_RATIO", secRuSqueezeOut.getSquOutDecreaseRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("CURR_CODE", RightUsingUtil.getCurrencyCode(secRuSqueezeOut.getCurrCodeOid()));
			}
			else {
				notificationSp.put("SQU_OUT_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("SQU_OUT_NET_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("SQU_OUT_DECREASE_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("CURR_CODE", "");
			}

			// islem turu degiskenine yapilan atamalarda her defasinda sonuna ',' konuyor. en sonda fazladan bir ',' olacak. onu silme islemi yapildi
			if (islemTuru.length() > 0)
				islemTuru = islemTuru.substring(0, islemTuru.lastIndexOf(","));

			notificationSp.put("ISLEM_TURU", islemTuru);
			notificationSp.put("MESSAGE_ID", messageId);
			notificationSp.put("RECEIVER", senderMember);
			notificationSp.put("REF_NO", ruInfo.getRefNo());
			notificationSp.put("SENDER_REFERENCE", "0");
			if (paramSP != null)
				notificationSp.putAll(paramSP);

			RightUsingUtil.makeNotification(notificationSp, ErrorConstants._0000_errorCode, Integer.toString(orderIndex), msgOid, senderMember, purpose, KSPConstants.HAK_KULLANIM, logNote, executeInNewTx);

			if (StringUtils.equals(RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY, purpose)
					&& GeneralParamUtil.hasKeyCodeInGeneralParam(notificationSp.getAsString("RU_ISIN"), RightUsingConstants.MISSING_COUPON_COMM)) {
				purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY_MAIL;
				RightUsingUtil.makeNotification(notificationSp, ErrorConstants._0000_errorCode, Integer.toString(orderIndex), msgOid, senderMember, purpose, KSPConstants.HAK_KULLANIM, logNote, executeInNewTx);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return notificationSp;
	}

	public static SP makeHKNotification(RightUsingInfo ruInfo, SP spIn, String purpose, int orderIndex, String logNote) throws KSPException {
		return makeHKNotification(ruInfo, purpose, spIn.getAsString("MESSAGE_OID"), orderIndex, spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("MESSAGE_ID"), logNote, false, "", null);
	}

	public static void makeNotificationForUser(SP spIn, RightUsingInfo ruInfo, String purpose) throws KSPException {
		makeNotificationForUser(KAPHKMapper.mapSecRuInfoForNotif(spIn, ruInfo), purpose);
	}

	public static void makeNotificationForUser(SP spIn, String purpose) throws KSPException {
		// Ihracci Kuruma bildirim
		spIn.put("MBR_ID", spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_MBR_ID));
		makeNotification(spIn, purpose);

		// Araci Kuruluslara bildirim
		spIn.remove("MBR_ID");
		makeNotificationToAk(spIn, purpose);
	}

	public static void makeNotificationToAk(SP spIn, String purpose) throws KSPException {
		SP spAraciKurum = RightUsingUtil.getMembersByClass(KSPConstants.ARACI_KURULUS);
		for (int j = 0; j < spAraciKurum.getSize("LIST"); j++) {
			spIn.put("MBR_ID_AK", spAraciKurum.getAsString("LIST", j, "MBR_ID"));
			makeNotification(spIn, purpose);
		}
	}

	public static void makeEmailNotificationToAk(SP spIn, RightUsingInfo ruInfo, String purpose) throws KSPException {
		spIn.remove("MSG_FUNCTION_OID");
		spIn.put("RU_REF_NO", ruInfo.getRefNo());
		spIn.put("CAP_INC_DATE", new MKKDateTime(ruInfo.getCapIncDate()).toDateString("-"));
		spIn.put("TRANS_DATE", new MKKDateTime(ruInfo.getTransDate()).toDateString("-"));

		Member member = CacheHelper.getCacheByOid(ruInfo.getMbrIdOid(), Member.class);
		spIn.put("MBR_ID", member.getMbrId());
		spIn.put("MBR_ID_IH", member.getTitle());

		KAPHKNotifUtils.makeNotification(spIn, purpose);

		spIn.remove("MBR_ID");
		SP spAraciKurum = RightUsingUtil.getMembersByClass(KSPConstants.ARACI_KURULUS);
		for (int j = 0; j < spAraciKurum.getSize("LIST"); j++) {
			spIn.put("MBR_ID_AK", spAraciKurum.getAsString("LIST", j, "MBR_ID"));
			KAPHKNotifUtils.makeNotification(spIn, purpose);
		}
	}

}