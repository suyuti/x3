package tr.com.mkk.ksp.rightusing.kap;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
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
public class KAPHKAddProcess {
	/**
	 * KAP4_SEC_RIGHT_USING_ADD_OPERATIONS
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_SEC_RIGHT_USING_ADD_OPERATION)
	public SP kapSecRightUsingAddOperation(SP paramSP) throws KSPException {

		String senderReference = paramSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);

		boolean makeNotif = false;

		try {
			Session session = HibernateUtil.getSession();

			RightUsingInfo ruInfo = null;

			String purpose = paramSP.getAsString(RightUsingConstants.MESSAGE_PURPOSE);
			String newNomineeBearer = paramSP.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_NEW_NOMINEE_BEARER);
			if (newNomineeBearer.equals("K") && (purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE) ||
					purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE)))
				newNomineeBearer = null;

			if (!paramSP.existsAndNotBlank(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID)) {

				ruInfo = new RightUsingInfo();
				ruInfo.setOpStat(KSPConstants.OP_STAT_GIRIS_ONAY);
				ruInfo.setMahsup(KSPConstants.HAYIR);

				ruInfo.setAddDefOid(new SecAdditionalDefModel().findByAddDefCode((KSPConstants.RIGHT_USING_ADD_DEF)).getObjid());
				ruInfo.setCapIncDate(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE));
				ruInfo.setTransDate(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE));
				ruInfo.setIsinMicOid(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN_MIC_OID));
				ruInfo.setMbrIdOid(paramSP.getAsStringNotFound(RightUsingConstants.KAP4_HK_PARAM_MBR_ID_OID));
				ruInfo.setMsgIdOid(paramSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID));
				ruInfo.setKapEventId(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID));
				ruInfo.setRefNo(HibernateUtil.sequenceGenerator(RightUsingConstants.SEQ_SEC_RUINFOS_RU_REFNO));
				ruInfo.setNewNomineeBearer(newNomineeBearer);

				if (paramSP.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_INSTALLMENT_NO))
					ruInfo.setInstallmentNo(Integer.parseInt(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_INSTALLMENT_NO)));
				else
					ruInfo.setInstallmentNo(0);

				session.save(ruInfo);
				session.flush();

				makeNotif = true;
			}
			else {
				ruInfo = session.get(RightUsingInfo.class, paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID));

				ruInfo.setNewNomineeBearer(newNomineeBearer);
				ruInfo.setCapIncDate(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE));
				ruInfo.setTransDate(paramSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_TRANS_DATE));
				ruInfo.setOpStat(KSPConstants.OP_STAT_GIRIS_ONAY);

				session.update(ruInfo);
				session.flush();
			}

			switch (purpose) {
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE:
				kapAddRuInfoWP(ruInfo, paramSP);
				ruInfo.setHasInfoWp(true);
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT:
				kapAddRuInfoWOP(ruInfo, paramSP);
				ruInfo.setHasInfoWop(true);
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE:
				kapAddRuInfoWOPII(ruInfo, paramSP);
				ruInfo.setHasInfoWopII(true);
				break;
			case KSPConstants.KAP4_PURPOSE_DIVIDEND:
				kapAddRuInfoDivident(ruInfo, paramSP, false);
				ruInfo.setHasInfoDivident(true);
				break;
			case KSPConstants.KAP4_PURPOSE_PROFIT_SHARE_ADVANCE:
				kapAddRuInfoDivident(ruInfo, paramSP, true);
				ruInfo.setHasInfoDivident(true);
				break;
			case KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE:
				kapAddRuInfoCapDecrease(ruInfo, paramSP);
				ruInfo.setHasCapDecrease(true);
				break;
			case KSPConstants.KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP:
				kapAddRuInfoSqueezeOut(ruInfo, paramSP);
				ruInfo.setHasSqueezeOut(true);
				break;
			default:
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : Uygun mesaj islevi bulunamadigi icin ekleme islemi yapilamamistir !"));
				break;
			}

			session.update(ruInfo);
			session.flush();

			if (makeNotif) {
				paramSP.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES, purpose);
				KAPHKNotifUtils.makeNotification(paramSP, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_YENI_KAYIT_EKLEME_MKK);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : HK ekleme islemi yaparken hata alinmistir !"), e);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static void kapAddRuInfoWP(RightUsingInfo ruInfo, SP spin) throws KSPException {
		try {
			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWp())
					couponNoRuInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWP);
			}

			RuInfoWithPrice ruInfoWP = new RuInfoWithPrice();
			KAPHKMapper.mapSPToRuInfoWP(ruInfo, ruInfoWP, spin, couponNo);

			Session session = HibernateUtil.getSession();
			session.save(ruInfoWP);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void kapAddRuInfoWOPII(RightUsingInfo ruInfo, SP spin) throws KSPException {
		try {
			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWp())
					couponNoRuInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWP);
			}

			RuInfoWOPrice ruInfoWOPII = new RuInfoWOPrice();
			KAPHKMapper.mapSPToRuInfoWOPII(ruInfo, ruInfoWOPII, spin, couponNo);

			Session session = HibernateUtil.getSession();
			session.save(ruInfoWOPII);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void kapAddRuInfoWOP(RightUsingInfo ruInfo, SP spin) throws KSPException {
		try {
			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			String couponNoRuInfoWP = "";
			if (RightUsingUtil.isAllowedIsin(isin)) {
				if (ruInfo.hasInfoWp())
					couponNoRuInfoWP = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class).getCouponNo();

				couponNo = KAPHKUtils.getCapitalIncreaseCouponNo(isin, couponNoRuInfoWP);
			}

			RuInfoWOPrice ruInfoWOP = new RuInfoWOPrice();
			KAPHKMapper.mapSPToRuInfoWOP(ruInfo, ruInfoWOP, spin, couponNo);

			Session session = HibernateUtil.getSession();
			session.save(ruInfoWOP);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void kapAddRuInfoCapDecrease(RightUsingInfo ruInfo, SP spin) throws KSPException {
		try {
			RuInfoCapDecrease ruInfoCapDecrease = new RuInfoCapDecrease();

			KAPHKMapper.mapSPToRuInfoCapDecrease(ruInfo, ruInfoCapDecrease, spin);

			Session session = HibernateUtil.getSession();
			session.save(ruInfoCapDecrease);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void kapAddRuInfoDivident(RightUsingInfo ruInfo, SP spin, boolean isAdvance) throws KSPException {
		try {
			String isin = spin.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN);

			String couponNo = "";
			if (RightUsingUtil.isAllowedIsin(isin))
				couponNo = String.valueOf(KAPHKUtils.getMinDividentCouponNo(isin)) + "R";

			RuInfoDivident ruInfoDivident = new RuInfoDivident();
			KAPHKMapper.mapSPToRuInfoDivident(ruInfo, ruInfoDivident, spin, couponNo);

			// PROFIT_SHARE_ADVANCE
			ruInfoDivident.setIsAdvance(isAdvance);

			Session session = HibernateUtil.getSession();
			session.save(ruInfoDivident);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void kapAddRuInfoSqueezeOut(RightUsingInfo ruInfo, SP spin) throws KSPException {
		try {
			SecRuSqueezeOut secRuSqueezeOut = new SecRuSqueezeOut();

			KAPHKMapper.mapSPToRuSecRuSqueezeOut(ruInfo, secRuSqueezeOut, spin);

			Session session = HibernateUtil.getSession();
			session.save(secRuSqueezeOut);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}