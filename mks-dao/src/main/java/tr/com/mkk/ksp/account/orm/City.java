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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "CityCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CITIES")
@Where(clause = "RECORD_STATUS='A'")
public class City implements Serializable {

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
	@MksDisplayField(header = "Şehir Kodu")
	@MksIndexedField
	@Column(name = "CITY_CODE")
	private String cityCode;

	/** persistent field */
	@MksDisplayField(header = "Şehir Telefon Kodu")
	@Column(name = "PHONE_CODE")
	private String cityPhoneCode;

	/** persistent field */
	@MksDisplayField(header = "Şehir Adı")
	@NotNull(message = "[CITIES] tablosundaki [CITY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "CITY_DESC")
	private String cityDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "IS_DELETED")
	private Boolean isDeleted;

	/** full constructor */
	public City(String cityCode, String cityDesc, String cityPhoneCode, String recordStatus,  
	        String userCreated) {
		this.cityCode = cityCode;
		this.cityDesc = cityDesc;
		this.recordStatus = recordStatus;

		this.cityPhoneCode = cityPhoneCode;
	}

	/** default constructor */
	public City() {
	}

	/** minimal constructor */
	public City(String cityCode, String cityDesc, String cityPhoneCode) {
		this.cityCode = cityCode;
		this.cityDesc = cityDesc;
		this.cityPhoneCode = cityPhoneCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCityCode() {
		return this.cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getCityDesc() {
		return this.cityDesc;
	}

	public void setCityDesc(String cityDesc) {
		this.cityDesc = cityDesc;
	}

	public String getCityPhoneCode() {
		return this.cityPhoneCode;
	}

	public void setCityPhoneCode(String cityPhoneCode) {
		this.cityPhoneCode = cityPhoneCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof City))
			return false;
		City castOther = (City) other;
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