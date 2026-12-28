package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "REPORT_LOG_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportLogDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REPORT_LOG_DETAILS] tablosundaki [REPORT_FILE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_FILE_NAME")
	private String reportFileName;

	@NotNull(message = "[REPORT_LOG_DETAILS] tablosundaki [REPORT_FILE_PATH] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_FILE_PATH")
	private String reportFilePath;

	@NotNull(message = "[REPORT_LOG_DETAILS] tablosundaki [STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS")
	private String status;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_LOG_OID")
	private ReportLog reportLog;

	/** full constructor */
	public ReportLogDetail(String reportFileName, String reportFilePath, String status, String recordStatus,
	        tr.com.mkk.ksp.common.report.orm.ReportLog reportLog) {
		this.reportFileName = reportFileName;
		this.reportFilePath = reportFilePath;
		this.status = status;
		this.recordStatus = recordStatus;
		this.reportLog = reportLog;
	}

	/** default constructor */
	public ReportLogDetail() {
	}

	/** minimal constructor */
	public ReportLogDetail(String reportFileName, String reportFilePath, String status, tr.com.mkk.ksp.common.report.orm.ReportLog reportLog) {
		this.reportFileName = reportFileName;
		this.reportFilePath = reportFilePath;
		this.status = status;
		this.reportLog = reportLog;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReportFileName() {
		return this.reportFileName;
	}

	public void setReportFileName(String reportFileName) {
		this.reportFileName = reportFileName;
	}

	public String getReportFilePath() {
		return this.reportFilePath;
	}

	public void setReportFilePath(String reportFilePath) {
		this.reportFilePath = reportFilePath;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportLog getReportLog() {
		return this.reportLog;
	}

	public void setReportLog(tr.com.mkk.ksp.common.report.orm.ReportLog reportLog) {
		this.reportLog = reportLog;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportLogDetail))
			return false;
		ReportLogDetail castOther = (ReportLogDetail) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

}
