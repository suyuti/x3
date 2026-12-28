package tr.com.mkk.ksp.common.batch.orm;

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
@Table(name = "BATCH_RUNS_DETAIL")
@Where(clause = "RECORD_STATUS='A'")
public class BatchRunDetail implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7150817259393674527L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "RUN_DETAIL")
	private String runDetail;

	/** nullable persistent field */
	@Column(name = "RUN_DATE")
	private Date runDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "STATUS")
	private String status;

	@Column(name = "INSTANCE")
	private String instance;

	@Column(name = "JMS_MSG_ID")
	private String jmsMsgId;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BATCH_RUN_OID")
	private BatchRun batchRun;

	/** full constructor */
	public BatchRunDetail(String runDetail, Date runDate, String recordStatus, tr.com.mkk.ksp.common.batch.orm.BatchRun batchRun) {
		this.runDetail = runDetail;
		this.runDate = runDate;
		this.recordStatus = recordStatus;
		this.batchRun = batchRun;
	}

	/** default constructor */
	public BatchRunDetail() {
	}

	/** minimal constructor */
	public BatchRunDetail(String runDetail, tr.com.mkk.ksp.common.batch.orm.BatchRun batchRun) {
		this.runDetail = runDetail;
		this.batchRun = batchRun;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstance() {
		return this.instance;
	}

	public void setInstance(String instance) {
		this.instance = instance;
	}

	public String getJmsMsgId() {
		return jmsMsgId;
	}

	public void setJmsMsgId(String jmsMsgId) {
		this.jmsMsgId = jmsMsgId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRunDetail() {
		return runDetail;
	}

	public void setRunDetail(String runDetail) {
		this.runDetail = runDetail;
	}

	public Date getRunDate() {
		return this.runDate;
	}

	public void setRunDate(Date runDate) {
		this.runDate = runDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.batch.orm.BatchRun getBatchRun() {
		return this.batchRun;
	}

	public void setBatchRun(tr.com.mkk.ksp.common.batch.orm.BatchRun batchRun) {
		this.batchRun = batchRun;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BatchRunDetail))
			return false;
		BatchRunDetail castOther = (BatchRunDetail) other;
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
