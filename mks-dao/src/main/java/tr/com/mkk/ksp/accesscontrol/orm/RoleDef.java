package tr.com.mkk.ksp.accesscontrol.orm;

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
@Table(name = "ROLE_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class RoleDef implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "ROLE_CODE")
	private String roleCode;

	/** nullable persistent field */
	@Column(name = "ROLE_DESC")
	private String roleDesc;

	/** persistent field */
	@OneToMany(mappedBy = "roleDef", fetch = FetchType.LAZY)
	private Set<MbrRoleDef> mbrRoleDefs;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public RoleDef(String roleCode, String roleDesc, Set mbrRoleDefs) {
		this.roleCode = roleCode;
		this.roleDesc = roleDesc;
		this.mbrRoleDefs = mbrRoleDefs;
	}

	/** default constructor */
	public RoleDef() {
	}

	/** minimal constructor */
	public RoleDef(Set mbrRoleDefs) {
		this.mbrRoleDefs = mbrRoleDefs;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRoleCode() {
		return this.roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleDesc() {
		return this.roleDesc;
	}

	public void setRoleDesc(String roleDesc) {
		this.roleDesc = roleDesc;
	}

	public Set getMbrRoleDefs() {
		return this.mbrRoleDefs;
	}

	public void setMbrRoleDefs(Set mbrRoleDefs) {
		this.mbrRoleDefs = mbrRoleDefs;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RoleDef))
			return false;
		RoleDef castOther = (RoleDef) other;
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
