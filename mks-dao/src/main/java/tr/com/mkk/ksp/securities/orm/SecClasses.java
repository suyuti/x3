package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "SEC_CLASSES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "SecClassesCache")
public class SecClasses implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "COMM_LIMIT")
	private BigDecimal commLimit;

	@NotNull(message = "[SEC_CLASSES] tablosundaki [SEC_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_CLASS_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Sınıf Kodu")
	private String secClassCode;

	@NotNull(message = "[SEC_CLASSES] tablosundaki [SEC_CLASS_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_CLASS_DESC")
	@MksDisplayField(header = "Sınıf Açıklaması")
	private String secClassDesc;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecClasses(String secClassCode, String secClassDesc) {
		this.secClassCode = secClassCode;
		this.secClassDesc = secClassDesc;
	}

	/** default constructor */
	public SecClasses() {
	}

	/**
	 * @return Returns the commLimit.
	 */
	public BigDecimal getCommLimit() {
		return commLimit;
	}

	/**
	 * @param string The commLimit to set.
	 */
	public void setCommLimit(BigDecimal commLimit) {
		this.commLimit = commLimit;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecClasses))
			return false;
		SecClasses castOther = (SecClasses) other;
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
	public String getObjid() {
		return objid;
	}

	/**
	 * @return
	 */
	public String getSecClassCode() {
		return secClassCode;
	}

	/**
	 * @return
	 */
	public String getSecClassDesc() {
		return secClassDesc;
	}

	/**
	 * @return
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param string
	 */
	public void setObjid(String string) {
		objid = string;
	}

	/**
	 * @param string
	 */
	public void setSecClassCode(String string) {
		secClassCode = string;
	}

	/**
	 * @param string
	 */
	public void setSecClassDesc(String string) {
		secClassDesc = string;
	}

	/**
	 * @param string
	 */
	public void setTitle(String string) {
		title = string;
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
