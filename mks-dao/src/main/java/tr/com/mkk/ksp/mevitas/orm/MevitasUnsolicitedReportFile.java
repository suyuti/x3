package tr.com.mkk.ksp.mevitas.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEVITAS_UNSOLICITED_REP_FILES")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasUnsolicitedReportFile implements Serializable {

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
	@NotNull(message = "[MEVITAS_UNSOLICITED_REP_FILES] tablosundaki [FILE_ID] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_ID")
	private String fileId;

	/** nullable persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REP_FILES] tablosundaki [FILE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NAME")
	private String fileName;

	/** nullable persistent field */
	@Column(name = "FILE_LOCATION")
	private String fileLocation;

	/** persistent field */
	@NotNull(message = "[MEVITAS_UNSOLICITED_REP_FILES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UNSOLICITED_REPORTS_OID")
	private MevitasUnsolicitedReport unsolicitedReport;

	/** full constructor */
	public MevitasUnsolicitedReportFile(String fileId, String fileName, String fileLocation, String opStat, String recordStatus,
	        tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport unsolicitedReport) {
		this.fileId = fileId;
		this.fileName = fileName;
		this.fileLocation = fileLocation;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.unsolicitedReport = unsolicitedReport;
	}

	/** default constructor */
	public MevitasUnsolicitedReportFile() {
	}

	/** minimal constructor */
	public MevitasUnsolicitedReportFile(String opStat, tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport unsolicitedReport) {
		this.opStat = opStat;
		this.unsolicitedReport = unsolicitedReport;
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

	public tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport getUnsolicitedReport() {
		return this.unsolicitedReport;
	}

	public void setUnsolicitedReport(tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport unsolicitedReport) {
		this.unsolicitedReport = unsolicitedReport;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MevitasUnsolicitedReportFile))
			return false;
		MevitasUnsolicitedReportFile castOther = (MevitasUnsolicitedReportFile) other;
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
