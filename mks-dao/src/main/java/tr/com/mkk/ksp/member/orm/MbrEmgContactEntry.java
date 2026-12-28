package tr.com.mkk.ksp.member.orm;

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
@Table(name = "MBR_EMG_CONTACT_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrEmgContactEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MBR_EMG_CONTACT_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "COUNTRY_CODE")
	private String countryCode;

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
	@Column(name = "CITY_ID_OID")
	private String cityIdOId;

	/** nullable persistent field */
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOid;

	/** nullable persistent field */
	@Column(name = "POSTAL_CODE")
	private String postalCode;

	/** nullable persistent field */
	@Column(name = "TEL")
	private String tel;

	/** nullable persistent field */
	@Column(name = "FAX")
	private String fax;

	/** nullable persistent field */
	@Column(name = "E_MAIL")
	private String email;

	/** nullable persistent field */
	@Column(name = "WEB_SITE")
	private String webSite;

	/** nullable persistent field */
	@Column(name = "TYPE_FLAG")
	private String typeFlag;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "MBR_EMG_CONTACT_OID")
	private String mbrEmgContactOid;

	/** nullable persistent field */
	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	/** nullable persistent field */
	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	/** nullable persistent field */
	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	/** nullable persistent field */
	@Column(name = "APPROVE_DATE")
	private Date approveDate;

	/** full constructor */
	public MbrEmgContactEntry(String mbrIdOid, String firstName, String lastName, String title, String countryCode, String address1, String address2,
	        String address3, String cityIdOid, String countyCodeOid, String postalCode, String tel, String fax, String email, String webSite,
	        String typeFlag, String opType, String opStat, String mbrEmgContactOid, String entMsgIdOid, String appMsgIdOid, Date entryDate,
	        Date approveDate) {
		this.mbrIdOid = mbrIdOid;
		this.firstName = firstName;
		this.lastName = lastName;
		this.title = title;
		this.countryCode = countryCode;
		this.address1 = address1;
		this.address2 = address2;
		this.address3 = address3;
		this.cityIdOId = cityIdOid;
		this.countyCodeOid = countyCodeOid;
		this.postalCode = postalCode;
		this.tel = tel;
		this.fax = fax;
		this.email = email;
		this.webSite = webSite;
		this.typeFlag = typeFlag;
		this.opType = opType;
		this.opStat = opStat;
		this.mbrEmgContactOid = mbrEmgContactOid;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.entryDate = entryDate;
		this.approveDate = approveDate;
	}

	/** default constructor */
	public MbrEmgContactEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public String getCityIdOId() {
		return cityIdOId;
	}

	public void setCityIdOId(String cityIdOid) {
		this.cityIdOId = cityIdOid;
	}

	public String getCountyCodeOid() {
		return countyCodeOid;
	}

	public void setCountyCodeOid(String countyCodeOid) {
		this.countyCodeOid = countyCodeOid;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getWebSite() {
		return webSite;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public String getTypeFlag() {
		return typeFlag;
	}

	public void setTypeFlag(String typeFlag) {
		this.typeFlag = typeFlag;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMbrEmgContactOid() {
		return mbrEmgContactOid;
	}

	public void setMbrEmgContactOid(String mbrEmgContactOid) {
		this.mbrEmgContactOid = mbrEmgContactOid;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public Date getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrEmgContactEntry))
			return false;
		MbrEmgContactEntry castOther = (MbrEmgContactEntry) other;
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
