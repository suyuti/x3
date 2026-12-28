package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

@Component(name = MksComponent.Mevitas)
public class MV12 {

	// SERVICE_ACCEPT_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_ACCEPT_REPORT_APPLICATON)
	public SP acceptReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("MRR_OID") ? spin.getAsString("MRR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
					"where mrr.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException("Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {
				MevitasReportRequest mrr = (MevitasReportRequest) it.next();

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS_ONAY))
					throw new KSPException(ErrorConstants.MV08_errorCode, "");

				mrr.setRequestStat(MevitasConstants.STATUS_ONAY);
				mrr.setMkkUsercodeOid(user.getAsString("USER_OID"));
				mrr.setReqReceptionTime(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, mrr, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	// SERVICE_REFUSE_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_REFUSE_REPORT_APPLICATON)
	public SP refuseReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("MRR_OID") ? spin.getAsString("MRR_OID") : "";
		String aciklama = spin.existsKey("ACIKLAMA") ? spin.getAsString("ACIKLAMA") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mrr from MevitasReportRequest mrr " +
					"where mrr.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException("Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {
				MevitasReportRequest mrr = (MevitasReportRequest) it.next();

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS_ONAY) && !mrr.getRequestStat().equals(MevitasConstants.STATUS_ONAY))
					throw new KSPException(ErrorConstants.MV09_errorCode, "");

				if (aciklama == null || aciklama.equals(""))
					throw new KSPException(ErrorConstants.MV10_errorCode, "");

				mrr.setAciklama(aciklama);
				mrr.setRequestStat(MevitasConstants.STATUS_RET);
				mrr.setMkkUsercodeOid(user.getAsString("USER_OID"));
				mrr.setReqReceptionTime(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();

				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, mrr, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}
}