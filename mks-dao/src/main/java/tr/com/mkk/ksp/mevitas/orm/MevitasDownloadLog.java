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
@Table(name = "MEVITAS_DOWNLOAD_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasDownloadLog implements Serializable {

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
	@NotNull(message = "[MEVITAS_DOWNLOAD_LOGS] tablosundaki [DWL_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DWL_USERCODE_OID")
	private String dwlUsercodeOid;

	/** nullable persistent field */
	@Column(name = "DWL_START_TIME")
	private Date dwlStartTime;

	/** nullable persistent field */
	@Column(name = "DWL_FINISH_TIME")
	private Date dwlFinishTime;

	/** nullable persistent field */
	@Column(name = "DWL_IP")
	private String dwlIp;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FILE_ID_OID")
	private MevitasReport mevReport;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UNSOLICITED_FILES_OID")
	private MevitasUnsolicitedReportFile unsolicitedFile;

	/** full constructor */
	public MevitasDownloadLog(String dwlUsercodeOid, Date dwlStartTime, Date dwlFinishTime, String dwlIp, String recordStatus,
	        tr.com.mkk.ksp.mevitas.orm.MevitasReport mevReport,
	        tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile unsolicitedFile) {
		this.dwlUsercodeOid = dwlUsercodeOid;
		this.dwlStartTime = dwlStartTime;
		this.dwlFinishTime = dwlFinishTime;
		this.dwlIp = dwlIp;
		this.recordStatus = recordStatus;
		this.mevReport = mevReport;
		this.unsolicitedFile = unsolicitedFile;
	}

	/** default constructor */
	public MevitasDownloadLog() {
	}

	/** minimal constructor */
	public MevitasDownloadLog(tr.com.mkk.ksp.mevitas.orm.MevitasReport mevReport) {
		this.mevReport = mevReport;
	}

	public MevitasDownloadLog(tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile unsolicitedFile) {
		this.unsolicitedFile = unsolicitedFile;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDwlUsercodeOid() {
		return this.dwlUsercodeOid;
	}

	public void setDwlUsercodeOid(String dwlUsercodeOid) {
		this.dwlUsercodeOid = dwlUsercodeOid;
	}

	public Date getDwlStartTime() {
		return this.dwlStartTime;
	}

	public void setDwlStartTime(Date dwlStartTime) {
		this.dwlStartTime = dwlStartTime;
	}

	public Date getDwlFinishTime() {
		return this.dwlFinishTime;
	}

	public void setDwlFinishTime(Date dwlFinishTime) {
		this.dwlFinishTime = dwlFinishTime;
	}

	public String getDwlIp() {
		return this.dwlIp;
	}

	public void setDwlIp(String dwlIp) {
		this.dwlIp = dwlIp;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.mevitas.orm.MevitasReport getMevReport() {
		return this.mevReport;
	}

	public void setMevReport(tr.com.mkk.ksp.mevitas.orm.MevitasReport mevReport) {
		this.mevReport = mevReport;
	}

	public tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile getUnsolicitedFile() {
		return this.unsolicitedFile;
	}

	public void setUnsolicitedFile(tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile unsolicitedFile) {
		this.unsolicitedFile = unsolicitedFile;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MevitasDownloadLog))
			return false;
		MevitasDownloadLog castOther = (MevitasDownloadLog) other;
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
