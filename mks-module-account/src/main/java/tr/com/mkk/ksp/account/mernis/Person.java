package tr.com.mkk.ksp.account.mernis;

import java.io.Serializable;

/**
 * Mernis info
 */
public class Person implements Serializable {

	private static final long serialVersionUID = 5633453322715292931L;

	private String firstName;
	private String lastName;
	private Long mernis;
	private String fatherName;
	private String motherName;
	private String birthDate;
	private String deathDate;
	private String gender;
	private String birthPlace;
	private String maritalStat;
	private String religion;
	private String bloodType;
	private int nufKayitIl;
	private String nufKayitIlce;
	private String nufKayitMahKoy;
	private String volumeNo;
	private String familyRowNo;
	private String rowNo;
	private int errCode;
	private String errDesc;
	private String durum;
	private String identityType;
	private String idSerial;

	public String getDurum() {
		return durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public int getErrCode() {
		return errCode;
	}

	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}

	public String getErrDesc() {
		return errDesc;
	}

	public void setErrDesc(String errDesc) {
		this.errDesc = errDesc;
	}

	public static final String ERR_INVALID_MERNIS_DESC = "TC Kimlik No veya Dogum Tarihi Geçersiz";
	public static final int ERR_SUCCESS = 0;

	public String getGender() {
		return gender;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Long getMernis() {
		return mernis;
	}

	public void setMernis(Long mernis) {
		this.mernis = mernis;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 *  
	 */
	public Person() {
		super();
	}

	public String getBirthDate() {
		return birthDate;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public String getBloodType() {
		return bloodType;
	}

	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
	}

	public String getFamilyRowNo() {
		return familyRowNo;
	}

	public void setFamilyRowNo(String familyRowNo) {
		this.familyRowNo = familyRowNo;
	}

	public String getMaritalStat() {
		return maritalStat;
	}

	public void setMaritalStat(String maritalStat) {
		this.maritalStat = maritalStat;
	}

	public int getNufKayitIl() {
		return nufKayitIl;
	}

	public void setNufKayitIl(int nufKayitIl) {
		this.nufKayitIl = nufKayitIl;
	}

	public String getNufKayitIlce() {
		return nufKayitIlce;
	}

	public void setNufKayitIlce(String nufKayitIlce) {
		this.nufKayitIlce = nufKayitIlce;
	}

	public String getReligion() {
		return religion;
	}

	public void setReligion(String religion) {
		this.religion = religion;
	}

	public String getRowNo() {
		return rowNo;
	}

	public void setRowNo(String rowNo) {
		this.rowNo = rowNo;
	}

	public String getVolumeNo() {
		return volumeNo;
	}

	public void setVolumeNo(String volumeNo) {
		this.volumeNo = volumeNo;
	}

	public String getNufKayitMahKoy() {
		return nufKayitMahKoy;
	}

	public void setNufKayitMahKoy(String nufKayitMahKoy) {
		this.nufKayitMahKoy = nufKayitMahKoy;
	}

	public String getDeathDate() {
		return deathDate;
	}

	public void setDeathDate(String deathDate) {
		this.deathDate = deathDate;
	}

	public String getIdentityType() {
		return identityType;
	}

	public void setIdentityType(String identityType) {
		this.identityType = identityType;
	}

	public String getIdSerial() {
		return idSerial;
	}

	public void setIdSerial(String idSerial) {
		this.idSerial = idSerial;
	}

}