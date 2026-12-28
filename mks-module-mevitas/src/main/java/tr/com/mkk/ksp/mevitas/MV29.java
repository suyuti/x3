package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;

@Component(name = MksComponent.Mevitas)
public class MV29 {
	@MksService(serviceName = MksServiceEnum.SERVICE_MEVITAS_UNSOLICITED_REPORT_APPLICATION_APPROVE)
	public SP unsolicitedReportApprove(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("OBJID") ? spin.getAsString("OBJID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
		try {

			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

			Query<?> query = session.createQuery("select mur from MevitasUnsolicitedReport mur " +
					"where mur.objid = :objid " +
					"and mur.opStat = :opstat ");
			query.setParameter("objid", objid);
			query.setParameter("opstat", MevitasConstants.STATUS_GIRIS);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MV02_errorCode, "");
			else {
				MevitasUnsolicitedReport mur = (MevitasUnsolicitedReport) it.next();
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV29_ONAY_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", mbrId);
				MevitasUtil.validateMember(tmpMbr);

				String appUserCodeOid = spin.existsKey("USER_OID") ? spin.getAsString("USER_OID") : user.getAsString("USER_OID");
				if (mur.getEntUsercodeOid().equals(appUserCodeOid))
					throw new KSPException(ErrorConstants.YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");

				mur.setApprovalDate(new MKKDateTime().getDateTime());
				mur.setApprovalUsercodeOid(appUserCodeOid);
				mur.setOpStat(MevitasConstants.STATUS_ONAY);
				session.update(mur);
				for (int i = 0; i < spin.getSize("ONAY_LIST"); i++) {
					Query q = session.createQuery("select file from MevitasUnsolicitedReportFile file " +
							"where file.unsolicitedReport.objid = :objid " +
							"and file.fileId = :fileId " +
							"and file.opStat = :giris ");
					q.setParameter("objid", objid);
					q.setParameter("fileId", spin.get("ONAY_LIST", i, "DOSYA_NO").toString());
					q.setParameter("giris", MevitasConstants.STATUS_GIRIS);
					it = q.iterate();

					MevitasUnsolicitedReportFile file = (MevitasUnsolicitedReportFile) it.next();
					file.setOpStat(MevitasConstants.STATUS_ONAY);
					session.update(file);
				}
				if (spin.existsKey("RED_LIST")) {
					for (int i = 0; i < spin.getSize("RED_LIST"); i++) {
						Query q = session.createQuery("select file from MevitasUnsolicitedReportFile file " +
								"where file.unsolicitedReport.objid = :objid " +
								"and file.fileId = :fileId " +
								"and file.opStat = :giris ");
						q.setParameter("objid", objid);
						q.setParameter("fileId", spin.get("RED_LIST", i, "DSY_NO").toString());
						q.setParameter("giris", MevitasConstants.STATUS_GIRIS);
						it = q.iterate();

						MevitasUnsolicitedReportFile f = (MevitasUnsolicitedReportFile) it.next();
						f.setOpStat(MevitasConstants.STATUS_IPTAL);
						session.update(f);
					}
				}
				session.flush();

				// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
				// parametreler bildirim sistemine iletilir.
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, mur);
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

	@MksService(serviceName = MksServiceEnum.SERVICE_MEVITAS_UNSOLICITED_REPORT_APPLICATION_CANCEL)
	public SP unsolicitedReportCancel(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("OBJID") ? spin.getAsString("OBJID") : "";
		String mbrId = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
		try {
			session = HibernateUtil.getSession();

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));

			Query<?> query = session.createQuery("select mur from MevitasUnsolicitedReport mur " +
					"where mur.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();

			MevitasUnsolicitedReport mur = (MevitasUnsolicitedReport) it.next();

			if (!mur.getOpStat().equals(MevitasConstants.STATUS_GIRIS))
				throw new KSPException(ErrorConstants.MV29_errorCode, "");

			SP tmpMbr = new SP();
			tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
			tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
			tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV29_IPTAL_PURPOSE);
			tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tmpMbr.put("MEMBER_ID", mbrId);
			MevitasUtil.validateMember(tmpMbr);
			
			String appUserCodeOid = spin.getAsString("USER_OID");
			if (mur.getEntUsercodeOid().equals(appUserCodeOid))
				throw new KSPException(ErrorConstants.YT118_errorCode, "Giriş yapan kullanıcı ile Onay / Red işlemi yapılamaz.");
			
			mur.setApprovalDate(new MKKDateTime().getDateTime());
			mur.setApprovalUsercodeOid(appUserCodeOid);
			mur.setOpStat(MevitasConstants.STATUS_IPTAL);
			session.update(mur);
			for (int i = 0; i < spin.getSize("ONAY_LIST"); i++) {
				Query q = session.createQuery("select file from MevitasUnsolicitedReportFile file " +
						"where file.unsolicitedReport.objid = :objid " +
						"and file.fileId = :fileId " +
						"and file.opStat = :giris ");
				q.setParameter("objid", objid);
				q.setParameter("fileId", spin.get("ONAY_LIST", i, "DOSYA_NO").toString());
				q.setParameter("giris", MevitasConstants.STATUS_GIRIS);
				it = q.iterate();

				MevitasUnsolicitedReportFile file = (MevitasUnsolicitedReportFile) it.next();
				file.setOpStat(MevitasConstants.STATUS_IPTAL);
				session.update(file);
			}
			for (int i = 0; i < spin.getSize("RED_LIST"); i++) {
				Query q = session.createQuery("select file from MevitasUnsolicitedReportFile file " +
						"where file.unsolicitedReport.objid = :objid " +
						"and file.fileId = :fileId " +
						"and file.opStat = :giris ");
				q.setParameter("objid", objid);
				q.setParameter("fileId", spin.get("RED_LIST", i, "DSY_NO").toString());
				q.setParameter("giris", MevitasConstants.STATUS_GIRIS);
				it = q.iterate();

				MevitasUnsolicitedReportFile file = (MevitasUnsolicitedReportFile) it.next();
				file.setOpStat(MevitasConstants.STATUS_IPTAL);
				session.update(file);
			}
			session.flush();

			// kullanıcıya e-mail bildirimi yapılması için aşağıdaki
			// parametreler bildirim sistemine iletilir.
			MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE, null, null, null, null, mur);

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