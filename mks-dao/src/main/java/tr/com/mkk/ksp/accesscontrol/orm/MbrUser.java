package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksCacheableColumn;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "MbrUserCache", cacheLoadTime = CacheLoadTime.ON_DEMAND, cacheLoadType = CacheLoadType.PARTIAL)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USERS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUser implements Serializable {

	private static final long serialVersionUID = 8473842105508350426L;

	/** identifier field */
	@MksCacheableColumn
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@MksDisplayField(header = "Kullanıcı kodu")
	@MksIndexedField
	@MksCacheableColumn
	@NotNull(message = "[MBR_USERS] tablosundaki [MBR_USERCODE] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE")
	private String mbrUsercode;

	/** nullable persistent field */
	@MksCacheableColumn
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USER_TYPE")
	private MbrUserType mbrUserType;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "OP_STAT")
	private String opStat;

	@MksCacheableColumn
	@Column(name = "OP_STAT_SUB_TYPE")
	private String opStatSubType;

	/** nullable persistent field */
	@MksDisplayField(header = "Ad")
	@MksCacheableColumn
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@MksDisplayField(header = "Soyad")
	@MksCacheableColumn
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "USER_TITLE")
	private String title;

	/** nullable persistent field */
	@MksDisplayField(header = "Kimlik No")
	@MksCacheableColumn
	@MksIndexedField
	@Column(name = "MERNIS")
	private Long mernis;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "TEL")
	private String tel;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "EMAIL")
	private String email;

	/** nullable persistent field */
	@Column(name = "LAST_PWD_CHANGE")
	private Date lastPaswChange;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "FAILED_LOGIN_CNT")
	private int failedLoginCount;

	/** nullable persistent field */
	@MksCacheableColumn
	@NotNull(message = "[MBR_USERS] tablosundaki [PWD_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "PWD_STAT")
	private String pswdStat;

	/** nullable persistent field */
	@Column(name = "PWD")
	private String passwd;

	/** nullable persistent field */
	@MksCacheableColumn
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "MBR_TITLE")
	private String mbrTitle;

	/** nullable persisten field */
	@MksCacheableColumn
	@Column(name = "AGENT_TYPE_OID")
	private String agentTypeOid;

	@MksCacheableColumn
	@Column(name = "PASS_FLAG")
	private String passFlag;

	@MksCacheableColumn
	@Column(name = "PORTAL_USER")
	private String portalUser;

	@MksCacheableColumn
	@Column(name = "EGKS_USER")
	private String egksUser;

	@MksCacheableColumn
	@Column(name = "OCSP_CHECK")
	private String ocspCheck;

	@MksCacheableColumn
	@Column(name = "VERIFY")
	private String verify;

	@MksCacheableColumn
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DEPARTMENT_OID")
	private Department departmentInfo;

	@Column(name = "NATIONALITY")
	private String nationality;

	@Column(name = "BIRTH_PLACE")
	private String birthPlace;

	@Column(name = "BIRTH_DATE")
	private String birthDate;

	@Column(name = "MOTHER_NAME")
	private String motherName;

	@Column(name = "FATHER_NAME")
	private String fatherName;

	@Column(name = "IDENTITY_TYPE")
	private String identityType;

	@Column(name = "ID_SERIAL")
	private String idSerial;

	@Column(name = "MERNIS_FLAG")
	private String mrnsFlag;
	
	@Column(name = "CERT_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String certEndDate;

	/**
	 * @return Returns the mbrTitle.
	 */
	public String getMbrTitle() {
		return mbrTitle;
	}

	/**
	 * @param mbrTitle The mbrTitle to set.
	 */
	public void setMbrTitle(String mbrTitle) {
		this.mbrTitle = mbrTitle;
	}

	/** default constructor */
	public MbrUser() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrUsercode() {
		return this.mbrUsercode;
	}

	public void setMbrUsercode(String mbrUsercode) {
		this.mbrUsercode = mbrUsercode;
	}

	public MbrUserType getMbrUserType() {
		return this.mbrUserType;
	}

	public void setMbrUserType(MbrUserType mbrUserType) {
		this.mbrUserType = mbrUserType;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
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

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Long getMernis() {
		return this.mernis;
	}

	public void setMernis(Long mernis) {
		this.mernis = mernis;
	}

	public String getCountryCodeOid() {
		return this.countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getLastPaswChange() {
		return this.lastPaswChange;
	}

	public void setLastPaswChange(Date lastPaswChange) {
		this.lastPaswChange = lastPaswChange;
	}

	public int getFailedLoginCount() {
		return this.failedLoginCount;
	}

	public void setFailedLoginCount(int failedLoginCount) {
		this.failedLoginCount = failedLoginCount;
	}

	public String getPswdStat() {
		return this.pswdStat;
	}

	public void setPswdStat(String pswdStat) {
		this.pswdStat = pswdStat;
	}

	public String getPasswd() {
		return this.passwd;
	}

	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAgentTypeOid() {
		return agentTypeOid;
	}

	public void setAgentTypeOid(String agentTypeOid) {
		this.agentTypeOid = agentTypeOid;
	}

	public String getVerify() {
		return verify;
	}

	public void setVerify(String verify) {
		this.verify = verify;
	}

	public String getByColumnName(String columnName) {

		if (columnName.equals("objid"))
			return this.objid;
		if (columnName.equals("mbrUsercode"))
			return this.mbrUsercode;
		if (columnName.equals("mbrUserType"))
			return this.mbrUserType.getUserMbrType();
		if (columnName.equals("mbrIdOid"))
			return this.mbrIdOid;
		String opStatSubType = null != getOpStatSubType() ? getOpStatSubType() : "";
		// if(columnName.equals("opStat")) return this.opStat+opStatSubType;
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("REASON"))
			return opStatSubType;
		if (columnName.equals("firstName"))
			return this.firstName;
		if (columnName.equals("lastName"))
			return this.lastName;
		if (columnName.equals("title"))
			return this.title;
		if (columnName.equals("mernis")) {
			if (mernis == null)
				return "";
			return mernis.toString();
		}
		if (columnName.equals("countryCodeOid"))
			return this.countryCodeOid;
		if (columnName.equals("tel"))
			return this.tel;
		if (columnName.equals("email"))
			return this.email;
		if (columnName.equals("lastPaswChange"))
			return this.lastPaswChange.toString();
		if (columnName.equals("failedLoginCount"))
			return Integer.toString(this.failedLoginCount);
		if (columnName.equals("pswdStat"))
			return this.pswdStat;
		if (columnName.equals("passwd"))
			return this.passwd;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;
		if (columnName.equals("agentTypeOid"))
			return this.agentTypeOid;
		if (columnName.equals("mbrTitle"))
			return this.mbrTitle;
		if (columnName.equals("portalUser"))
			return this.portalUser;
		if (columnName.equals("EGKSUser"))
			return this.egksUser;
		if (columnName.equals("CertEndDate"))
			return this.certEndDate;
		
		return "getByColumnName set edilmiyor";

	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrUser))
			return false;
		MbrUser castOther = (MbrUser) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public String getOpStatSubType() {
		return opStatSubType;
	}

	public void setOpStatSubType(String opStatSubType) {
		this.opStatSubType = opStatSubType;
	}

	public Department getDepartmentInfo() {
		return departmentInfo;
	}

	public void setDepartmentInfo(Department departmentInfo) {
		this.departmentInfo = departmentInfo;
	}

	public String getPassFlag() {
		return passFlag;
	}

	public void setPassFlag(String passFlag) {
		this.passFlag = passFlag;
	}

	public String getPortalUser() {
		return portalUser;
	}

	public void setPortalUser(String portalUser) {
		this.portalUser = portalUser;
	}

	public String getEgksUser() {
		return egksUser;
	}

	public void setEgksUser(String egksUser) {
		this.egksUser = egksUser;
	}

	public String getOcspCheck() {
		return ocspCheck;
	}

	public void setOcspCheck(String ocspCheck) {
		this.ocspCheck = ocspCheck;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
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

	public String getMrnsFlag() {
		return mrnsFlag;
	}

	public void setMrnsFlag(String mrnsFlag) {
		this.mrnsFlag = mrnsFlag;
	}

	public String getCertEndDate() {
		return certEndDate;
	}

	public void setCertEndDate(String certEndDate) {
		this.certEndDate = certEndDate;
	}

}