package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
@Table(name = "MEMBER_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class MemberType implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEMBER_TYPES] tablosundaki [MBR_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_TYPE_DESC")
	private String mbrTypeDesc;

	/** persistent field */
	@NotNull(message = "[MEMBER_TYPES] tablosundaki [MBR_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_TYPE_CODE")
	private String mbrTypeCode;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@OneToMany(mappedBy = "memberType", fetch = FetchType.LAZY)
	private Set<Member> members;

	/** full constructor */
	public MemberType(String mbrTypeDesc, String mbrTypeCode, String recordStatus,   
	        Set members) {
		this.mbrTypeDesc = mbrTypeDesc;
		this.mbrTypeCode = mbrTypeCode;
		this.recordStatus = recordStatus;

		this.members = members;
	}

	/** default constructor */
	public MemberType() {
	}

	/** minimal constructor */
	public MemberType(String mbrTypeDesc, String mbrTypeCode, Set members) {
		this.mbrTypeDesc = mbrTypeDesc;
		this.mbrTypeCode = mbrTypeCode;
		this.members = members;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrTypeDesc() {
		return this.mbrTypeDesc;
	}

	public void setMbrTypeDesc(String mbrTypeDesc) {
		this.mbrTypeDesc = mbrTypeDesc;
	}

	public String getMbrTypeCode() {
		return this.mbrTypeCode;
	}

	public void setMbrTypeCode(String mbrTypeCode) {
		this.mbrTypeCode = mbrTypeCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getMembers() {
		return this.members;
	}

	public void setMembers(Set members) {
		this.members = members;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MemberType))
			return false;
		MemberType castOther = (MemberType) other;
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
