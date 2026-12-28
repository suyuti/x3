/*
 * Created on 17.Ağu.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.ReportIntf;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportLog;
import tr.com.mkk.ksp.common.report.orm.ReportLogDetail;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 */
public class ReportZipAU {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_ZIP_REPORT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_ZIP_REPORT_INFO)
 public static CSBag loadZipReport(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		int index = 0;
		try {
			session = HibernateUtil.getSession();
			SP mbrSp = new SP();
			String mbrIdOid = "";

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp.put("MEMBER_ID", senderMember);
			mbrSp = ServiceExecuter.execute(mbrSp);
			if (mbrSp.existsAndNotBlank("MBR_OID"))
				mbrIdOid = mbrSp.getAsString("MBR_OID");
			else
				ExceptionHandler.throwCSException("Üye kodu tanımlı olmalıdır!");

			SP userSp = new SP();
			String userCodeOid = "";
			userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSp.put("USER_CODE", sender);
			userSp = ServiceExecuter.execute(userSp);
			if (userSp.existsAndNotBlank("USER_OID"))
				userCodeOid = userSp.getAsString("USER_OID");
			else
				ExceptionHandler.throwCSException("Kullanıcı kodu tanımlı olmalıdır!");

			String strSql = "";
			strSql += "select rl from ReportLog rl ";
			strSql += "where rl.mbrIdOid = :mbrIdOid ";
			strSql += "and rl.userOid = :userCodeOid ";
			strSql += "and rl.reportType = :reportType ";
			strSql += "and rl.instanceName NOT IN ('BFF', 'MKS4') ";

			if (inBag.existsBagKey("REPORT_CLASS") && !inBag.get("REPORT_CLASS").toString().equals(""))
				strSql += "and rl.reportDefinition.reportName like NVL(:reportName,'%') ";

			if (inBag.existsBagKey("REPORT_DATE") && !inBag.get("REPORT_DATE").toString().equals("")) {
				strSql += " and trunc(rl.repStartDate) = to_date(:reportDateS,'yyyymmdd') ";
			}

			strSql += " order by rl.repStartDate desc ";

			Query<?> query = session.createQuery(strSql);

			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("userCodeOid", userCodeOid);
			query.setParameter("reportType", KSPConstants.ZIP_RAPOR);

			if (inBag.existsBagKey("REPORT_CLASS") && !inBag.get("REPORT_CLASS").toString().equals(""))
				query.setParameter("reportName", inBag.get("REPORT_CLASS").toString());

			if (inBag.existsBagKey("REPORT_DATE") && !inBag.get("REPORT_DATE").toString().equals(""))
				query.setParameter("reportDateS", inBag.get("REPORT_DATE").toString());

			List reportLogList = query.list();

			if (reportLogList.size() == 0)
				return outBag;

			String[] reportLogObjidList = new String[reportLogList.size()];
			for (int i = 0; i < reportLogList.size(); i++)
				reportLogObjidList[i] = ((ReportLog) reportLogList.get(i)).getObjid();

			Query reportRequestQuery = session
					.createQuery(
							"select postDatedReportRequest.reportLogOid, postDatedReportRequest.runDate from PostDatedReportRequest postDatedReportRequest where postDatedReportRequest.reportLogOid in (:reportLogOidList)");

			reportRequestQuery.setParameterList("reportLogOidList", reportLogObjidList);

			List<Object[]> reportRequestList = reportRequestQuery.list();
			HashMap<String, String> reportRunTimeMap = new HashMap<>();
			Object[] obj;
			for (int i = 0; i < reportRequestList.size(); i++) {
				obj = reportRequestList.get(i);
				reportRunTimeMap.put(String.valueOf(obj[0]), MKKDateTimeUtil.formatAsDateTimeDot((Date) obj[1]));
			}

			for (int i = 0; i < reportLogList.size(); i++) {
				ReportLog repLog = (ReportLog) reportLogList.get(i);

				Iterator itRepLogDetails = repLog.getReportLogDetails().iterator();

				if (!itRepLogDetails.hasNext()) {
					outBag.put("ZIP_TABLE", index, "MBR_ID", senderMember);
					outBag.put("ZIP_TABLE", index, "USER_CODE", sender);
					outBag.put("ZIP_TABLE", index, "REPORT_CLASS", repLog.getReportDefinition().getReportName());
					outBag.put("ZIP_TABLE", index, "ISLEM_DURUM", getTextofStatue(repLog.getReportStatus().toString()));
					outBag.put("ZIP_TABLE", index, "CREATION_DATE", MKKDateTimeUtil.formatAsDateTimeDot(repLog.getRepStartDate()));
					outBag.put("ZIP_TABLE", index, "OBJID", "");
					outBag.put("ZIP_TABLE", index, "DOSYA_ADI", "");
					outBag.put("ZIP_TABLE", index, "DOSYA_YOLU", "");
					outBag.put("ZIP_TABLE", index, "REPORT_LOG_OID", repLog.getObjid());
					outBag.put("ZIP_TABLE", index, "RUN_DATE", reportRunTimeMap.get(repLog.getObjid()));

					index++;
				}

				while (itRepLogDetails.hasNext()) {
					ReportLogDetail repLogDetail = (ReportLogDetail) itRepLogDetails.next();
					outBag.put("ZIP_TABLE", index, "MBR_ID", senderMember);
					outBag.put("ZIP_TABLE", index, "USER_CODE", sender);
					outBag.put("ZIP_TABLE", index, "OBJID", repLogDetail.getObjid());
					outBag.put("ZIP_TABLE", index, "DOSYA_ADI", repLogDetail.getReportFileName());
					outBag.put("ZIP_TABLE", index, "DOSYA_YOLU", repLogDetail.getReportFilePath());
					outBag.put("ZIP_TABLE", index, "REPORT_CLASS", repLog.getReportDefinition().getReportName());
					outBag.put("ZIP_TABLE", index, "ISLEM_DURUM", getTextofStatue(repLogDetail.getStatus().toString()));
					outBag.put("ZIP_TABLE", index, "CREATION_DATE",
							MKKDateTimeUtil.formatAsDateTimeDot(repLogDetail.getReportLog().getRepStartDate()));
					outBag.put("ZIP_TABLE", index, "REPORT_LOG_OID", repLog.getObjid());
					outBag.put("ZIP_TABLE", index, "RUN_DATE", reportRunTimeMap.get(repLog.getObjid()));

					index++;
				}
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DOWNLOAD_ZIP_REPORT)
 public static CSBag call_DOWNLOAD_ZIP_FILES(CSBag inBag) throws CSException {
		CSBag outBag = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			ReportLog repLog = session.get(ReportLog.class, inBag.get("REPORT_LOG_OID").toString());
			MbrUser user = session.get(MbrUser.class, repLog.getUserOid());

			if (!StringUtils.equals(CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(), user.getMbrUsercode())) {
				ExceptionHandler.throwCSException("Farklı kullanıcı tarafından sorgulanan raporları indirme yetkiniz yoktur.");
			}

			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(repLog.getReportDefinition().getReportName());
			Class<?> clazz = Class.forName(reportInfo.getReportDefinition().getReportClass());
			ReportIntf report = (ReportIntf) clazz.newInstance();
			outBag = report.getdownloadZipFiles(inBag);

		}
		catch (Exception e) {
			if (e.getCause() != null) {
				KSPException kspEx = new KSPException(e.getCause());
				if (StringUtils.equals(ErrorConstants.X017_errorCode, kspEx.getCode())) {
					MkkLogger.log(MkkLevel.WARN, null, kspEx);
					ExceptionHandler.throwCSException("İndirilmek istenen dosyanın boyutu limit aşımındadır.");
				}
			}
			else {
				MkkLogger.log(MkkLevel.WARN, null, e);
				ExceptionHandler.throwCSException("Rapor Dosya İndirme esnasında hata oluştu.");
			}
		}

		return outBag;
	}

	public static String getTextofStatue(String durum) {
		String text = "";
		if (durum.equals(KSPConstants.DURUM_ZIP_KUYRUKTA))
			text = KSPConstants.METIN_ZIP_KUYRUKTA;
		else if (durum.equals(KSPConstants.DURUM_ZIP_CALISIYOR))
			text = KSPConstants.METIN_ZIP_CALISIYOR;
		else if (durum.equals(KSPConstants.DURUM_ZIP_TAMAMLANDI))
			text = KSPConstants.METIN_ZIP_TAMAMLANDI;
		else if (durum.equals(KSPConstants.DURUM_ZIP_BOS))
			text = KSPConstants.METIN_ZIP_BOS;
		else if (durum.equals(KSPConstants.DURUM_ZIP_HATALI))
			text = KSPConstants.METIN_ZIP_HATALI;
		else if (durum.equals(KSPConstants.DURUM_ZIP_SILINDI))
			text = KSPConstants.METIN_ZIP_SILINDI;
		else if (durum.equals(KSPConstants.DURUM_ZIP_ILERI))
			text = KSPConstants.METIN_ZIP_ILERI;

		return text;
	}

	/**
	 * Rapor sınıflarını ReportClassCeche'den alarak listelenmiş olarak döner. MKK_COMMON_LIST_REPORT_CLASSES
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_REPORT_CLASSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_REPORT_CLASSES)
 public static CSBag listRepClass(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();

		try {
			Object[] arr = CacheHelper.getCacheAllByCacheName(ReportDefinition.class);
			ReportInfo reportInfo = null;
			for (int i = 0; i < arr.length; i++) {
				reportInfo = (ReportInfo) arr[i];
				outbag.put("LIST", i, 0, reportInfo.getReportDefinition().getReportName());
				outbag.put("LIST", i, 1, reportInfo.getReportDefinition().getReportName());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Rapor Sınıflarının alınmasında hata oluştu.");
		}
		return outbag;
	}
}
