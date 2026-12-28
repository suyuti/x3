package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;

@Component(name = MksComponent.Mevitas)
public class MV15 {

	// SERVICE_APPROVE_UPLOAD_FILE
	@MksService(serviceName = MksServiceEnum.SERVICE_APPROVE_UPLOAD_FILE)
	public SP approveUploadFile(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("MR_OID") ? spin.getAsString("MR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mr from MevitasReport mr " +
					"where mr.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException("Rapor Talebi, MEVITAS RAPORLAR listesinde tanımlı olmalıdır.");
			else {
				MevitasReport mr = (MevitasReport) it.next();

				if (!mr.getOpStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV15_errorCode, "");

				String appUserCodeOid = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER")).getAsString("USER_OID");
				if (mr.getUplUsercodeOid().equals(appUserCodeOid))
					throw new KSPException(ErrorConstants.YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");

				mr.setAppRefUsercodeOid(appUserCodeOid);
				mr.setAppRefTime(new MKKDateTime().getDateTime());
				mr.setOpStat(MevitasConstants.STATUS_ONAY);
				session.update(mr);
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				spin.put("YUKLEME_ONAY_IPTAL_KULLNICI", spin.getAsString("SENDER"));
				spin.put("YUKLEME_ONAY_IPTAL_ZAMANI", MKKDateTimeUtil.formatAsDateTimeSlash(mr.getAppRefTime()));
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, mr.getReportRequest(), mr, null, null, null);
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

	// SERVICE_CANCEL_UPLOAD_FILE
	@MksService(serviceName = MksServiceEnum.SERVICE_CANCEL_UPLOAD_FILE)
	public SP cancelUploadFile(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("MR_OID") ? spin.getAsString("MR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mr from MevitasReport mr " +
					"where mr.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException("Rapor Talebi, MEVITAS RAPORLAR listesinde tanımlı olmalıdır.");
			else {
				MevitasReport mr = (MevitasReport) it.next();

				if (!mr.getOpStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV15_errorCode, "");
				
				String appUserCodeOid = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER")).getAsString("USER_OID");
				if (mr.getUplUsercodeOid().equals(appUserCodeOid))
					throw new KSPException(ErrorConstants.YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");

				mr.setAppRefUsercodeOid(appUserCodeOid);
				mr.setAppRefTime(new MKKDateTime().getDateTime());
				mr.setOpStat(MevitasConstants.STATUS_IPTAL);
				session.update(mr);
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				spin.put("YUKLEME_ONAY_IPTAL_KULLNICI", spin.getAsString("SENDER"));
				spin.put("YUKLEME_ONAY_IPTAL_ZAMANI", MKKDateTimeUtil.formatAsDateTimeSlash(mr.getAppRefTime()));
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, mr.getReportRequest(), mr, null, null, null);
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