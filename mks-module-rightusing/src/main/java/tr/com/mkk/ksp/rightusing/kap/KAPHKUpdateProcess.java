package tr.com.mkk.ksp.rightusing.kap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class KAPHKUpdateProcess {
	/**
	 * KAP4_SEC_RIGHT_USING_UPDATE_OPERATIONS
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_SEC_RIGHT_USING_UPDATE_OPERATION)
	public SP kapSecRightUsingUpdateOperation(SP paramSP) throws KSPException {

		String senderReference = paramSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);

		SP notifSP = new SP();
		if (paramSP.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME))
			notifSP.put(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME, paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME));

		try {
			Session session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID));
			RightUsingInfo exruInfo = (RightUsingInfo) ruInfo.clone();

			String purpose = paramSP.getAsString(RightUsingConstants.MESSAGE_PURPOSE);
			notifSP.put(RightUsingConstants.MESSAGE_PURPOSE, purpose);

			switch (purpose) {
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE:
				notifSP.putAll(kapUpdateRuInfoWP(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT:
				notifSP.putAll(kapUpdateRuInfoWOP(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE:
				notifSP.putAll(kapUpdateRuInfoWOPII(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_DIVIDEND:
				notifSP.putAll(kapUpdateRuInfoDivident(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_PROFIT_SHARE_ADVANCE:
				notifSP.putAll(kapUpdateRuInfoDivident(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE:
				notifSP.putAll(kapUpdateRuInfoCapDecrease(ruInfo, paramSP));
				break;
			case KSPConstants.KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP:
				notifSP.putAll(kapUpdateRuInfoSecRuSqueezeOut(ruInfo, paramSP));
				break;
			default:
				MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : Uygun mesaj islevi bulunamadigi icin guncelleme islemi yapilamamistir !"));
				break;
			}

			ruInfo.setCapIncDate(paramSP.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE));
			ruInfo.setTransDate(paramSP.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE));
			String newNomineeBearer = paramSP.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_NEW_NOMINEE_BEARER);
			if (newNomineeBearer.equals("K") && (purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE)))
				newNomineeBearer = null;
			ruInfo.setNewNomineeBearer(newNomineeBearer);

			if (!RightUsingUtil.isObjectChange(exruInfo, ruInfo)
					&& notifSP.existsAndNotBlank(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE) && notifSP.get(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE).toBoolean()) {
				MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : purpose : " + purpose + " : Ilgilenilen alanlarda degisiklik bulunmadigindan isleme alinmamistir !"));
			}
			else {
				ruInfo.setOpStat(KSPConstants.OP_STAT_GIRIS_ONAY);
				session.update(ruInfo);
				session.flush();

				RightUsingUtil.secRuInfoLogger(exruInfo, ruInfo, RightUsingInfo.class.getName(), ruInfo.getObjid(),
						paramSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
						ruInfo.getRefNo());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, senderReference.concat(" : HK guncelleme islemi yaparken hata alinmistir !"), e);
			ExceptionHandler.throwException(e);
		}

		return notifSP;
	}

	@MksService(serviceName = MksServiceEnum.KAP4_SEC_RIGHT_USING_BIST_UPDATE_OPERATION)
	public SP updateRuInfoForBIST(SP spIn) throws KSPException {
		SP notifSP = null;
		try {
			Session session = HibernateUtil.getSession();

			String newCapIncDate = spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE);
			String newTransDate = spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE);
			String messageOid = spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID);
			String ruInfoOid = spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID);

			RightUsingInfo rightUsingInfo = session.get(RightUsingInfo.class, ruInfoOid);

			if (!rightUsingInfo.getCapIncDate().equals(newCapIncDate)) {
				RightUsingInfo exRuInfo = (RightUsingInfo) rightUsingInfo.clone();
				rightUsingInfo.setCapIncDate(newCapIncDate);
				rightUsingInfo.setTransDate(newTransDate);
				rightUsingInfo.setOpStat(KSPConstants.OP_STAT_GIRIS_ONAY);

				session.update(rightUsingInfo);
				session.flush();

				spIn.putAll(RightUsingUtil.secRuInfoLogger(exRuInfo, rightUsingInfo, RightUsingInfo.class.getName(), rightUsingInfo.getObjid(), messageOid, rightUsingInfo.getRefNo()));

				notifSP = KAPHKMapper.mapSecRuInfoForNotif(spIn, rightUsingInfo);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE)
						.concat(" : " + rightUsingInfo.getObjid() + " id li kaydin CapIncDate i ayni oldugundan degisiklik yapilmamistir."));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE).concat(" : BIST islemi yaparken hata alinmistir !"), e);
			KAPHKNotifUtils.makeNotification(spIn, RightUsingConstants.PURPOSE_BIY_CA_UPDATE_ERROR, e);
			ExceptionHandler.throwException(e);
		}

		return notifSP;
	}

	public static SP kapUpdateRuInfoWP(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWOP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWop() || ruInfo.hasInfoWopII())
					couponNoRuInfoWOP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWOPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWOP);
			}

			RuInfoWithPrice ruInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class);
			RuInfoWithPrice exRuInfoWP = (RuInfoWithPrice) ruInfoWP.clone();

			KAPHKMapper.mapSPToRuInfoWP(ruInfo, ruInfoWP, spin, couponNo);

			if (!RightUsingUtil.isObjectChange(exRuInfoWP, ruInfoWP)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(ruInfoWP);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exRuInfoWP, ruInfoWP, RuInfoWithPrice.class.getName(), ruInfoWP.getObjid(),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP kapUpdateRuInfoWOPII(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			RuInfoWOPrice ruInfoWOPII = KAPHKUtils.getRuInfoWithoutPriceFromInternalResourceDetail(ruInfo.getObjid());

			if (ruInfoWOPII == null) {
				return null;
			}

			else if (!StringUtils.equals(ruInfoWOPII.getRuIsinMicOid(), spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RU_ISIN_MIC_OID_WOP))) {
				SP notifSP = new SP(spin);
				notifSP.remove(RightUsingConstants.MESSAGE_MSG_FUNCTION_OID);
				RightUsingUtil.makeNotification(notifSP, ErrorConstants._0000_errorCode, "", notifSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
						notifSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
						RightUsingConstants.PURPOSE_BIY_CA_INSERT_ERROR, KSPConstants.HAK_KULLANIM, "", true);
			}

			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWp())
					couponNoRuInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWP);
			}

			RuInfoWOPrice exRuInfoWOPII = (RuInfoWOPrice) ruInfoWOPII.clone();

			KAPHKMapper.mapSPToRuInfoWOPII(ruInfo, ruInfoWOPII, spin, couponNo);

			if (!RightUsingUtil.isObjectChange(exRuInfoWOPII, ruInfoWOPII)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(ruInfoWOPII);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exRuInfoWOPII, ruInfoWOPII, RuInfoWOPrice.class.getName(), ruInfoWOPII.getObjid(), spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP kapUpdateRuInfoWOP(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			RuInfoWOPrice ruInfoWOP = KAPHKUtils.getRuInfoWithoutPriceFromDividentDetail(ruInfo.getObjid());

			if (ruInfoWOP == null) {
				return null;
			}

			else if (!StringUtils.equals(ruInfoWOP.getRuIsinMicOid(), spin.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_RU_ISIN_MIC_OID_WOP))) {
				SP notifSP = new SP(spin);
				notifSP.remove(RightUsingConstants.MESSAGE_MSG_FUNCTION_OID);
				RightUsingUtil.makeNotification(notifSP, ErrorConstants._0000_errorCode, "", notifSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
						notifSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
						RightUsingConstants.PURPOSE_BIY_CA_INSERT_ERROR, KSPConstants.HAK_KULLANIM, "", true);
			}

			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWp())
					couponNoRuInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWP);
			}

			RuInfoWOPrice exRuInfoWOP = (RuInfoWOPrice) ruInfoWOP.clone();

			KAPHKMapper.mapSPToRuInfoWOP(ruInfo, ruInfoWOP, spin, couponNo);

			if (!RightUsingUtil.isObjectChange(exRuInfoWOP, ruInfoWOP)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(ruInfoWOP);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exRuInfoWOP, ruInfoWOP, RuInfoWOPrice.class.getName(), ruInfoWOP.getObjid(),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP kapUpdateRuInfoCapDecrease(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			RuInfoCapDecrease ruInfoCapDecrease = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoCapDecrease.class);
			RuInfoCapDecrease exRuInfoCapDecrease = (RuInfoCapDecrease) ruInfoCapDecrease.clone();

			KAPHKMapper.mapSPToRuInfoCapDecrease(ruInfo, ruInfoCapDecrease, spin);

			if (!RightUsingUtil.isObjectChange(exRuInfoCapDecrease, ruInfoCapDecrease)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(ruInfoCapDecrease);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exRuInfoCapDecrease, ruInfoCapDecrease, RuInfoCapDecrease.class.getName(), ruInfoCapDecrease.getObjid(),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP kapUpdateRuInfoDivident(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			RuInfoDivident ruInfoDivident = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoDivident.class);
			RuInfoDivident exRuInfoDivident = (RuInfoDivident) ruInfoDivident.clone();

			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			if (RightUsingUtil.isAllowedIsin(isin))
				couponNo = String.valueOf(KAPHKUtils.getMinDividentCouponNo(isin)) + "R";

			KAPHKMapper.mapSPToRuInfoDivident(ruInfo, ruInfoDivident, spin, couponNo);

			if (!RightUsingUtil.isObjectChange(exRuInfoDivident, ruInfoDivident)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(ruInfoDivident);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exRuInfoDivident, ruInfoDivident, RuInfoDivident.class.getName(), ruInfoDivident.getObjid(),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP kapUpdateRuInfoSecRuSqueezeOut(RightUsingInfo ruInfo, SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			SecRuSqueezeOut secRuSqueezeOut = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), SecRuSqueezeOut.class);
			SecRuSqueezeOut exSecRuSqueezeOut = (SecRuSqueezeOut) secRuSqueezeOut.clone();

			KAPHKMapper.mapSPToRuSecRuSqueezeOut(ruInfo, secRuSqueezeOut, spin);

			if (!RightUsingUtil.isObjectChange(exSecRuSqueezeOut, secRuSqueezeOut)) {
				spOut.put(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE, true);
				return spOut;
			}

			Session session = HibernateUtil.getSession();
			session.update(secRuSqueezeOut);
			session.flush();

			return RightUsingUtil.secRuInfoLogger(exSecRuSqueezeOut, secRuSqueezeOut, SecRuSqueezeOut.class.getName(), secRuSqueezeOut.getObjid(),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
					ruInfo.getRefNo());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}