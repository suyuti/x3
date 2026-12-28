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
@Table(name = "MEMBER_CLASSES")
@Where(clause = "RECORD_STATUS='A'")
public class MemberClass implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4182016973479862073L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEMBER_CLASSES] tablosundaki [MBR_CLASS_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_CLASS_DESC")
	private String mbrClassDesc;

	/** persistent field */
	@NotNull(message = "[MEMBER_CLASSES] tablosundaki [MBR_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_CLASS_CODE")
	private String mbrClassCode;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@OneToMany(mappedBy = "memberClass", fetch = FetchType.LAZY)
	private Set<Member> members;

	/** full constructor */
	public MemberClass(String mbrClassDesc, String mbrClassCode, String recordStatus,   
	        Set members) {
		this.mbrClassDesc = mbrClassDesc;
		this.mbrClassCode = mbrClassCode;
		this.recordStatus = recordStatus;

		this.members = members;
	}

	/** default constructor */
	public MemberClass() {
	}

	/** minimal constructor */
	public MemberClass(String mbrClassDesc, String mbrClassCode, Set members) {
		this.mbrClassDesc = mbrClassDesc;
		this.mbrClassCode = mbrClassCode;
		this.members = members;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrClassDesc() {
		return this.mbrClassDesc;
	}

	public void setMbrClassDesc(String mbrClassDesc) {
		this.mbrClassDesc = mbrClassDesc;
	}

	public String getMbrClassCode() {
		return this.mbrClassCode;
	}

	public void setMbrClassCode(String mbrClassCode) {
		this.mbrClassCode = mbrClassCode;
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
		if (!(other instanceof MemberClass))
			return false;
		MemberClass castOther = (MemberClass) other;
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
