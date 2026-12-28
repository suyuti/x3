package tr.com.mkk.ksp.income.orm;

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
@DynamicInsert
@DynamicUpdate
@Table(name = "INCEXP_SEC_TYPE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptSecTypeEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INC_DEF_OID")
	private String incomeDefOid;

	@Column(name = "SEC_TYPE_OID")
	private String secTypeOid;

	@Column(name = "INCEXP_SECTYPE_OID")
	private String incExpSecTypeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeExemptSecTypeEntry(String incomeDefOid, String secTypeOid, String isinMicOid, String incExpSecTypeOid) {
		this.incomeDefOid = incomeDefOid;
		this.secTypeOid = secTypeOid;
		this.isinMicOid = isinMicOid;
		this.incExpSecTypeOid = incExpSecTypeOid;
	}

	/** default constructor */
	public IncomeExemptSecTypeEntry() {
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIncomeDefOid() {
		return incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getSecTypeOid() {
		return secTypeOid;
	}

	public void setSecTypeOid(String secTypeOid) {
		this.secTypeOid = secTypeOid;
	}

	public String getIncExpSecTypeOid() {
		return incExpSecTypeOid;
	}

	public void setIncExpSecTypeOid(String incExpSecTypeOid) {
		this.incExpSecTypeOid = incExpSecTypeOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getApproveMsgIdOid() {
		return approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeExemptSecTypeEntry))
			return false;
		IncomeExemptSecTypeEntry castOther = (IncomeExemptSecTypeEntry) other;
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
