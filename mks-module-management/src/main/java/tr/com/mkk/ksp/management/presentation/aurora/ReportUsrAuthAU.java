/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportUserAuth;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class ReportUsrAuthAU extends AuroraScreenUI {

	private static final String MSG_PURPOSE_UPDATE = "REP_UPDATE_REPORT_USER_AUTH";

	/**
	 * Report_user_auths tablosundaki rapor kullanıcı tanımlamalarını döndürür
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_GET_REPORT_USER_AUTHS
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_USER_AUTHS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_REPORT_USER_AUTHS)
	public static CSBag getReportUserAuths(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Iterator it = null;

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ru from ReportUserAuth ru " +
					"where ru.reportDefinition.objid =:reportDefOid ");

			query.setParameter("reportDefOid", inBag.get("REPORT_DEF_OID").toString());

			it = query.iterate();
			ReportUserAuth ru;
			int index = 0;

			while (it.hasNext()) {

				ru = (ReportUserAuth) it.next();

				outBag.put("REP_AUTH_LIST", index, "OBJID", ru.getMbrUserType().getObjid());
				outBag.put("REP_AUTH_LIST", index, "CHOICE", "1");
				outBag.put("REP_AUTH_LIST", index, "USER_MBR_TYPE", ru.getMbrUserType().getUserMbrType().toString());
				outBag.put("REP_AUTH_LIST", index, "DESCRIPTION", ru.getMbrUserType().getDescription());
				index++;
			}

			query = session.createQuery("select rmu from MbrUserType rmu " +
					"where rmu.objid not in " +
					"(select ru.mbrUserType.objid from ReportUserAuth ru " +
					"where ru.reportDefinition.objid =:reportDefOid) ");

			query.setParameter("reportDefOid", inBag.get("REPORT_DEF_OID").toString());

			it = query.iterate();
			MbrUserType rmu;

			while (it.hasNext()) {

				rmu = (MbrUserType) it.next();

				outBag.put("REP_AUTH_LIST", index, "OBJID", rmu.getObjid());
				outBag.put("REP_AUTH_LIST", index, "CHOICE", "0");
				outBag.put("REP_AUTH_LIST", index, "USER_MBR_TYPE", rmu.getUserMbrType().toString());
				outBag.put("REP_AUTH_LIST", index, "DESCRIPTION", rmu.getDescription());
				index++;
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Report_user_auths tablosundaki rapor kullanıcı tanımlama kaydını günceller
	 * 
	 * @param inBag serviceName: MKK_COMMON_UPDATE_REPORT_USER_AUTH
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_REPORT_USER_AUTH)
	public static CSBag updateReportUserAuth(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			spUpdate.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			try {
				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE_UPDATE);
				spMessOut.put("ORDER_INDEX", 0);

				spUpdate.putAll(spMessOut);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException(e);
			}

			spUpdate.setServiceName(MksServiceEnum.COMMON_UPDATE_REPORT_USER_AUTH);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}
}
