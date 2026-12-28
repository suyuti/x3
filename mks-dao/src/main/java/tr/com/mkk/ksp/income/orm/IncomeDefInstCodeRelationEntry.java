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
@Table(name = "INC_INSTCODE_RELATION_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeDefInstCodeRelationEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INC_CODE_OID")
	private String incomeDefOid;

	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@Column(name = "SEND_RCV")
	private String sendRcv;

	@Column(name = "MBR_INOUT_SEP")
	private String mbrInOutSep;

	@Column(name = "CUST_SUBACC_SEP")
	private String custSubAccSep;

	@Column(name = "INC_INSTCODE_RELATION_OID")
	private String incInstcodeRelationOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeDefInstCodeRelationEntry(String incomeDefOid, String instCodeOid, String sendRcv, String mbrInOutSep, String custSubAccSep) {
		this.incomeDefOid = incomeDefOid;
		this.instCodeOid = instCodeOid;
		this.sendRcv = sendRcv;
		this.mbrInOutSep = mbrInOutSep;
		this.custSubAccSep = custSubAccSep;
	}

	/** default constructor */
	public IncomeDefInstCodeRelationEntry() {
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCustSubAccSep() {
		return custSubAccSep;
	}

	public void setCustSubAccSep(String custSubAccSep) {
		this.custSubAccSep = custSubAccSep;
	}

	public String getIncomeDefOid() {
		return incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String getMbrInOutSep() {
		return mbrInOutSep;
	}

	public void setMbrInOutSep(String mbrInOutSep) {
		this.mbrInOutSep = mbrInOutSep;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSendRcv() {
		return sendRcv;
	}

	public void setSendRcv(String sendRcv) {
		this.sendRcv = sendRcv;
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

	public String getIncInstcodeRelationOid() {
		return incInstcodeRelationOid;
	}

	public void setIncInstcodeRelationOid(String incInstcodeRelationOid) {
		this.incInstcodeRelationOid = incInstcodeRelationOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeDefInstCodeRelationEntry))
			return false;
		IncomeDefInstCodeRelationEntry castOther = (IncomeDefInstCodeRelationEntry) other;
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
