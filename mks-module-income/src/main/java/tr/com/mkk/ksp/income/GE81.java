package tr.com.mkk.ksp.income;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.GipIsin;
import tr.com.mkk.ksp.income.orm.GipIsinEntry;

@Component(name = MksComponent.Income)
public class GE81 {

	/**
	 * INCOME_CONFIRM_GIP_ISIN
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_CONFIRM_GIP_ISIN)
	public SP confirmGipIsin(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			MKKDateTimeUtil.validateDates(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("ENTRY_DATE")), MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("CANCEL_DATE")));

			validateEntry(spIn.getAsString("OBJID"));

			validateApproveEntry(spIn.getAsString("OBJID"));

			GipIsinEntry gie = session.get(GipIsinEntry.class, spIn.getAsString("OBJID"));
			GipIsin gi = null;
			String opStat = gie.getOpStat();
			if (opStat.equals(KSPConstants.OP_STAT_GIRIS) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
				if (opStat.equals(KSPConstants.OP_STAT_GIRIS)) {
					gi = new GipIsin();
				}
				else
					gi = session.get(GipIsin.class, gie.getGipIsinOid());
				gie.setOpStat(KSPConstants.OP_STAT_ONAY);
			}
			else if (opStat.equals(KSPConstants.OP_STAT_SILME)) {
				gi = session.get(GipIsin.class, gie.getGipIsinOid());
				gie.setOpStat(KSPConstants.OP_STAT_SILME_ONAY);
			}
			gie.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.update(gie);

			if (opStat.equals(KSPConstants.OP_STAT_GIRIS) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
				gi.setCancelDate(gie.getCancelDate());
				gi.setCommisionMultiplier(gie.getCommisionMultiplier());
				gi.setEntryDate(gie.getEntryDate());
				gi.setIsinMicOid(gie.getIsinMicOid());
				gi.setMsgIdOid(gie.getAppCanMsgIdOid());

			}
			else if (opStat.equals(KSPConstants.OP_STAT_SILME)) {
				gi.setRecordStatus(KSPConstants.STATUS_DELETED);
			}
			session.saveOrUpdate(gi);
			session.flush();

			if (opStat.equals(KSPConstants.OP_STAT_GIRIS)) {
				gie.setGipIsinOid(gi.getObjid());
				session.update(gie);
				session.flush();
			}

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "işlem basarili bir sekilde tamamlanmistir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * INCOME_CANCEL_GIP_ISIN
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_CANCEL_GIP_ISIN)
	public SP cancelGipIsin(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			MKKDateTimeUtil.validateDates(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("ENTRY_DATE")), MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("CANCEL_DATE")));
			validateEntry(spIn.getAsString("OBJID"));
			validateApproveEntry(spIn.getAsString("OBJID"));
			GipIsinEntry gie = session.get(GipIsinEntry.class, spIn.getAsString("OBJID"));
			String opStat = gie.getOpStat();
			if (opStat.equals(KSPConstants.OP_STAT_GIRIS))
				gie.setOpStat(KSPConstants.OP_STAT_GIRIS_IPTAL);
			else if (opStat.equals(KSPConstants.OP_STAT_GUNCELLEME))
				gie.setOpStat(KSPConstants.OP_STAT_GUNCELLEME_IPTAL);
			else if (opStat.equals(KSPConstants.OP_STAT_SILME))
				gie.setOpStat(KSPConstants.OP_STAT_SILME_IPTAL);

			gie.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.update(gie);
			session.flush();

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "işlem basarili bir sekilde tamamlanmistir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	private static void validateEntry(String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select gie from GipIsinEntry gie where gie.opStat in ('GR','GN','SG') and gie.objid=:objid ");
			query.setParameter("objid", objid);
			if (query.list().isEmpty())
				throw new KSPException(ErrorConstants.GE065_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void validateApproveEntry(String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select gie from GipIsinEntry gie where gie.objid=:objid and gie.appCanMsgIdOid is not null");
			query.setParameter("objid", objid);
			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.GE066_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}