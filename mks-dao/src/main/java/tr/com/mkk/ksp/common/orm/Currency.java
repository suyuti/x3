package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CURRENCIES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "CurrencyCache")
public class Currency implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CURRENCIES] tablosundaki [CURR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Para Birimi Kodu")
	private String currencyCode;

	@NotNull(message = "[CURRENCIES] tablosundaki [CURR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_DESC")
	@MksDisplayField(header = "Para Birimi Açıklama")
	private String currencyDesc;

	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Currency(String currencyCode, String currencyDesc, String countryCodeOid, String recordStatus) {
		this.currencyCode = currencyCode;
		this.currencyDesc = currencyDesc;
		this.countryCodeOid = countryCodeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public Currency() {
	}

	/** minimal constructor */
	public Currency(String currencyCode, String currencyDesc) {
		this.currencyCode = currencyCode;
		this.currencyDesc = currencyDesc;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCurrencyCode() {
		return this.currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCurrencyDesc() {
		return this.currencyDesc;
	}

	public void setCurrencyDesc(String currencyDesc) {
		this.currencyDesc = currencyDesc;
	}

	public String getCountryCodeOid() {
		return this.countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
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
		if (!(other instanceof Currency))
			return false;
		Currency castOther = (Currency) other;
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