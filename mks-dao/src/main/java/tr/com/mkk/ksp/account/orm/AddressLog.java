package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
/**
 * @author otortop
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ADDRESS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class AddressLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "UPD_MBR_ID_OID")
	private String updMbrIdOid;

	/** nullable persistent field */
	@Column(name = "ADDRESS_CLASS")
	private String addressClass;

	/** persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** persistent field */
	@NotNull(message = "[ADDRESS_LOGS] tablosundaki [ADDRESS_TYPE] kolonu zorunlu bir alandır.")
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
	@Column(name = "WARD_CODE")
	private String wardCode;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_SEQ_NO")
	private BigDecimal entryMsgSeqNo;

	/** nullable persistent field */
	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	/** nullable persistent field */
	@Column(name = "APPROVE_MSG_SEQ_NO")
	private BigDecimal approveMsgSeqNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ADDRESS_OID")
	private Address logsAddress;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "TAXOFFICE")
	private String taxOffice;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SEND_MBR_ID_OID")
	private Member sendMember;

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

	/** full constructor */
	public AddressLog(String csdAccIdOid, String mbrIdOid, String registryNoOid, String updMbrIdOid, String addressClass, Date opDate,
	        String addressType, String address1, String address2, String address3, String district, String township, String province,
	        String countryCode, String postalCode, String state, String zip, String tel, String fax, String mobile, String email1, String email2,
	        String email3, String webSite, String cityIdOId, String cityName, String ward, String entryMsgIdOid, BigDecimal entryMsgSeqNo,
	        String approveMsgIdOid, BigDecimal approveMsgSeqNo, String recordStatus, tr.com.mkk.ksp.account.orm.Address logsAddress) {
		this.csdAccIdOid = csdAccIdOid;
		this.mbrIdOid = mbrIdOid;
		this.registryNoOid = registryNoOid;
		this.updMbrIdOid = updMbrIdOid;
		this.addressClass = addressClass;
		this.opDate = opDate;
		this.addressType = addressType;
		this.address1 = address1;
		this.address2 = address2;
		this.address3 = address3;
		this.district = district;
		this.township = township;
		this.province = province;
		this.countryCode = countryCode;
		this.postalCode = postalCode;
		this.state = state;
		this.zip = zip;
		this.tel = tel;
		this.fax = fax;
		this.mobile = mobile;
		this.email1 = email1;
		this.email2 = email2;
		this.email3 = email3;
		this.webSite = webSite;
		this.cityIdOId = cityIdOId;
		this.cityName = cityName;
		this.ward = ward;
		this.entryMsgIdOid = entryMsgIdOid;
		this.entryMsgSeqNo = entryMsgSeqNo;
		this.approveMsgIdOid = approveMsgIdOid;
		this.approveMsgSeqNo = approveMsgSeqNo;
		this.recordStatus = recordStatus;
		this.logsAddress = logsAddress;
	}

	/** default constructor */
	public AddressLog() {
	}

	/** minimal constructor */
	public AddressLog(Date opDate, String addressType) {
		this.opDate = opDate;
		this.addressType = addressType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getUpdMbrIdOid() {
		return this.updMbrIdOid;
	}

	public void setUpdMbrIdOid(String updMbrIdOid) {
		this.updMbrIdOid = updMbrIdOid;
	}

	public String getAddressClass() {
		return this.addressClass;
	}

	public void setAddressClass(String addressClass) {
		this.addressClass = addressClass;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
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

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public BigDecimal getEntryMsgSeqNo() {
		return this.entryMsgSeqNo;
	}

	public void setEntryMsgSeqNo(BigDecimal entryMsgSeqNo) {
		this.entryMsgSeqNo = entryMsgSeqNo;
	}

	public String getApproveMsgIdOid() {
		return this.approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public BigDecimal getApproveMsgSeqNo() {
		return this.approveMsgSeqNo;
	}

	public void setApproveMsgSeqNo(BigDecimal approveMsgSeqNo) {
		this.approveMsgSeqNo = approveMsgSeqNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.Address getLogsAddress() {
		return this.logsAddress;
	}

	public void setLogsAddress(tr.com.mkk.ksp.account.orm.Address logsAddress) {
		this.logsAddress = logsAddress;
	}

	public Date getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public String getTaxOffice() {
		return taxOffice;
	}

	public void setTaxOffice(String taxOffice) {
		this.taxOffice = taxOffice;
	}

	public Member getSendMember() {
		return sendMember;
	}

	public void setSendMember(Member sendMember) {
		this.sendMember = sendMember;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AddressLog))
			return false;
		AddressLog castOther = (AddressLog) other;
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
