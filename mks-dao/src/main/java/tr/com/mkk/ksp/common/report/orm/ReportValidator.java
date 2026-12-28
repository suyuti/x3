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
@Table(name = "REPORT_VALIDATORS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportValidator implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REPORT_VALIDATORS] tablosundaki [CLASS_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "CLASS_NAME")
	private String className;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "CONTROL_FLAG")
	private Integer controlFlag;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	/** full constructor */
	public ReportValidator(String className, String description, Integer controlFlag, String recordStatus,
	        tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition) {
		this.className = className;
		this.description = description;
		this.controlFlag = controlFlag;
		this.recordStatus = recordStatus;
		this.reportDefinition = reportDefinition;
	}

	/** default constructor */
	public ReportValidator() {
	}

	/** minimal constructor */
	public ReportValidator(String className) {
		this.className = className;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getClassName() {
		return this.className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getControlFlag() {
		return this.controlFlag;
	}

	public void setControlFlag(Integer controlFlag) {
		this.controlFlag = controlFlag;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportValidator))
			return false;
		ReportValidator castOther = (ReportValidator) other;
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
