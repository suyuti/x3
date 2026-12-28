/**
 * 
 */
package tr.com.mkk.ksp.mevitas.orm;

import java.math.BigDecimal;
import java.sql.Clob;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author mcopur
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEVITAS_VERA_REPORTS")
@Where(clause = "RECORD_STATUS='A'")
public class MevitasVeraReport {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** identifier field */
	@Column(name = "REQUEST_ID_OID")
	private String requestIdOid;

	/** identifier field */
	@Column(name = "REQUEST_ID")
	private BigDecimal requestId;

	/** nullable persistent field */
	@Column(name = "REPORT_ID")
	private BigDecimal reportId;

	/** nullable persistent field */
	@Column(name = "REPORT_NAME")
	private String reportName;

	/** nullable persistent field */
	@Column(name = "CRITERIAS")
	private Clob criterias;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "REPORT_DATE")
	private String reportDate;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRequestIdOid() {
		return requestIdOid;
	}

	public void setRequestIdOid(String requestIdOid) {
		this.requestIdOid = requestIdOid;
	}

	public BigDecimal getRequestId() {
		return requestId;
	}

	public void setRequestId(BigDecimal bigDecimal) {
		this.requestId = bigDecimal;
	}

	public BigDecimal getReportId() {
		return reportId;
	}

	public void setReportId(BigDecimal reportId) {
		this.reportId = reportId;
	}

	public String getReportName() {
		return reportName;
	}

	public void setReportName(String reportName) {
		this.reportName = reportName;
	}

	public Clob getCriterias() {
		return criterias;
	}

	public void setCriterias(Clob clob) {
		this.criterias = clob;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getReportDate() {
		return reportDate;
	}

	public void setReportDate(String reportDate) {
		this.reportDate = reportDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
