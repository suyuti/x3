package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV22 {
	// SERVICE_DOSYA_SILME
	@MksService(serviceName = MksServiceEnum.SERVICE_DOSYA_SILME)
	public SP dosyaSilme(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		int orderSum = 0;

		String dosyaTutmaSure = CacheUtil.getGeneralParamByKeyCode(MevitasConstants.PARAM_DOSYA_TUTMA_SURESI, "60").getKeyValue();
		String pRaporSure = CacheUtil.getGeneralParamByKeyCode(MevitasConstants.PARAM_PERIYODIK_RAPOR_SURESI, "40").getKeyValue();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(" select mr from MevitasReport mr " +
					" where mr.opStat = :opStat " +
					" and mr.requestCheck =:uncheck " +
					" and mr.reportRequest.requestType =:requestType " +
					" and trunc(mr.appRefTime) < to_date(:appRefTime,'yyyymmdd') ");
			query.setParameter("opStat", MevitasConstants.STATUS_ONAY);
			query.setParameter("uncheck", MevitasConstants.STATUS_UNCHECK);
			query.setParameter("requestType", MevitasConstants.NORMAL_REQUEST);

			query.setParameter("appRefTime", MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.addDays(0 - Integer.parseInt(dosyaTutmaSure)).getTime()));
			it = query.iterate();
			while (it.hasNext()) {
				MevitasReport mr = (MevitasReport) it.next();
				mr.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(mr);
				session.flush();
				try {

					FtpUtil.removeFile(FtpParams.FTP_HOST_MEVITAS, mr.getFileName());
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.INFO, mr.getFileName() + " dosyasi ftp ile silinemedi");
				}
				HibernateUtil.evict(mr);
			}
			// Periyodik raporlar
			Query qry = session.createQuery(" select mr from MevitasReport mr " +
					" where mr.opStat = :opStat " +
					" and mr.requestCheck =:uncheck " +
					" and mr.reportRequest.requestType =:requestType  and mr.reportRequest.reportPeriod in (:aylik, :haftalik,:gunluk)" +
					" and trunc(mr.appRefTime) < to_date(:appRefTime,'yyyymmdd') ");
			qry.setParameter("opStat", MevitasConstants.STATUS_ONAY);
			qry.setParameter("uncheck", MevitasConstants.STATUS_UNCHECK);
			qry.setParameter("requestType", MevitasConstants.PERIODIC_REQUEST);
			qry.setParameter("aylik", MevitasConstants.AYLIK_RAPOR);
			qry.setParameter("haftalik", MevitasConstants.HAFTALIK_RAPOR);
			qry.setParameter("gunluk", MevitasConstants.GUNLUK_RAPOR);

			qry.setParameter("appRefTime", MKKDateTimeUtil.addDays(0 - Integer.parseInt(pRaporSure)).toDateString());
			it = qry.iterate();
			while (it.hasNext()) {
				orderSum++;
				MevitasReport mr = (MevitasReport) it.next();
				mr.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(mr);
				session.flush();
				try {
					FtpUtil.removeFile(FtpParams.FTP_HOST_MEVITAS, mr.getFileName());
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.INFO, mr.getFileName() + " dosyasi ftp ile  silinemedi");
				}
				HibernateUtil.evict(mr);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}