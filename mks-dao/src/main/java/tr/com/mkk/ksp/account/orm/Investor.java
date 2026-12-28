package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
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
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTORS")
@Where(clause = "RECORD_STATUS='A'")
public class Investor implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[INVESTORS] tablosundaki [REGISTRY_NO] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO")
	private int registryNo;

	/** persistent field */
	@NotNull(message = "[INVESTORS] tablosundaki [FOREIGN_FLG] kolonu zorunlu bir alandır.")
	@Column(name = "FOREIGN_FLG")
	private String foreignFlg;

	/** persistent field */
	@NotNull(message = "[INVESTORS] tablosundaki [GERCEK_TUZEL] kolonu zorunlu bir alandır.")
	@Column(name = "GERCEK_TUZEL")
	private String gercekTuzel;

	/** nullable persistent field */
	@Column(name = "TAXPAYER_TYPE")
	private String taxpayerType;

	/** nullable persistent field */
	@Column(name = "IDENTITY_TYPE")
	private String identityType;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private BigDecimal mernis;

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
	@Column(name = "GENDER")
	private String gender;

	/** nullable persistent field */
	@Column(name = "TAX_NO")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "OLD_TAX_NO")
	private String oldTaxNo;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "TAX_DEPT")
	private String taxDept;

	/** nullable persistent field */
	@Column(name = "LEI")
	private String lei;

	/** nullable persistent field */
	@Column(name = "INV_STAT")
	private String invStat;

	/** nullable persistent field */
	@Column(name = "CH_MBR_CODE")
	private String chMbrCode;

	/** nullable persistent field */
	@Column(name = "BIRTH_PLACE")
	private String birthPlace;

	/** nullable persistent field */
	@Column(name = "MARITAL_STAT")
	private String maritalStat;

	/** nullable persistent field */
	@Column(name = "RELIGION")
	private String religion;

	/** nullable persistent field */
	@Column(name = "BLOOD_TYPE")
	private String bloodType;

	/** persistent field */
	@Column(name = "NUF_KAYIT_IL")
	private int nufKayitIl;

	/** nullable persistent field */
	@Column(name = "NUF_KAYIT_ILCE")
	private String nufKayitIlce;

	/** nullable persistent field */
	@Column(name = "NUF_KAYIT_MAH_KOY")
	private String nufKayitMahKoy;

	/** nullable persistent field */
	@Column(name = "VOLUME_NO")
	private String volumeNo;

	/** nullable persistent field */
	@Column(name = "FAMILY_ROW_NO")
	private String familyRowNo;

	/** nullable persistent field */
	@Column(name = "ROW_NO")
	private String rowNo;

	/** nullable persistent field */
	@Column(name = "ISSUED_AT")
	private String issuedAt;

	/** nullable persistent field */
	@Column(name = "REASON_OF_ISSUE")
	private String reasonOfIssue;

	/** nullable persistent field */
	@Column(name = "ID_SERIAL")
	private String idSerial;

	/** nullable persistent field */
	@Column(name = "ID_SERIAL_NO")
	private String idSerialNo;

	/** nullable persistent field */
	@Column(name = "VERILIS_TARIHI")
	@Convert(converter = DateStringConverter.class)
	private String verilisTarihi;

	/** nullable persistent field */
	@Column(name = "MAIDEN_LASTNAME")
	private String maidenLastname;

	/** nullable persistent field */
	@NotNull(message = "[INVESTORS] tablosundaki [QUALIFICATION_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "QUALIFICATION_STAT")
	private String qualificationStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** nullable persistent field */
	@Column(name = "REGNO_DATE")
	private Date regNoDate;

	/** nullable persistent field */
	@Column(name = "REGNO_UPDATE_DATE")
	private Date regNoUpdateDate;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SECTOR_CODE_OID")
	private Sector sector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SUB_SECTOR_CODE_OID")
	private SubSector subSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CITY_CODE_OID")
	private City city;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COUNTRY_CODE_OID")
	private Country country;

	/** persistent field */
	@OneToMany(mappedBy = "investor", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<AccountIdentity> accountIdentities;

	/** persistent field */
	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "REGISTRY_NO_OID")
	@Where(clause = "RECORD_STATUS='A'")
	private Set<Address> address;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REG_CREATOR_MBR_ID_OID")
	private Member registryCreatorMember;

	@Column(name = "MK_FLAG")
	private String mkFlag;

	@Column(name = "MERSIS")
	private String mersis;

	@Column(name = "MERSIS_TITLE")
	private String mersisTitle;

	@Column(name = "MERSIS_STAT")
	private String mersisStat;

	/** nullable persistent field */
	@Column(name = "QUERY_DATE")
	private Date queryDate;

	/** full constructor */
	public Investor(int registryNo, String foreignFlg, String gercekTuzel, String taxpayerType, String identityType, String firstName,
	        String lastName, BigDecimal mernis, String fatherName, String motherName, String birthDate, String gender, String taxNo, String oldTaxNo, String title, String taxDept, String lei,
	        String invStat,
	        String chMbrCode, String birthPlace, String maritalStat, String religion, String bloodType, int nufKayitIl, String nufKayitIlce,
	        String nufKayitMahKoy, String volumeNo, String familyRowNo, String rowNo, String issuedAt, String reasonOfIssue, String idSerial,
	        String idSerialNo, String verilisTarihi, String maidenLastname, String recordStatus,  
	         tr.com.mkk.ksp.member.orm.Sector sector, tr.com.mkk.ksp.member.orm.SubSector subSector,
	        tr.com.mkk.ksp.account.orm.City city, Set accountIdentities, Set address, String mersis, String mersisTitle) {
		this.registryNo = registryNo;
		this.foreignFlg = foreignFlg;
		this.gercekTuzel = gercekTuzel;
		this.taxpayerType = taxpayerType;
		this.identityType = identityType;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mernis = mernis;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.birthDate = birthDate;
		this.gender = gender;
		this.taxNo = taxNo;
		this.oldTaxNo = oldTaxNo;
		this.title = title;
		this.taxDept = taxDept;
		this.lei = lei;
		this.invStat = invStat;
		this.chMbrCode = chMbrCode;
		this.birthPlace = birthPlace;
		this.maritalStat = maritalStat;
		this.religion = religion;
		this.bloodType = bloodType;
		this.nufKayitIl = nufKayitIl;
		this.nufKayitIlce = nufKayitIlce;
		this.nufKayitMahKoy = nufKayitMahKoy;
		this.volumeNo = volumeNo;
		this.familyRowNo = familyRowNo;
		this.rowNo = rowNo;
		this.issuedAt = issuedAt;
		this.reasonOfIssue = reasonOfIssue;
		this.idSerial = idSerial;
		this.idSerialNo = idSerialNo;
		this.verilisTarihi = verilisTarihi;
		this.maidenLastname = maidenLastname;
		this.recordStatus = recordStatus;

		this.sector = sector;
		this.subSector = subSector;
		this.city = city;
		this.accountIdentities = accountIdentities;
		this.address = address;
		this.mersis = mersis;
		this.mersisTitle = mersisTitle;
	}

	/** default constructor */
	public Investor() {
		setNufKayitIl(0);
	}

	/** minimal constructor */
	public Investor(int registryNo, String foreignFlg, String gercekTuzel, int nufKayitIl, Set accountIdentities, Set address) {
		this.registryNo = registryNo;
		this.foreignFlg = foreignFlg;
		this.gercekTuzel = gercekTuzel;
		this.nufKayitIl = nufKayitIl;
		this.accountIdentities = accountIdentities;
		this.address = address;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMersis() {
		return this.mersis;
	}

	public void setMersis(String mersis) {
		this.mersis = mersis;
	}

	public String getMersisTitle() {
		return this.mersisTitle;
	}

	public void setMersisTitle(String mersisTitle) {
		this.mersisTitle = mersisTitle;
	}

	public int getRegistryNo() {
		return this.registryNo;
	}

	public void setRegistryNo(int registryNo) {
		this.registryNo = registryNo;
	}

	public String getForeignFlg() {
		return this.foreignFlg;
	}

	public void setForeignFlg(String foreignFlg) {
		this.foreignFlg = foreignFlg;
	}

	public String getGercekTuzel() {
		return this.gercekTuzel;
	}

	public void setGercekTuzel(String gercekTuzel) {
		this.gercekTuzel = gercekTuzel;
	}

	public String getTaxpayerType() {
		return this.taxpayerType;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public String getIdentityType() {
		return this.identityType;
	}

	public void setIdentityType(String identityType) {
		this.identityType = identityType;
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

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public String getMersisStat() {
		return mersisStat;
	}

	public void setMersisStat(String mersisStat) {
		this.mersisStat = mersisStat;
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

	public String getGender() {
		return this.gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getOldTaxNo() {
		return this.oldTaxNo;
	}

	public void setOldTaxNo(String oldTaxNo) {
		this.oldTaxNo = oldTaxNo;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTaxDept() {
		return this.taxDept;
	}

	public void setTaxDept(String taxDept) {
		this.taxDept = taxDept;
	}

	public String getLei() {
		return this.lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	public String getInvStat() {
		return this.invStat;
	}

	public void setInvStat(String invStat) {
		this.invStat = invStat;
	}

	public String getChMbrCode() {
		return this.chMbrCode;
	}

	public void setChMbrCode(String chMbrCode) {
		this.chMbrCode = chMbrCode;
	}

	public String getBirthPlace() {
		return this.birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public String getMaritalStat() {
		return this.maritalStat;
	}

	public void setMaritalStat(String maritalStat) {
		this.maritalStat = maritalStat;
	}

	public String getReligion() {
		return this.religion;
	}

	public void setReligion(String religion) {
		this.religion = religion;
	}

	public String getBloodType() {
		return this.bloodType;
	}

	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
	}

	public int getNufKayitIl() {
		return this.nufKayitIl;
	}

	public void setNufKayitIl(int nufKayitIl) {
		this.nufKayitIl = nufKayitIl;
	}

	public String getNufKayitIlce() {
		return this.nufKayitIlce;
	}

	public void setNufKayitIlce(String nufKayitIlce) {
		this.nufKayitIlce = nufKayitIlce;
	}

	public String getNufKayitMahKoy() {
		return this.nufKayitMahKoy;
	}

	public void setNufKayitMahKoy(String nufKayitMahKoy) {
		this.nufKayitMahKoy = nufKayitMahKoy;
	}

	public String getVolumeNo() {
		return this.volumeNo;
	}

	public void setVolumeNo(String volumeNo) {
		this.volumeNo = volumeNo;
	}

	public String getFamilyRowNo() {
		return this.familyRowNo;
	}

	public void setFamilyRowNo(String familyRowNo) {
		this.familyRowNo = familyRowNo;
	}

	public String getRowNo() {
		return this.rowNo;
	}

	public void setRowNo(String rowNo) {
		this.rowNo = rowNo;
	}

	public String getIssuedAt() {
		return this.issuedAt;
	}

	public void setIssuedAt(String issuedAt) {
		this.issuedAt = issuedAt;
	}

	public String getReasonOfIssue() {
		return this.reasonOfIssue;
	}

	public void setReasonOfIssue(String reasonOfIssue) {
		this.reasonOfIssue = reasonOfIssue;
	}

	public String getIdSerial() {
		return this.idSerial;
	}

	public void setIdSerial(String idSerial) {
		this.idSerial = idSerial;
	}

	public String getIdSerialNo() {
		return this.idSerialNo;
	}

	public void setIdSerialNo(String idSerialNo) {
		this.idSerialNo = idSerialNo;
	}

	public String getVerilisTarihi() {
		return this.verilisTarihi;
	}

	public void setVerilisTarihi(String verilisTarihi) {
		this.verilisTarihi = verilisTarihi;
	}

	public String getMaidenLastname() {
		return this.maidenLastname;
	}

	public void setMaidenLastname(String maidenLastname) {
		this.maidenLastname = maidenLastname;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Sector getSector() {
		return this.sector;
	}

	public void setSector(tr.com.mkk.ksp.member.orm.Sector sector) {
		this.sector = sector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getSubSector() {
		return this.subSector;
	}

	public void setSubSector(tr.com.mkk.ksp.member.orm.SubSector subSector) {
		this.subSector = subSector;
	}

	public tr.com.mkk.ksp.account.orm.City getCity() {
		return this.city;
	}

	public void setCity(tr.com.mkk.ksp.account.orm.City city) {
		this.city = city;
	}

	public tr.com.mkk.ksp.account.orm.Country getCountry() {
		return this.country;
	}

	public void setCountry(tr.com.mkk.ksp.account.orm.Country country) {
		this.country = country;
	}

	public Set getAccountIdentities() {
		return this.accountIdentities;
	}

	public void setAccountIdentities(Set accountIdentities) {
		this.accountIdentities = accountIdentities;
	}

	public Set getAddress() {
		return this.address;
	}

	public void setAddress(Set address) {
		this.address = address;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Investor))
			return false;
		Investor castOther = (Investor) other;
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
	 * @return Returns the regNoDate.
	 */
	public Date getRegNoDate() {
		return regNoDate;
	}

	/**
	 * @param regNoDate The regNoDate to set.
	 */
	public void setRegNoDate(Date regNoDate) {
		this.regNoDate = regNoDate;
	}

	/**
	 * @return Returns the regNoUpdateDate.
	 */
	public Date getRegNoUpdateDate() {
		return regNoUpdateDate;
	}

	/**
	 * @param regNoUpdateDate The regNoUpdateDate to set.
	 */
	public void setRegNoUpdateDate(Date regNoUpdateDate) {
		this.regNoUpdateDate = regNoUpdateDate;
	}

	/**
	 * @return Returns the registryCreatorMember.
	 */
	public Member getRegistryCreatorMember() {
		return registryCreatorMember;
	}

	/**
	 * @param registryCreatorMember The registryCreatorMember to set.
	 */
	public void setRegistryCreatorMember(Member registryCreatorMember) {
		this.registryCreatorMember = registryCreatorMember;
	}

	public String getQualificationStat() {
		return qualificationStat;
	}

	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}

	public String getMkFlag() {
		return mkFlag;
	}

	public void setMkFlag(String mkFlag) {
		this.mkFlag = mkFlag;
	}

	public Date getQueryDate() {
		return queryDate;
	}

	public void setQueryDate(Date queryDate) {
		this.queryDate = queryDate;
	}
}
