package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "XMARKETS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "XmarketCache", cacheType = CacheType.MAP)
public class Xmarket implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[XMARKETS] tablosundaki [XMARKET_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "XMARKET_CODE")
	@MksIndexedField
	private String xmarketCode;

	@NotNull(message = "[XMARKETS] tablosundaki [XMARKET_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "XMARKET_DESC")
	private String xmarketDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "xmarket", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	private Set<IsinsMic> isinsMics;

	/** full constructor */
	public Xmarket(String xmarketCode, String xmarketDesc, Set isinsMics) {
		this.xmarketCode = xmarketCode;
		this.xmarketDesc = xmarketDesc;
		this.isinsMics = isinsMics;
	}

	/** default constructor */
	public Xmarket() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getXmarketCode() {
		return this.xmarketCode;
	}

	public void setXmarketCode(String xmarketCode) {
		this.xmarketCode = xmarketCode;
	}

	public String getXmarketDesc() {
		return this.xmarketDesc;
	}

	public void setXmarketDesc(String xmarketDesc) {
		this.xmarketDesc = xmarketDesc;
	}

	public Set getIsinsMics() {
		return this.isinsMics;
	}

	public void setIsinsMics(Set isinsMics) {
		this.isinsMics = isinsMics;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Xmarket))
			return false;
		Xmarket castOther = (Xmarket) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
