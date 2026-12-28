package tr.com.mkk.ksp.cash.orm;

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
@Table(name = "CORRBANK_ACCOUNTS")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankAccount implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchCodeOid;

	@Column(name = "ACCOUNT_NO")
	private String accountNo;

	@Column(name = "OP_STAT")
	private String status;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CORRBANK_ACC_TYPE_OID")
	private CorrBankAccType corrBankAccType;

	/**
	 * @return Returns the currCodeOid.
	 */
	public String getCurrCodeOid() {
		return currCodeOid;
	}

	/**
	 * @param currCodeOid The currCodeOid to set.
	 */
	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	/** full constructor */
	public CorrBankAccount(String bankBranchCodeOid, String accountNo, String status, String recordStatus, 
	        tr.com.mkk.ksp.cash.orm.CorrBankAccType corrBankAccType, String currCodeOid) {
		this.bankBranchCodeOid = bankBranchCodeOid;
		this.accountNo = accountNo;
		this.status = status;
		this.recordStatus = recordStatus;

		this.corrBankAccType = corrBankAccType;
		this.currCodeOid = currCodeOid;
	}

	/** default constructor */
	public CorrBankAccount() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBankBranchCodeOid() {
		return this.bankBranchCodeOid;
	}

	public void setBankBranchCodeOid(String bankBranchCodeOid) {
		this.bankBranchCodeOid = bankBranchCodeOid;
	}

	public String getAccountNo() {
		return this.accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.cash.orm.CorrBankAccType getCorrBankAccType() {
		return this.corrBankAccType;
	}

	public void setCorrBankAccType(tr.com.mkk.ksp.cash.orm.CorrBankAccType corrBankAccType) {
		this.corrBankAccType = corrBankAccType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrBankAccount))
			return false;
		CorrBankAccount castOther = (CorrBankAccount) other;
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
