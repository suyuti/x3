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
@Table(name = "BATCH_RUNS")
@Where(clause = "RECORD_STATUS='A'")
public class BatchRun implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8945148414114991875L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "JOB_DESC")
	private String description;

	/** nullable persistent field */
	@Column(name = "RUN_DATE")
	private Date runDate;

	/** nullable persistent field */
	@Column(name = "END_DATE")
	private Date endDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "INSTANCE")
	private String instance;

	@Column(name = "PARAMETERS")
	private String parameters;

	@Column(name = "FLAG")
	private String flag;

	@Column(name = "TOTAL_COUNT")
	private int totalCount;

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BATCH_DEF_OID")
	private BatchDefs batchDef;

	/** full constructor */
	public BatchRun(String description, Date runDate, Date endDate, String recordStatus, String flag, tr.com.mkk.ksp.common.batch.orm.BatchDefs batchDef) {
		this.description = description;
		this.runDate = runDate;
		this.endDate = endDate;
		this.recordStatus = recordStatus;
		this.batchDef = batchDef;
		this.flag = flag;
	}

	/** default constructor */
	public BatchRun() {
	}

	/** minimal constructor */
	public BatchRun(String description, tr.com.mkk.ksp.common.batch.orm.BatchDefs batchDef) {
		this.description = description;
		this.batchDef = batchDef;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getInstance() {
		return this.instance;
	}

	public void setInstance(String instance) {
		this.instance = instance;
	}

	public Date getRunDate() {
		return this.runDate;
	}

	public void setRunDate(Date runDate) {
		this.runDate = runDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.batch.orm.BatchDefs getBatchDef() {
		return this.batchDef;
	}

	public void setBatchDef(tr.com.mkk.ksp.common.batch.orm.BatchDefs batchDef) {
		this.batchDef = batchDef;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BatchRun))
			return false;
		BatchRun castOther = (BatchRun) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getParameters() {
		return parameters;
	}

	public void setParameters(String parameters) {
		this.parameters = parameters;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

}
