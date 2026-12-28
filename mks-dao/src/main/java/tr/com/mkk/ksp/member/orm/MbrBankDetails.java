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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_BANK_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrBankDetails implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MBR_BANK_DETAILS] tablosundaki [BANK_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "BANK_ACC_NO")
	private String bankAccNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EFT_CODE_OID")
	private Bank eftBank;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_CODE_OID")
	private BankBranch branch;

	/** full constructor */
	public MbrBankDetails(String bankAccNo, String recordStatus,   
	        tr.com.mkk.ksp.member.orm.Member member, tr.com.mkk.ksp.member.orm.Bank eftBank,
	        tr.com.mkk.ksp.member.orm.BankBranch branch) {
		this.bankAccNo = bankAccNo;
		this.recordStatus = recordStatus;
		this.member = member;
		this.eftBank = eftBank;
		this.branch = branch;
	}

	/** default constructor */
	public MbrBankDetails() {
	}

	/** minimal constructor */
	public MbrBankDetails(String bankAccNo, tr.com.mkk.ksp.member.orm.Member member,
	        tr.com.mkk.ksp.member.orm.Bank eftBank, tr.com.mkk.ksp.member.orm.BankBranch branch) {
		this.bankAccNo = bankAccNo;
		this.member = member;
		this.eftBank = eftBank;
		this.branch = branch;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBankAccNo() {
		return this.bankAccNo;
	}

	public void setBankAccNo(String bankAccNo) {
		this.bankAccNo = bankAccNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public tr.com.mkk.ksp.member.orm.Bank getEftBank() {
		return this.eftBank;
	}

	public void setEftBank(tr.com.mkk.ksp.member.orm.Bank eftBank) {
		this.eftBank = eftBank;
	}

	public tr.com.mkk.ksp.member.orm.BankBranch getBranch() {
		return this.branch;
	}

	public void setBranch(tr.com.mkk.ksp.member.orm.BankBranch branch) {
		this.branch = branch;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrBankDetails))
			return false;
		MbrBankDetails castOther = (MbrBankDetails) other;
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
