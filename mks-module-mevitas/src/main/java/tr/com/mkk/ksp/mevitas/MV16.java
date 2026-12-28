package tr.com.mkk.ksp.mevitas;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;

@Component(name = MksComponent.Mevitas)
public class MV16 {

	// SERVICE_CLOSE_REPORT_REQUEST
	@MksService(serviceName = MksServiceEnum.SERVICE_CLOSE_REPORT_REQUEST)
	public SP closeReportRequest(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("MRR_OID") ? spin.getAsString("MRR_OID") : "";
		String definition = spin.existsKey("ACIKLAMA") ? spin.getAsString("ACIKLAMA") : "";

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

				if (!MevitasUtil.isMevitasReportExistsByRequestIdOid(mrr.getObjid(), MevitasConstants.STATUS_ONAY))
					throw new KSPException(ErrorConstants.MV17_errorCode, "");

				if (!mrr.getRequestStat().equals(MevitasConstants.STATUS_ONAY))
					throw new KSPException(ErrorConstants.MV14_errorCode, "");

				if (MevitasUtil.isMevitasReportExistsByRequestIdOid(mrr.getObjid(), MevitasConstants.STATUS_GIRIS))
					throw new KSPException(ErrorConstants.MV28_errorCode, "");

				mrr.setRequestStat(MevitasConstants.STATUS_KARSILANMIS);
				mrr.setCloseRequestDefinition(definition);
				mrr.setReqCloseDate(new MKKDateTime().getDateTime());
				session.update(mrr);
				session.flush();

				Query q = session.createQuery("select mr from MevitasReport mr " +
						"where mr.reportRequest.objid = :objid ");
				q.setParameter("objid", objid);
				Iterator iter = q.iterate();
				MevitasReport mr = (MevitasReport) iter.next();
				if (mrr.getRequestType().equals("V")) {
					spin.remove("MSG_FUNCTION_OID");
					spin.put("MSG_FUNCTION_OID",
							MevitasUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(MevitasConstants.MV16_PURPOSE_MV32).getAsString("MSG_FUNC_OID"));
					spin.put("PURPOSE", MevitasConstants.MV16_PURPOSE_MV32);
				}
				else if (StringUtils.equals(mr.getRequestCheck(), "C")) {
					spin.put("MSG_FUNCTION_OID",
							MevitasUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(MevitasConstants.MV16_PURPOSE_MANUEL).getAsString("MSG_FUNC_OID"));
					spin.put("PURPOSE", MevitasConstants.MV16_PURPOSE_MANUEL);
				}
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
}