package tr.com.mkk.ksp.distress.orm;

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
@Table(name = "SEC_PRIORITY_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
public class SecurityPriorityParams implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[SEC_PRIORITY_PARAMS] tablosundaki [SECURITY_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SECURITY_TYPE_OID")
	private String securityTypeOid;

	/** nullable persistent field */
	@NotNull(message = "[SEC_PRIORITY_PARAMS] tablosundaki [DIST_PRIORITY] kolonu zorunlu bir alandır.")
	@Column(name = "DIST_PRIORITY")
	private Integer distressPriority;

	/** nullable persistent field */
	@NotNull(message = "[SEC_PRIORITY_PARAMS] tablosundaki [MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_OID")
	private String micOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecurityPriorityParams(String securityTypeOid, Integer distressPriority, String micOid, String recordStatus) {
		this.securityTypeOid = securityTypeOid;
		this.distressPriority = distressPriority;
		this.micOid = micOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SecurityPriorityParams() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSecurityTypeOid() {
		return this.securityTypeOid;
	}

	public void setSecurityTypeOid(String securityTypeOid) {
		this.securityTypeOid = securityTypeOid;
	}

	public Integer getDistressPriority() {
		return this.distressPriority;
	}

	public void setDistressPriority(Integer distressPriority) {
		this.distressPriority = distressPriority;
	}

	public String getMicOid() {
		return this.micOid;
	}

	public void setMicOid(String micOid) {
		this.micOid = micOid;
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
		if (!(other instanceof SecurityPriorityParams))
			return false;
		SecurityPriorityParams castOther = (SecurityPriorityParams) other;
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
