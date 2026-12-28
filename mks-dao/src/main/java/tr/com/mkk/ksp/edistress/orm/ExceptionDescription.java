package tr.com.mkk.ksp.edistress.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "ExceptionDescriptionCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT.EXCEPTION_DESCS")
@Where(clause = "RECORD_STATUS='A'")
public class ExceptionDescription implements Serializable {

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
	@MksDisplayField(header = "Hata Kodu")
	@NotNull(message = "[EXCEPTION_DESCS] tablosundaki [ERROR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_CODE")
	private String errorCode;

	/** persistent field */
	@MksDisplayField(header = "Hata Açıklaması")
	@NotNull(message = "[EXCEPTION_DESCS] tablosundaki [ERROR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_DESC")
	private String errorDesc;

	/** DBA related fields */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ExceptionDescription(String errorCode, String errorDesc) {
		this.errorCode = errorCode;
		this.errorDesc = errorDesc;
	}

	/** default constructor */
	public ExceptionDescription() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return this.errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExceptionDescription))
			return false;
		ExceptionDescription castOther = (ExceptionDescription) other;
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
