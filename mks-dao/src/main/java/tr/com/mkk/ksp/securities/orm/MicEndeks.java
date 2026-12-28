package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "MIC_ENDEKS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "MicEndeksCache")
public class MicEndeks implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MIC_ENDEKS] tablosundaki [MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_OID")
	private String micOid;

	@NotNull(message = "[MIC_ENDEKS] tablosundaki [ENDEKS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ENDEKS_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Endeks Kodu")
	private String endeksCode;

	@NotNull(message = "[MIC_ENDEKS] tablosundaki [ENDEKS_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "ENDEKS_DESC")
	private String endeksDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MicEndeks(String micOid, String endeksCode, String endeksDesc) {
		this.micOid = micOid;
		this.endeksCode = endeksCode;
		this.endeksDesc = endeksDesc;
	}

	/** default constructor */
	public MicEndeks() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MicEndeks))
			return false;
		MicEndeks castOther = (MicEndeks) other;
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
	 * @return Returns the endeksCode.
	 */
	public String getEndeksCode() {
		return endeksCode;
	}

	/**
	 * @param endeksCode The endeksCode to set.
	 */
	public void setEndeksCode(String endeksCode) {
		this.endeksCode = endeksCode;
	}

	/**
	 * @return Returns the endeksDesc.
	 */
	public String getEndeksDesc() {
		return endeksDesc;
	}

	/**
	 * @param endeksDesc The endeksDesc to set.
	 */
	public void setEndeksDesc(String endeksDesc) {
		this.endeksDesc = endeksDesc;
	}

	/**
	 * @return Returns the micOid.
	 */
	public String getMicOid() {
		return micOid;
	}

	/**
	 * @param micOid The micOid to set.
	 */
	public void setMicOid(String micOid) {
		this.micOid = micOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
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
