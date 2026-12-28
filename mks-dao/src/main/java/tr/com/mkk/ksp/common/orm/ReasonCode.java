package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
@Table(name = "REASON_CODES")
@Where(clause = "RECORD_STATUS='A'")
public class ReasonCode implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REASON_CODES] tablosundaki [REASON_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "REASON_CODE")
	private String reasonCode;

	@NotNull(message = "[REASON_CODES] tablosundaki [REASON_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "REASON_DESC")
	private String reasonDesc;

	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ReasonCode(String reasonCode, String reasonDesc, String recordStatus) {
		this.reasonCode = reasonCode;
		this.reasonDesc = reasonDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ReasonCode() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReasonCode() {
		return this.reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}

	public String getReasonDesc() {
		return this.reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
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
		if (!(other instanceof ReasonCode))
			return false;
		ReasonCode castOther = (ReasonCode) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}
}
