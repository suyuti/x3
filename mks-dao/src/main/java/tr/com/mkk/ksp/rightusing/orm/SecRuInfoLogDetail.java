package tr.com.mkk.ksp.rightusing.orm;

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
@Table(name = "SEC_RU_INFO_DTL_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class SecRuInfoLogDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "ENTITY_NAME")
	private String entityName;

	@Column(name = "UPDATED_ROW_OID")
	private String updatedRowOid;

	@Column(name = "UPDATED_FIELD")
	private String updatedField;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "RU_REFNO")
	private String ruRefNo;

	@Column(name = "LOG_DATE")
	private Date logDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecRuInfoLogDetail(String msgIdOid, String entityName, String updatedRowOid, String updatedField, String oldValue, String newValue,
	        String ruRefNo, String recordStatus) {
		this.msgIdOid = msgIdOid;
		this.entityName = entityName;
		this.updatedRowOid = updatedRowOid;
		this.updatedField = updatedField;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.ruRefNo = ruRefNo;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SecRuInfoLogDetail() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getEntityName() {
		return this.entityName;
	}

	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}

	public String getUpdatedRowOid() {
		return this.updatedRowOid;
	}

	public void setUpdatedRowOid(String updatedRowOid) {
		this.updatedRowOid = updatedRowOid;
	}

	public String getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(String updatedField) {
		this.updatedField = updatedField;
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

	public String getRuRefNo() {
		return this.ruRefNo;
	}

	public void setRuRefNo(String ruRefNo) {
		this.ruRefNo = ruRefNo;
	}

	public Date getLogDate() {
		return logDate;
	}

	public void setLogDate(Date logDate) {
		this.logDate = logDate;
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
		if (!(other instanceof SecRuInfoLogDetail))
			return false;
		SecRuInfoLogDetail castOther = (SecRuInfoLogDetail) other;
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
