package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasDownloadLog;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;
import tr.com.mkk.ksp.mevitas.presentation.aurora.MVAU;

@Component(name = MksComponent.Mevitas)
public class MV18 {

	// SERVICE_DOWNLOAD_FILE
	@MksService(serviceName = MksServiceEnum.SERVICE_DOWNLOAD_FILE)
	public SP downloadFile(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		String objid = spin.existsKey("MR_OID") ? spin.getAsString("MR_OID") : "";

		String talepTipi = spin.getAsString("TIP");
		try {
			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
			if (talepTipi.equals("TALEP")) {

				Query<?> query = session.createQuery("select mr from MevitasReport mr " +
						"where mr.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException("Rapor Talebi, MEVITAS OLUŞTURULAN RAPORLAR listesinde tanımlı olmalıdır.");
				else {
					MevitasReport mr = (MevitasReport) it.next();

					if (!mr.getOpStat().equals(MevitasConstants.STATUS_ONAY))
						throw new KSPException(ErrorConstants.MV18_errorCode, "");

					CSBag bag = new CSBag();
					bag.put("FILE_NAME", spin.getAsString("FILE_NAME"));
					bag.put("FILE_PATH", spin.getAsString("FILE_PATH"));
					// bag.put ("DIZIN_TYPE", "FP");
					bag = MVAU.downloadFile(bag);
					spout.put("FILE_CONTENT", bag.get("CONTENT").toString());

					MevitasDownloadLog mdl = new MevitasDownloadLog();
					mdl.setMevReport(mr);
					mdl.setDwlUsercodeOid(user.getAsString("USER_OID"));
					mdl.setDwlIp(spin.getAsString("DWL_IP"));
					mdl.setDwlStartTime(new MKKDateTime().getDateTime());
					mdl.setDwlFinishTime(new MKKDateTime().getDateTime());
					session.save(mdl);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, mr.getReportRequest(), mr, mdl, null, null);
				}
			}
			else if (talepTipi.equals("TALEPSIZ")) {

				Query<?> query = session.createQuery("select mr from MevitasUnsolicitedReportFile mr " +
						"where mr.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException("Rapor Talebi, MEVITAS OLUŞTURULAN RAPORLAR listesinde tanımlı olmalıdır.");
				else {
					MevitasUnsolicitedReportFile mr = (MevitasUnsolicitedReportFile) it.next();

					if (!mr.getOpStat().equals(MevitasConstants.STATUS_ONAY))
						throw new KSPException(ErrorConstants.MV18_errorCode, "");
					CSBag bag = new CSBag();
					bag.put("FILE_NAME", spin.getAsString("FILE_NAME"));
					bag.put("FILE_PATH", spin.getAsString("FILE_PATH"));
					bag.put("DIZIN_TYPE", "FP");
					bag = MVAU.downloadFile(bag);
					spout.put("FILE_CONTENT", bag.get("CONTENT").toString());

					MevitasDownloadLog mdl = new MevitasDownloadLog();
					mdl.setUnsolicitedFile(mr);
					mdl.setDwlUsercodeOid(user.getAsString("USER_OID"));
					mdl.setDwlIp(spin.getAsString("DWL_IP"));
					mdl.setDwlStartTime(new MKKDateTime().getDateTime());
					mdl.setDwlFinishTime(new MKKDateTime().getDateTime());
					session.save(mdl);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, mdl, mr, null);
				}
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

	// SERVICE_ERASE_FILE
	@MksService(serviceName = MksServiceEnum.SERVICE_ERASE_FILE)
	public SP eraseFile(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		String talepTipi = spin.getAsString("TIP");
		String objid = spin.existsKey("MR_OID") ? spin.getAsString("MR_OID") : "";

		try {
			session = HibernateUtil.getSession();
			if (talepTipi.equals("TALEP")) {
				Query<?> query = session.createQuery("select mr from MevitasReport mr " +
						"where mr.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException("Rapor Talebi, MEVITAS OLUŞTURULAN RAPORLAR listesinde tanımlı olmalıdır.");
				else {
					MevitasReport mr = (MevitasReport) it.next();

					if (!mr.getOpStat().equals(MevitasConstants.STATUS_ONAY))
						throw new KSPException(ErrorConstants.MV18_errorCode, "");
					if (!mr.getAppRefTime().before(new MKKDateTime().getDateTime()))
						throw new KSPException(ErrorConstants.MV26_errorCode, "");
					if (!MevitasUtil.isMevitasDwlLogExistsByRequestIdOid(mr.getReportRequest().getObjid()))
						throw new KSPException(ErrorConstants.MV25_errorCode, "");

					query = session.createQuery("select mr from MevitasReport mr " +
							"where mr.reportRequest.objid = :requestOid " +
							"and mr.objid <> :reportOid ");
					query.setParameter("requestOid", mr.getReportRequest().getObjid());
					query.setParameter("reportOid", mr.getObjid());

					mr.setOpStat(MevitasConstants.STATUS_SILINDI);
					session.update(mr);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, mr.getReportRequest(), mr, null, null, null);
				}
			}
			else if (talepTipi.equals("TALEPSIZ")) {
				Query<?> query = session.createQuery("select mr from MevitasUnsolicitedReportFile mr " +
						"where mr.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException("Rapor Talebi, MEVITAS OLUŞTURULAN RAPORLAR listesinde tanımlı olmalıdır.");
				else {
					MevitasUnsolicitedReportFile mr = (MevitasUnsolicitedReportFile) it.next();

					if (!mr.getOpStat().equals(MevitasConstants.STATUS_ONAY))
						throw new KSPException(ErrorConstants.MV18_errorCode, "");
					if (!mr.getUnsolicitedReport().getApprovalDate().before(new MKKDateTime().getDateTime()))
						throw new KSPException(ErrorConstants.MV26_errorCode, "");
					if (!MevitasUtil.isMevitasDwlLogExistsByUnsolicitedOid(mr.getUnsolicitedReport().getReportId()))
						throw new KSPException(ErrorConstants.MV25_errorCode, "");
					mr.setOpStat(MevitasConstants.STATUS_SILINDI);
					session.update(mr);
					session.flush();

					// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
					// parametreler bildirim sistemine iletilir.
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, mr, null);
				}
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