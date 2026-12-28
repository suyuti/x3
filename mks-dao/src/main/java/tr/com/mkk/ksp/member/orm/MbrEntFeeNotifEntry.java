package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_ENT_FEE_NOTIF_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrEntFeeNotifEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_ENT_FEE_NOTIF_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[MBR_ENT_FEE_NOTIF_ENTRIES] tablosundaki [MEMBERSHIP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MEMBERSHIP_TYPE")
	private String membershipType;

	@Column(name = "PAID_CAPITAL")
	private BigDecimal paidCapital;

	@Column(name = "MEMBERSHIP_FEE")
	private BigDecimal membershipFee;

	@NotNull(message = "[MBR_ENT_FEE_NOTIF_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[MBR_ENT_FEE_NOTIF_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENT_MBR_USERCODE_OID")
	private String entMbrUsercodeOid;

	@Column(name = "ENTRANCE_DATE")
	private Date entranceDate;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_MBR_USERCODE_OID")
	private String appMbrUsercodeOid;

	@Column(name = "MBR_ENT_FEE_NOTIF_OID")
	private String mbrEntFeeNotifOid;

	@Column(name = "APPROVAL_DATE")
	private Date approvalDate;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "MBR_ISSUE_CLASS")
	private String mbrIssueClass;

	/** full constructor */
	public MbrEntFeeNotifEntry(String mbrIdOid, String membershipType, BigDecimal paidCapital, BigDecimal membershipFee, String opStat, String opType,
	        String entMbrUsercodeOid, Date entranceDate, String entryMsgIdOid, String appMbrUsercodeOid, Date approvalDate, String approveMsgIdOid,
	        String mbrEntFeeNotifOid, String mbrIssueClass) {
		this.mbrIdOid = mbrIdOid;
		this.membershipType = membershipType;
		this.paidCapital = paidCapital;
		this.membershipFee = membershipFee;
		this.opStat = opStat;
		this.opType = opType;
		this.entMbrUsercodeOid = entMbrUsercodeOid;
		this.entranceDate = entranceDate;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMbrUsercodeOid = appMbrUsercodeOid;
		this.approvalDate = approvalDate;
		this.approveMsgIdOid = approveMsgIdOid;
		this.mbrEntFeeNotifOid = mbrEntFeeNotifOid;
		this.mbrIssueClass = mbrIssueClass;
	}

	/** default constructor */
	public MbrEntFeeNotifEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMembershipType() {
		return membershipType;
	}

	public void setMembershipType(String membershipType) {
		this.membershipType = membershipType;
	}

	public BigDecimal getPaidCapital() {
		return paidCapital;
	}

	public void setPaidCapital(BigDecimal paidCapital) {
		this.paidCapital = paidCapital;
	}

	public BigDecimal getMembershipFee() {
		return membershipFee;
	}

	public void setMembershipFee(BigDecimal membershipFee) {
		this.membershipFee = membershipFee;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getEntMbrUsercodeOid() {
		return entMbrUsercodeOid;
	}

	public void setEntMbrUsercodeOid(String entMbrUsercodeOid) {
		this.entMbrUsercodeOid = entMbrUsercodeOid;
	}

	public String getMbrEntFeeNotifOid() {
		return mbrEntFeeNotifOid;
	}

	public void setMbrEntFeeNotifOid(String mbrEntFeeNotifOid) {
		this.mbrEntFeeNotifOid = mbrEntFeeNotifOid;
	}

	public Date getEntranceDate() {
		return entranceDate;
	}

	public void setEntranceDate(Date entranceDate) {
		this.entranceDate = entranceDate;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppMbrUsercodeOid() {
		return appMbrUsercodeOid;
	}

	public void setAppMbrUsercodeOid(String appMbrUsercodeOid) {
		this.appMbrUsercodeOid = appMbrUsercodeOid;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getApproveMsgIdOid() {
		return approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public String getMbrIssueClass() {
		return mbrIssueClass;
	}

	public void setMbrIssueClass(String mbrIssueClass) {
		this.mbrIssueClass = mbrIssueClass;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrEntFeeNotifEntry))
			return false;
		MbrEntFeeNotifEntry castOther = (MbrEntFeeNotifEntry) other;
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
