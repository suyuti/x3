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
import tr.com.mkk.ksp.member.orm.MemberEntry;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TEMP_ADDRESSES")
@Where(clause = "RECORD_STATUS='A'")
public class TempAddress implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "ADDRESS_CLASS")
	private String addressClass;

	/** persistent field */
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
	@Column(name = "EMAIL1")
	private String email1;

	/** nullable persistent field */
	@Column(name = "EMAIL2")
	private String email2;

	/** nullable persistent field */
	@Column(name = "EMAIL3")
	private String email3;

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
	@Column(name = "MOBILE")
	private String mobile;

	/** nullable persistent field */
	@Column(name = "WEB_SITE")
	private String webSite;

	/** persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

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
	@Column(name = "QUERY_MERNIS")
	private BigDecimal queryMernis;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TEMP_INVESTOR_OID")
	private TempInvestor tempInvestor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ENTRY_OID")
	private MemberEntry mbrEntry;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_ADDRESS_OID")
	private Address updatingAddress;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TEMP_INV_WO_ACC_OID")
	private TempInvWithoutAccount tempInvWithoutAccount;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	/** persistent field */
	@Column(name = "STREET_CODE")
	private String streetCode;

	/** persistent field */
	@Column(name = "STREET_DESC")
	private String streetDesc;

	/** persistent field */
	@Column(name = "ADNKS_CHECK")
	private String adnksCheck;

	/** persistent field */
	@Column(name = "ADDRESS_NO")
	private String addressNo;

	/** persistent field */
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOId;

	/** persistent field */
	@Column(name = "PACKAGE_ID")
	private String packageId;

	/** persistent field */
	@Column(name = "ERROR_DESC")
	private String errorDesc;

	/** full constructor */
	public TempAddress(String addressClass, String addressType, String address1, String address2, String address3, String district, String township,
	        String province, String countryCode, String postalCode, String state, String zip, String tel, String fax, String email1, String email2,
	        String email3, String cityIdOId, String cityName, String ward, String mobile, String webSite, String opStat, String entryMsgIdOid,
	        BigDecimal entryMsgSeqNo, String approveMsgIdOid, BigDecimal approveMsgSeqNo, String recordStatus,
	        tr.com.mkk.ksp.account.orm.TempInvestor tempInvestor, tr.com.mkk.ksp.account.orm.Investor investor,
	        tr.com.mkk.ksp.member.orm.MemberEntry mbrEntry, tr.com.mkk.ksp.member.orm.Member member,
	        tr.com.mkk.ksp.account.orm.Address updatingAddress, String adnksCheck) {
		this.addressClass = addressClass;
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
		this.email1 = email1;
		this.email2 = email2;
		this.email3 = email3;
		this.cityIdOId = cityIdOId;
		this.cityName = cityName;
		this.ward = ward;
		this.mobile = mobile;
		this.webSite = webSite;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.entryMsgSeqNo = entryMsgSeqNo;
		this.approveMsgIdOid = approveMsgIdOid;
		this.approveMsgSeqNo = approveMsgSeqNo;
		this.recordStatus = recordStatus;
		this.tempInvestor = tempInvestor;
		this.investor = investor;
		this.mbrEntry = mbrEntry;
		this.member = member;
		this.updatingAddress = updatingAddress;
		this.adnksCheck = adnksCheck;
	}

	/** default constructor */
	public TempAddress() {
	}

	/** minimal constructor */
	public TempAddress(String addressType, String opStat) {
		this.addressType = addressType;
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getWebSite() {
		return this.webSite;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getAdnksCheck() {
		return this.adnksCheck;
	}

	public void setAdnksCheck(String adnksCheck) {
		this.adnksCheck = adnksCheck;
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

	public tr.com.mkk.ksp.account.orm.TempInvestor getTempInvestor() {
		return this.tempInvestor;
	}

	public void setTempInvestor(tr.com.mkk.ksp.account.orm.TempInvestor tempInvestor) {
		this.tempInvestor = tempInvestor;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public tr.com.mkk.ksp.member.orm.MemberEntry getMbrEntry() {
		return this.mbrEntry;
	}

	public void setMbrEntry(tr.com.mkk.ksp.member.orm.MemberEntry mbrEntry) {
		this.mbrEntry = mbrEntry;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public tr.com.mkk.ksp.account.orm.Address getUpdatingAddress() {
		return this.updatingAddress;
	}

	public void setUpdatingAddress(tr.com.mkk.ksp.account.orm.Address updatingAddress) {
		this.updatingAddress = updatingAddress;
	}

	public tr.com.mkk.ksp.account.orm.TempInvWithoutAccount getTempInvWithoutAccount() {
		return tempInvWithoutAccount;
	}

	public void setTempInvWithoutAccount(tr.com.mkk.ksp.account.orm.TempInvWithoutAccount tempInvWithoutAccount) {
		this.tempInvWithoutAccount = tempInvWithoutAccount;
	}

	public Date getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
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

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public BigDecimal getQueryMernis() {
		return queryMernis;
	}

	public void setQueryMernis(BigDecimal queryMernis) {
		this.queryMernis = queryMernis;
	}

	public void setOpenAddress(String openAddress) {
		// Clear first
		setAddress1("");
		setAddress2("");
		setAddress3("");

		int addressLength = openAddress.length();

		setAddress1(openAddress.substring(0, (addressLength > 100 ? 100 : addressLength)));
		if (addressLength > 100) {
			if (addressLength <= 200)
				setAddress2(openAddress.substring(100, addressLength));
			else if (addressLength > 200) {
				setAddress2(openAddress.substring(100, 200));
				setAddress3(openAddress.substring(200, addressLength));
			}
		}
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TempAddress))
			return false;
		TempAddress castOther = (TempAddress) other;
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