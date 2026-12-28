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
@Table(name = "MEMBER_STATUSES")
@Where(clause = "RECORD_STATUS='A'")
public class MemberStatus implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_STATUS_CODE")
	private String mbrStatusCode;

	/** nullable persistent field */
	@Column(name = "MBR_STATUS_DESC")
	private String mbrStatusDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "memberStatus", fetch = FetchType.LAZY)
	private Set<Member> member;

	/** persistent field */
	@OneToMany(mappedBy = "memberStatus", fetch = FetchType.LAZY)
	private Set<MemberEntry> memberEntry;

	/** full constructor */
	public MemberStatus(String mbrStatusCode, String mbrStatusDesc, String recordStatus, Set member, Set memberEntry) {
		this.mbrStatusCode = mbrStatusCode;
		this.mbrStatusDesc = mbrStatusDesc;
		this.recordStatus = recordStatus;
		this.member = member;
		this.memberEntry = memberEntry;
	}

	/** default constructor */
	public MemberStatus() {
	}

	/** minimal constructor */
	public MemberStatus(Set member, Set memberEntry) {
		this.member = member;
		this.memberEntry = memberEntry;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrStatusCode() {
		return this.mbrStatusCode;
	}

	public void setMbrStatusCode(String mbrStatusCode) {
		this.mbrStatusCode = mbrStatusCode;
	}

	public String getMbrStatusDesc() {
		return this.mbrStatusDesc;
	}

	public void setMbrStatusDesc(String mbrStatusDesc) {
		this.mbrStatusDesc = mbrStatusDesc;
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
		if (!(other instanceof MemberStatus))
			return false;
		MemberStatus castOther = (MemberStatus) other;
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
