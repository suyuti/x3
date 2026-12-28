package tr.com.mkk.ksp.income.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INCEXP_MBRS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptMemberEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INCEXP_MBRS_OID")
	private String incExemptMemberOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "CANCEL_DATE")
	private Date cancelDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INC_DEF_OID")
	private IncomeDef incomeDef;

	/** full constructor */
	public IncomeExemptMemberEntry(String incExemptMemberOid, String mbrIdOid, String opStat, String entryMsgIdOid, String approveMsgIdOid,
	        Date entryDate, Date cancelDate, String recordStatus, tr.com.mkk.ksp.income.orm.IncomeDef incomeDef) {
		this.incExemptMemberOid = incExemptMemberOid;
		this.mbrIdOid = mbrIdOid;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.entryDate = entryDate;
		this.cancelDate = cancelDate;
		this.recordStatus = recordStatus;
		this.incomeDef = incomeDef;
	}

	/** default constructor */
	public IncomeExemptMemberEntry() {
	}

	/** minimal constructor */
	public IncomeExemptMemberEntry(String mbrIdOid, tr.com.mkk.ksp.income.orm.IncomeDef incomeDef) {
		this.mbrIdOid = mbrIdOid;
		this.incomeDef = incomeDef;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncExemptMemberOid() {
		return this.incExemptMemberOid;
	}

	public void setIncExemptMemberOid(String incExemptMemberOid) {
		this.incExemptMemberOid = incExemptMemberOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return this.approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.income.orm.IncomeDef getIncomeDef() {
		return this.incomeDef;
	}

	public void setIncomeDef(tr.com.mkk.ksp.income.orm.IncomeDef incomeDef) {
		this.incomeDef = incomeDef;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeExemptMemberEntry))
			return false;
		IncomeExemptMemberEntry castOther = (IncomeExemptMemberEntry) other;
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
