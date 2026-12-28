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
@Table(name = "REPORT_DEF_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportDefLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@NotNull(message = "[REPORT_DEF_LOGS] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@NotNull(message = "[REPORT_DEF_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_FIELD_OID")
	private ReportField reportField;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_VALIDATOR_OID")
	private ReportValidator reportValidator;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATED_FIELD_OID")
	private ReportLogFieldMapping updatedField;

	/** full constructor */
	public ReportDefLog(String oldValue, String newValue, String mbrUserCodeOid, String msgIdOid, String recordStatus,
	        tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition,
	        tr.com.mkk.ksp.common.report.orm.ReportField reportField, tr.com.mkk.ksp.common.report.orm.ReportValidator reportValidator,
	        tr.com.mkk.ksp.common.report.orm.ReportLogFieldMapping updatedField) {
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
		this.reportDefinition = reportDefinition;
		this.reportField = reportField;
		this.reportValidator = reportValidator;
		this.updatedField = updatedField;
	}

	/** default constructor */
	public ReportDefLog() {
	}

	/** minimal constructor */
	public ReportDefLog(String mbrUserCodeOid, String msgIdOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getMbrUserCodeOid() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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

	public tr.com.mkk.ksp.common.report.orm.ReportField getReportField() {
		return this.reportField;
	}

	public void setReportField(tr.com.mkk.ksp.common.report.orm.ReportField reportField) {
		this.reportField = reportField;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportValidator getReportValidator() {
		return this.reportValidator;
	}

	public void setReportValidator(tr.com.mkk.ksp.common.report.orm.ReportValidator reportValidator) {
		this.reportValidator = reportValidator;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportLogFieldMapping getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(tr.com.mkk.ksp.common.report.orm.ReportLogFieldMapping updatedField) {
		this.updatedField = updatedField;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportDefLog))
			return false;
		ReportDefLog castOther = (ReportDefLog) other;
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
