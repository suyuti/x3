package tr.com.mkk.ksp.mevitas.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEVITAS_REPORT_REQUESTS")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasReportRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEVITAS_REPORT_REQUESTS] tablosundaki [REQUEST_ID] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_ID")
	private BigDecimal requestId;

	/** persistent field */
	@Column(name = "REQUEST_TITLE")
	private String requestTitle;

	/** persistent field */
	@Column(name = "REQUEST_CONTENT")
	private String requestContent;

	/** persistent field */
	@NotNull(message = "[MEVITAS_REPORT_REQUESTS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String sdrMbrIdOid;

	/** nullable persistent field */
	@Column(name = "SDR_USERCODE_OID")
	private String sdrUsercodeOid;

	/** nullable persistent field */
	@Column(name = "ACC_USERCODE_OID")
	private String appUsercodeOid;

	/** nullable persistent field */
	@Column(name = "MKK_USERCODE_OID")
	private String mkkUsercodeOid;

	/** nullable persistent field */
	@Column(name = "REQ_SENT_TIME")
	private Date reqSentTime;

	/** nullable persistent field */
	@Column(name = "REQ_CLOSE_DATE")
	private Date reqCloseDate;

	/** nullable persistent field */
	@Column(name = "REQ_APPROVAL_TIME")
	private Date reqApprovalTime;

	/** nullable persistent field */
	@Column(name = "REQ_RECEPTION_TIME")
	private Date reqReceptionTime;

	/** persistent field */
	@NotNull(message = "[MEVITAS_REPORT_REQUESTS] tablosundaki [REQUEST_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_STAT")
	private String requestStat;

	/** nullable persistent field */
	@Column(name = "REPORT_PERIOD")
	private String reportPeriod;

	/** nullable persistent field */
	@Column(name = "PRIORITY")
	private String priority;

	/** nullable persistent field */
	@Column(name = "ACIKLAMA")
	private String aciklama;

	/** nullable persistent field */
	@Column(name = "CLOSE_REQUEST_DEF")
	private String closeRequestDefinition;

	/** nullable persistent field */
	@Column(name = "FILE_NAME")
	private String fileName;

	/** nullable persistent field */
	@Column(name = "FILE_LOCATION")
	private String fileLocation;
	
	@Column(name = "COMM_EXMPT")
	private String commExmpt;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.SELECT)
	@JoinColumn(name = "FOLDER_ID_OID")
	private MemberFolder memberFolder;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.SELECT)
	@JoinColumn(name = "REPORT_ID_OID")
	private PeriodicalReport periodicReport;

	/** persistent field */
	@Column(name = "REQUEST_TYPE")
	private String requestType;

	/** full constructor */
	public MevitasReportRequest(BigDecimal requestId, String requestTitle, String requestContent, String sdrMbrIdOid, String sdrUsercodeOid,
	        String appUsercodeOid, String mkkUsercodeOid, Date reqSentTime, Date reqCloseDate, Date reqApprovalTime, Date reqReceptionTime,
	        String requestStat, String requestType, String reportPeriod, String priority, String aciklama, String recordStatus,
	        tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder,
	        tr.com.mkk.ksp.mevitas.orm.PeriodicalReport periodicReport, String closeRequestDefinition, String commExmpt) {
		this.requestId = requestId;
		this.requestTitle = requestTitle;
		this.requestContent = requestContent;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.sdrUsercodeOid = sdrUsercodeOid;
		this.appUsercodeOid = appUsercodeOid;
		this.mkkUsercodeOid = mkkUsercodeOid;
		this.reqSentTime = reqSentTime;
		this.reqCloseDate = reqCloseDate;
		this.reqApprovalTime = reqApprovalTime;
		this.reqReceptionTime = reqReceptionTime;
		this.requestStat = requestStat;
		this.reportPeriod = reportPeriod;
		this.priority = priority;
		this.aciklama = aciklama;
		this.recordStatus = recordStatus;
		this.memberFolder = memberFolder;
		this.periodicReport = periodicReport;
		this.requestType = requestType;
		this.closeRequestDefinition = closeRequestDefinition;
		this.commExmpt = commExmpt;
	}

	/** default constructor */
	public MevitasReportRequest() {
	}

	/** minimal constructor */
	public MevitasReportRequest(BigDecimal requestId, String requestTitle, String requestType, String requestContent, String sdrMbrIdOid,
	        String requestStat, tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder,
	        tr.com.mkk.ksp.mevitas.orm.PeriodicalReport periodicReport) {
		this.requestId = requestId;
		this.requestTitle = requestTitle;
		this.requestContent = requestContent;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.requestStat = requestStat;
		this.memberFolder = memberFolder;
		this.periodicReport = periodicReport;
		this.requestType = requestType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getRequestId() {
		return this.requestId;
	}

	public void setRequestId(BigDecimal requestId) {
		this.requestId = requestId;
	}

	public String getRequestTitle() {
		return this.requestTitle;
	}

	public void setRequestTitle(String requestTitle) {
		this.requestTitle = requestTitle;
	}

	public String getRequestContent() {
		return this.requestContent;
	}

	public void setRequestContent(String requestContent) {
		this.requestContent = requestContent;
	}

	public String getSdrUsercodeOid() {
		return this.sdrUsercodeOid;
	}

	public void setSdrUsercodeOid(String sdrUsercodeOid) {
		this.sdrUsercodeOid = sdrUsercodeOid;
	}

	public String getAppUsercodeOid() {
		return this.appUsercodeOid;
	}

	public void setAppUsercodeOid(String appUsercodeOid) {
		this.appUsercodeOid = appUsercodeOid;
	}

	public Date getReqSentTime() {
		return this.reqSentTime;
	}

	public void setReqSentTime(Date reqSentTime) {
		this.reqSentTime = reqSentTime;
	}

	public Date getReqCloseDate() {
		return this.reqCloseDate;
	}

	public void setReqCloseDate(Date reqCloseDate) {
		this.reqCloseDate = reqCloseDate;
	}

	public Date getReqApprovalTime() {
		return this.reqApprovalTime;
	}

	public void setReqApprovalTime(Date reqApprovalTime) {
		this.reqApprovalTime = reqApprovalTime;
	}

	public Date getReqReceptionTime() {
		return this.reqReceptionTime;
	}

	public void setReqReceptionTime(Date reqReceptionTime) {
		this.reqReceptionTime = reqReceptionTime;
	}

	public String getRequestStat() {
		return this.requestStat;
	}

	public void setRequestStat(String requestStat) {
		this.requestStat = requestStat;
	}

	public String getReportPeriod() {
		return this.reportPeriod;
	}

	public void setReportPeriod(String reportPeriod) {
		this.reportPeriod = reportPeriod;
	}

	public String getPriority() {
		return this.priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRequestType() {
		return this.requestType;
	}

	public String getCloseRequestDefinition() {
		return this.closeRequestDefinition;
	}

	public void setCloseRequestDefinition(String closeRequestDefinition) {
		this.closeRequestDefinition = closeRequestDefinition;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public tr.com.mkk.ksp.mevitas.orm.MemberFolder getMemberFolder() {
		return this.memberFolder;
	}

	public void setMemberFolder(tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder) {
		this.memberFolder = memberFolder;
	}

	public tr.com.mkk.ksp.mevitas.orm.PeriodicalReport getPeriodicReport() {
		return this.periodicReport;
	}

	public void setPeriodicReport(tr.com.mkk.ksp.mevitas.orm.PeriodicalReport periodicReport) {
		this.periodicReport = periodicReport;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public String getSdrMbrIdOid() {
		return sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getMkkUsercodeOid() {
		return mkkUsercodeOid;
	}

	public void setMkkUsercodeOid(String mkkUsercodeOid) {
		this.mkkUsercodeOid = mkkUsercodeOid;
	}

	public String getFileName() {
		return this.fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileLocation() {
		return this.fileLocation;
	}

	public void setFileLocation(String fileLocation) {
		this.fileLocation = fileLocation;
	}
	
	public String getCommExmpt() {
		return this.commExmpt;
	}

	public void setCommExmpt(String commExmpt) {
		this.commExmpt = commExmpt;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MevitasReportRequest))
			return false;
		MevitasReportRequest castOther = (MevitasReportRequest) other;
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
