package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "MBR_TYPES_CLASSES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrTypesClass implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MBR_TYPES_CLASSES] tablosundaki [MBR_TYPE_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_TYPE_CODE_OID")
	private String mbrTypeCodeOid;

	/** persistent field */
	@NotNull(message = "[MBR_TYPES_CLASSES] tablosundaki [MBR_CLASS_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_CLASS_CODE_OID")
	private String mbrClassCodeOid;

	@Column(name = "MBR_USER_TYPE_OID")
	private String mbrUserTypeOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** full constructor */
	public MbrTypesClass(String mbrTypeCodeOid, String mbrClassCodeOid, String recordStatus,  
	        String userCreated) {
		this.mbrTypeCodeOid = mbrTypeCodeOid;
		this.mbrClassCodeOid = mbrClassCodeOid;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public MbrTypesClass() {
	}

	/** minimal constructor */
	public MbrTypesClass(String mbrTypeCodeOid, String mbrClassCodeOid) {
		this.mbrTypeCodeOid = mbrTypeCodeOid;
		this.mbrClassCodeOid = mbrClassCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrTypeCodeOid() {
		return this.mbrTypeCodeOid;
	}

	public void setMbrTypeCodeOid(String mbrTypeCodeOid) {
		this.mbrTypeCodeOid = mbrTypeCodeOid;
	}

	public String getMbrClassCodeOid() {
		return this.mbrClassCodeOid;
	}

	public void setMbrClassCodeOid(String mbrClassCodeOid) {
		this.mbrClassCodeOid = mbrClassCodeOid;
	}

	public String getMbrUserTypeOid() {
		return mbrUserTypeOid;
	}

	public void setMbrUserTypeOid(String mbrUserTypeOid) {
		this.mbrUserTypeOid = mbrUserTypeOid;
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
		if (!(other instanceof MbrTypesClass))
			return false;
		MbrTypesClass castOther = (MbrTypesClass) other;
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
