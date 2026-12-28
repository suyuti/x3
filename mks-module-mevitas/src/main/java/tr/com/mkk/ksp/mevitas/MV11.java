package tr.com.mkk.ksp.mevitas;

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
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

@Component(name = MksComponent.Mevitas)
public class MV11 {

	// SERVICE_APPROVE_NEW_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_APPROVE_NEW_REPORT_APPLICATON)
	public SP approveReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String objid = spin.existsKey("MBR_OID") ? spin.getAsString("MBR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			MevitasReportRequest mrr = session.get(MevitasReportRequest.class, objid);
			if (mrr == null)
				throw new KSPException(ErrorConstants.MV27_errorCode, "Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV11_ONAY_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("UYE_KODU"));
				MevitasUtil.validateMember(tmpMbr);

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV02_errorCode, "");
				if (MevitasConstants.PERIODIC_REQUEST.equals(mrr.getRequestType()))
					mrr.setRequestStat(MevitasConstants.STATUS_ONAY);
				else if (MevitasConstants.NORMAL_REQUEST.equals(mrr.getRequestType()) || MevitasConstants.YSPA_REQUEST.equals(mrr.getRequestType()))
					mrr.setRequestStat(MevitasConstants.STATUS_GIRIS_ONAY);
				else if (MevitasConstants.VERA_REQUEST.equals(mrr.getRequestType())) {
					mrr.setRequestStat(MevitasConstants.STATUS_ONAY);
					Query<?> query1 = session.createSQLQuery("update  MEVITAS_VERA_REPORTS mvr set mvr.OP_STAT = ? where mvr.REQUEST_ID_OID = ? and mvr.RECORD_STATUS='A' ");
					query1.setParameter(1, MevitasConstants.STATUS_ONAY);
					query1.setParameter(2, mrr.getObjid());
					query1.executeUpdate();
				}
				mrr.setAppUsercodeOid(user.getAsString("USER_OID"));
				mrr.setReqApprovalTime(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();
				spin.put("TALEP_TIPI", mrr.getRequestType());
				MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE, mrr, null, null, null, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	// SERVICE_UPDATE_NEW_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_NEW_REPORT_APPLICATON)
	public SP updateReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String objid = spin.existsKey("MBR_OID") ? spin.getAsString("MBR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			MevitasReportRequest mrr = session.get(MevitasReportRequest.class, objid);
			if (mrr == null)
				throw new KSPException(ErrorConstants.MV27_errorCode, "Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV11_GUNC_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("UYE_KODU"));
				MevitasUtil.validateMember(tmpMbr);

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV03_errorCode, "");
				if (MevitasConstants.PERIODIC_REQUEST.equals(mrr.getRequestType())) {
					//
					if (mrr.getRequestTitle() == null) {
						if (!spin.getAsString("TALEP_KONUSU").equals(""))
							throw new KSPException(ErrorConstants.MV05_errorCode, "");
					}
					else if (!spin.getAsString("TALEP_KONUSU").equals(mrr.getRequestTitle()))
						throw new KSPException(ErrorConstants.MV05_errorCode, "");
					if (mrr.getRequestContent() == null) {
						if (!spin.getAsString("TALEP_ICERIK").equals(""))
							throw new KSPException(ErrorConstants.MV05_errorCode, "");
					}
					else if (!spin.getAsString("TALEP_ICERIK").equals(mrr.getRequestContent()))
						throw new KSPException(ErrorConstants.MV05_errorCode, "");
					if (mrr.getPriority() == null) {
						if (!spin.getAsString("TALEP_ONCELIK").equals(""))
							throw new KSPException(ErrorConstants.MV05_errorCode, "");
					}
					else if (!spin.getAsString("TALEP_ONCELIK").equals(mrr.getPriority()))
						throw new KSPException(ErrorConstants.MV05_errorCode, "");
				}
				else if (MevitasConstants.NORMAL_REQUEST.equals(mrr.getRequestType()) || MevitasConstants.YSPA_REQUEST.equals(mrr.getRequestType())) {
					if (spin.getAsString("TALEP_KONUSU").equals("") || spin.getAsString("TALEP_ICERIK").equals("") ||
							spin.getAsString("DIZIN").equals("") || spin.getAsString("TALEP_ONCELIK").equals(""))
						throw new KSPException(ErrorConstants.MV04_errorCode, "");
				}
				if (MevitasConstants.PERIODIC_REQUEST.equals(mrr.getRequestType()))
					if (spin.getAsString("DIZIN").equals("") || spin.getAsString("RAPOR_PERIYOT").equals(""))
						throw new KSPException(ErrorConstants.MV23_errorCode, "");

				if (mrr.getRequestTitle() == null || !mrr.getRequestTitle().equals(spin.getAsString("TALEP_KONUSU")))
					mrr.setRequestTitle(spin.getAsString("TALEP_KONUSU"));
				if (mrr.getRequestContent() == null || !mrr.getRequestContent().equals(spin.getAsString("TALEP_ICERIK")))
					mrr.setRequestContent(spin.getAsString("TALEP_ICERIK"));
				if (!mrr.getMemberFolder().getFolderId().toString().equals(spin.getAsString("DIZIN")))
					mrr.setMemberFolder(MevitasUtil.getMemberFolderByName(spin.getAsString("DIZIN")));
				String period = spin.getAsString("RAPOR_PERIYOT");
				if (period.equals("Günlük"))
					mrr.setReportPeriod("G");
				else if (period.equals("Haftalık"))
					mrr.setReportPeriod("H");
				else if (period.equals("Aylık"))
					mrr.setReportPeriod("A");
				else if (period.equals("Üç Aylık"))
					mrr.setReportPeriod("U");
				else if (period.equals("Yıllık"))
					mrr.setReportPeriod("Y");
				if (mrr.getPriority() == null || !mrr.getPriority().equals(spin.getAsString("TALEP_ONCELIK")))
					mrr.setPriority(spin.getAsString("TALEP_ONCELIK"));
				if (mrr.getAciklama() == null || !mrr.getAciklama().equals(spin.getAsString("ACIKLAMA")))
					mrr.setAciklama(spin.getAsString("ACIKLAMA"));
				session.update(mrr);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	// SERVICE_SEND_MAIL_CANCEL_NEW_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_SEND_MAIL_CANCEL_NEW_REPORT_APPLICATON)
	public SP sendMailCancelReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String objid = spin.existsKey("MBR_OID") ? spin.getAsString("MBR_OID") : "";

		try {
			session = HibernateUtil.getSession();
			MevitasReportRequest mrr = session.get(MevitasReportRequest.class, objid);

			if (mrr == null)
				throw new KSPException(ErrorConstants.MV27_errorCode, "Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV11_ONAY_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("UYE_KODU"));
				MevitasUtil.validateMember(tmpMbr);

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS_ONAY) && !mrr.getRequestStat().equals(MevitasConstants.STATUS_ONAY))
					throw new KSPException(ErrorConstants.MV30_errorCode, "");

				if (MevitasUtil.isMevitasReportExistsByRequestIdOid(mrr.getObjid(), null))
					throw new KSPException(ErrorConstants.MV07_errorCode, "");

				if (mrr.getRequestStat().equals(MevitasConstants.STATUS_ONAY) || mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS_ONAY)) {
					spin.put("PURPOSE", MevitasConstants.MV11_IPTAL_ON_GO_PURPOSE);
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, mrr, null, null, null, null);
				}

				mrr.setRequestStat(MevitasConstants.STATUS_IPTAL);
				mrr.setAppUsercodeOid(user.getAsString("USER_OID"));
				mrr.setReqApprovalTime(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	// SERVICE_CANCEL_NEW_REPORT_APPLICATON
	@MksService(serviceName = MksServiceEnum.SERVICE_CANCEL_NEW_REPORT_APPLICATON)
	public SP cancelReportApplication(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String objid = spin.existsKey("MBR_OID") ? spin.getAsString("MBR_OID") : "";

		try {
			session = HibernateUtil.getSession();

			MevitasReportRequest mrr = session.get(MevitasReportRequest.class, objid);
			if (mrr == null)
				throw new KSPException(ErrorConstants.MV27_errorCode, "Rapor Talebi, MEVITAS RAPOR TALEPLERI listesinde tanımlı olmalıdır.");
			else {

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV11_ONAY_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("UYE_KODU"));
				MevitasUtil.validateMember(tmpMbr);

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV29_errorCode, "");

				if (MevitasUtil.isMevitasReportExistsByRequestIdOid(mrr.getObjid(), null))
					throw new KSPException(ErrorConstants.MV07_errorCode, "");

				// Bildirim sistemine kayıt atılır
				if (mrr.getRequestStat().equals(MevitasConstants.STATUS_GIRIS)) {
					spin.put("PURPOSE", MevitasConstants.MV11_IPTAL_PURPOSE);
					MevitasUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							KSPConstants.NOTIFY_SUCCESS_MESSAGE, mrr, null, null, null, null);
				}

				if (MevitasConstants.VERA_REQUEST.equals(mrr.getRequestType())) {
					Query<?> query1 = session.createSQLQuery("update  MEVITAS_VERA_REPORTS mvr set mvr.OP_STAT = ? where mvr.REQUEST_ID_OID = ? and mvr.RECORD_STATUS='A' ");
					query1.setParameter(1, MevitasConstants.STATUS_IPTAL);
					query1.setParameter(2, mrr.getObjid());
					query1.executeUpdate();
				}
				mrr.setRequestStat(MevitasConstants.STATUS_IPTAL);
				mrr.setAppUsercodeOid(user.getAsString("USER_OID"));
				mrr.setReqApprovalTime(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
}