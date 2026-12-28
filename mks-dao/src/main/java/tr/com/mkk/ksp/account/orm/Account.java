package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.common.orm.ReasonCode;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACCOUNTS")
@Where(clause = "RECORD_STATUS='A'")
public class Account implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "LAST_ACCESS_DATE")
	private String lastAccessDate;

	@Column(name = "EXPIRE_DATE")
	private String expireDate;

	@Column(name = "PWD_STATUS")
	private String pwdStatus;

	@Column(name = "FAILURE_COUNT")
	private String failureCount;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ACCOUNTS] tablosundaki [CSD_ACC_ID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID")
	private BigDecimal csdAccId;

	/** persistent field */
	@NotNull(message = "[ACCOUNTS] tablosundaki [ACC_OPENING_RSN] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_OPENING_RSN")
	private String accOpeningRsn;

	/** nullable persistent field */
	@Column(name = "ACC_BANNED_STAT")
	private String accBannedStat;

	/** nullable persistent field */
	@Column(name = "JOINT_ACC")
	private String jointAcc;

	/** persistent field */
	@NotNull(message = "[ACCOUNTS] tablosundaki [OPENING_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OPENING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String openingDate;

	/** nullable persistent field */
	@Column(name = "CLOSING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String closingDate;

	/** nullable persistent field */
	@Column(name = "CLOSING_TIME")
	private Date closingTime;

	/** nullable persistent field */
	@Column(name = "ACC_OP_STAT")
	private String accOpStat;

	/** nullable persistent field */
	@Column(name = "ACC_PARTNERSHIP_TYPE")
	private String accPartnershipType;

	/** nullable persistent field */
	@NotNull(message = "[ACCOUNTS] tablosundaki [ACC_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_TYPE")
	private String accType;

	/** nullable persistent field */
	@Column(name = "AUTO_BLOKAGE_FLAG")
	private String autoBlokageFlag;

	/** nullable persistent field */
	@Column(name = "REF_PREFERENCE_FLAG")
	private String preferenceFlag;

	/** nullable persistent field */
	@Column(name = "ALO_MKK_PASSWORD")
	private String aloMKKPassword;

	/** nullable persistent field */
	@Column(name = "VOB")
	private String vob;

	/** nullable persistent field */
	@Column(name = "NCM_CODE_OID")
	private String ncm;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REASON_CODE_OID")
	private ReasonCode reasonCode;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_CLASS_OID")
	private AccountClass accountClass;

	/** persistent field */
	@OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<AccountIdentity> accountIdentities;

	/** persistent field */
	@OneToOne(mappedBy = "account", cascade = { CascadeType.DETACH })
	private AccsInMbr accsInMbrs;

	@Column(name = "PORTFOLIO_BLK_PERM")
	private String yatirimciBlokaj;

	/** persistent field */
	@Column(name = "DORMANT_STAT")
	private String accDormantStat;

	/**
	 * @return Returns the yatirimciBlokaj.
	 */
	public String getYatirimciBlokaj() {
		return yatirimciBlokaj;
	}

	/**
	 * @param yatirimciBlokaj The yatirimciBlokaj to set.
	 */
	public void setYatirimciBlokaj(String yatirimciBlokaj) {
		this.yatirimciBlokaj = yatirimciBlokaj;
	}

	/** full constructor */
	public Account(BigDecimal csdAccId, String accOpeningRsn, String accBannedStat, String jointAcc, String openingDate, String closingDate,
	        Date closingTime, String accOpStat, String accPartnershipType, String accType, String autoBlokageFlag, String preferenceFlag,
	        String aloMKKPassword, String vob, String recordStatus,   ReasonCode reasonCode,
	        tr.com.mkk.ksp.account.orm.AccountClass accountClass, Set accountIdentities, AccsInMbr accsInMbrs, String ncm) {
		this.csdAccId = csdAccId;
		this.accOpeningRsn = accOpeningRsn;
		this.accBannedStat = accBannedStat;
		this.jointAcc = jointAcc;
		this.openingDate = openingDate;
		this.closingDate = closingDate;
		this.closingTime = closingTime;
		this.accOpStat = accOpStat;
		this.accPartnershipType = accPartnershipType;
		this.accType = accType;
		this.autoBlokageFlag = autoBlokageFlag;
		this.preferenceFlag = preferenceFlag;
		this.aloMKKPassword = aloMKKPassword;
		this.vob = vob;
		this.recordStatus = recordStatus;
		this.ncm = ncm;
		this.reasonCode = reasonCode;
		this.accountClass = accountClass;
		this.accountIdentities = accountIdentities;
		this.accsInMbrs = accsInMbrs;
	}

	/** default constructor */
	public Account() {
	}

	/** minimal constructor */
	public Account(BigDecimal csdAccId, String accOpeningRsn, String openingDate, ReasonCode reasonCode,
	        tr.com.mkk.ksp.account.orm.AccountClass accountClass, Set accountIdentities, AccsInMbr accsInMbrs) {
		this.csdAccId = csdAccId;
		this.accOpeningRsn = accOpeningRsn;
		this.openingDate = openingDate;
		this.reasonCode = reasonCode;
		this.accountClass = accountClass;
		this.accountIdentities = accountIdentities;
		this.accsInMbrs = accsInMbrs;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getCsdAccId() {
		return this.csdAccId;
	}

	public void setCsdAccId(BigDecimal csdAccId) {
		this.csdAccId = csdAccId;
	}

	public String getAccOpeningRsn() {
		return this.accOpeningRsn;
	}

	public void setAccOpeningRsn(String accOpeningRsn) {
		this.accOpeningRsn = accOpeningRsn;
	}

	public String getAccBannedStat() {
		return this.accBannedStat;
	}

	public void setAccBannedStat(String accBannedStat) {
		this.accBannedStat = accBannedStat;
	}

	public String getJointAcc() {
		return this.jointAcc;
	}

	public void setJointAcc(String jointAcc) {
		this.jointAcc = jointAcc;
	}

	public String getOpeningDate() {
		return this.openingDate;
	}

	public void setOpeningDate(String openingDate) {
		this.openingDate = openingDate;
	}

	public String getClosingDate() {
		return this.closingDate;
	}

	public void setClosingDate(String closingDate) {
		this.closingDate = closingDate;
	}

	public Date getClosingTime() {
		return this.closingTime;
	}

	public void setClosingTime(Date closingTime) {
		this.closingTime = closingTime;
	}

	public String getAccOpStat() {
		return this.accOpStat;
	}

	public void setAccOpStat(String accOpStat) {
		this.accOpStat = accOpStat;
	}

	public String getAccPartnershipType() {
		return this.accPartnershipType;
	}

	public void setAccPartnershipType(String accPartnershipType) {
		this.accPartnershipType = accPartnershipType;
	}

	public String getAccType() {
		return this.accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public String getAutoBlokageFlag() {
		return this.autoBlokageFlag;
	}

	public void setAutoBlokageFlag(String autoBlokageFlag) {
		this.autoBlokageFlag = autoBlokageFlag;
	}

	public String getPreferenceFlag() {
		return this.preferenceFlag;
	}

	public void setPreferenceFlag(String preferenceFlag) {
		this.preferenceFlag = preferenceFlag;
	}

	public String getAloMKKPassword() {
		return this.aloMKKPassword;
	}

	public void setAloMKKPassword(String aloMKKPassword) {
		this.aloMKKPassword = aloMKKPassword;
	}

	public String getVob() {
		return this.vob;
	}

	public void setVob(String vob) {
		this.vob = vob;
	}

	public String getNcm() {
		return this.ncm;
	}

	public void setNcm(String ncm) {
		this.ncm = ncm;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public ReasonCode getReasonCode() {
		return this.reasonCode;
	}

	public void setReasonCode(ReasonCode reasonCode) {
		this.reasonCode = reasonCode;
	}

	public tr.com.mkk.ksp.account.orm.AccountClass getAccountClass() {
		return this.accountClass;
	}

	public void setAccountClass(tr.com.mkk.ksp.account.orm.AccountClass accountClass) {
		this.accountClass = accountClass;
	}

	public Set getAccountIdentities() {
		return this.accountIdentities;
	}

	public void setAccountIdentities(Set accountIdentities) {
		this.accountIdentities = accountIdentities;
	}

	public AccsInMbr getAccsInMbrs() {
		return this.accsInMbrs;
	}

	public void setAccsInMbrs(AccsInMbr accsInMbrs) {
		this.accsInMbrs = accsInMbrs;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Account))
			return false;
		Account castOther = (Account) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the expireDate.
	 */
	public String getExpireDate() {
		return expireDate;
	}

	/**
	 * @param expireDate The expireDate to set.
	 */
	public void setExpireDate(String expireDate) {
		this.expireDate = expireDate;
	}

	/**
	 * @return Returns the failureCount.
	 */
	public String getFailureCount() {
		return failureCount;
	}

	/**
	 * @param failureCount The failureCount to set.
	 */
	public void setFailureCount(String failureCount) {
		this.failureCount = failureCount;
	}

	/**
	 * @return Returns the lastAccessDate.
	 */
	public String getLastAccessDate() {
		return lastAccessDate;
	}

	/**
	 * @param lastAccessDate The lastAccessDate to set.
	 */
	public void setLastAccessDate(String lastAccessDate) {
		this.lastAccessDate = lastAccessDate;
	}

	/**
	 * @return Returns the pwdStatus.
	 */
	public String getPwdStatus() {
		return pwdStatus;
	}

	/**
	 * @param pwdStatus The pwdStatus to set.
	 */
	public void setPwdStatus(String pwdStatus) {
		this.pwdStatus = pwdStatus;
	}

	/**
	 * @return Returns the dormantStat.
	 */
	public String getAccDormantStat() {
		return accDormantStat;
	}

	/**
	 * @param dormantStat The dormantStat to set.
	 */
	public void setAccDormantStat(String accDormantStat) {
		this.accDormantStat = accDormantStat;
	}
}
