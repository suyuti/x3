package tr.com.mkk.ksp.rightusing.kap;

import java.util.List;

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
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class KAPHKCancelProcess {

	/**
	 * ServiceName : KAP4_SEC_RIGHT_USING_CANCEL_OPERATION
	 * 
	 * KAP icin hak kullanim surec iptal islemi gerceklestirir
	 * 
	 * Kullanilan parametreler : EVENT_ID, SENDER_REFERENCE, MESSAGE_OID, MESSAGE_ID, SENDER_MEMBER
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_SEC_RIGHT_USING_CANCEL_OPERATION)
	public SP kapSecRightUsingCancelOperation(SP spIn) throws KSPException {
		SP spOut = new SP();
		String kapEventId = spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID);

		try {
			List<RightUsingInfo> ruInfoList = RightUsingUtil.getRuInfoForKAPByEventID(kapEventId);
			if (ruInfoList.isEmpty())
				throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");

			for (RightUsingInfo rightUsingInfo : ruInfoList) {
				if (rightUsingInfo == null)
					throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");

				cancelRightUsingProcess(rightUsingInfo, spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, spIn.getAsString(RightUsingConstants.MESSAGE_SENDER_REFERENCE).concat(" referansi ile iptal islemi yaparken hata alinmistir."), e);
			KAPHKNotifUtils.makeNotification(spIn, RightUsingConstants.PURPOSE_BIY_CA_CANCEL_PROCESS_ERROR, e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private void cancelRightUsingProcess(RightUsingInfo ruInfo, String messageOid, SP spIn) throws Exception {
		Session session = HibernateUtil.getSession();

		ruInfo.setOpStat(KSPConstants.OP_STAT_GIRIS);
		session.update(ruInfo);
		session.flush();

		RightUsingInfo ruInfoOld = (RightUsingInfo) ruInfo.clone();

		// Log atiyoruz
		RightUsingUtil.secRuInfoLogger(ruInfoOld, ruInfo, ruInfo.getClass().getName(), ruInfo.getObjid(), messageOid, ruInfo.getRefNo());

		SP notifSP = KAPHKMapper.mapSecRuInfoForNotif(spIn, ruInfoOld);

		KAPHKNotifUtils.makeNotification(notifSP, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_IPTAL_MKK);

		if ((ruInfoOld.getOpStat().equals(RightUsingConstants.ONAY) || ruInfoOld.getOpStat().equals(RightUsingConstants.KABUL_RED))) {

			// Ihracci ve Araci Kuruluslara bildirim
			KAPHKNotifUtils.makeNotificationForUser(notifSP, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_IPTAL_UYE);
		}
	}

	@MksService(serviceName = MksServiceEnum.KAP4_SEC_RIGHT_USING_DELETE_DETAIL_OPERATION)
	public SP deleteRuInfoDetail(SP spIn) throws KSPException {
		try {
			String ruInfoObjId = spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID);
			String purpose = spIn.getAsString(RightUsingConstants.MESSAGE_PURPOSE);
			String messageOid = spIn.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID);

			Session session = HibernateUtil.getSession();

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfoObjId);

			if (ruInfo != null) {
				switch (purpose) {
				case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE:
					deleteWithPriceDetail(ruInfo, messageOid);
					ruInfo.setHasInfoWp(false);
					break;
				case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT:
					deleteWithoutPriceFromDividentDetail(ruInfo, messageOid);
					ruInfo.setHasInfoWop(false);
					break;
				case KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE:
					deleteWithoutPriceFromInternalResourceDetail(ruInfo, messageOid);
					ruInfo.setHasInfoWopII(false);
					break;
				case KSPConstants.KAP4_PURPOSE_DIVIDEND:
					cancelRightUsingProcess(ruInfo, messageOid, spIn);
					break;
				case KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE:
					deleteCapitalDecreaseDetail(ruInfo, messageOid);
					ruInfo.setHasCapDecrease(false);
					break;
				default:
					MkkLogger.log(MkkLevel.WARN, "Uygun mesaj islevi bulunamadigi icin silme islemi yapilamamistir !");
					break;
				}

				session.update(ruInfo);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private void deleteWithPriceDetail(RightUsingInfo ruInfo, String messageOid) throws Exception {
		RuInfoWithPrice ruInfoWithPrice = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoWithPrice.class);
		if (ruInfoWithPrice != null) {
			RuInfoWithPrice ruInfoWithPriceOld = (RuInfoWithPrice) ruInfoWithPrice.clone();
			ruInfoWithPrice.setRecordStatus(KSPConstants.STATUS_DELETED);
			HibernateUtil.getSession().update(ruInfoWithPrice);

			RightUsingUtil.secRuInfoLogger(ruInfoWithPriceOld, ruInfoWithPrice, ruInfoWithPrice.getClass().getName(), ruInfoWithPrice.getObjid(), messageOid, ruInfo.getRefNo());
		}
	}

	private void deleteWithoutPriceFromDividentDetail(RightUsingInfo ruInfo, String messageOid) throws Exception {
		RuInfoWOPrice ruInfoWOPrice = KAPHKUtils.getRuInfoWithoutPriceFromDividentDetail(ruInfo.getObjid());
		if (ruInfoWOPrice != null) {
			RuInfoWOPrice ruInfoWOPriceOld = (RuInfoWOPrice) ruInfoWOPrice.clone();
			ruInfoWOPrice.setRecordStatus(KSPConstants.STATUS_DELETED);
			HibernateUtil.getSession().update(ruInfoWOPrice);

			RightUsingUtil.secRuInfoLogger(ruInfoWOPriceOld, ruInfoWOPrice, ruInfoWOPrice.getClass().getName(), ruInfoWOPrice.getObjid(), messageOid, ruInfo.getRefNo());
		}
	}

	private void deleteWithoutPriceFromInternalResourceDetail(RightUsingInfo ruInfo, String messageOid) throws Exception {
		RuInfoWOPrice ruInfoWOPrice = KAPHKUtils.getRuInfoWithoutPriceFromInternalResourceDetail(ruInfo.getObjid());
		if (ruInfoWOPrice != null) {
			RuInfoWOPrice ruInfoWOPriceOld = (RuInfoWOPrice) ruInfoWOPrice.clone();
			ruInfoWOPrice.setRecordStatus(KSPConstants.STATUS_DELETED);
			HibernateUtil.getSession().update(ruInfoWOPrice);

			RightUsingUtil.secRuInfoLogger(ruInfoWOPriceOld, ruInfoWOPrice, ruInfoWOPrice.getClass().getName(), ruInfoWOPrice.getObjid(), messageOid, ruInfo.getRefNo());
		}
	}

	private void deleteCapitalDecreaseDetail(RightUsingInfo ruInfo, String messageOid) throws Exception {
		RuInfoCapDecrease ruInfoCapDecrease = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid(), RuInfoCapDecrease.class);
		if (ruInfoCapDecrease != null) {
			RuInfoCapDecrease ruInfoCapDecreaseOld = (RuInfoCapDecrease) ruInfoCapDecrease.clone();
			ruInfoCapDecrease.setRecordStatus(KSPConstants.STATUS_DELETED);
			HibernateUtil.getSession().update(ruInfoCapDecrease);

			RightUsingUtil.secRuInfoLogger(ruInfoCapDecreaseOld, ruInfoCapDecrease, ruInfoCapDecrease.getClass().getName(), ruInfoCapDecrease.getObjid(), messageOid, ruInfo.getRefNo());
		}
	}
}