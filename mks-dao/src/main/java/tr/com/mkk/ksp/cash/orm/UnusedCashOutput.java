package tr.com.mkk.ksp.cash.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "UNUSED_CASH_OUTPUTS")
@Where(clause = "RECORD_STATUS='A'")
public class UnusedCashOutput implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "RCV_BANK_BRANCH_OID")
	private String rcvBankBranchOid;

	@Column(name = "RCV_ACCOUNT_NO")
	private String rcvAccountNo;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CORRBANK_ACC_OID")
	private CorrBankAccount corrBankAccount;

	/** full constructor */
	public UnusedCashOutput(String valorDate, String mbrIdOid, BigDecimal amount, String currCodeOid, String rcvBankBranchOid, String rcvAccountNo,
	        String description, String recordStatus,  tr.com.mkk.ksp.cash.orm.CorrBankAccount corrBankAccount) {
		this.valorDate = valorDate;
		this.mbrIdOid = mbrIdOid;
		this.amount = amount;
		this.currCodeOid = currCodeOid;
		this.rcvBankBranchOid = rcvBankBranchOid;
		this.rcvAccountNo = rcvAccountNo;
		this.description = description;
		this.recordStatus = recordStatus;

		this.corrBankAccount = corrBankAccount;
	}

	/** default constructor */
	public UnusedCashOutput() {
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

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public String getRcvBankBranchOid() {
		return this.rcvBankBranchOid;
	}

	public void setRcvBankBranchOid(String rcvBankBranchOid) {
		this.rcvBankBranchOid = rcvBankBranchOid;
	}

	public String getRcvAccountNo() {
		return this.rcvAccountNo;
	}

	public void setRcvAccountNo(String rcvAccountNo) {
		this.rcvAccountNo = rcvAccountNo;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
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
		if (!(other instanceof UnusedCashOutput))
			return false;
		UnusedCashOutput castOther = (UnusedCashOutput) other;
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
}
