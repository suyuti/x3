/*
 * Created on 15.Kas.2006
 *
 */
package tr.com.mkk.dao.cache.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;

/**
 * @author okayan
 *
 */
public class ReportInfo implements Serializable {

	private static final long serialVersionUID = 1L;
	private String reportName;
	private ReportDefinition reportDefinition;
	private ArrayList<ReportField> reportFields;
	private ArrayList<ReportValidator> reportValidators;

	public ReportInfo(ReportDefinition reportDefinition) {
		reportName = reportDefinition.getReportName();
		this.reportDefinition = reportDefinition;
		formReportFields();
		formValidators();
	}

	private void formValidators() {
		this.reportValidators = new ArrayList<>();
		if (reportDefinition.getReportValidators() != null) {
			Iterator<ReportValidator> validators = reportDefinition.getReportValidators().iterator();
			while (validators.hasNext())
				reportValidators.add(validators.next());
		}
	}

	private void formReportFields() {
		reportFields = new ArrayList<>();
		if (reportDefinition.getReportFields() != null) {
			Iterator<ReportField> fields = reportDefinition.getReportFields().iterator();
			while (fields.hasNext())
				reportFields.add(fields.next());
		}
	}

	public ReportDefinition getReportDefinition() {
		return reportDefinition;
	}

	public ArrayList<ReportField> getReportFields() {
		return reportFields;
	}

	public ArrayList<ReportValidator> getReportValidators() {
		return reportValidators;
	}

	public String getReportName() {
		return reportName;
	}

	public void setReportName(String reportName) {
		this.reportName = reportName;
	}
}
