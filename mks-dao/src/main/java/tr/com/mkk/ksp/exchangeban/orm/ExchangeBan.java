package tr.com.mkk.ksp.exchangeban.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EXCHANGE_BANS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeBan implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "CMB_BAN_ADJ_NO")
	private String cmbBanAdjNo;

	/** nullable persistent field */
	@Column(name = "CMB_BAN_ABOL_NO")
	private String cmbBanAbolNo;

	/** persistent field */
	@Column(name = "BAN_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String banStartDate;

	/** nullable persistent field */
	@Column(name = "BAN_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String banEndDate;

	/** nullable persistent field */
	@Column(name = "COURT_ADJ_NO")
	private String courtAdjNo;

	/** nullable persistent field */
	@Column(name = "COURT_NAME")
	private String courtName;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private String mernis;

	/** nullable persistent field */
	@Column(name = "TAX_NO")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "FATHER_NAME")
	private String fatherName;

	/** nullable persistent field */
	@Column(name = "MOTHER_NAME")
	private String motherName;

	/** nullable persistent field */
	@Column(name = "BIRTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String birthDate;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String regNoOid;

	/** nullable persistent field */
	@NotNull(message = "[EXCHANGE_BANS] tablosundaki [BAN_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "BAN_OP_STAT")
	private String banOpStat;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** persistent field */
	@NotNull(message = "[EXCHANGE_BANS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String opDate;

	/** nullable persistent field */
	@Column(name = "BAN_DESC")
	private String banDesc;

	/** nullable persistent field */
	@Column(name = "BAN_CANCEL_DESC")
	private String banCancelDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BAN_TYPE_OID")
	private ExchangeBanType banType;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BAN_CANCEL_BAL_TRANS_TYPE_OID")
	private ExchBanBalanceTransType banCancelTransType;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BAN_CANCEL_TYPE_OID")
	private ExchangeBanCancelType banCancelType;

	/** persistent field */
	@OneToMany(mappedBy = "exchangeBan", fetch = FetchType.LAZY)
	private Set<ExchBannedSecadddef> exchBannedSecadddefs;

	/** full constructor */
	public ExchangeBan(String cmbBanAdjNo, String cmbBanAbolNo, String banStartDate, String banEndDate, String courtAdjNo, String courtName,
	        String firstName, String lastName, String mernis, String fatherName, String motherName, String birthDate, String title, String regNoOid,
	        String banOpStat, String isinMicOid, String opStat, String opDate, String banDesc, String banCancelDesc, String recordStatus,
	        tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType banType,
	        tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType banCancelTransType,
	        tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType banCancelType, Set exchBannedSecadddefs) {
		this.cmbBanAdjNo = cmbBanAdjNo;
		this.cmbBanAbolNo = cmbBanAbolNo;
		this.banStartDate = banStartDate;
		this.banEndDate = banEndDate;
		this.courtAdjNo = courtAdjNo;
		this.courtName = courtName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mernis = mernis;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.birthDate = birthDate;
		this.title = title;
		this.regNoOid = regNoOid;
		this.banOpStat = banOpStat;
		this.isinMicOid = isinMicOid;
		this.opStat = opStat;
		this.opDate = opDate;
		this.banDesc = banDesc;
		this.banCancelDesc = banCancelDesc;
		this.recordStatus = recordStatus;
		this.banType = banType;
		this.banCancelTransType = banCancelTransType;
		this.banCancelType = banCancelType;
		this.exchBannedSecadddefs = exchBannedSecadddefs;
	}

	/** default constructor */
	public ExchangeBan() {
	}

	/** minimal constructor */
	public ExchangeBan(String cmbBanAdjNo, String banStartDate, String opStat, tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType banType,
	        tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType banCancelTransType,
	        tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType banCancelType, Set exchBannedSecadddefs) {
		this.cmbBanAdjNo = cmbBanAdjNo;
		this.banStartDate = banStartDate;
		this.opStat = opStat;
		this.banType = banType;
		this.banCancelTransType = banCancelTransType;
		this.banCancelType = banCancelType;
		this.exchBannedSecadddefs = exchBannedSecadddefs;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCmbBanAdjNo() {
		return this.cmbBanAdjNo;
	}

	public void setCmbBanAdjNo(String cmbBanAdjNo) {
		this.cmbBanAdjNo = cmbBanAdjNo;
	}

	public String getCmbBanAbolNo() {
		return this.cmbBanAbolNo;
	}

	public void setCmbBanAbolNo(String cmbBanAbolNo) {
		this.cmbBanAbolNo = cmbBanAbolNo;
	}

	public String getBanStartDate() {
		return this.banStartDate;
	}

	public void setBanStartDate(String banStartDate) {
		this.banStartDate = banStartDate;
	}

	public String getBanEndDate() {
		return this.banEndDate;
	}

	public void setBanEndDate(String banEndDate) {
		this.banEndDate = banEndDate;
	}

	public String getCourtAdjNo() {
		return this.courtAdjNo;
	}

	public void setCourtAdjNo(String courtAdjNo) {
		this.courtAdjNo = courtAdjNo;
	}

	public String getCourtName() {
		return this.courtName;
	}

	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMernis() {
		return this.mernis;
	}

	public void setMernis(String mernis) {
		this.mernis = mernis;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getMotherName() {
		return this.motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getBirthDate() {
		return this.birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getBanOpStat() {
		return this.banOpStat;
	}

	public void setBanOpStat(String banOpStat) {
		this.banOpStat = banOpStat;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpDate() {
		return this.opDate;
	}

	public void setOpDate(String opDate) {
		this.opDate = opDate;
	}

	public String getBanDesc() {
		return this.banDesc;
	}

	public void setBanDesc(String banDesc) {
		this.banDesc = banDesc;
	}

	public String getBanCancelDesc() {
		return this.banCancelDesc;
	}

	public void setBanCancelDesc(String banCancelDesc) {
		this.banCancelDesc = banCancelDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType getBanType() {
		return this.banType;
	}

	public void setBanType(tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType banType) {
		this.banType = banType;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType getBanCancelTransType() {
		return this.banCancelTransType;
	}

	public void setBanCancelTransType(tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType banCancelTransType) {
		this.banCancelTransType = banCancelTransType;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType getBanCancelType() {
		return this.banCancelType;
	}

	public void setBanCancelType(tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType banCancelType) {
		this.banCancelType = banCancelType;
	}

	public Set getExchBannedSecadddefs() {
		return this.exchBannedSecadddefs;
	}

	public void setExchBannedSecadddefs(Set exchBannedSecadddefs) {
		this.exchBannedSecadddefs = exchBannedSecadddefs;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchangeBan))
			return false;
		ExchangeBan castOther = (ExchangeBan) other;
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
