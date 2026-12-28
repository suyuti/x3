package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MERNIS")
@Where(clause = "RECORD_STATUS='A'")
public class Mernis implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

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
	@NotNull(message = "[MERNIS] tablosundaki [NUF_KAYIT_IL] kolonu zorunlu bir alandır.")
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
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** nullable persistent field */
	@Column(name = "DURUM")
	private String durum;

	/** nullable persistent field */
	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	/** nullable persistent field */
	@Column(name = "MK_FLAG")
	private String mkFlag;

	/** full constructor */
	public Mernis(BigDecimal mernis, String firstName, String lastName, String fatherName, String motherName, String birthDate, String gender,
	        String birthPlace, String maritalStat, String religion, String bloodType, int nufKayitIl, String nufKayitIlce, String nufKayitMahKoy,
	        String volumeNo, String familyRowNo, String rowNo, String issuedAt, String reasonOfIssue, String idSerial, String idSerialNo,
	        String verilisTarihi, String recordStatus,    String durum,
	        String countryCodeOid) {
		this.mernis = mernis;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.birthDate = birthDate;
		this.gender = gender;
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
		this.recordStatus = recordStatus;

		this.durum = durum;
		this.countryCodeOid = countryCodeOid;
	}

	/** default constructor */
	public Mernis() {
	}

	/** minimal constructor */
	public Mernis(int nufKayitIl) {
		this.nufKayitIl = nufKayitIl;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getDurum() {
		return this.durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public String getCountryCodeOid() {
		return countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getMkFlag() {
		return mkFlag;
	}

	public void setMkFlag(String mkFlag) {
		this.mkFlag = mkFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Mernis))
			return false;
		Mernis castOther = (Mernis) other;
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
