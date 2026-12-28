package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "INCEXP_INV")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptInv implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCEXP_INV] tablosundaki [INC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_CODE_OID")
	private String incCodeOid;

	@NotNull(message = "[INCEXP_INV] tablosundaki [REGISTRY_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "CANCEL_DATE")
	private Date cancelDate;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "DELETE_MSG_ID_OID")
	private String deleteMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeExemptInv(String incCodeOid, String registryNoOid, Date entryDate, Date cancelDate, String entryMsgIdOid, String deleteMsgIdOid,
	        String recordStatus) {
		this.incCodeOid = incCodeOid;
		this.registryNoOid = registryNoOid;
		this.entryDate = entryDate;
		this.cancelDate = cancelDate;
		this.entryMsgIdOid = entryMsgIdOid;
		this.deleteMsgIdOid = deleteMsgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeExemptInv() {
	}

	/** minimal constructor */
	public IncomeExemptInv(String incCodeOid, String registryNoOid) {
		this.incCodeOid = incCodeOid;
		this.registryNoOid = registryNoOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncCodeOid() {
		return this.incCodeOid;
	}

	public void setIncCodeOid(String incCodeOid) {
		this.incCodeOid = incCodeOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getCancelDate() {
		return this.cancelDate;
	}

	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getDeleteMsgIdOid() {
		return this.deleteMsgIdOid;
	}

	public void setDeleteMsgIdOid(String deleteMsgIdOid) {
		this.deleteMsgIdOid = deleteMsgIdOid;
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
		if (!(other instanceof IncomeExemptInv))
			return false;
		IncomeExemptInv castOther = (IncomeExemptInv) other;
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
