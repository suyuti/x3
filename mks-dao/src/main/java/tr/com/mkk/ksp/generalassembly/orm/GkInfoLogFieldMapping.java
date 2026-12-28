package tr.com.mkk.ksp.generalassembly.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GK_INFO_LOG_FIELD_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class GkInfoLogFieldMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "KEY_CODE")
	private String keyCode;

	@Column(name = "KEY_VALUE")
	private String keyValue;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GkInfoLogFieldMapping(String keyCode, String keyValue, String recordStatus, GkInfo gkInfo) {
		this.keyCode = keyCode;
		this.keyValue = keyValue;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GkInfoLogFieldMapping() {
	}

	/** minimal constructor */
	public GkInfoLogFieldMapping(String keyCode, String keyValue) {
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
		if (!(other instanceof GkInfoLogFieldMapping))
			return false;
		GkInfoLogFieldMapping castOther = (GkInfoLogFieldMapping) other;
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
