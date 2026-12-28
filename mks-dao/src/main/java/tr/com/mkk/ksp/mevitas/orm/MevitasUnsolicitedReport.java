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
@Table(name = "MEVITAS_UNSOLICITED_REPORTS")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasUnsolicitedReport implements Serializable {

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
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [REPORT_ID] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_ID")
	private String reportId;

	/** nullable persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [REPORT_TITLE] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_TITLE")
	private String reportTitle;

	/** nullable persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [ENTRANCE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_DATE")
	private Date entranceDate;

	/** nullable persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [ENT_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENT_USERCODE_OID")
	private String entUsercodeOid;

	/** nullable persistent field */
	@Column(name = "APP_USERCODE_OID")
	private String approvalUsercodeOid;

	/** nullable persistent field */
	@Column(name = "APPROVAL_DATE")
	private Date approvalDate;

	/** persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REPORTS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FOLDER_ID_OID")
	private MemberFolder folder;

	/** full constructor */
	public MevitasUnsolicitedReport(String reportId, String reportTitle, String mbrIdOid, String entUsercodeOid, String approvalUsercodeOid,
	        Date entranceDate, Date approvalDate, String opStat, String recordStatus, tr.com.mkk.ksp.mevitas.orm.MemberFolder folder) {
		this.reportId = reportId;
		this.reportTitle = reportTitle;
		this.mbrIdOid = mbrIdOid;
		this.entUsercodeOid = entUsercodeOid;
		this.approvalUsercodeOid = approvalUsercodeOid;
		this.entranceDate = entranceDate;
		this.approvalDate = approvalDate;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.folder = folder;
	}

	/** default constructor */
	public MevitasUnsolicitedReport() {
	}

	/** minimal constructor */
	public MevitasUnsolicitedReport(String opStat, tr.com.mkk.ksp.mevitas.orm.MemberFolder folder) {
		this.opStat = opStat;
		this.folder = folder;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReportId() {
		return this.reportId;
	}

	public void setReportId(String reportId) {
		this.reportId = reportId;
	}

	public String getReportTitle() {
		return this.reportTitle;
	}

	public void setReportTitle(String reportTitle) {
		this.reportTitle = reportTitle;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getEntUsercodeOid() {
		return this.entUsercodeOid;
	}

	public void setEntUsercodeOid(String entUsercodeOid) {
		this.entUsercodeOid = entUsercodeOid;
	}

	public Date getEntranceDate() {
		return this.entranceDate;
	}

	public void setEntranceDate(Date entranceDate) {
		this.entranceDate = entranceDate;
	}

	public String getApprovalUsercodeOid() {
		return this.approvalUsercodeOid;
	}

	public void setApprovalUsercodeOid(String approvalUsercodeOid) {
		this.approvalUsercodeOid = approvalUsercodeOid;
	}

	public Date getApprovalDate() {
		return this.approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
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

	public tr.com.mkk.ksp.mevitas.orm.MemberFolder getFolder() {
		return this.folder;
	}

	public void setFolder(tr.com.mkk.ksp.mevitas.orm.MemberFolder folder) {
		this.folder = folder;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MevitasUnsolicitedReport))
			return false;
		MevitasUnsolicitedReport castOther = (MevitasUnsolicitedReport) other;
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
