package tr.com.mkk.ksp.erec.orm;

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

import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_PARAM_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class GmsParamMappings implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "KEY_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Kod")
	private String keyCode;

	@Column(name = "GMS_PARAM_DESC")
	@MksDisplayField(header = "GMS Açıklama")
	private String gmsParamDesc;

	@Column(name = "GMS_PARAM_VALUE")
	@MksDisplayField(header = "GMS Değeri")
	private String gmsParamValue;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GmsParamMappings(String keyCode, String gmsParamDesc, String gmsParamValue, String recordStatus) {
		this.keyCode = keyCode;
		this.gmsParamDesc = gmsParamDesc;
		this.gmsParamValue = gmsParamValue;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GmsParamMappings() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getGmsParamDesc() {
		return gmsParamDesc;
	}

	public void setGmsParamDesc(String gmsParamDesc) {
		this.gmsParamDesc = gmsParamDesc;
	}

	public String getGmsParamValue() {
		return gmsParamValue;
	}

	public void setGmsParamValue(String gmsParamValue) {
		this.gmsParamValue = gmsParamValue;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof GmsParamMappings))
			return false;
		GmsParamMappings castOther = (GmsParamMappings) other;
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
