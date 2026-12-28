package tr.com.mkk.ksp.mevitas.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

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
@Table(name = "MEVITAS_REPORTS")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasReport implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "FILE_ID")
	private String fileId;

	/** nullable persistent field */
	@Column(name = "FILE_NAME")
	private String fileName;

	/** nullable persistent field */
	@Column(name = "FILE_LOCATION")
	private String fileLocation;

	/** nullable persistent field */
	@Column(name = "UPL_USERCODE_OID")
	private String uplUsercodeOid;

	/** nullable persistent field */
	@Column(name = "UPLOAD_TIME")
	private Date uploadTime;

	/** nullable persistent field */
	@Column(name = "APP_REF_USERCODE_OID")
	private String appRefUsercodeOid;

	/** nullable persistent field */
	@Column(name = "APP_REF_TIME")
	private Date appRefTime;

	/** persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "REQUEST_CHECK")
	private String requestCheck;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REQUEST_ID_OID")
	private MevitasReportRequest reportRequest;

	/** full constructor */
	public MevitasReport(String fileId, String fileName, String fileLocation, String uplUsercodeOid, Date uploadTime, String appRefUsercodeOid,
	        Date appRefTime, String opStat, String recordStatus, tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest reportRequest,
	        String requestCheck) {
		this.fileId = fileId;
		this.fileName = fileName;
		this.fileLocation = fileLocation;
		this.uplUsercodeOid = uplUsercodeOid;
		this.uploadTime = uploadTime;
		this.appRefUsercodeOid = appRefUsercodeOid;
		this.appRefTime = appRefTime;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.reportRequest = reportRequest;
		this.requestCheck = requestCheck;
	}

	/** default constructor */
	public MevitasReport() {
	}

	/** minimal constructor */
	public MevitasReport(String opStat, tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest reportRequest) {
		this.opStat = opStat;
		this.reportRequest = reportRequest;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFileId() {
		return this.fileId;
	}

	public void setFileId(String fileId) {
		this.fileId = fileId;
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

	public String getUplUsercodeOid() {
		return this.uplUsercodeOid;
	}

	public void setUplUsercodeOid(String uplUsercodeOid) {
		this.uplUsercodeOid = uplUsercodeOid;
	}

	public Date getUploadTime() {
		return this.uploadTime;
	}

	public void setUploadTime(Date uploadTime) {
		this.uploadTime = uploadTime;
	}

	public String getAppRefUsercodeOid() {
		return this.appRefUsercodeOid;
	}

	public void setAppRefUsercodeOid(String appRefUsercodeOid) {
		this.appRefUsercodeOid = appRefUsercodeOid;
	}

	public Date getAppRefTime() {
		return this.appRefTime;
	}

	public void setAppRefTime(Date appRefTime) {
		this.appRefTime = appRefTime;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRequestCheck() {
		return this.requestCheck;
	}

	public void setRequestCheck(String requestCheck) {
		this.requestCheck = requestCheck;
	}

	public tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest getReportRequest() {
		return this.reportRequest;
	}

	public void setReportRequest(tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest reportRequest) {
		this.reportRequest = reportRequest;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MevitasReport))
			return false;
		MevitasReport castOther = (MevitasReport) other;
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
