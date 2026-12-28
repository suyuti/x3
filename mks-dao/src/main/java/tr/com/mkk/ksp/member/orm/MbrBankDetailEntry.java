package tr.com.mkk.ksp.member.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_BANK_DETAIL_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrBankDetailEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "BANK_ACC_NO")
	private String bankAccNo;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ENTRY_OID")
	private MemberEntry memberEntry;

	/** nullable persistent field */
	@ManyToOne(optional = true)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EFT_CODE_OID")
	private Bank eftCodeOid;

	/** nullable persistent field */
	@ManyToOne(optional = true)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_CODE_OID")
	private BankBranch branchCodeOid;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_BANK_DETAIL_OID")
	private MbrBankDetails updatingMbrBankDetail;

	/** full constructor */
	public MbrBankDetailEntry(String bankAccNo, String opType, String recordStatus, tr.com.mkk.ksp.member.orm.MemberEntry memberEntry,
	        tr.com.mkk.ksp.member.orm.Bank eftCodeOid, tr.com.mkk.ksp.member.orm.BankBranch branchCodeOid,
	        tr.com.mkk.ksp.member.orm.MbrBankDetails updatingMbrBankDetail) {
		this.bankAccNo = bankAccNo;
		this.opType = opType;
		this.recordStatus = recordStatus;
		this.memberEntry = memberEntry;
		this.eftCodeOid = eftCodeOid;
		this.branchCodeOid = branchCodeOid;
		this.updatingMbrBankDetail = updatingMbrBankDetail;
	}

	/** default constructor */
	public MbrBankDetailEntry() {
	}

	/** minimal constructor */
	public MbrBankDetailEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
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

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.MemberEntry getMemberEntry() {
		return this.memberEntry;
	}

	public void setMemberEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public tr.com.mkk.ksp.member.orm.Bank getEftCodeOid() {
		return this.eftCodeOid;
	}

	public void setEftCodeOid(tr.com.mkk.ksp.member.orm.Bank eftCodeOid) {
		this.eftCodeOid = eftCodeOid;
	}

	public tr.com.mkk.ksp.member.orm.BankBranch getBranchCodeOid() {
		return this.branchCodeOid;
	}

	public void setBranchCodeOid(tr.com.mkk.ksp.member.orm.BankBranch branchCodeOid) {
		this.branchCodeOid = branchCodeOid;
	}

	public tr.com.mkk.ksp.member.orm.MbrBankDetails getUpdatingMbrBankDetail() {
		return this.updatingMbrBankDetail;
	}

	public void setUpdatingMbrBankDetail(tr.com.mkk.ksp.member.orm.MbrBankDetails updatingMbrBankDetail) {
		this.updatingMbrBankDetail = updatingMbrBankDetail;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrBankDetailEntry))
			return false;
		MbrBankDetailEntry castOther = (MbrBankDetailEntry) other;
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
