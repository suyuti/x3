package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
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
@Table(name = "NOTIF_MBR_MAIL_ADDRESSES")
@Where(clause = "RECORD_STATUS='A'")
public class NotifMbrMailAddress implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[NOTIF_MBR_MAIL_ADDRESSES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_MBR_MAIL_ADDRESSES] tablosundaki [MSG_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	/** nullable persistent field */
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_MBR_MAIL_ADDRESSES] tablosundaki [MAIL_ADDRESS] kolonu zorunlu bir alandır.")
	@Column(name = "MAIL_ADDRESS")
	private String mailAddress;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public NotifMbrMailAddress(String mbrIdOid, String msgTypeOid, String msgFunctionOid, String mailAddress, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.msgTypeOid = msgTypeOid;
		this.msgFunctionOid = msgFunctionOid;
		this.mailAddress = mailAddress;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public NotifMbrMailAddress() {
	}

	/** minimal constructor */
	public NotifMbrMailAddress(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMsgTypeOid() {
		return this.msgTypeOid;
	}

	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getMailAddress() {
		return this.mailAddress;
	}

	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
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

	public boolean equals(Object other) {
		if (!(other instanceof NotifMbrMailAddress))
			return false;
		NotifMbrMailAddress castOther = (NotifMbrMailAddress) other;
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
