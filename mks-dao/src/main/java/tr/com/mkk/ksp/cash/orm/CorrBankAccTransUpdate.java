package tr.com.mkk.ksp.cash.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CORRBANK_ACC_TRANS_UPDATES")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankAccTransUpdate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchOid;

	@Column(name = "ACCOUNT_NO")
	private String accountNo;

	@Column(name = "RECEIVER_NAME")
	private String receiverName;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CORRBANK_ACC_TRANS_OID")
	private CorrBankAccTrans corrBankAccTrans;

	/** full constructor */
	public CorrBankAccTransUpdate(String valorDate, String bankBranchOid, String accountNo, String receiverName, String mbrIdOid, String recordStatus,
	         tr.com.mkk.ksp.cash.orm.CorrBankAccTrans corrBankAccTrans, String description) {
		this.valorDate = valorDate;
		this.bankBranchOid = bankBranchOid;
		this.accountNo = accountNo;
		this.receiverName = receiverName;
		this.mbrIdOid = mbrIdOid;
		this.recordStatus = recordStatus;

		this.corrBankAccTrans = corrBankAccTrans;
		this.description = description;
	}

	/** default constructor */
	public CorrBankAccTransUpdate() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getBankBranchOid() {
		return this.bankBranchOid;
	}

	public void setBankBranchOid(String bankBranchOid) {
		this.bankBranchOid = bankBranchOid;
	}

	public String getAccountNo() {
		return this.accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getReceiverName() {
		return this.receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.cash.orm.CorrBankAccTrans getCorrBankAccTrans() {
		return this.corrBankAccTrans;
	}

	public void setCorrBankAccTrans(tr.com.mkk.ksp.cash.orm.CorrBankAccTrans corrBankAccTrans) {
		this.corrBankAccTrans = corrBankAccTrans;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrBankAccTransUpdate))
			return false;
		CorrBankAccTransUpdate castOther = (CorrBankAccTransUpdate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}
}
