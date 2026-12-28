package tr.com.mkk.ksp.common.batch.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "BATCH_CONTROL_STATEMENTS")
@Where(clause = "RECORD_STATUS='A'")
public class BatchControlStatement implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BATCH_DEF_OID")
	private String batchDefOid;

	@Column(name = "SERVICE_NAME")
	private String mksService;

	@Column(name = "QUERY_DEF_OID")
	private String queryDefOid;

	@Column(name = "QUERY_GROUP_DEF_OID")
	private String queryGroupDefOid;

	@Column(name = "STATE")
	private String state;

	@Column(name = "CONDITION_TYPE")
	private String conditionType;

	@Column(name = "GROUP_EXEC_TYPE")
	private String groupExecType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public BatchControlStatement(String batchDefOid, String mksService, String queryDefOid, String state, String conditionType, String recordStatus) {
		this.batchDefOid = batchDefOid;
		this.mksService = mksService;
		this.queryDefOid = queryDefOid;
		this.state = state;
		this.conditionType = conditionType;
		this.recordStatus = recordStatus;
	}

	public BatchControlStatement() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBatchDefOid() {
		return batchDefOid;
	}

	public void setBatchDefOid(String batchDefOid) {
		this.batchDefOid = batchDefOid;
	}

	public String getMksService() {
		return mksService;
	}

	public void setMksService(String mksService) {
		this.mksService = mksService;
	}

	public String getQueryDefOid() {
		return queryDefOid;
	}

	public void setQueryDefOid(String queryDefOid) {
		this.queryDefOid = queryDefOid;
	}

	public String getQueryGroupDefOid() {
		return queryGroupDefOid;
	}

	public void setQueryGroupDefOid(String queryGroupDefOid) {
		this.queryGroupDefOid = queryGroupDefOid;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getConditionType() {
		return conditionType;
	}

	public void setConditionType(String conditionType) {
		this.conditionType = conditionType;
	}

	public String getGroupExecType() {
		return groupExecType == null ? "" : groupExecType;
	}

	public void setGroupExecType(String groupExecType) {
		this.groupExecType = groupExecType;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BatchControlStatement))
			return false;
		BatchControlStatement castOther = (BatchControlStatement) other;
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
