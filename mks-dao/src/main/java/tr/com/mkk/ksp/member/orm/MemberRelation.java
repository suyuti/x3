package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBER_RELATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class MemberRelation implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEMBER_RELATIONS] tablosundaki [MAIN_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MAIN_MBR_ID_OID")
	private String mainMbrIdOid;

	/** persistent field */
	@NotNull(message = "[MEMBER_RELATIONS] tablosundaki [REL_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REL_MBR_ID_OID")
	private String relMbrIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = true)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_REL_TYPE_OID")
	private MemberRelationType memberRelationType;

	/** full constructor */
	public MemberRelation(String mainMbrIdOid, String relMbrIdOid, String recordStatus, MemberRelationType memberRelationType) {
		this.mainMbrIdOid = mainMbrIdOid;
		this.relMbrIdOid = relMbrIdOid;
		this.recordStatus = recordStatus;
		this.memberRelationType = memberRelationType;
	}

	/** default constructor */
	public MemberRelation() {
	}

	/** minimal constructor */
	public MemberRelation(String mainMbrIdOid, String relMbrIdOid, MemberRelationType memberRelationType) {
		this.mainMbrIdOid = mainMbrIdOid;
		this.relMbrIdOid = relMbrIdOid;
		this.memberRelationType = memberRelationType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMainMbrIdOid() {
		return this.mainMbrIdOid;
	}

	public void setMainMbrIdOid(String mainMbrIdOid) {
		this.mainMbrIdOid = mainMbrIdOid;
	}

	public String getRelMbrIdOid() {
		return this.relMbrIdOid;
	}

	public void setRelMbrIdOid(String relMbrIdOid) {
		this.relMbrIdOid = relMbrIdOid;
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

	public MemberRelationType getMemberRelationType() {
		return memberRelationType;
	}

	public void setMemberRelationType(MemberRelationType memberRelationType) {
		this.memberRelationType = memberRelationType;
	}

	public boolean equals(Object other) {
		if (!(other instanceof MemberRelation))
			return false;
		MemberRelation castOther = (MemberRelation) other;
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
