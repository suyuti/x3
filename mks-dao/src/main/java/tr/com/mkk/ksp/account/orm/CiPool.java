package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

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

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CI_POOLS")
@Where(clause = "RECORD_STATUS='A'")
public class CiPool implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CI_MBR_ID_OID")
	private Member ciMember;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CI_POOL_ACC_ID_OID")
	private Account ciPoolAccount;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "II_MBR_ID_OID")
	private Member iiMember;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "II_CI_ACC_ID_OID")
	private Account iiCiAccount;

	/** full constructor */
	public CiPool(String recordStatus,   
	        tr.com.mkk.ksp.member.orm.Member ciMember, tr.com.mkk.ksp.account.orm.Account ciPoolAccount,
	        tr.com.mkk.ksp.member.orm.Member iiMember, tr.com.mkk.ksp.account.orm.Account iiCiAccount) {
		this.recordStatus = recordStatus;

		this.ciMember = ciMember;
		this.ciPoolAccount = ciPoolAccount;
		this.iiMember = iiMember;
		this.iiCiAccount = iiCiAccount;
	}

	/** default constructor */
	public CiPool() {
	}

	/** minimal constructor */
	public CiPool(tr.com.mkk.ksp.member.orm.Member ciMember, tr.com.mkk.ksp.account.orm.Account ciPoolAccount,
	        tr.com.mkk.ksp.member.orm.Member iiMember, tr.com.mkk.ksp.account.orm.Account iiCiAccount) {
		this.ciMember = ciMember;
		this.ciPoolAccount = ciPoolAccount;
		this.iiMember = iiMember;
		this.iiCiAccount = iiCiAccount;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Member getCiMember() {
		return this.ciMember;
	}

	public void setCiMember(tr.com.mkk.ksp.member.orm.Member ciMember) {
		this.ciMember = ciMember;
	}

	public tr.com.mkk.ksp.account.orm.Account getCiPoolAccount() {
		return this.ciPoolAccount;
	}

	public void setCiPoolAccount(tr.com.mkk.ksp.account.orm.Account ciPoolAccount) {
		this.ciPoolAccount = ciPoolAccount;
	}

	public tr.com.mkk.ksp.member.orm.Member getIiMember() {
		return this.iiMember;
	}

	public void setIiMember(tr.com.mkk.ksp.member.orm.Member iiMember) {
		this.iiMember = iiMember;
	}

	public tr.com.mkk.ksp.account.orm.Account getIiCiAccount() {
		return this.iiCiAccount;
	}

	public void setIiCiAccount(tr.com.mkk.ksp.account.orm.Account iiCiAccount) {
		this.iiCiAccount = iiCiAccount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CiPool))
			return false;
		CiPool castOther = (CiPool) other;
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
