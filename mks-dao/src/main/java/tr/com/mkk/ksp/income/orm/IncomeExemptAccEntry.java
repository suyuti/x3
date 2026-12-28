package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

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
@Table(name = "INCEXP_ACC_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptAccEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INCEXP_ACC_OID")
	private String incExemptAccOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INC_CODE_OID")
	private IncomeDef incomeDef;

	/** full constructor */
	public IncomeExemptAccEntry(String incExemptAccOid, String csdAccIdOid, String opStat, String entryMsgIdOid, String approveMsgIdOid,
	        String recordStatus, tr.com.mkk.ksp.income.orm.IncomeDef incomeDef) {
		this.incExemptAccOid = incExemptAccOid;
		this.csdAccIdOid = csdAccIdOid;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.recordStatus = recordStatus;
		this.incomeDef = incomeDef;
	}

	/** default constructor */
	public IncomeExemptAccEntry() {
	}

	/** minimal constructor */
	public IncomeExemptAccEntry(String csdAccIdOid, String entryMsgIdOid, String approveMsgIdOid,
	        tr.com.mkk.ksp.income.orm.IncomeDef incomeDef) {
		this.csdAccIdOid = csdAccIdOid;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.incomeDef = incomeDef;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncExemptAccOid() {
		return this.incExemptAccOid;
	}

	public void setIncExemptAccOid(String incExemptAccOid) {
		this.incExemptAccOid = incExemptAccOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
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
		if (!(other instanceof IncomeExemptAccEntry))
			return false;
		IncomeExemptAccEntry castOther = (IncomeExemptAccEntry) other;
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
