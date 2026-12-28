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
import tr.com.mkk.dao.cache.enums.CacheType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SUB_ACCOUNTS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "SubAccountCache", cacheType = CacheType.MAP)
public class SubAccount implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SUB_ACCOUNTS] tablosundaki [SUB_ACC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Alt Hesap Kodu")
	private String subAccCode;

	@NotNull(message = "[SUB_ACCOUNTS] tablosundaki [SUB_ACC_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_DESC")
	@MksIndexedField
	@MksDisplayField(header = "Alt Hesap Açıklaması")
	private String subAccDesc;

	@NotNull(message = "[SUB_ACCOUNTS] tablosundaki [DISTRESS_PRIORITY] kolonu zorunlu bir alandır.")
	@Column(name = "DISTRESS_PRIORITY")
	private Integer distressPriority;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public SubAccount() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSubAccCode() {
		return this.subAccCode;
	}

	public void setSubAccCode(String subAccCode) {
		this.subAccCode = subAccCode;
	}

	public String getSubAccDesc() {
		return this.subAccDesc;
	}

	public void setSubAccDesc(String subAccDesc) {
		this.subAccDesc = subAccDesc;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SubAccount))
			return false;
		SubAccount castOther = (SubAccount) other;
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
	 * @return
	 */
	public Integer getDistressPriority() {
		return distressPriority;
	}

	/**
	 * @param string
	 */
	public void setDistressPriority(Integer string) {
		distressPriority = string;
	}

}