/*
 * Created on 29.May.2006
 *
 * To change the template for this generated file go to Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.report.ZipReportUtil;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osari
 *
 *         To change the template for this generated type comment go to Window - Preferences - Java - Code Style - Code Templates
 */
public class YT45AU extends AuroraScreenUI {
	/**
	 * Boyutu buyuk raporlarda server tarafinda olusturulan zip dosyalarini lokale indirir.
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT45_DOWNLOAD_FILES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT45_DOWNLOAD_FILES)
 public static CSBag downloadFiles(CSBag inBag) throws CSException {
		return ZipReportUtil.downloadZipFiles(inBag);
	}

	/**
	 * Kriterlere uygun olarak sicil sifre soyalarini listeler. RPT-YT45_LOAD_FILES
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT45_LOAD_FILES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT45_LOAD_FILES)
 public static CSBag loadFiles(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String printDate = inBag.get("PRINTDATE").toString();
			String userCode = inBag.get("USERCODE").toString();
			String fileType = inBag.get("FILETYPE").toString();

			String sql = "select mb.mbrUsercode, fi.fileName, fi.fileType, fi.printDate " +
					"from InvPrintPwdFiles as fi, MbrUser as mb  " +
					"where fi.mbrUserCodeOid=mb.objid ";
			if (!userCode.equals(""))
				sql = sql + "and mb.mbrUsercode =:userCode ";
			if (!fileType.equals(""))
				sql = sql + "and fi.fileType like :fileType ";
			if (!printDate.equals(""))
				sql = sql + "and fi.printDate =to_date(:printDate,'yyyymmdd') ";

			sql = sql + "order by fi.printDate desc ";

			Query<?> query = session.createQuery(sql);

			if (!printDate.equals(""))
				query.setParameter("printDate", printDate);

			if (!userCode.equals(""))
				query.setParameter("userCode", userCode);

			if (!fileType.equals(""))
				query.setParameter("fileType", fileType);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				outBag.put("OTABLE", i, "USERCODE", row[0] == null ? "" : row[0].toString());
				outBag.put("OTABLE", i, "FILENAME", row[1] == null ? "" : row[1].toString());
				outBag.put("OTABLE", i, "FILETYPE", row[2] == null ? "" : row[2].toString());
				outBag.put("OTABLE", i, "PRINTDATE", row[3] == null ? "" : row[3].toString());
			}
		}
		catch (RuntimeException e) {
			if (e instanceof HibernateException)
				ExceptionHandler.throwCSException("Data yapısında Database ile yapısal farklılık var..." + e.getMessage());
			else
				MkkLogger.log(MkkLevel.WARN, null, e);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return outBag;
	}
}