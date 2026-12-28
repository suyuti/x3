package tr.com.mkk.ksp.mevitas.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PERIODICAL_REPORTS")
@Where(clause = "RECORD_STATUS='A'")
public class PeriodicalReport implements Serializable {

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
	@NotNull(message = "[PERIODICAL_REPORTS] tablosundaki [REPORT_ID] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_ID")
	private String reportId;

	/** persistent field */
	@NotNull(message = "[PERIODICAL_REPORTS] tablosundaki [REPORT_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_NAME")
	private String reportName;

	/** persistent field */
	@NotNull(message = "[PERIODICAL_REPORTS] tablosundaki [REPORT_PERIOD] kolonu zorunlu bir alandır.")
	@Column(name = "REPORT_PERIOD")
	private String reportPeriod;;

	/** persistent field */
	@Column(name = "MBR_CLASS_OID")
	private String mbrClassOid;

	/** persistent field */
	@Column(name = "MBR_CODE_OID")
	private String mbrCodeOid;

	/** persistent field */
	@Column(name = "MBR_TYPE_OID")
	private String mbrTypeOid;

	@Column(name = "FILE_EXT")
	private String fileExt;

	@Column(name = "DYNAMIC")
	private String dynamic;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PeriodicalReport(String reportId, String reportName, String mbrClassOid, String mbrTypeOid, String recordStatus, String reportPeriod,
	        String mbrCodeOid) {
		this.reportId = reportId;
		this.reportName = reportName;
		this.mbrClassOid = mbrClassOid;
		this.mbrTypeOid = mbrTypeOid;
		this.recordStatus = recordStatus;
		this.reportPeriod = reportPeriod;
		this.mbrCodeOid = mbrCodeOid;
	}

	/** default constructor */
	public PeriodicalReport() {
	}

	/** minimal constructor */
	public PeriodicalReport(String reportId, String reportName, String mbrClassOid) {
		this.reportId = reportId;
		this.reportName = reportName;
		this.mbrClassOid = mbrClassOid;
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

	public String getReportPeriod() {
		return this.reportPeriod;
	}

	public void setReportPeriod(String reportPeriod) {
		this.reportPeriod = reportPeriod;
	}

	public String getReportName() {
		return this.reportName;
	}

	public void setReportName(String reportName) {
		this.reportName = reportName;
	}

	public String getMbrClassOid() {
		return this.mbrClassOid;
	}

	public void setMbrClassOid(String mbrClassOid) {
		this.mbrClassOid = mbrClassOid;
	}

	public String getMbrCodeOid() {
		return this.mbrCodeOid;
	}

	public void setMbrCodeOid(String mbrCodeOid) {
		this.mbrCodeOid = mbrCodeOid;
	}

	public String getMbrTypeOid() {
		return this.mbrTypeOid;
	}

	public void setMbrTypeOid(String mbrTypeOid) {
		this.mbrTypeOid = mbrTypeOid;
	}

	public String getFileExt() {
		return fileExt;
	}

	public void setFileExt(String fileExt) {
		this.fileExt = fileExt;
	}

	public String getDynamic() {
		return dynamic;
	}

	public void setDynamic(String dynamic) {
		this.dynamic = dynamic;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PeriodicalReport))
			return false;
		PeriodicalReport castOther = (PeriodicalReport) other;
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
