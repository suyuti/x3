package tr.com.mkk.ksp.accesscontrol.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_ROLE_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrRoleDef implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String memberIdOid;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction msgFunction;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ROLE_CODE_OID")
	private RoleDef roleDef;

	@Column(name = "ENTRANCE_DATE")
	private Date entranceDate;

	@Column(name = "CANCEL_DATE")
	private Date cancelDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MbrRoleDef(String memberIdOid, tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction,
	        tr.com.mkk.ksp.accesscontrol.orm.RoleDef roleDef) {
		this.memberIdOid = memberIdOid;
		this.msgFunction = msgFunction;
		this.roleDef = roleDef;
	}

	/** default constructor */
	public MbrRoleDef() {
	}

	/** minimal constructor */
	public MbrRoleDef(tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction,
	        tr.com.mkk.ksp.accesscontrol.orm.RoleDef roleDef) {
		this.msgFunction = msgFunction;
		this.roleDef = roleDef;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMemberIdOid() {
		return this.memberIdOid;
	}

	public void setMemberIdOid(String memberIdOid) {
		this.memberIdOid = memberIdOid;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.MsgFunction getMsgFunction() {
		return this.msgFunction;
	}

	public void setMsgFunction(tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction) {
		this.msgFunction = msgFunction;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.RoleDef getRoleDef() {
		return this.roleDef;
	}

	public void setRoleDef(tr.com.mkk.ksp.accesscontrol.orm.RoleDef roleDef) {
		this.roleDef = roleDef;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrRoleDef))
			return false;
		MbrRoleDef castOther = (MbrRoleDef) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Date getEntranceDate() {
		return entranceDate;
	}

	public void setEntranceDate(Date entranceDate) {
		this.entranceDate = entranceDate;
	}

	public Date getCancelDate() {
		return cancelDate;
	}

	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
	}

}
