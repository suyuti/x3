package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportLog;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ReportLogQueryAU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_REPORT_NAME_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_REPORT_NAME_LIST)
	public static CSBag getReportNameList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			Object[] reportDefinitions = CacheHelper.getCacheAllByCacheName(ReportDefinition.class);
			ReportInfo reportInfo = null;
			for (int i = 0; i < reportDefinitions.length; i++) {
				reportInfo = (ReportInfo) reportDefinitions[i];
				outBag.put("LIST", i, 0, reportInfo.getReportDefinition().getReportName());
				outBag.put("LIST", i, 1, reportInfo.getReportDefinition().getReportName() + " - " + reportInfo.getReportDefinition().getReportDesc());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Rapor sınıflarının alınmasında hata oluştu.");
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_CURRENT_DATETIME, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_CURRENT_DATETIME)
	public static CSBag getCurrentDateTime(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			outBag.put("CURRENT_DATETIME", MKKDateTimeUtil.formatAsDateWithHourMinute());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Zaman bilgisi alınırken hata alınmıştır");
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_REPORT_LOG_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_REPORT_LOG_LIST)
	public static CSBag getReportLogList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String reportName = inBag.get("REPORT_NAME").toString();
			String reportType = inBag.get("REPORT_TYPE").toString();
			String reportStatus = inBag.get("REPORT_STATUS").toString();
			String startTime = inBag.get("START_TIME").toString();
			String endTime = inBag.get("END_TIME").toString();
			
			if(StringUtils.isBlank(startTime) || StringUtils.isBlank(endTime) )
				ExceptionHandler.throwCSException("Tarih ve Saat aralığı bilgisi zorunludur");
			
			Date startDateTime = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(startTime);
			Date endDateTime = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(endTime);
			
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDateTime), new MKKDateTime(endDateTime)))
				ExceptionHandler.throwCSException("Bitiş zamanı, başlangıç zamanından küçük olamaz");
			
			if (MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(startDateTime), new MKKDateTime(endDateTime)) > 1)
				ExceptionHandler.throwCSException("Tarih aralığı 1 günden fazla olamaz.");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select reportLog, mbrUser, mbr.mbrId ");
			queryBuilder.append("  from ReportLog reportLog, MbrUser mbrUser, Member mbr");
			queryBuilder.append(" where mbrUser.objid = reportLog.userOid ");
			queryBuilder.append("   and mbr.objid = reportLog.mbrIdOid ");
			queryBuilder.append("   and trunc(reportLog.repStartDate) between trunc(:startTime) and trunc(:endTime) ");
			queryBuilder.append("   and reportLog.repStartDate between :startTime and :endTime ");

			if (StringUtils.isNotBlank(reportName))
				queryBuilder.append(" and reportLog.reportDefinition.reportName = :reportName ");

			if (StringUtils.isNotBlank(reportStatus))
				queryBuilder.append(" and reportLog.reportStatus = :reportStatus ");

			if (StringUtils.isNotBlank(reportType))
				queryBuilder.append(" and reportLog.reportType = :reportType ");

			queryBuilder.append("order by reportLog.repStartDate");

			Session session = HibernateUtil.getSession();

			Query logQuery = session.createQuery(queryBuilder.toString());
			logQuery.setDate("startTime", startDateTime);
			logQuery.setDate("endTime", endDateTime);

			if (StringUtils.isNotBlank(reportName))
				logQuery.setParameter("reportName", reportName);

			if (StringUtils.isNotBlank(reportStatus))
				logQuery.setParameter("reportStatus", reportStatus);

			if (StringUtils.isNotBlank(reportType))
				logQuery.setParameter("reportType", reportType);

			List<Object[]> resultList = logQuery.list();
			
			int index = 0;
			ReportLog reportLog;
			MbrUser mbrUser;
			String mbrID;
			for (Object[] resultInfo : resultList) {
				reportLog = (ReportLog) resultInfo[0];
				mbrUser = (MbrUser) resultInfo[1];
				mbrID = (String) resultInfo[2];
				outBag.put("LOG_LIST", index, "REPORT_NAME", reportLog.getReportDefinition().getReportName() + " - " + reportLog.getReportDefinition().getReportDesc());
				outBag.put("LOG_LIST", index, "REPORT_STATUS", reportLog.getReportStatus());
				outBag.put("LOG_LIST", index, "REPORT_TYPE", KSPConstants.EKRAN_RAPOR.equals(reportLog.getReportType()) ? "Ekran" : "Zip");
				outBag.put("LOG_LIST", index, "START_TIME", MKKDateTimeUtil.formatAsDateTimeDot(reportLog.getRepStartDate()));
				outBag.put("LOG_LIST", index, "END_TIME", MKKDateTimeUtil.formatAsDateTimeDot(reportLog.getRepEndDate()));
				outBag.put("LOG_LIST", index, "MEMBER_ID", mbrID);
				outBag.put("LOG_LIST", index, "USER_CODE", mbrUser.getMbrUsercode());
				outBag.put("LOG_LIST", index, "USER_NAME", mbrUser.getFirstName() + " " + mbrUser.getLastName());
				outBag.put("LOG_LIST", index, "INSTANCE_NAME", reportLog.getInstanceName());
				outBag.put("LOG_LIST", index, "RESULT_COUNT", reportLog.getReportCount() != null ? String.valueOf(reportLog.getReportCount()) : "");

				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
