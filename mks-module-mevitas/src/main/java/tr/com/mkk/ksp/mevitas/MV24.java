package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.ksp.mevitas.orm.PeriodicalReport;

@Component(name = MksComponent.Mevitas)
public class MV24 {
	@MksService(serviceName = MksServiceEnum.SERVICE_ENTER_PERIODICAL_REPORT_APPLICATION)
	public SP reportEntryProcess(SP spin) throws KSPException {
		String classCode = spin.getAsString("UYE_TURU");
		String typeCode = spin.getAsString("UYE_TIPI");
		String mbrId = spin.getAsString("UYE_KODU");
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query_subsec = session.createQuery("select preport " +
					"from PeriodicalReport as preport " +
					"where preport.reportId = :reportId");

			query_subsec.setParameter("reportId", spin.getAsString("RAPOR_KODU"));
			it = query_subsec.iterate();

			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.MV32_errorCode, "");

			}
			// Rapor kodu sistemde tanımlı olmamalıdır
			Query<?> query = session.createQuery("select preport " +
					"from PeriodicalReport as preport " +
					"where preport.reportId = :reportId ");

			query.setParameter("reportId", spin.getAsString("RAPOR_KODU"));
			it = query.iterate();

			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.MV35_errorCode, "");

			}

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
			SP tmpMbr = new SP();
			tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
			tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
			tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV24_EKLE_PURPOSE);
			tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tmpMbr.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			MevitasUtil.validateMember(tmpMbr);
			if (spin.getAsString("RAPOR_ADI").equals("") || spin.getAsString("RAPOR_PERIYOT").equals("") || spin.getAsString("RAPOR_KODU").equals(""))
				throw new KSPException(ErrorConstants.MV33_errorCode, "");

			Member mem = MevitasUtil.getMemberOidFromId(mbrId);

			PeriodicalReport pr = new PeriodicalReport();
			if (mbrId.equals("")) {
				pr.setMbrCodeOid("");
				if (classCode.equals("")) {
					pr.setMbrClassOid("");
				}
				else if (!(classCode.equals(""))) {
					MemberClass mbrClass = MevitasUtil.getMemberClassFromCode(classCode);
					pr.setMbrClassOid(mbrClass.getObjid().toString());
				}
				if (typeCode.equals("")) {
					pr.setMbrTypeOid("");
				}
				else if (!(typeCode.equals(""))) {
					MemberType mbrType = MevitasUtil.getMemberTypeFromCode(typeCode);
					pr.setMbrTypeOid(mbrType.getObjid());
				}
			}
			if (!(mbrId.equals(""))) {
				if (!(spin.getAsString("UYE_TURU").equals(mem.getMemberClass().getMbrClassCode())))
					throw new KSPException(ErrorConstants.MV36_errorCode, "");
				if (!(spin.getAsString("UYE_TIPI").equals(mem.getMemberType().getMbrTypeCode())))
					throw new KSPException(ErrorConstants.MV37_errorCode, "");
				pr.setMbrCodeOid(mem.getObjid());
				pr.setMbrClassOid(mem.getMemberClass().getObjid());
				pr.setMbrTypeOid(mem.getMemberType().getObjid());
			}
			pr.setReportName(spin.getAsString("RAPOR_ADI"));
			String period = spin.getAsString("RAPOR_PERIYOT");
			if (period.equals("1"))
				pr.setReportPeriod(MevitasConstants.GUNLUK_RAPOR);
			else if (period.equals("2"))
				pr.setReportPeriod(MevitasConstants.HAFTALIK_RAPOR);
			else if (period.equals("3"))
				pr.setReportPeriod(MevitasConstants.AYLIK_RAPOR);
			else if (period.equals("4"))
				pr.setReportPeriod(MevitasConstants.UC_AYLIK_RAPOR);
			else if (period.equals("5"))
				pr.setReportPeriod(MevitasConstants.YILLIK_RAPOR);
			else if (period.equals("6"))
				pr.setReportPeriod(MevitasConstants.AYLIK_ALTI_RAPOR);
			pr.setReportId(spin.getAsString("RAPOR_KODU"));
			pr.setDynamic(spin.getAsString("DYNAMIC"));
			pr.setFileExt(spin.getAsString("FILE_EXT"));
			session.save(pr);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_PERIODICAL_REPORT_APPLICATION)
	public SP updatePeriodicalReport(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		String mbrId = spin.getAsString("UYE_KODU");
		String classCode = spin.getAsString("UYE_TURU");
		String typeCode = spin.getAsString("UYE_TIPI");
		String reportId = spin.existsKey("RAPOR_KODU") ? spin.getAsString("RAPOR_KODU") : "";
		String reportName = spin.existsKey("RAPOR_ADI") ? spin.getAsString("RAPOR_ADI") : "";
		String reportPeriod = spin.existsKey("RAPOR_PERIYOT") ? spin.getAsString("RAPOR_PERIYOT") : "";
		String oldReportId = spin.existsKey("OLD_REPORT_CODE") ? spin.getAsString("OLD_REPORT_CODE") : "";

		try {
			session = HibernateUtil.getSession();

			Query<?> query1 = session.createQuery("select pr from PeriodicalReport pr " +
					"where pr.reportId = :reportId");
			query1.setParameter("reportId", reportId);
			it = query1.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.MV32_errorCode, "");
			}

			Query<?> query = session.createQuery("select pr from PeriodicalReport pr " +
					"where pr.reportId = :reportId");
			query.setParameter("reportId", oldReportId);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MV34_errorCode, "");
			else {
				PeriodicalReport pr = (PeriodicalReport) it.next();
				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV24_EKLE_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
				MevitasUtil.validateMember(tmpMbr);
				if (spin.getAsString("RAPOR_ADI").equals("") || spin.getAsString("RAPOR_PERIYOT").equals(""))
					throw new KSPException(ErrorConstants.MV33_errorCode, "");
				Member mem = MevitasUtil.getMemberOidFromId(mbrId);
				if (mbrId.equals("")) {
					pr.setMbrCodeOid("");
				}
				else {

					pr.setMbrCodeOid(mem.getObjid());
				}
				if (classCode.equals("")) {
					pr.setMbrClassOid("");

				}
				else {
					MemberClass mbrClass = MevitasUtil.getMemberClassFromCode(classCode);
					pr.setMbrClassOid(mbrClass.getObjid().toString());
				}
				if (typeCode.equals("")) {
					pr.setMbrTypeOid("");
				}
				else {
					MemberType mbrType = MevitasUtil.getMemberTypeFromCode(typeCode);
					pr.setMbrTypeOid(mbrType.getObjid());
				}
				pr.setReportId(reportId);
				pr.setReportName(reportName);
				pr.setReportPeriod(reportPeriod);

				session.update(pr);
				session.flush();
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

	@MksService(serviceName = MksServiceEnum.SERVICE_DELETE_PERIODICAL_REPORT_APPLICATION)
	public SP deletePeriodicalReport(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String reportId = spin.existsKey("RAPOR_KODU") ? spin.getAsString("RAPOR_KODU") : "";

		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select m from MevitasReportRequest m " +
					"where m.periodicReport.reportId = :reportId " +
					"and (m.requestStat = :giris or m.requestStat = :onay) ");
			q.setParameter("reportId", reportId);
			q.setParameter("giris", "GR");
			q.setParameter("onay", "ON");

			List list = q.list();
			for (int i = 0; i < list.size(); i++) {
				MevitasReportRequest mrr = (MevitasReportRequest) list.get(i);
				if (mrr.getRequestStat().equals("GR") || (mrr.getRequestStat().equals("ON"))) {
					mrr.setRequestStat("PI");
					session.update(mrr);
				}

			}
			Query<?> query = session.createQuery("select pr from PeriodicalReport pr " +
					"where pr.reportId = :reportId");
			query.setParameter("reportId", reportId);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MV34_errorCode, "");
			else {
				PeriodicalReport pr = (PeriodicalReport) it.next();

				SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
				SP tmpMbr = new SP();
				tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
				tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
				tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV11_GUNC_PURPOSE);
				tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tmpMbr.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
				MevitasUtil.validateMember(tmpMbr);

				pr.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(pr);

			}
			session.flush();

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