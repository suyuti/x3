package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserAuth implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_AUTH] tablosundaki [AUTH_FOR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "AUTH_FOR_MBR_ID_OID")
	private String memberIdOid;

	@Column(name = "END_USER_AUTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String endUserAuthDate;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USERCODE_OID")
	private MbrUser mbrUser;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction msgFunction;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "AUTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String authDate;

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MbrUserAuth(
	        String memberIdOid,
	        tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser,
	        tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction, String endUserAuthDate) {
		this.memberIdOid = memberIdOid;
		this.mbrUser = mbrUser;
		this.msgFunction = msgFunction;
		this.endUserAuthDate = endUserAuthDate;
	}

	/** default constructor */
	public MbrUserAuth() {
	}

	/** minimal constructor */
	public MbrUserAuth(
	        tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser,
	        tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction) {
		this.mbrUser = mbrUser;
		this.msgFunction = msgFunction;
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

	/**
	 * @return Returns the endUserAuthDate.
	 */
	public String getEndUserAuthDate() {
		return endUserAuthDate;
	}

	/**
	 * @param endUserAuthDate The endUserAuthDate to set.
	 */
	public void setEndUserAuthDate(String endUserAuthDate) {
		this.endUserAuthDate = endUserAuthDate;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.MbrUser getMbrUser() {
		return this.mbrUser;
	}

	public void setMbrUser(
	        tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser) {
		this.mbrUser = mbrUser;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.MsgFunction getMsgFunction() {
		return this.msgFunction;
	}

	public void setMsgFunction(
	        tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrUserAuth))
			return false;
		MbrUserAuth castOther = (MbrUserAuth) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}