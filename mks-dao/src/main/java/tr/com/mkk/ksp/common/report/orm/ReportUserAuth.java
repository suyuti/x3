package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;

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

import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "REPORT_USER_AUTHS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportUserAuth implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USER_TYPE_OID")
	private MbrUserType mbrUserType;

	/** full constructor */
	public ReportUserAuth(String recordStatus, tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition,
	        tr.com.mkk.ksp.accesscontrol.orm.MbrUserType mbrUserType) {
		this.recordStatus = recordStatus;
		this.reportDefinition = reportDefinition;
		this.mbrUserType = mbrUserType;
	}

	/** default constructor */
	public ReportUserAuth() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public tr.com.mkk.ksp.accesscontrol.orm.MbrUserType getMbrUserType() {
		return this.mbrUserType;
	}

	public void setMbrUserType(tr.com.mkk.ksp.accesscontrol.orm.MbrUserType mbrUserType) {
		this.mbrUserType = mbrUserType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportUserAuth))
			return false;
		ReportUserAuth castOther = (ReportUserAuth) other;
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
