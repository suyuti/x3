package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;
import java.sql.Clob;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "POSTDATED_REPORT_REQUESTS")
@Where(clause = "RECORD_STATUS='A'")
public class PostDatedReportRequest implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[POSTDATED_REPORT_REQUESTS] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@NotNull(message = "[POSTDATED_REPORT_REQUESTS] tablosundaki [RUN_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "RUN_DATE")
	private Date runDate;

	@NotNull(message = "[POSTDATED_REPORT_REQUESTS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[POSTDATED_REPORT_REQUESTS] tablosundaki [REQUEST_CONTENT] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_CONTENT")
	private Clob requestContent;

	@Column(name = "REPORT_LOG_OID")
	private String reportLogOid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public Date getRunDate() {
		return runDate;
	}

	public void setRunDate(Date runDate) {
		this.runDate = runDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Clob getRequestContent() {
		return requestContent;
	}

	public void setRequestContent(Clob requestContent) {
		this.requestContent = requestContent;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportDefinition getReportDefinition() {
		return reportDefinition;
	}

	public void setReportDefinition(tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition) {
		this.reportDefinition = reportDefinition;
	}

	public String getReportLogOid() {
		return reportLogOid;
	}

	public void setReportLogOid(String reportLogOid) {
		this.reportLogOid = reportLogOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PostDatedReportRequest))
			return false;
		PostDatedReportRequest castOther = (PostDatedReportRequest) other;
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