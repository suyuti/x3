package tr.com.mkk.ksp.management.orm;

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
@Table(name = "CTRL_SMS_PROC_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class ControlSmsProcessType implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_SMS_PROC_TYPES] tablosundaki [PROC_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "PROC_TYPE_CODE")
	private String procTypeCode;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_SMS_PROC_TYPES] tablosundaki [PROC_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "PROC_TYPE_DESC")
	private String procTypeDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ControlSmsProcessType(String procTypeCode, String procTypeDesc, String recordStatus) {
		this.procTypeCode = procTypeCode;
		this.procTypeDesc = procTypeDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ControlSmsProcessType() {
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
	 * @return Returns the procTypeCode.
	 */
	public String getProcTypeCode() {
		return procTypeCode;
	}

	/**
	 * @param procTypeCode The procTypeCode to set.
	 */
	public void setProcTypeCode(String procTypeCode) {
		this.procTypeCode = procTypeCode;
	}

	/**
	 * @return Returns the procTypeDesc.
	 */
	public String getProcTypeDesc() {
		return procTypeDesc;
	}

	/**
	 * @param procTypeDesc The procTypeDesc to set.
	 */
	public void setProcTypeDesc(String procTypeDesc) {
		this.procTypeDesc = procTypeDesc;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ControlSmsProcessType))
			return false;
		ControlSmsProcessType castOther = (ControlSmsProcessType) other;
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
