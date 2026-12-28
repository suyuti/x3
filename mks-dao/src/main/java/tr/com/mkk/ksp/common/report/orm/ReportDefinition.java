package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;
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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "REPORT_DEFINITIONS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ReportDefinitionCache", storageCacheClass = "tr.com.mkk.dao.cache.model.ReportInfo")
public class ReportDefinition implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REPORT_DEFINITIONS] tablosundaki [REPORT_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_NAME")
	@MksIndexedField
	@MksDisplayField(header = "Rapor Adı")
	private String reportName;

	@NotNull(message = "[REPORT_DEFINITIONS] tablosundaki [REPORT_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_DESC")
	@MksDisplayField(header = "Rapor Açıklaması")
	private String reportDesc;

	@NotNull(message = "[REPORT_DEFINITIONS] tablosundaki [REPORT_CLASS] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_CLASS")
	@MksDisplayField(header = "Rapor Sınıfı")
	private String reportClass;

	@NotNull(message = "[REPORT_DEFINITIONS] tablosundaki [FILE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "DATA_SOURCE")
	@MksDisplayField(header = "Datasource")
	private String dataSource;

	@Column(name = "ZIP_DATA_SOURCE")
	private String zipDataSource;

	@Column(name = "FILE_EXT")
	private String fileExt;

	@Column(name = "ZIP_FILE_EXT")
	private String zipFileExt;

	@Column(name = "MAX_ZIP_ROWS")
	private int maxZipRows;

	@Column(name = "MAX_SCREEN_ROWS")
	private int maxScreenRows;

	@Column(name = "REP_EXP_DURATION")
	private BigDecimal repExpectedDuration;

	@Column(name = "ZIP_EXP_DURATION")
	private BigDecimal zipExpectedDuration;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SQL_HINT")
	private String sqlHint;

	@Column(name = "REPORT_TYPE")
	private String reportType;

	@Column(name = "FTP_PARAM_OID")
	private String ftpParam;

	@Column(name = "SERVICE_NAME")
	private String customService;

	@Column(name = "DATA_SOURCE_SERVICE")
	private String dataSourceService;

	@Column(name = "CAN_POSTDATE")
	private BigDecimal canPostDate;

	@Column(name = "REPORT_FOOTER")
	private String reportFooter;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_TYPE_OID")
	private MsgType reportMsgTypeCode;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction reportMsgFunction;

	@OneToMany(mappedBy = "reportDefinition", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	@OrderBy("orderIndex")
	private Set<ReportField> reportFields;

	@OneToMany(mappedBy = "reportDefinition", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<ReportValidator> reportValidators;

	@Transient
	private String dsxmlStr;

	@Column(name = "MAX_ZIP_QUERY_SIZE")
	private Integer maxZipQuerySize;

	/** default constructor */
	public ReportDefinition() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReportName() {
		return this.reportName;
	}

	public void setReportName(String reportName) {
		this.reportName = reportName;
	}

	public String getReportDesc() {
		return this.reportDesc;
	}

	public void setReportDesc(String reportDesc) {
		this.reportDesc = reportDesc;
	}

	public String getReportClass() {
		return this.reportClass;
	}

	public void setReportClass(String reportClass) {
		this.reportClass = reportClass;
	}

	public String getFileName() {
		return this.fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileExt() {
		return this.fileExt;
	}

	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}

	public String getDataSource() {
		return this.dataSource;
	}

	public void setFileExt(String fileExt) {
		this.fileExt = fileExt;
	}

	public String getZipFileExt() {
		return this.zipFileExt;
	}

	public void setZipFileExt(String zipFileExt) {
		this.zipFileExt = zipFileExt;
	}

	public int getMaxZipRows() {
		return this.maxZipRows;
	}

	public void setMaxZipRows(int maxZipRows) {
		this.maxZipRows = maxZipRows;
	}

	public int getMaxScreenRows() {
		return this.maxScreenRows;
	}

	public void setMaxScreenRows(int maxScreenRows) {
		this.maxScreenRows = maxScreenRows;
	}

	public BigDecimal getRepExpectedDuration() {
		return this.repExpectedDuration;
	}

	public void setRepExpectedDuration(BigDecimal repExpectedDuration) {
		this.repExpectedDuration = repExpectedDuration;
	}

	public BigDecimal getZipExpectedDuration() {
		return this.zipExpectedDuration;
	}

	public void setZipExpectedDuration(BigDecimal zipExpectedDuration) {
		this.zipExpectedDuration = zipExpectedDuration;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public MsgType getReportMsgTypeCode() {
		return this.reportMsgTypeCode;
	}

	public void setReportMsgTypeCode(MsgType reportMsgTypeCode) {
		this.reportMsgTypeCode = reportMsgTypeCode;
	}

	public Set<ReportField> getReportFields() {
		return this.reportFields;
	}

	public void setReportFields(Set<ReportField> reportFields) {
		this.reportFields = reportFields;
	}

	public Set<ReportValidator> getReportValidators() {
		return this.reportValidators;
	}

	public void setReportValidators(Set<ReportValidator> reportValidators) {
		this.reportValidators = reportValidators;
	}

	public String getSqlHint() {
		return sqlHint;
	}

	public void setSqlHint(String sqlHint) {
		this.sqlHint = sqlHint;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public String getFtpParam() {
		return ftpParam;
	}

	public void setFtpParam(String ftpParam) {
		this.ftpParam = ftpParam;
	}

	public String getCustomService() {
		return customService;
	}

	public void setCustomService(String customService) {
		this.customService = customService;
	}

	public String getDataSourceService() {
		return dataSourceService;
	}

	public void setDataSourceService(String dataSourceService) {
		this.dataSourceService = dataSourceService;
	}

	public MsgFunction getReportMsgFunction() {
		return reportMsgFunction;
	}

	public void setReportMsgFunction(MsgFunction reportMsgFunction) {
		this.reportMsgFunction = reportMsgFunction;
	}

	public BigDecimal getCanPostDate() {
		return (canPostDate == null ? BigDecimal.ZERO : canPostDate);
	}

	public boolean canPostDate() {
		return (canPostDate != null && canPostDate.equals(BigDecimal.ONE));
	}

	public void setCanPostDate(BigDecimal canPostDate) {
		this.canPostDate = canPostDate;
	}

	public String getDsxmlStr() {
		return dsxmlStr;
	}

	public void setDsxmlStr(String dsxmlStr) {
		this.dsxmlStr = dsxmlStr;
	}

	public void setZipDataSource(String zipDataSource) {
		this.zipDataSource = zipDataSource;
	}

	public String getZipDataSource() {
		return zipDataSource;
	}

	public String getReportFooter() {
		return reportFooter;
	}

	public void setReportFooter(String reportFooter) {
		this.reportFooter = reportFooter;
	}

	public Integer getMaxZipQuerySize() {
		return maxZipQuerySize;
	}

	public void setMaxZipQuerySize(Integer maxZipQuerySize) {
		this.maxZipQuerySize = maxZipQuerySize;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportDefinition))
			return false;
		ReportDefinition castOther = (ReportDefinition) other;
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