package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACC_MBR_CLASS_RELATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class AccMbrClassRelation implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RELATION_DESC")
	private String relationDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_CLASS_OID")
	private AccountClass accountClass;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_TYPE_OID")
	private MemberType memberType;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_CLASS_OID")
	private MemberClass memberClass;

	/** full constructor */
	public AccMbrClassRelation(String relationDesc, String recordStatus,  
	        tr.com.mkk.ksp.account.orm.AccountClass accountClass) {
		this.relationDesc = relationDesc;
		this.recordStatus = recordStatus;
		this.accountClass = accountClass;
	}

	/** default constructor */
	public AccMbrClassRelation() {
	}

	/** minimal constructor */
	public AccMbrClassRelation(tr.com.mkk.ksp.account.orm.AccountClass accountClass) {
		this.accountClass = accountClass;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRelationDesc() {
		return this.relationDesc;
	}

	public void setRelationDesc(String relationDesc) {
		this.relationDesc = relationDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.AccountClass getAccountClass() {
		return this.accountClass;
	}

	public void setAccountClass(tr.com.mkk.ksp.account.orm.AccountClass accountClass) {
		this.accountClass = accountClass;
	}

	public String getAccountClassObjid() {
		return this.accountClass.getObjid();
	}

	public void setAccountClassObjid(String accountClassOid) throws DaoException {

		AccountClass accountClass = (AccountClass) HibernateUtil.getSession().get(AccountClass.class, accountClassOid);

		this.accountClass = accountClass;
	}

	public tr.com.mkk.ksp.member.orm.MemberType getMemberType() {
		return memberType;
	}

	public tr.com.mkk.ksp.member.orm.MemberClass getMemberClass() {
		return memberClass;
	}

	public void setMemberType(tr.com.mkk.ksp.member.orm.MemberType memberType) {
		this.memberType = memberType;
	}

	public void setMemberClass(tr.com.mkk.ksp.member.orm.MemberClass memberClass) {
		this.memberClass = memberClass;
	}

	public void setMemberClassObjid(String memberClassObjid) throws DaoException {

		MemberClass memberClass = (MemberClass) HibernateUtil.getSession().get(MemberClass.class, memberClassObjid);

		this.memberClass = memberClass;
	}

	public void setMemberTypeObjid(String memberTypeObjid) throws DaoException {

		MemberType memberType = (MemberType) HibernateUtil.getSession().get(MemberType.class, memberTypeObjid);

		this.memberType = memberType;
	}

	public String getMemberClassObjid() {
		return memberClass.getObjid();
	}

	public String getMemberTypeObjid() {
		return memberType.getObjid();
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccMbrClassRelation))
			return false;
		AccMbrClassRelation castOther = (AccMbrClassRelation) other;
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
