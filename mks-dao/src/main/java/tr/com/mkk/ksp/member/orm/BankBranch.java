package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "BANK_BRANCHES")
@Where(clause = "RECORD_STATUS='A'")
public class BankBranch implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[BANK_BRANCHES] tablosundaki [BRANCH_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_CODE")
	private String branchCode;

	/** persistent field */
	@NotNull(message = "[BANK_BRANCHES] tablosundaki [BRANCH_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_NAME")
	private String branchName;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@Column(name = "EMKT_CITY_CODE")
	private String emktCityCode;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BANK_CODE_OID")
	private Bank bank;

	/** full constructor */
	public BankBranch(String branchCode, String branchName, String recordStatus, String emktCityCode,
	        tr.com.mkk.ksp.member.orm.Bank bank) {
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.recordStatus = recordStatus;
		this.emktCityCode = emktCityCode;
		this.bank = bank;
	}

	/** default constructor */
	public BankBranch() {
	}

	/** minimal constructor */
	public BankBranch(String branchCode, String branchName, tr.com.mkk.ksp.member.orm.Bank bank) {
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.bank = bank;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBranchCode() {
		return this.branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return this.branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getEmktCityCode() {
		return this.emktCityCode;
	}

	public void setEmktCityCode(String emktCityCode) {
		this.emktCityCode = emktCityCode;
	}

	public tr.com.mkk.ksp.member.orm.Bank getBank() {
		return this.bank;
	}

	public void setBank(tr.com.mkk.ksp.member.orm.Bank bank) {
		this.bank = bank;
	}

	public String getBankObjid() {
		return this.bank.getObjid();
	}

	public void setBankObjid(String bankObjid) throws DaoException {
		Bank bank = (Bank) (HibernateUtil.getSession().get(Bank.class, bankObjid));
		setBank(bank);
	}

	public String getBankCode() {
		return this.bank.getBankCode();
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BankBranch))
			return false;
		BankBranch castOther = (BankBranch) other;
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
