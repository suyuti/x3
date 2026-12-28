package tr.com.mkk.ksp.account.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "InvLogFieldMappingCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_LOG_FIELD_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvLogFieldMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Kod")
	@NotNull(message = "[INV_LOG_FIELD_MAPPINGS] tablosundaki [KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_CODE")
	private String keyCode;

	/** nullable persistent field */
	@MksDisplayField(header = "Değer")
	@NotNull(message = "[INV_LOG_FIELD_MAPPINGS] tablosundaki [VALUE] kolonu zorunlu bir alandır.")
	@Column(name = "VALUE")
	private String value;

	/** nullable persistent field */
	@Column(name = "DESCRIPTION")
	private String description;

	/** full constructor */
	public InvLogFieldMapping(String recordStatus, String keyCode, String value, String description) {
		this.recordStatus = recordStatus;
		this.keyCode = keyCode;
		this.value = value;
		this.description = description;
	}

	/** default constructor */
	public InvLogFieldMapping() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getKeyCode() {
		return this.keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getValue() {
		return this.value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvLogFieldMapping))
			return false;
		InvLogFieldMapping castOther = (InvLogFieldMapping) other;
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