package tr.com.mkk.ksp.account.orm;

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
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTORS_MKK_UPDATE")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorMkkUpdate implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[INVESTORS_MKK_UPDATE] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "OLD_MERNIS")
	private BigDecimal oldMernis;

	/** nullable persistent field */
	@Column(name = "NEW_MERNIS")
	private BigDecimal newMernis;

	/** nullable persistent field */
	@Column(name = "OLD_TITLE")
	private String oldTitle;

	/** nullable persistent field */
	@Column(name = "NEW_TITLE")
	private String newTitle;

	/** persistent field */
	@Column(name = "OLD_IDENTITY_TYPE")
	private String oldIdentityType;

	/** persistent field */
	@Column(name = "NEW_IDENTITY_TYPE")
	private String newIdentityType;

	/** nullable persistent field */
	@Column(name = "OLD_TAX_NO")
	private String oldTaxNo;

	/** nullable persistent field */
	@Column(name = "NEW_TAX_NO")
	private String newTaxNo;

	/** nullable persistent field */
	@Column(name = "OLD_TAXPAYER_TYPE")
	private String oldTaxpayerType;

	/** nullable persistent field */
	@Column(name = "NEW_TAXPAYER_TYPE")
	private String newTaxpayerType;

	/** persistent field */
	@Column(name = "OLD_FOREIGN_FLG")
	private String oldForeignFlg;

	/** persistent field */
	@Column(name = "NEW_FOREIGN_FLG")
	private String newForeignFlg;

	/** nullable persistent field */
	@Column(name = "OLD_LEI")
	private String oldLei;

	/** nullable persistent field */
	@Column(name = "NEW_LEI")
	private String newLei;

	/** nullable persistent field */
	@Column(name = "OLD_TAX_DEPT")
	private String oldTaxDept;


	/** nullable persistent field */
	@Column(name = "NEW_TAX_DEPT")
	private String newTaxDept;

	/** nullable persistent field */
	@Column(name = "OLD_FIRST_NAME")
	private String oldFirstName;

	/** nullable persistent field */
	@Column(name = "OLD_LAST_NAME")
	private String oldLastName;

	/** nullable persistent field */
	@Column(name = "OLD_FATHER_NAME")
	private String oldFatherName;

	/** nullable persistent field */
	@Column(name = "OLD_MOTHER_NAME")
	private String oldMotherName;

	/** nullable persistent field */
	@Column(name = "OLD_BIRTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String oldBirthDate;

	/** nullable persistent field */
	@Column(name = "OLD_GENDER")
	private String oldGender;

	/** nullable persistent field */
	@Column(name = "OLD_BIRTH_PLACE")
	private String oldBirthPlace;

	/** nullable persistent field */
	@Column(name = "OLD_ID_SERIAL_NO")
	private String oldIdSerialNo;

	/** nullable persistent field */
	@Column(name = "NEW_FIRST_NAME")
	private String newFirstName;

	/** nullable persistent field */
	@Column(name = "NEW_LAST_NAME")
	private String newLastName;

	/** nullable persistent field */
	@Column(name = "NEW_FATHER_NAME")
	private String newFatherName;

	/** nullable persistent field */
	@Column(name = "NEW_MOTHER_NAME")
	private String newMotherName;

	/** nullable persistent field */
	@Column(name = "NEW_BIRTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String newBirthDate;

	/** nullable persistent field */
	@Column(name = "NEW_GENDER")
	private String newGender;

	/** nullable persistent field */
	@Column(name = "NEW_BIRTH_PLACE")
	private String newBirthPlace;

	/** nullable persistent field */
	@Column(name = "NEW_ID_SERIAL_NO")
	private String newIdSerialNo;

	/** nullable persistent field */
	@Column(name = "OLD_INV_STAT")
	private String oldInvStat;

	/** nullable persistent field */
	@Column(name = "NEW_INV_STAT")
	private String newInvStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserOid;

	@Column(name = "NOTIFICATION_FLAG")
	private String notificationFlag;

	/** nullable persistent field */
	@Column(name = "OLD_MK_FLAG")
	private String oldMkFlag;

	/** nullable persistent field */
	@Column(name = "NEW_MK_FLAG")
	private String newMkFlag;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_SECTOR_CODE_OID")
	private Sector oldSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_SUB_SECTOR_CODE_OID")
	private SubSector oldSubSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_COUNTRY_CODE_OID")
	private Country oldCountry;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_SECTOR_CODE_OID")
	private Sector newSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_SUB_SECTOR_CODE_OID")
	private SubSector newSubSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_COUNTRY_CODE_OID")
	private Country newCountry;

	/** nullable persistent field */
	@Column(name = "OLD_MERSIS")
	private String oldMersis;

	/** nullable persistent field */
	@Column(name = "NEW_MERSIS")
	private String newMersis;

	/** nullable persistent field */
	@Column(name = "OLD_MERSIS_TITLE")
	private String oldMersisTitle;

	/** nullable persistent field */
	@Column(name = "NEW_MERSIS_TITLE")
	private String newMersisTitle;

	/** full constructor */
	public InvestorMkkUpdate(String opStat, BigDecimal oldMernis, BigDecimal newMernis, String oldTitle, String newTitle, String oldIdentityType,
	        String newIdentityType, String oldTaxNo, String newTaxNo, String oldTaxpayerType, String newTaxpayerType, String oldForeignFlg,
	        String newForeignFlg, String oldLei, String newLei, String oldTaxDept, String newTaxDept, String oldFirstName, String oldLastName,
	        String oldFatherName, String oldMotherName, String oldBirthDate, String oldGender, String oldBirthPlace, String oldIdSerialNo,
	        String newFirstName, String newLastName, String newFatherName, String newMotherName, String newBirthDate, String newGender,
	        String newBirthPlace, String newIdSerialNo, String oldInvStat, String newInvStat, String recordStatus, 
	          String mbrUserOid, tr.com.mkk.ksp.account.orm.Investor investor,
	        tr.com.mkk.ksp.member.orm.Sector oldSector, tr.com.mkk.ksp.member.orm.SubSector oldSubSector,
	        tr.com.mkk.ksp.account.orm.Country oldCountry, tr.com.mkk.ksp.member.orm.Sector newSector,
	        tr.com.mkk.ksp.member.orm.SubSector newSubSector, tr.com.mkk.ksp.account.orm.Country newCountry) {
		this.opStat = opStat;
		this.oldMernis = oldMernis;
		this.newMernis = newMernis;
		this.oldTitle = oldTitle;
		this.newTitle = newTitle;
		this.oldIdentityType = oldIdentityType;
		this.newIdentityType = newIdentityType;
		this.oldTaxNo = oldTaxNo;
		this.newTaxNo = newTaxNo;
		this.oldTaxpayerType = oldTaxpayerType;
		this.newTaxpayerType = newTaxpayerType;
		// this.oldDaimiTemsilci = oldDaimiTemsilci;
		// this.newDaimiTemsilci = newDaimiTemsilci;
		this.oldForeignFlg = oldForeignFlg;
		this.newForeignFlg = newForeignFlg;
		// this.oldReprTaxNo = oldReprTaxNo;
		// this.newReprTaxNo = newReprTaxNo;
		// this.oldReprTitle = oldReprTitle;
		// this.newReprTitle = newReprTitle;
		this.oldLei = oldLei;
		this.newLei = newLei;
		this.oldTaxDept = oldTaxDept;
		this.newTaxDept = newTaxDept;
		this.oldFirstName = oldFirstName;
		this.oldLastName = oldLastName;
		this.oldFatherName = oldFatherName;
		this.oldMotherName = oldMotherName;
		this.oldBirthDate = oldBirthDate;
		this.oldGender = oldGender;
		this.oldBirthPlace = oldBirthPlace;
		this.oldIdSerialNo = oldIdSerialNo;
		this.newFirstName = newFirstName;
		this.newLastName = newLastName;
		this.newFatherName = newFatherName;
		this.newMotherName = newMotherName;
		this.newBirthDate = newBirthDate;
		this.newGender = newGender;
		this.newBirthPlace = newBirthPlace;
		this.newIdSerialNo = newIdSerialNo;
		this.oldInvStat = oldInvStat;
		this.newInvStat = newInvStat;
		this.recordStatus = recordStatus;

		this.mbrUserOid = mbrUserOid;
		this.investor = investor;
		this.oldSector = oldSector;
		this.oldSubSector = oldSubSector;
		this.oldCountry = oldCountry;
		this.newSector = newSector;
		this.newSubSector = newSubSector;
		this.newCountry = newCountry;
	}

	/** default constructor */
	public InvestorMkkUpdate() {
	}

	/** minimal constructor */
	public InvestorMkkUpdate(String oldIdentityType, String newIdentityType, String oldForeignFlg, String newForeignFlg,
	        tr.com.mkk.ksp.account.orm.Investor investor) {
		this.oldIdentityType = oldIdentityType;
		this.newIdentityType = newIdentityType;
		this.oldForeignFlg = oldForeignFlg;
		this.newForeignFlg = newForeignFlg;
		this.investor = investor;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldMersis() {
		return this.oldMersis;
	}

	public void setOldMersis(String oldMersis) {
		this.oldMersis = oldMersis;
	}

	public String getNewMersis() {
		return this.newMersis;
	}

	public void setNewMersis(String newMersis) {
		this.newMersis = newMersis;
	}

	public String getOldMersisTitle() {
		return this.oldMersisTitle;
	}

	public void setOldMersisTitle(String oldMersisTitle) {
		this.oldMersisTitle = oldMersisTitle;
	}

	public String getNewMersisTitle() {
		return this.newMersisTitle;
	}

	public void setNewMersisTitle(String newMersisTitle) {
		this.newMersisTitle = newMersisTitle;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getOldMernis() {
		return this.oldMernis;
	}

	public void setOldMernis(BigDecimal oldMernis) {
		this.oldMernis = oldMernis;
	}

	public BigDecimal getNewMernis() {
		return this.newMernis;
	}

	public void setNewMernis(BigDecimal newMernis) {
		this.newMernis = newMernis;
	}

	public String getOldTitle() {
		return this.oldTitle;
	}

	public void setOldTitle(String oldTitle) {
		this.oldTitle = oldTitle;
	}

	public String getNewTitle() {
		return this.newTitle;
	}

	public void setNewTitle(String newTitle) {
		this.newTitle = newTitle;
	}

	public String getOldIdentityType() {
		return this.oldIdentityType;
	}

	public void setOldIdentityType(String oldIdentityType) {
		this.oldIdentityType = oldIdentityType;
	}

	public String getNewIdentityType() {
		return this.newIdentityType;
	}

	public void setNewIdentityType(String newIdentityType) {
		this.newIdentityType = newIdentityType;
	}

	public String getOldTaxNo() {
		return this.oldTaxNo;
	}

	public void setOldTaxNo(String oldTaxNo) {
		this.oldTaxNo = oldTaxNo;
	}

	public String getNewTaxNo() {
		return this.newTaxNo;
	}

	public void setNewTaxNo(String newTaxNo) {
		this.newTaxNo = newTaxNo;
	}

	public String getOldTaxpayerType() {
		return this.oldTaxpayerType;
	}

	public void setOldTaxpayerType(String oldTaxpayerType) {
		this.oldTaxpayerType = oldTaxpayerType;
	}

	public String getNewTaxpayerType() {
		return this.newTaxpayerType;
	}

	public void setNewTaxpayerType(String newTaxpayerType) {
		this.newTaxpayerType = newTaxpayerType;
	}

	/*
	 * public String getOldDaimiTemsilci() { return this.oldDaimiTemsilci; }
	 * 
	 * public void setOldDaimiTemsilci(String oldDaimiTemsilci) { this.oldDaimiTemsilci = oldDaimiTemsilci; }
	 * 
	 * public String getNewDaimiTemsilci() { return this.newDaimiTemsilci; }
	 * 
	 * public void setNewDaimiTemsilci(String newDaimiTemsilci) { this.newDaimiTemsilci = newDaimiTemsilci; }
	 */
	public String getOldForeignFlg() {
		return this.oldForeignFlg;
	}

	public void setOldForeignFlg(String oldForeignFlg) {
		this.oldForeignFlg = oldForeignFlg;
	}

	public String getNewForeignFlg() {
		return this.newForeignFlg;
	}

	public void setNewForeignFlg(String newForeignFlg) {
		this.newForeignFlg = newForeignFlg;
	}

	/*
	 * public String getOldReprTaxNo() { return this.oldReprTaxNo; }
	 * 
	 * public void setOldReprTaxNo(String oldReprTaxNo) { this.oldReprTaxNo = oldReprTaxNo; }
	 * 
	 * public String getNewReprTaxNo() { return this.newReprTaxNo; }
	 * 
	 * public void setNewReprTaxNo(String newReprTaxNo) { this.newReprTaxNo = newReprTaxNo; }
	 * 
	 * public String getOldReprTitle() { return this.oldReprTitle; }
	 * 
	 * public void setOldReprTitle(String oldReprTitle) { this.oldReprTitle = oldReprTitle; }
	 * 
	 * public String getNewReprTitle() { return this.newReprTitle; }
	 * 
	 * public void setNewReprTitle(String newReprTitle) { this.newReprTitle = newReprTitle; }
	 */
	public String getOldLei() {
		return this.oldLei;
	}

	public void setOldLei(String oldLei) {
		this.oldLei = oldLei;
	}

	public String getNewLei() {
		return this.newLei;
	}

	public void setNewLei(String newLei) {
		this.newLei = newLei;
	}

	public String getOldTaxDept() {
		return this.oldTaxDept;
	}

	public void setOldTaxDept(String oldTaxDept) {
		this.oldTaxDept = oldTaxDept;
	}

	public String getNewTaxDept() {
		return this.newTaxDept;
	}

	public void setNewTaxDept(String newTaxDept) {
		this.newTaxDept = newTaxDept;
	}

	public String getOldFirstName() {
		return this.oldFirstName;
	}

	public void setOldFirstName(String oldFirstName) {
		this.oldFirstName = oldFirstName;
	}

	public String getOldLastName() {
		return this.oldLastName;
	}

	public void setOldLastName(String oldLastName) {
		this.oldLastName = oldLastName;
	}

	public String getOldFatherName() {
		return this.oldFatherName;
	}

	public void setOldFatherName(String oldFatherName) {
		this.oldFatherName = oldFatherName;
	}

	public String getOldMotherName() {
		return this.oldMotherName;
	}

	public void setOldMotherName(String oldMotherName) {
		this.oldMotherName = oldMotherName;
	}

	public String getOldBirthDate() {
		return this.oldBirthDate;
	}

	public void setOldBirthDate(String oldBirthDate) {
		this.oldBirthDate = oldBirthDate;
	}

	public String getOldGender() {
		return this.oldGender;
	}

	public void setOldGender(String oldGender) {
		this.oldGender = oldGender;
	}

	public String getOldBirthPlace() {
		return this.oldBirthPlace;
	}

	public void setOldBirthPlace(String oldBirthPlace) {
		this.oldBirthPlace = oldBirthPlace;
	}

	public String getOldIdSerialNo() {
		return this.oldIdSerialNo;
	}

	public void setOldIdSerialNo(String oldIdSerialNo) {
		this.oldIdSerialNo = oldIdSerialNo;
	}

	public String getNewFirstName() {
		return this.newFirstName;
	}

	public void setNewFirstName(String newFirstName) {
		this.newFirstName = newFirstName;
	}

	public String getNewLastName() {
		return this.newLastName;
	}

	public void setNewLastName(String newLastName) {
		this.newLastName = newLastName;
	}

	public String getNewFatherName() {
		return this.newFatherName;
	}

	public void setNewFatherName(String newFatherName) {
		this.newFatherName = newFatherName;
	}

	public String getNewMotherName() {
		return this.newMotherName;
	}

	public void setNewMotherName(String newMotherName) {
		this.newMotherName = newMotherName;
	}

	public String getNewBirthDate() {
		return this.newBirthDate;
	}

	public void setNewBirthDate(String newBirthDate) {
		this.newBirthDate = newBirthDate;
	}

	public String getNewGender() {
		return this.newGender;
	}

	public void setNewGender(String newGender) {
		this.newGender = newGender;
	}

	public String getNewBirthPlace() {
		return this.newBirthPlace;
	}

	public void setNewBirthPlace(String newBirthPlace) {
		this.newBirthPlace = newBirthPlace;
	}

	public String getNewIdSerialNo() {
		return this.newIdSerialNo;
	}

	public void setNewIdSerialNo(String newIdSerialNo) {
		this.newIdSerialNo = newIdSerialNo;
	}

	public String getOldInvStat() {
		return this.oldInvStat;
	}

	public void setOldInvStat(String oldInvStat) {
		this.oldInvStat = oldInvStat;
	}

	public String getNewInvStat() {
		return this.newInvStat;
	}

	public void setNewInvStat(String newInvStat) {
		this.newInvStat = newInvStat;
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

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public tr.com.mkk.ksp.member.orm.Sector getOldSector() {
		return this.oldSector;
	}

	public void setOldSector(tr.com.mkk.ksp.member.orm.Sector oldSector) {
		this.oldSector = oldSector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getOldSubSector() {
		return this.oldSubSector;
	}

	public void setOldSubSector(tr.com.mkk.ksp.member.orm.SubSector oldSubSector) {
		this.oldSubSector = oldSubSector;
	}

	public tr.com.mkk.ksp.account.orm.Country getOldCountry() {
		return this.oldCountry;
	}

	public void setOldCountry(tr.com.mkk.ksp.account.orm.Country oldCountry) {
		this.oldCountry = oldCountry;
	}

	public tr.com.mkk.ksp.member.orm.Sector getNewSector() {
		return this.newSector;
	}

	public void setNewSector(tr.com.mkk.ksp.member.orm.Sector newSector) {
		this.newSector = newSector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getNewSubSector() {
		return this.newSubSector;
	}

	public void setNewSubSector(tr.com.mkk.ksp.member.orm.SubSector newSubSector) {
		this.newSubSector = newSubSector;
	}

	public tr.com.mkk.ksp.account.orm.Country getNewCountry() {
		return this.newCountry;
	}

	public void setNewCountry(tr.com.mkk.ksp.account.orm.Country newCountry) {
		this.newCountry = newCountry;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorMkkUpdate))
			return false;
		InvestorMkkUpdate castOther = (InvestorMkkUpdate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getNotificationFlag() {
		return notificationFlag;
	}

	public void setNotificationFlag(String notificationFlag) {
		this.notificationFlag = notificationFlag;
	}

	public String getOldMkFlag() {
		return oldMkFlag;
	}

	public void setOldMkFlag(String oldMkFlag) {
		this.oldMkFlag = oldMkFlag;
	}

	public String getNewMkFlag() {
		return newMkFlag;
	}

	public void setNewMkFlag(String newMkFlag) {
		this.newMkFlag = newMkFlag;
	}
}