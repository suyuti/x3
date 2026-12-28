package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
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
@Table(name = "MEMBER_STATUSES_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class MemberStatusDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MEMBER_STATUSES_DESC] tablosundaki [MBR_STATUSES_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_STATUSES_CODE_OID")
	private String mbrStatusCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[MEMBER_STATUSES_DESC] tablosundaki [MEMBER_STATUSES_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "MEMBER_STATUSES_DESC")
	private String memberStatusDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "memberStatusDesc", fetch = FetchType.LAZY)
	private Set<Member> member;

	/** persistent field */
	@OneToMany(mappedBy = "memberStatusDesc", fetch = FetchType.LAZY)
	private Set<MemberEntry> memberEntry;

	/** full constructor */
	public MemberStatusDesc(String memberStatusDesc, String mbrStatusCodeOid, String recordStatus, Set member, Set memberEntry) {
		this.memberStatusDesc = memberStatusDesc;
		this.mbrStatusCodeOid = mbrStatusCodeOid;
		this.recordStatus = recordStatus;
		this.member = member;
		this.memberEntry = memberEntry;
	}

	/** default constructor */
	public MemberStatusDesc() {
	}

	/** minimal constructor */
	public MemberStatusDesc(Set member, Set memberEntry) {
		this.member = member;
		this.memberEntry = memberEntry;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrStatusCodeOid() {
		return mbrStatusCodeOid;
	}

	public void setMbrStatusCodeOid(String mbrStatusCodeOid) {
		this.mbrStatusCodeOid = mbrStatusCodeOid;
	}

	public String getMemberStatusDesc() {
		return memberStatusDesc;
	}

	public void setMemberStatusDesc(String memberStatusDesc) {
		this.memberStatusDesc = memberStatusDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getMember() {
		return this.member;
	}

	public void setMember(Set member) {
		this.member = member;
	}

	public Set getMemberEntry() {
		return this.memberEntry;
	}

	public void setMemberEntry(Set memberEntry) {
		this.memberEntry = memberEntry;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MemberStatusDesc))
			return false;
		MemberStatusDesc castOther = (MemberStatusDesc) other;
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
