package tr.com.mkk.ksp.common.engine.orm;

import java.io.Serializable;
import java.util.Date;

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
@DynamicInsert
@DynamicUpdate
@Table(name = "ENGINE_STATUS")
@Where(clause = "RECORD_STATUS='A'")
public class EngineStatus implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "STATUS")
	private String status;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "ENGINE_DEF_OID")
	private String engineDefOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EngineStatus(String status, Date opDate, String engineDefOid, String recordStatus) {
		this.status = status;
		this.opDate = opDate;
		this.engineDefOid = engineDefOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EngineStatus() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objId) {
		this.objid = objId;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getEngineDefOid() {
		return this.engineDefOid;
	}

	public void setEngineDefOid(String engineDefOid) {
		this.engineDefOid = engineDefOid;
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
		if (!(other instanceof EngineStatus))
			return false;
		EngineStatus castOther = (EngineStatus) other;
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
