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
@Table(name = "BATCH_DEFINITION_RELS")
@Where(clause = "RECORD_STATUS='A'")
public class BatchDefinitionRel implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** identifier field */
	@Column(name = "BATCH_DEF_OID")
	private String batchDefOid;

	/** persistent field */
	@Column(name = "NEXT_BATCH_DEF_OID")
	private String nextBatchDefOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public BatchDefinitionRel() {
	}

	public String getObjid() {
		return this.objid;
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

	public String getNextBatchDefOid() {
		return nextBatchDefOid;
	}

	public void setNextBatchDefOid(String nextBatchDefOid) {
		this.nextBatchDefOid = nextBatchDefOid;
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
		if (!(other instanceof BatchDefinitionRel))
			return false;
		BatchDefinitionRel castOther = (BatchDefinitionRel) other;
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
