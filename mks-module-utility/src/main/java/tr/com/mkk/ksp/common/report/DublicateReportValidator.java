/*
 * Created on 11.Oca.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.common.report;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author okayan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class DublicateReportValidator implements ReportValidatorIntf {

	/**
	 * 
	 */
	public boolean validate(Object obj) throws Exception {
		Session session = null;
		SP inSp = (SP) ((Object[]) obj)[1];

		Iterator it = null;

		try {
			session = HibernateUtil.getSession();

			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			SP userSp = new SP();
			userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSp.put("USER_CODE", userCode);
			ServiceExecuter.execute(userSp);

			SP mbrSp = new SP();
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp.put("MEMBER_ID", mbrId);
			SP mbrIdSp = ServiceExecuter.executeInNewTx(mbrSp);
			String mbrIdOid = mbrIdSp.getAsString("MBR_OID");

			StringBuilder sbCriterias = new StringBuilder();
			int i = 0;
			for (i = 0; i < inSp.getSize("PARAMS"); i++) {
				sbCriterias.append(inSp.getAsString("PARAMS", i, "-1")).append(";");
			}
			if (i > 0) {
				sbCriterias = new StringBuilder().append(sbCriterias.toString().substring(0, sbCriterias.length() - 1));
			}
			String strSql = "select zr " +
					"from ZipReports zr " +
					"where zr.reportStatus in ('Q', 'W') " +
					"and zr.recordStatus='A' " +
					"and zr.mbrIdOid=:mbrIdOid " +
					"and zr.reportClass.objid=:reportClassOid ";
			if (sbCriterias.length() > 0) {
				strSql += "and zr.criterias=:criterias";
			}
			Query<?> query = session.createQuery(strSql);
			query.setParameter("mbrIdOid", mbrIdOid);
			if (sbCriterias.length() > 0) {
				query.setParameter("criterias", sbCriterias.toString());
			}

			it = query.iterate();
			if (it.hasNext()) {
				ExceptionHandler.throwCSException(
						"Şu anda aynı kriterlere ait sorgulama sistemimizde mevcuttur, lütfen daha sonra tekrar deneyiniz yada kriterlerinizi değiştiriniz.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

}
