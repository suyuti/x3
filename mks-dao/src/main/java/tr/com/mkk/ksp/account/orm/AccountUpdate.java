package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

import tr.com.mkk.ksp.common.orm.ReasonCode;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACCOUNTS_UPDATES")
@Where(clause = "RECORD_STATUS='A'")
public class AccountUpdate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[ACCOUNTS_UPDATES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OLD_ACC_BANNED_STAT")
	private String oldAccBannedStat;

	/** nullable persistent field */
	@Column(name = "NEW_ACC_BANNED_STAT")
	private String newAccBannedStat;

	/** nullable persistent field */
	@Column(name = "OLD_ACC_OP_STAT")
	private String oldAccOpStat;

	/** nullable persistent field */
	@Column(name = "NEW_ACC_OP_STAT")
	private String newAccOpStat;

	/** nullable persistent field */
	@Column(name = "OLD_VOB")
	private String oldVob;

	/** nullable persistent field */
	@Column(name = "NEW_VOB")
	private String newVob;

	/** nullable persistent field */
	@Column(name = "OLD_ALO_MKK_PASSWORD")
	private String oldAloMkkPassword;

	/** nullable persistent field */
	@Column(name = "NEW_ALO_MKK_PASSWORD")
	private String newAloMkkPassword;

	/** nullable persistent field */
	@Column(name = "OLD_IBAN")
	private String oldIban;

	/** nullable persistent field */
	@Column(name = "NEW_IBAN")
	private String newIban;

	/** nullable persistent field */
	@Column(name = "OLD_PORTFOLIO_BLK_PERM")
	private String oldYatirimciBlokaj;

	/** nullable persistent field */
	@Column(name = "NEW_PORTFOLIO_BLK_PERM")
	private String newYatirimciBlokaj;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserOid;

	/** nullable persistent field */
	@Column(name = "OLD_MBR_ACC_NO")
	private String oldAccNo;

	/** nullable persistent field */
	@Column(name = "NEW_MBR_ACC_NO")
	private String newAccNo;

	/** nullable persistent field */
	@Column(name = "OLD_JOINT_ACC")
	private String oldJointAcc;

	/** nullable persistent field */
	@Column(name = "NEW_JOINT_ACC")
	private String newJointAcc;

	/** nullable persistent field */
	@Column(name = "OLD_ACC_PARTNERSHIP_TYPE")
	private String oldPartnershipType;

	/** nullable persistent field */
	@Column(name = "NEW_ACC_PARTNERSHIP_TYPE")
	private String newPartnershipType;

	/** nullable persistent field */
	@Column(name = "OLD_CH_MBR_CODE")
	private String oldChMbrCode;

	/** nullable persistent field */
	@Column(name = "NEW_CH_MBR_CODE")
	private String newChMbrCode;

	/** nullable persistent field */
	@Column(name = "OLD_PARTNER_PCT")
	private BigDecimal oldPartnerPct;

	/** nullable persistent field */
	@Column(name = "NEW_PARTNER_PCT")
	private BigDecimal newPartnerPct;

	/** nullable persistent field */
	@Column(name = "OLD_ACC_REC_STAT")
	private String oldAccRecStat;

	/** nullable persistent field */
	@Column(name = "NEW_ACC_REC_STAT")
	private String newAccRecStat;

	/** nullable persistent field */
	@Column(name = "OLD_ACC_DORMANT_STAT")
	private String oldAccDormantStat;

	/** nullable persistent field */
	@Column(name = "NEW_ACC_DORMANT_STAT")
	private String newAccDormantStat;

	/** nullable persistent field */
	@Column(name = "NEW_NCM_CODE_OID")
	private String newNcmCodeOid;

	/** nullable persistent field */
	@Column(name = "OLD_NCM_CODE_OID")
	private String oldNcmCodeOid;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_REGISTRY_NO_OID")
	private Investor oldInvestor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_REGISTRY_NO_OID")
	private Investor newInvestor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_ACC_CLASS_OID")
	private AccountClass oldAccountClass;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_ACC_CLASS_OID")
	private AccountClass newAccountClass;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_REASON_CODE_OID")
	private ReasonCode oldReasonCode;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_REASON_CODE_OID")
	private ReasonCode newReasonCode;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_ID_OID")
	private Member updatedMemberByMbrIdOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_IN_MBR_ID_OID")
	private AccsInMbr accInMbr;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_LOG_OP_OID")
	private AccountLogOperation operation;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_CUST_MBR_ID_OID")
	private Member oldCustMember;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_CUST_MBR_ID_OID")
	private Member newCustMember;

	/** full constructor */
	public AccountUpdate(String msgIdOid, String oldAccBannedStat, String newAccBannedStat, String oldAccOpStat, String newAccOpStat, String oldVob,
	        String newVob, String oldAloMkkPassword, String newAloMkkPassword, String oldIban, String newIban, String oldYatirimciBlokaj,
	        String newYatirimciBlokaj, String recordStatus,    String mbrUserOid,
	        String oldAccNo, String newAccNo, String oldJointAcc, String newJointAcc, String oldPartnershipType, String newPartnershipType,
	        String oldChMbrCode, String newChMbrCode, BigDecimal oldPartnerPct, BigDecimal newPartnerPct, String oldAccRecStat, String newAccRecStat,
	        String oldAccType, String newAccType, tr.com.mkk.ksp.account.orm.Investor oldInvestor,
	        tr.com.mkk.ksp.account.orm.Investor newInvestor, tr.com.mkk.ksp.account.orm.AccountClass oldAccountClass,
	        tr.com.mkk.ksp.account.orm.AccountClass newAccountClass, ReasonCode oldReasonCode, ReasonCode newReasonCode,
	        tr.com.mkk.ksp.member.orm.Member updatedMemberByMbrIdOid, tr.com.mkk.ksp.account.orm.AccsInMbr accInMbr,
	        tr.com.mkk.ksp.account.orm.AccountLogOperation operation, tr.com.mkk.ksp.member.orm.Member oldCustMember,
	        tr.com.mkk.ksp.member.orm.Member newCustMember, String oldAccDormantStat, String newAccDormantStat, String newNcmCodeOid, String oldNcmCodeOid) {
		this.msgIdOid = msgIdOid;
		this.oldAccBannedStat = oldAccBannedStat;
		this.newAccBannedStat = newAccBannedStat;
		this.oldAccOpStat = oldAccOpStat;
		this.newAccOpStat = newAccOpStat;
		this.oldVob = oldVob;
		this.newVob = newVob;
		this.oldAloMkkPassword = oldAloMkkPassword;
		this.newAloMkkPassword = newAloMkkPassword;
		this.oldIban = oldIban;
		this.newIban = newIban;
		this.oldYatirimciBlokaj = oldYatirimciBlokaj;
		this.newYatirimciBlokaj = newYatirimciBlokaj;
		this.recordStatus = recordStatus;

		this.mbrUserOid = mbrUserOid;
		this.oldAccNo = oldAccNo;
		this.newAccNo = newAccNo;
		this.oldJointAcc = oldJointAcc;
		this.newJointAcc = newJointAcc;
		this.oldPartnershipType = oldPartnershipType;
		this.newPartnershipType = newPartnershipType;
		this.oldChMbrCode = oldChMbrCode;
		this.newChMbrCode = newChMbrCode;
		this.oldPartnerPct = oldPartnerPct;
		this.newPartnerPct = newPartnerPct;
		this.oldAccRecStat = oldAccRecStat;
		this.newAccRecStat = newAccRecStat;
		this.oldInvestor = oldInvestor;
		this.newInvestor = newInvestor;
		this.oldAccountClass = oldAccountClass;
		this.newAccountClass = newAccountClass;
		this.oldReasonCode = oldReasonCode;
		this.newReasonCode = newReasonCode;
		this.updatedMemberByMbrIdOid = updatedMemberByMbrIdOid;
		this.accInMbr = accInMbr;
		this.operation = operation;
		this.oldCustMember = oldCustMember;
		this.newCustMember = newCustMember;
		this.oldAccDormantStat = oldAccDormantStat;
		this.newAccDormantStat = newAccDormantStat;
		this.newNcmCodeOid = newNcmCodeOid;
		this.oldNcmCodeOid = oldNcmCodeOid;
	}

	/** default constructor */
	public AccountUpdate() {
	}

	/** minimal constructor */
	public AccountUpdate(ReasonCode oldReasonCode, ReasonCode newReasonCode, tr.com.mkk.ksp.member.orm.Member updatedMemberByMbrIdOid,
	        tr.com.mkk.ksp.account.orm.AccsInMbr accInMbr) {
		this.oldReasonCode = oldReasonCode;
		this.newReasonCode = newReasonCode;
		this.updatedMemberByMbrIdOid = updatedMemberByMbrIdOid;
		this.accInMbr = accInMbr;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOldAccBannedStat() {
		return this.oldAccBannedStat;
	}

	public void setOldAccBannedStat(String oldAccBannedStat) {
		this.oldAccBannedStat = oldAccBannedStat;
	}

	public String getNewAccBannedStat() {
		return this.newAccBannedStat;
	}

	public void setNewAccBannedStat(String newAccBannedStat) {
		this.newAccBannedStat = newAccBannedStat;
	}

	public String getNewNcmCodeOid() {
		return this.newNcmCodeOid;
	}

	public void setNewNcmCodeOid(String newNcmCodeOid) {
		this.newNcmCodeOid = newNcmCodeOid;
	}

	public String getOldNcmCodeOid() {
		return this.oldNcmCodeOid;
	}

	public void setOldNcmCodeOid(String oldNcmCodeOid) {
		this.oldNcmCodeOid = oldNcmCodeOid;
	}

	public String getOldAccOpStat() {
		return this.oldAccOpStat;
	}

	public void setOldAccOpStat(String oldAccOpStat) {
		this.oldAccOpStat = oldAccOpStat;
	}

	public String getNewAccOpStat() {
		return this.newAccOpStat;
	}

	public void setNewAccOpStat(String newAccOpStat) {
		this.newAccOpStat = newAccOpStat;
	}

	public String getOldVob() {
		return this.oldVob;
	}

	public void setOldVob(String oldVob) {
		this.oldVob = oldVob;
	}

	public String getNewVob() {
		return this.newVob;
	}

	public void setNewVob(String newVob) {
		this.newVob = newVob;
	}

	public String getOldAloMkkPassword() {
		return this.oldAloMkkPassword;
	}

	public void setOldAloMkkPassword(String oldAloMkkPassword) {
		this.oldAloMkkPassword = oldAloMkkPassword;
	}

	public String getNewAloMkkPassword() {
		return this.newAloMkkPassword;
	}

	public void setNewAloMkkPassword(String newAloMkkPassword) {
		this.newAloMkkPassword = newAloMkkPassword;
	}

	public String getOldIban() {
		return this.oldIban;
	}

	public void setOldIban(String oldIban) {
		this.oldIban = oldIban;
	}

	public String getNewIban() {
		return this.newIban;
	}

	public void setNewIban(String newIban) {
		this.newIban = newIban;
	}

	public String getOldYatirimciBlokaj() {
		return this.oldYatirimciBlokaj;
	}

	public void setOldYatirimciBlokaj(String oldYatirimciBlokaj) {
		this.oldYatirimciBlokaj = oldYatirimciBlokaj;
	}

	public String getNewYatirimciBlokaj() {
		return this.newYatirimciBlokaj;
	}

	public void setNewYatirimciBlokaj(String newYatirimciBlokaj) {
		this.newYatirimciBlokaj = newYatirimciBlokaj;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMbrUserOid() {
		return this.mbrUserOid;
	}

	public void setMbrUserOid(String mbrUserOid) {
		this.mbrUserOid = mbrUserOid;
	}

	public String getOldAccNo() {
		return this.oldAccNo;
	}

	public void setOldAccNo(String oldAccNo) {
		this.oldAccNo = oldAccNo;
	}

	public String getNewAccNo() {
		return this.newAccNo;
	}

	public void setNewAccNo(String newAccNo) {
		this.newAccNo = newAccNo;
	}

	public String getOldJointAcc() {
		return this.oldJointAcc;
	}

	public void setOldJointAcc(String oldJointAcc) {
		this.oldJointAcc = oldJointAcc;
	}

	public String getNewJointAcc() {
		return this.newJointAcc;
	}

	public void setNewJointAcc(String newJointAcc) {
		this.newJointAcc = newJointAcc;
	}

	public String getOldPartnershipType() {
		return this.oldPartnershipType;
	}

	public void setOldPartnershipType(String oldPartnershipType) {
		this.oldPartnershipType = oldPartnershipType;
	}

	public String getNewPartnershipType() {
		return this.newPartnershipType;
	}

	public void setNewPartnershipType(String newPartnershipType) {
		this.newPartnershipType = newPartnershipType;
	}

	public String getOldChMbrCode() {
		return this.oldChMbrCode;
	}

	public void setOldChMbrCode(String oldChMbrCode) {
		this.oldChMbrCode = oldChMbrCode;
	}

	public String getNewChMbrCode() {
		return this.newChMbrCode;
	}

	public void setNewChMbrCode(String newChMbrCode) {
		this.newChMbrCode = newChMbrCode;
	}

	public BigDecimal getOldPartnerPct() {
		return this.oldPartnerPct;
	}

	public void setOldPartnerPct(BigDecimal oldPartnerPct) {
		this.oldPartnerPct = oldPartnerPct;
	}

	public BigDecimal getNewPartnerPct() {
		return this.newPartnerPct;
	}

	public void setNewPartnerPct(BigDecimal newPartnerPct) {
		this.newPartnerPct = newPartnerPct;
	}

	public String getOldAccRecStat() {
		return this.oldAccRecStat;
	}

	public void setOldAccRecStat(String oldAccRecStat) {
		this.oldAccRecStat = oldAccRecStat;
	}

	public String getNewAccRecStat() {
		return this.newAccRecStat;
	}

	public void setNewAccRecStat(String newAccRecStat) {
		this.newAccRecStat = newAccRecStat;
	}

	public tr.com.mkk.ksp.account.orm.Investor getOldInvestor() {
		return this.oldInvestor;
	}

	public void setOldInvestor(tr.com.mkk.ksp.account.orm.Investor oldInvestor) {
		this.oldInvestor = oldInvestor;
	}

	public tr.com.mkk.ksp.account.orm.Investor getNewInvestor() {
		return this.newInvestor;
	}

	public void setNewInvestor(tr.com.mkk.ksp.account.orm.Investor newInvestor) {
		this.newInvestor = newInvestor;
	}

	public tr.com.mkk.ksp.account.orm.AccountClass getOldAccountClass() {
		return this.oldAccountClass;
	}

	public void setOldAccountClass(tr.com.mkk.ksp.account.orm.AccountClass oldAccountClass) {
		this.oldAccountClass = oldAccountClass;
	}

	public tr.com.mkk.ksp.account.orm.AccountClass getNewAccountClass() {
		return this.newAccountClass;
	}

	public void setNewAccountClass(tr.com.mkk.ksp.account.orm.AccountClass newAccountClass) {
		this.newAccountClass = newAccountClass;
	}

	public ReasonCode getOldReasonCode() {
		return this.oldReasonCode;
	}

	public void setOldReasonCode(ReasonCode oldReasonCode) {
		this.oldReasonCode = oldReasonCode;
	}

	public ReasonCode getNewReasonCode() {
		return this.newReasonCode;
	}

	public void setNewReasonCode(ReasonCode newReasonCode) {
		this.newReasonCode = newReasonCode;
	}

	public tr.com.mkk.ksp.member.orm.Member getUpdatedMemberByMbrIdOid() {
		return this.updatedMemberByMbrIdOid;
	}

	public void setUpdatedMemberByMbrIdOid(tr.com.mkk.ksp.member.orm.Member updatedMemberByMbrIdOid) {
		this.updatedMemberByMbrIdOid = updatedMemberByMbrIdOid;
	}

	public tr.com.mkk.ksp.account.orm.AccsInMbr getAccInMbr() {
		return this.accInMbr;
	}

	public void setAccInMbr(tr.com.mkk.ksp.account.orm.AccsInMbr accInMbr) {
		this.accInMbr = accInMbr;
	}

	public tr.com.mkk.ksp.account.orm.AccountLogOperation getOperation() {
		return this.operation;
	}

	public void setOperation(tr.com.mkk.ksp.account.orm.AccountLogOperation operation) {
		this.operation = operation;
	}

	public tr.com.mkk.ksp.member.orm.Member getOldCustMember() {
		return this.oldCustMember;
	}

	public void setOldCustMember(tr.com.mkk.ksp.member.orm.Member oldCustMember) {
		this.oldCustMember = oldCustMember;
	}

	public tr.com.mkk.ksp.member.orm.Member getNewCustMember() {
		return this.newCustMember;
	}

	public void setNewCustMember(tr.com.mkk.ksp.member.orm.Member newCustMember) {
		this.newCustMember = newCustMember;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccountUpdate))
			return false;
		AccountUpdate castOther = (AccountUpdate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getNewAccDormantStat() {
		return newAccDormantStat;
	}

	public void setNewAccDormantStat(String newAccDormantStat) {
		this.newAccDormantStat = newAccDormantStat;
	}

	public String getOldAccDormantStat() {
		return oldAccDormantStat;
	}

	public void setOldAccDormantStat(String oldAccDormantStat) {
		this.oldAccDormantStat = oldAccDormantStat;
	}

}
