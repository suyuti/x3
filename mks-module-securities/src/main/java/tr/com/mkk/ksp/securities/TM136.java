package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DibsTcmbPrice;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM136 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM136_ENTRY_DIBS_TCMB_PRICES)
	public SP createDibsTcmbPrice(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String priceDate = spin.getAsString("PRICE_DATE").toString();
			String isin = spin.getAsString("ISIN");
			BigDecimal price = spin.get("PRICE").toBigDecimal();

			Isin isinObj = SecuritiesUtil._getIsin(isin, "");
			if (isinObj == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			
			IsinsMic im = SecuritiesUtil._getDefinedOBj(isin, "");
			if (im == null)
				throw new KSPException(ErrorConstants.H001_errorCode, " MIC Kodu + ISIN kodu, tanımlı olmalıdır.");

			Query<?> query = session.createQuery(" select dtp from DibsTcmbPrice dtp  where dtp.isinMicOid = :isinMicOid  and  trunc(dtp.priceDate) >= TO_DATE( :priceDate , 'YYYYMMDD')  ");
			query.setParameter("isinMicOid", im.getObjid());
			query.setParameter("priceDate", priceDate);

			if (!query.list().isEmpty()) {// TM136 Bu isinMicOid numarasına ait DibsTcmbPrice tablosunda başka bir kayıt bulunmaktadır
				throw new KSPException(ErrorConstants.AS027_errorCode, "Bu sicil numarasına ait başka bir kayıt bulunmaktadır..");
			}
			else {
				DibsTcmbPrice dtp = new DibsTcmbPrice();

				dtp.setIsinMicOid(im.getObjid());
				dtp.setPrice(price);
				dtp.setPriceDate(new MKKDateTime(priceDate).getTime());
				session.save(dtp);
				session.flush();

			}
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;

	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM136_UPDATE_DIBS_TCMB_PRICES)
	public static SP updateDibsTcmbPrice(SP spin) throws Exception {
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			String objId = spin.getAsString("OBJID");
			BigDecimal price = spin.get("PRICE").toBigDecimal();

			DibsTcmbPrice dibsTcmbPrice = session.get(DibsTcmbPrice.class, objId);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTcmbPrice);
				session.refresh(dibsTcmbPrice);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			dibsTcmbPrice.setPrice(price);
			session.update(dibsTcmbPrice);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;

	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM136_DELETE_DIBS_TCMB_PRICES)
	public SP deleteDibsTcmbPrice(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			DibsTcmbPrice dibsTcmbPrice = session.get(DibsTcmbPrice.class, spin.getAsString("OBJID"));

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTcmbPrice);
				session.refresh(dibsTcmbPrice);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			dibsTcmbPrice.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(dibsTcmbPrice);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

}
