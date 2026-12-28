package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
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
@Table(name = "ADDRESSES")
@Where(clause = "RECORD_STATUS='A'")
public class Address implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "UPD_MBR_ID_OID")
	private String updMbrIdOid;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "ADDRESS_CLASS")
	private String addressClass;

	/** persistent field */
	@NotNull(message = "[ADDRESSES] tablosundaki [ADDRESS_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "ADDRESS_TYPE")
	private String addressType;

	/** nullable persistent field */
	@Column(name = "ADDRESS1")
	private String address1;

	/** nullable persistent field */
	@Column(name = "ADDRESS2")
	private String address2;

	/** nullable persistent field */
	@Column(name = "ADDRESS3")
	private String address3;

	/** nullable persistent field */
	@Column(name = "DISTRICT")
	private String district;

	/** nullable persistent field */
	@Column(name = "TOWNSHIP")
	private String township;

	/** nullable persistent field */
	@Column(name = "PROVINCE")
	private String province;

	/** nullable persistent field */
	@Column(name = "COUNTRY_CODE")
	private String countryCode;

	/** nullable persistent field */
	@Column(name = "POSTAL_CODE")
	private String postalCode;

	/** nullable persistent field */
	@Column(name = "STATE")
	private String state;

	/** nullable persistent field */
	@Column(name = "ZIP")
	private String zip;

	/** nullable persistent field */
	@Column(name = "TEL")
	private String tel;

	/** nullable persistent field */
	@Column(name = "FAX")
	private String fax;

	/** nullable persistent field */
	@Column(name = "MOBILE")
	private String mobile;

	/** nullable persistent field */
	@Column(name = "EMAIL1")
	private String email1;

	/** nullable persistent field */
	@Column(name = "EMAIL2")
	private String email2;

	/** nullable persistent field */
	@Column(name = "EMAIL3")
	private String email3;

	/** nullable persistent field */
	@Column(name = "WEB_SITE")
	private String webSite;

	/** nullable persistent field */
	@Column(name = "CITY_ID_OID")
	private String cityIdOId;

	/** nullable persistent field */
	@Column(name = "CITY_NAME")
	private String cityName;

	/** nullable persistent field */
	@Column(name = "WARD")
	private String ward;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "LAST_CHANGE_DATE")
	private Date lastChangeDate;

	/** persistent field */
	@Column(name = "WARD_CODE")
	private String wardCode;

	/** persistent field */
	@Column(name = "STREET_CODE")
	private String streetCode;

	/** persistent field */
	@Column(name = "STREET_DESC")
	private String streetDesc;

	/** persistent field */
	@Column(name = "ADDRESS_NO")
	private String addressNo;

	/** persistent field */
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOId;
	
	/** persistent field */
	@Column(name = "MOBILE_TOKEN")
	private String mobileToken;
	
	/** nullable persistent field */
	@Column(name = "TOKEN_LAST_CHANGE_DATE")
	private Date tokenLastChangeDate;

	/** default constructor */
	public Address() {
	}

	/** minimal constructor */
	public Address(String addressType) {
		this.addressType = addressType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getUpdMbrIdOid() {
		return this.updMbrIdOid;
	}

	public void setUpdMbrIdOid(String updMbrIdOid) {
		this.updMbrIdOid = updMbrIdOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getAddressClass() {
		return this.addressClass;
	}

	public void setAddressClass(String addressClass) {
		this.addressClass = addressClass;
	}

	public String getAddressType() {
		return this.addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getAddress1() {
		return this.address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return this.address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress3() {
		return this.address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public String getDistrict() {
		return this.district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getTownship() {
		return this.township;
	}

	public void setTownship(String township) {
		this.township = township;
	}

	public String getProvince() {
		return this.province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getCountryCode() {
		return this.countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getPostalCode() {
		return this.postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getState() {
		return this.state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return this.zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getFax() {
		return this.fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail1() {
		return this.email1;
	}

	public void setEmail1(String email1) {
		this.email1 = email1;
	}

	public String getEmail2() {
		return this.email2;
	}

	public void setEmail2(String email2) {
		this.email2 = email2;
	}

	public String getEmail3() {
		return this.email3;
	}

	public void setEmail3(String email3) {
		this.email3 = email3;
	}

	public String getWebSite() {
		return this.webSite;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public String getCityIdOId() {
		return this.cityIdOId;
	}

	public void setCityIdOId(String cityIdOId) {
		this.cityIdOId = cityIdOId;
	}

	public String getCityName() {
		return this.cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getWard() {
		return this.ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public String getWardCode() {
		return wardCode;
	}

	public void setWardCode(String wardCode) {
		this.wardCode = wardCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getLastChangeDate() {
		return this.lastChangeDate;
	}

	public void setLastChangeDate(Date lastChangeDate) {
		this.lastChangeDate = lastChangeDate;
	}

	public String getStreetCode() {
		return streetCode;
	}

	public void setStreetCode(String streetCode) {
		this.streetCode = streetCode;
	}

	public String getStreetDesc() {
		return streetDesc;
	}

	public void setStreetDesc(String streetDesc) {
		this.streetDesc = streetDesc;
	}

	public String getAddressNo() {
		return addressNo;
	}

	public void setAddressNo(String addressNo) {
		this.addressNo = addressNo;
	}

	public String getCountyCodeOId() {
		return countyCodeOId;
	}

	public void setCountyCodeOId(String countyCodeOId) {
		this.countyCodeOId = countyCodeOId;
	}
	
	public String getMobileToken() {
		return mobileToken;
	}

	public void setMobileToken(String mobileToken) {
		this.mobileToken = mobileToken;
	}
	
	public Date getTokenLastChangeDate() {
		return this.tokenLastChangeDate;
	}

	public void setTokenLastChangeDate(Date tokenLastChangeDate) {
		this.tokenLastChangeDate = tokenLastChangeDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Address))
			return false;
		Address castOther = (Address) other;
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