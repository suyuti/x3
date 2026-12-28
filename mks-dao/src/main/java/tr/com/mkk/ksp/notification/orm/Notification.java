package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIFICATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class Notification implements Serializable {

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
	@NotNull(message = "[NOTIFICATIONS] tablosundaki [NOTIF_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_REFNO")
	private BigDecimal notifRefNo;

	/** nullable persistent field */
	@NotNull(message = "[NOTIFICATIONS] tablosundaki [SERVICE_PARAM] kolonu zorunlu bir alandır.")
	@Column(name = "SERVICE_PARAM")
	private Clob serviceParam;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@Column(name = "SENDER_NOTIF_REFNO")
	private String senderReference;

	/** nullable persistent field */
	@NotNull(message = "[NOTIFICATIONS] tablosundaki [ERROR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@Column(name = "MSG_SEQ_NO")
	private String msgSeqNo;

	/** persistent field */
	@NotNull(message = "[NOTIFICATIONS] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** persistent field */
	@NotNull(message = "[NOTIFICATIONS] tablosundaki [NOTIF_CREATE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CREATE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String notifCreationDate;

	@Column(name = "OPERATION")
	private String operation;

	/** full constructor */
	public Notification(Clob serviceParam) {
		this.serviceParam = serviceParam;
	}

	/** default constructor */
	public Notification() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Clob getServiceParam() {
		return this.serviceParam;
	}

	public void setServiceParam(Clob serviceParam) {
		this.serviceParam = serviceParam;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSenderReference() {
		return this.senderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(String msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getNotifCreationDate() {
		return this.notifCreationDate;
	}

	public void setNotifCreationDate(String notifCreationDate) {
		this.notifCreationDate = notifCreationDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Notification))
			return false;
		Notification castOther = (Notification) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public BigDecimal getNotifRefNo() {
		return notifRefNo;
	}

	public void setNotifRefNo(BigDecimal notifRefNo) {
		this.notifRefNo = notifRefNo;
	}

	public String getOperation() {
		return operation;
	}

	public void setOperation(String operation) {
		this.operation = operation;
	}

}
