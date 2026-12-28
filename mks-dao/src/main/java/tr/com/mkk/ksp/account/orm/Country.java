package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "CountryCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "COUNTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class Country implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@MksDisplayField(header = "Ülke Kodu")
	@MksIndexedField
	@NotNull(message = "[COUNTRIES] tablosundaki [COUNTRY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY_CODE")
	private String countryCode;

	/** persistent field */
	@MksDisplayField(header = "Ülke Adı")
	@NotNull(message = "[COUNTRIES] tablosundaki [COUNTRY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY_DESC")
	private String countryDesc;

	/** persistent field */
	@MksDisplayField(header = "Ülke Telefon Kodu")
	@Column(name = "PHONE_CODE")
	private String countryPhoneCode;

	@Column(name = "SHORT_NAME")
	private String shortName;

	@Column(name = "ENGLISH_NAME")
	private String englishName;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "IS_DELETED")
	private Boolean isDeleted;

	@MksDisplayField(header = "Mernis Ülke No")
	@MksIndexedField
	@Column(name = "MERNIS_COUNTRY_NO")
	private String mernisCountryNo;

	@MksDisplayField(header = "Mernis Ülke Kodu")
	@MksIndexedField
	@Column(name = "MERNIS_COUNTRY_CODE")
	private String mernisCountryCode;

	@MksDisplayField(header = "Mernis Ülke Açıklaması")
	@Column(name = "MERNIS_COUNTRY_DESC")
	private String mernisCountryDesc;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DISTRICT_INFO_OID")
	private DistrictPostPrices district;

	/** full constructor */
	public Country(String countryCode, String countryDesc, String recordStatus,   String userCreated) {
		this.countryCode = countryCode;
		this.countryDesc = countryDesc;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public Country() {
	}

	/** minimal constructor */
	public Country(String countryCode, String countryDesc) {
		this.countryCode = countryCode;
		this.countryDesc = countryDesc;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCountryCode() {
		return this.countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCountryDesc() {
		return this.countryDesc;
	}

	public void setCountryDesc(String countryDesc) {
		this.countryDesc = countryDesc;
	}

	/**
	 * @return Returns the countryPhoneCode.
	 */
	public String getCountryPhoneCode() {
		return countryPhoneCode;
	}

	/**
	 * @param countryPhoneCode The countryPhoneCode to set.
	 */
	public void setCountryPhoneCode(String countryPhoneCode) {
		this.countryPhoneCode = countryPhoneCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Country))
			return false;
		Country castOther = (Country) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public DistrictPostPrices getDistrict() {
		return district;
	}

	public void setDistrict(DistrictPostPrices district) {
		this.district = district;
	}

	public String getDistrictObjid() {
		return district.getObjid();
	}

	public String getMernisCountryNo() {
		return mernisCountryNo;
	}

	public void setMernisCountryNo(String mernisCountryNo) {
		this.mernisCountryNo = mernisCountryNo;
	}

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getEnglishName() {
		return englishName;
	}

	public void setEnglishName(String englishName) {
		this.englishName = englishName;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getMernisCountryCode() {
		return mernisCountryCode;
	}

	public void setMernisCountryCode(String mernisCountryCode) {
		this.mernisCountryCode = mernisCountryCode;
	}

	public String getMernisCountryDesc() {
		return mernisCountryDesc;
	}

	public void setMernisCountryDesc(String mernisCountryDesc) {
		this.mernisCountryDesc = mernisCountryDesc;
	}

	public void setDistrictObjid(String districtObjid) throws DaoException {
		DistrictPostPrices district = (DistrictPostPrices) HibernateUtil.getSession().get(DistrictPostPrices.class, districtObjid);
		setDistrict(district);
	}
}