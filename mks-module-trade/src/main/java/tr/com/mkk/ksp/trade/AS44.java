
package tr.com.mkk.ksp.trade;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.GrossSettlementInvestors;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

/**
 * @author skilic
 *
 */
@Component(name = MksComponent.Trade)
public final class AS44 implements KSPConstants {


	@MksService(serviceName = MksServiceEnum.TRADE_AS44_NEW_GROSS_SETTLEMENT_INVESTORS)
	public SP createNewGrossSettlementInvestors(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String invester = spin.get("INVESTER").toString();
			String startingDate = spin.get("STARTING_DATE").toString();
			String endDate = spin.get("END_DATE").toString();
			String status = spin.get("STATUS").toString();
			String investerObjid = "";

			Investor inv = getInvestorByObjid(invester);
			investerObjid = inv.getObjid();
			if (StringUtils.isBlank(invester))
				throw new KSPException(ErrorConstants.AS022_errorCode, "Yatırımcı alanının doldurulması yada tanımlı olması zorunludur.");

			if (StringUtils.isBlank(startingDate))
				throw new KSPException(ErrorConstants.AS024_errorCode, "Başlangıç Tarihi alanının doldurulması zorunludur.");

			if (StringUtils.isBlank(endDate))
				throw new KSPException(ErrorConstants.AS025_errorCode, "Bitiş Tarihi alanının doldurulması zorunludur.");
			if (StringUtils.isBlank(status))
				throw new KSPException(ErrorConstants.AS023_errorCode, "Durum alanının doldurulması zorunludur.");

			if (MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(endDate), new MKKDateTime(startingDate)))
				throw new KSPException(ErrorConstants.AS026_errorCode, "Bitiş Tarihi Başlangıç Tarihinden küçük ya da eşit olamaz.");

			Query<?> query = session.createQuery("select gsi from GrossSettlementInvestors gsi  where gsi.investor.objid = :investerObjid ");
			query.setParameter("investerObjid", investerObjid);

			if (!query.list().isEmpty()) {// AS44 Bu sicil numarasına ait GrossSettlementInvestors tablosunda başka bir kayıt bulunmaktadır
				throw new KSPException(ErrorConstants.AS027_errorCode, "Bu sicil numarasına ait başka bir kayıt bulunmaktadır..");
			}
			else {
				GrossSettlementInvestors gsiNew = new GrossSettlementInvestors();

				gsiNew.setOpStat(status);
				gsiNew.setEndDate(new MKKDateTime(endDate).getTime());
				gsiNew.setStartDate(new MKKDateTime(startingDate).getTime());

				gsiNew.setInvestorregistryNo(invester);
				session.save(gsiNew);
				session.flush();

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;

	}

	@SuppressWarnings({ "unchecked" })
	private Investor getInvestorByObjid(String registerNo) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			Query<Investor> query = session.createQuery("select inv from Investor as inv " +
			        "where inv.registryNo = :criRegisterNumber and " +
			        "inv.invStat != :invStat");
			query.setParameter("criRegisterNumber", Integer.parseInt(registerNo));
			query.setParameter("invStat", PASIF);
			List<Investor> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.TRADE_AS44_UPDATE_GROSS_SETTLEMENT_INVESTORS)
	public static SP updateGrossSettlementInvestors(SP spin) throws Exception {
		Session session = null;
		try {

			GrossSettlementInvestors gsi = null;
			session = HibernateUtil.getSession();
			String startingDate = spin.getAsString("STARTING_DATE");
			String endDate = spin.getAsString("END_DATE");
			String status = spin.getAsString("STATUS");

			Query<?> query = session.createQuery("select gsi from GrossSettlementInvestors gsi  where gsi.objid = :objid ");
			query.setParameter("objid", spin.getAsString("OBJID"));
			List list = query.list();

			if (list.size() == 1) {
				gsi = (GrossSettlementInvestors) list.get(0);
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(gsi);
					session.refresh(gsi);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				gsi.setStartDate(new MKKDateTime(startingDate).getTime());
				gsi.setEndDate(new MKKDateTime(endDate).getTime());
				gsi.setOpStat(status);
				session.update(gsi);
				session.flush();
			}

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;

	}

	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.TRADE_AS44_DELETE_GROSS_SETTLEMENT_INVESTORS)
	public SP deleteGrossSettlementInvestors(SP spin) throws KSPException {
		Session session = null;
		try {
			GrossSettlementInvestors gsi = null;
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select gsi from GrossSettlementInvestors gsi  where gsi.objid = :objid ");
			query.setParameter("objid", spin.getAsString("OBJID"));
			List list = query.list();
			if (list.size() > 0) {
				gsi = (GrossSettlementInvestors) list.get(0);
				gsi.setRecordStatus(STATUS_DELETED);
				session.update(gsi);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

}// end of class
