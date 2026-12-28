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
@MksCacheable(cacheName = "CountyCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "COUNTIES")
@Where(clause = "RECORD_STATUS='A'")
public class County implements Serializable {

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
	@MksIndexedField
	@MksDisplayField(header = "İlçe Kodu")
	@NotNull(message = "[COUNTIES] tablosundaki [COUNTY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTY_CODE")
	private String countyCode;

	/** persistent field */
	@MksDisplayField(header = "İlçe Adı")
	@NotNull(message = "[COUNTIES] tablosundaki [COUNTY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTY_DESC")
	private String countyDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CITY_CODE_OID")
	private City city;

	/** nullable persistent field */
	@Column(name = "IS_DELETED")
	private Boolean isDeleted;

	/** full constructor */
	public County(String countyCode, String countyDesc, String recordStatus, tr.com.mkk.ksp.account.orm.City city) {
		this.countyCode = countyCode;
		this.countyDesc = countyDesc;
		this.recordStatus = recordStatus;
		this.city = city;
	}

	/** default constructor */
	public County() {
	}

	/** minimal constructor */
	public County(String countyCode, String countyDesc, tr.com.mkk.ksp.account.orm.City city) {
		this.countyCode = countyCode;
		this.countyDesc = countyDesc;
		this.city = city;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCountyCode() {
		return this.countyCode;
	}

	public void setCountyCode(String countyCode) {
		this.countyCode = countyCode;
	}

	public String getCountyDesc() {
		return this.countyDesc;
	}

	public void setCountyDesc(String countyDesc) {
		this.countyDesc = countyDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.City getCity() {
		return this.city;
	}

	public void setCity(tr.com.mkk.ksp.account.orm.City city) {
		this.city = city;
	}

	public void setCityObjid(String cityObjid) throws DaoException {
		City city = (City) HibernateUtil.getSession().get(City.class, cityObjid);
		this.city = city;
	}

	public String getCityObjid() {
		return city.getObjid();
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
		if (!(other instanceof County))
			return false;
		County castOther = (County) other;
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