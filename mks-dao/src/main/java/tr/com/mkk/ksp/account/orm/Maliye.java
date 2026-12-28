package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.sql.Clob;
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
@Table(name = "MALIYE")
@Where(clause = "RECORD_STATUS='A'")
public class Maliye implements Serializable {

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
	@NotNull(message = "[MALIYE] tablosundaki [TAX_NO] kolonu zorunlu bir alandır.")
	@Column(name = "TAX_NO")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "TAX_CODE")
	private String taxCode;

	/** nullable persistent field */
	@Column(name = "TAX_OFFICE_NAME")
	private String taxOfficeName;

	/** nullable persistent field */
	@Column(name = "COMPANY_TYPE")
	private String companyType;

	/** nullable persistent field */
	@Column(name = "WORK_START_DATE")
	private Date workStartDate;

	/** nullable persistent field */
	@Column(name = "WORK_END_DATE")
	private Date workEndDate;

	/** nullable persistent field */
	@Column(name = "ACTIVE_ABANDONMENT_INFO")
	private String activeAbandonmentInfo;

	/** nullable persistent field */
	@Column(name = "POTANTIAL_MI")
	private String potantialMi;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE")
	private String errCode;

	/** nullable persistent field */
	@Column(name = "HOME_CITY")
	private String homeCity;

	/** nullable persistent field */
	@Column(name = "HOME_COUNTY")
	private String homeCounty;

	/** nullable persistent field */
	@Column(name = "HOME_ADDRESS")
	private String homeAddress;

	/** nullable persistent field */
	@Column(name = "WORK_CITY")
	private String workCity;

	/** nullable persistent field */
	@Column(name = "WORK_COUNTY")
	private String workCounty;

	/** nullable persistent field */
	@Column(name = "WORK_ADDRESS")
	private String workAddress;

	/** nullable persistent field */
	@Column(name = "JOB_CODE_NAME")
	private Clob jobCodeName;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	@Column(name = "FATHER_NAME")
	private String fatherName;

	@Column(name = "BIRTH_PLACE")
	private String birthPlace;

	@Column(name = "BIRTH_DATE")
	private String birthDate;

	@Column(name = "READ")
	private String read;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** full constructor */
	public Maliye(String taxNo, String firstName, String lastName, String title, String recordStatus,  
	         String fatherName, String birthPlace, String birthDate, String taxCode, String taxOfficeName, String companyType, Date workStartDate, Date workEndDate,
	        String activeAbandonmentInfo, String potantialMi, String errCode, String homeCity, String homeCounty, String homeAddress, String workCity, String workCounty, String workAddress,
	        Clob jobCodeName, String read) {
		this.taxNo = taxNo;
		this.firstName = firstName;
		this.lastName = lastName;
		this.title = title;
		this.recordStatus = recordStatus;
		this.fatherName = fatherName;
		this.birthDate = birthDate;
		this.birthPlace = birthPlace;
		this.taxCode = taxCode;
		this.taxOfficeName = taxOfficeName;
		this.companyType = companyType;
		this.workStartDate = workStartDate;
		this.workEndDate = workEndDate;
		this.activeAbandonmentInfo = activeAbandonmentInfo;
		this.potantialMi = potantialMi;
		this.errCode = errCode;
		this.homeCity = homeCity;
		this.homeCounty = homeCounty;
		this.homeAddress = homeAddress;
		this.workCity = workCity;
		this.workCounty = workCounty;
		this.workAddress = workAddress;
		this.jobCodeName = jobCodeName;
		this.read = read;
	}

	/** default constructor */
	public Maliye() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Maliye))
			return false;
		Maliye castOther = (Maliye) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getTaxOfficeName() {
		return taxOfficeName;
	}

	public void setTaxOfficeName(String taxOfficeName) {
		this.taxOfficeName = taxOfficeName;
	}

	public String getCompanyType() {
		return companyType;
	}

	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}

	public void setWorkStartDate(Date workStartDate) {
		this.workStartDate = workStartDate;
	}

	public Date getWorkStartDate() {
		return workStartDate;
	}

	public void setWorkEndDate(Date workEndDate) {
		this.workEndDate = workEndDate;
	}

	public Date getWorkEndDate() {
		return workEndDate;
	}

	public void setActiveAbandonmentInfo(String activeAbandonmentInfo) {
		this.activeAbandonmentInfo = activeAbandonmentInfo;
	}

	public String getActiveAbandonmentInfo() {
		return activeAbandonmentInfo;
	}

	public void setPotantialMi(String potantialMi) {
		this.potantialMi = potantialMi;
	}

	public String getPotantialMi() {
		return potantialMi;
	}

	public void setErrCode(String errCode) {
		this.errCode = errCode;
	}

	public String getErrCode() {
		return errCode;
	}

	public void setHomeCity(String homeCity) {
		this.homeCity = homeCity;
	}

	public String getHomeCity() {
		return homeCity;
	}

	public void setHomeCounty(String homeCounty) {
		this.homeCounty = homeCounty;
	}

	public String getHomeCounty() {
		return homeCounty;
	}

	public void setHomeAddress(String homeAddress) {
		this.homeAddress = homeAddress;
	}

	public String getHomeAddress() {
		return homeAddress;
	}

	public void setWorkCity(String workCity) {
		this.workCity = workCity;
	}

	public String getWorkCity() {
		return workCity;
	}

	public void setWorkCounty(String workCounty) {
		this.workCounty = workCounty;
	}

	public String getWorkCounty() {
		return workCounty;
	}

	public void setWorkAddress(String workAddress) {
		this.workAddress = workAddress;
	}

	public String getWorkAddress() {
		return workAddress;
	}

	public void setJobCodeName(Clob jobCodeName) {
		this.jobCodeName = jobCodeName;
	}

	public Clob getJobCodeName() {
		return jobCodeName;
	}

	public String getRead() {
		return read;
	}

	public void setRead(String read) {
		this.read = read;
	}

}
