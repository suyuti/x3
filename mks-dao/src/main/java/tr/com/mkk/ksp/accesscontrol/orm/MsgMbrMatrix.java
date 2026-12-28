package tr.com.mkk.ksp.accesscontrol.orm;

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
@Table(name = "MSG_USERTYPE_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class MsgMbrMatrix implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNC_OID")
	private MsgFunction msgFunction;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[MSG_USERTYPE_AUTH] tablosundaki [USER_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "USER_TYPE")
	private String userType;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MsgMbrMatrix(String objid, String memberClassOid, String memberTypeOid, MsgFunction msgFunction, String userType) {
		this.objid = objid;
		this.msgFunction = msgFunction;
		this.userType = userType;
	}

	/** default constructor */
	public MsgMbrMatrix() {
	}

	/** minimal constructor */
	public MsgFunction getMsgFunction() {
		return this.msgFunction;
	}

	public void setMsgFunction(MsgFunction msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String getUserType() {
		return this.userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MsgMbrMatrix))
			return false;
		MsgMbrMatrix castOther = (MsgMbrMatrix) other;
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
