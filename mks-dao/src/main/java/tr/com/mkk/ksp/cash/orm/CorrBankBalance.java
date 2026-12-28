package tr.com.mkk.ksp.cash.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "CORRBANK_ACC_BALANCES")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "BALANCE")
	private BigDecimal balance;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CORRBANK_ACC_OID")
	private CorrBankAccount corrBankAccount;

	/** full constructor */
	public CorrBankBalance(String mbrIdOid, BigDecimal balance, String recordStatus, 
	        tr.com.mkk.ksp.cash.orm.CorrBankAccount corrBankAccount, String currCodeOid) {
		this.mbrIdOid = mbrIdOid;
		this.balance = balance;
		this.recordStatus = recordStatus;

		this.corrBankAccount = corrBankAccount;
		this.currCodeOid = currCodeOid;
	}

	/** default constructor */
	public CorrBankBalance() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.cash.orm.CorrBankAccount getCorrBankAccount() {
		return this.corrBankAccount;
	}

	public void setCorrBankAccount(tr.com.mkk.ksp.cash.orm.CorrBankAccount corrBankAccount) {
		this.corrBankAccount = corrBankAccount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrBankBalance))
			return false;
		CorrBankBalance castOther = (CorrBankBalance) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}
}
