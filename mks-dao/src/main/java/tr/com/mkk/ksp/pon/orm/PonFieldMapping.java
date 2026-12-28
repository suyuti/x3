package tr.com.mkk.ksp.pon.orm;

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
@Table(name = "PON_FIELD_MAPPING")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "PonFieldMappingCache")
public class PonFieldMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[PON_FIELD_MAPPING] tablosundaki [KEY] kolonu zorunlu bir alandır.")
	@Column(name = "KEY")
	@MksIndexedField
	@MksDisplayField(header = "Kod")
	private String key;

	@NotNull(message = "[PON_FIELD_MAPPING] tablosundaki [VALUE] kolonu zorunlu bir alandır.")
	@Column(name = "VALUE")
	@MksDisplayField(header = "Değer")
	private String value;

	@NotNull(message = "[PON_FIELD_MAPPING] tablosundaki [TABLE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "TABLE_NAME")
	@MksDisplayField(header = "Tablo Adı")
	private String tableName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PonFieldMapping(String key, String value, String tableName, String recordStatus) {
		this.key = key;
		this.value = value;
		this.tableName = tableName;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public PonFieldMapping() {
	}

	/** minimal constructor */
	public PonFieldMapping(String key, String value, String tableName) {
		this.key = key;
		this.value = value;
		this.tableName = tableName;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getKey() {
		return this.key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return this.value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getTableName() {
		return this.tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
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
		if (!(other instanceof PonFieldMapping))
			return false;
		PonFieldMapping castOther = (PonFieldMapping) other;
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