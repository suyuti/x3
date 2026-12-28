package tr.com.mkk.ksp.exchangeban.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EXCH_BAN_LOG_FIELD_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchBanLogFieldMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_LOG_FIELD_MAPPINGS] tablosundaki [KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_CODE")
	private String keyCode;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_LOG_FIELD_MAPPINGS] tablosundaki [KEY_VALUE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_VALUE")
	private String keyValue;

	/** nullable persistent field */
	@Column(name = "DESCRIPTION")
	private String description;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ExchBanLogFieldMapping(String keyCode, String keyValue, String description, String recordStatus) {
		this.keyCode = keyCode;
		this.keyValue = keyValue;
		this.description = description;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ExchBanLogFieldMapping() {
	}

	/** minimal constructor */
	public ExchBanLogFieldMapping(String keyCode, String keyValue) {
		this.keyCode = keyCode;
		this.keyValue = keyValue;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getKeyCode() {
		return this.keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getKeyValue() {
		return this.keyValue;
	}

	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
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
		if (!(other instanceof ExchBanLogFieldMapping))
			return false;
		ExchBanLogFieldMapping castOther = (ExchBanLogFieldMapping) other;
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
