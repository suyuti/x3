package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
@Table(name = "REPORT_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CRITERIAS")
	private Clob criterias;

	@NotNull(message = "[REPORT_LOGS] tablosundaki [REPORT_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_STATUS")
	private String reportStatus;

	@NotNull(message = "[REPORT_LOGS] tablosundaki [REPORT_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_TYPE")
	private String reportType;

	@Column(name = "REPORT_COUNT")
	private BigDecimal reportCount;

	@NotNull(message = "[REPORT_LOGS] tablosundaki [REP_START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "REP_START_DATE")
	private Date repStartDate;

	@Column(name = "REP_END_DATE")
	private Date repEndDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "QUEUE_DATE")
	private Date queueDate;

	@Column(name = "CLIENT_IP")
	private String clientIp;

	@NotNull(message = "[REPORT_LOGS] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String userOid;

	@Column(name = "ERROR_DESC")
	private String errorDesc;

	@Column(name = "REPORT_SQL")
	private Clob reportSql;

	@Column(name = "REQUEST_CONTENT")
	private Clob requestContent;

	@Column(name = "REPORT_RESULT")
	private Clob reportResult;

	@Column(name = "INSTANCE_NAME")
	private String instanceName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	@Column(name = "REASON")
	private String reason;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	@OneToMany(mappedBy = "reportLog", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<ReportLogDetail> reportLogDetails;

	/** full constructor */
	public ReportLog(Clob criterias, String reportStatus, String reportType, BigDecimal reportCount, Date repStartDate, Date repEndDate,
	        String mbrIdOid, Date queueDate, String userOid, String recordStatus,
	        tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition, Set ReportLogDetails, String errorDesc, String reason) {
		this.criterias = criterias;
		this.reportStatus = reportStatus;
		this.reportType = reportType;
		this.reportCount = reportCount;
		this.repStartDate = repStartDate;
		this.repEndDate = repEndDate;
		this.mbrIdOid = mbrIdOid;
		this.queueDate = queueDate;
		this.userOid = userOid;
		this.recordStatus = recordStatus;
		this.reportDefinition = reportDefinition;
		this.reportLogDetails = ReportLogDetails;
		this.errorDesc = errorDesc;
		this.reason = reason;
	}

	/** default constructor */
	public ReportLog() {
	}

	/** minimal constructor */
	public ReportLog(String reportStatus, String reportType, String mbrIdOid, Set ReportLogDetails) {
		this.reportStatus = reportStatus;
		this.reportType = reportType;
		this.mbrIdOid = mbrIdOid;
		this.reportLogDetails = ReportLogDetails;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Clob getCriterias() {
		return this.criterias;
	}

	public void setCriterias(Clob criterias) {
		this.criterias = criterias;
	}

	public String getReportStatus() {
		return this.reportStatus;
	}

	public void setReportStatus(String reportStatus) {
		this.reportStatus = reportStatus;
	}

	public String getReportType() {
		return this.reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public BigDecimal getReportCount() {
		return this.reportCount;
	}

	public void setReportCount(BigDecimal reportCount) {
		this.reportCount = reportCount;
	}

	public Date getRepStartDate() {
		return this.repStartDate;
	}

	public void setRepStartDate(Date repStartDate) {
		this.repStartDate = repStartDate;
	}

	public Date getRepEndDate() {
		return this.repEndDate;
	}

	public void setRepEndDate(Date repEndDate) {
		this.repEndDate = repEndDate;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public Date getQueueDate() {
		return this.queueDate;
	}

	public void setQueueDate(Date queueDate) {
		this.queueDate = queueDate;
	}

	public String getUserOid() {
		return this.userOid;
	}

	public void setUserOid(String userOid) {
		this.userOid = userOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportDefinition getReportDefinition() {
		return this.reportDefinition;
	}

	public void setReportDefinition(tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition) {
		this.reportDefinition = reportDefinition;
	}

	public Set getReportLogDetails() {
		return this.reportLogDetails;
	}

	public void setReportLogDetails(Set ReportLogDetails) {
		this.reportLogDetails = ReportLogDetails;
	}

	public String getClientIp() {
		return clientIp;
	}

	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public Clob getReportSql() {
		return reportSql;
	}

	public void setReportSql(Clob reportSql) {
		this.reportSql = reportSql;
	}

	public Clob getRequestContent() {
		return requestContent;
	}

	public void setRequestContent(Clob requestContent) {
		this.requestContent = requestContent;
	}

	public String getInstanceName() {
		return instanceName;
	}

	public void setInstanceName(String instanceName) {
		this.instanceName = instanceName;
	}
	
	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Clob getReportResult() {
		return reportResult;
	}

	public void setReportResult(Clob reportResult) {
		this.reportResult = reportResult;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportLog))
			return false;
		ReportLog castOther = (ReportLog) other;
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