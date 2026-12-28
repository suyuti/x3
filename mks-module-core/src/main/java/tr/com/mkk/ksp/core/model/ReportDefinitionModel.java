package tr.com.mkk.ksp.core.model;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class ReportDefinitionModel {

	public ReportInfo findByReportName(String reportName) {
		return CacheHelper.findByField(ReportDefinition.class, ReportInfo.class, "reportName", reportName);
	}
}