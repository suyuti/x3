package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "ISIN_PARAM_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "IsinParamMappingCache")
public class IsinParamMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "KEY_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Kod")
	private String keyCode;

	@Column(name = "ISIN_PARAM_VALUE")
	@MksDisplayField(header = "Isin Değeri")
	private String isinParamValue;

	@Column(name = "ISIN_PARAM_DESC")
	@MksDisplayField(header = "Isin Açıklama")
	private String isinParamDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IsinParamMapping() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinParamValue() {
		return isinParamValue;
	}

	public void setIsinParamValue(String isinParamValue) {
		this.isinParamValue = isinParamValue;
	}

	public String getIsinParamDesc() {
		return isinParamDesc;
	}

	public void setIsinParamDesc(String isinParamDesc) {
		this.isinParamDesc = isinParamDesc;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IsinParamMapping))
			return false;
		IsinParamMapping castOther = (IsinParamMapping) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}
}