package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;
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
import tr.com.mkk.dao.util.HibernateUtil;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class Message implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "SENDER_REF")
	private String senderReference;

	/** nullable persistent field */
	@Column(name = "PREPARATION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String preparationDate;

	/** nullable persistent field */
	@Column(name = "VERSION")
	private String version;

	/** nullable persistent field */
	@Column(name = "MSG_LOB")
	private Clob msgLob;

	/** nullable persistent field */
	@Column(name = "MESSAGE_ID")
	private String messageId;

	/** nullable persistent field */
	@NotNull(message = "[MESSAGES] tablosundaki [RECEIVED_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "RECEIVED_DATE")
	@Convert(converter = DateStringConverter.class)
	private String receivedDate;

	/** nullable persistent field */
	@NotNull(message = "[MESSAGES] tablosundaki [RECEIVED_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "RECEIVED_TIME")
	private String receivedTime;

	/** nullable persistent field */
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MESSAGES] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@NotNull(message = "[MESSAGES] tablosundaki [SDR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_USERCODE_OID")
	private String sdrUsercodeOid;

	@Column(name = "MSG_CHANNEL")
	private String msgChannel;

	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "SIGNATURE")
	private Clob signature;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PROCESS_FLAG")
	private String messageFlag;

	@Column(name = "JMS_MESSSAGE_ID")
	private String jmsMessageId;

	@Column(name = "ORDER_COUNT")
	private String orderCount;

	@Column(name = "RETURN_MESSAGE")
	private Clob returnMessage;
	
	@Column(name="API_TYPE")
	private String apiType;

	/**
	 * @return Returns the orderCount.
	 */
	public String getOrderCount() {
		return orderCount;
	}

	/**
	 * @param orderCount The orderCount to set.
	 */
	public void setOrderCount(String orderCount) {
		this.orderCount = orderCount;
	}

	/**
	 * @return Returns the jmsMessageId.
	 */
	public String getJmsMessageId() {
		return jmsMessageId;
	}

	/**
	 * @param jmsMessageId The jmsMessageId to set.
	 */
	public void setJmsMessageId(String jmsMessageId) {
		this.jmsMessageId = jmsMessageId;
	}

	/**
	 * @return Returns the signature.
	 */
	public Clob getSignature() {
		return signature;
	}

	/**
	 * @param signature The signature to set.
	 */
	public void setSignature(Clob signature) {
		this.signature = signature;
	}

	public String getSdrMbrIdOid() {
		return sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String senderMember) {
		this.sdrMbrIdOid = senderMember;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public Message(String senderReference, String preparationDate, String version, Clob msgLob, String messageId, String receivedDate,
	        String receivedTime, String rcvMbrIdOid, String sdrMbrIdOid, String errorCodeOid, String sdrUsercodeOid, String msgTypeOid,
	        String msgFunction) {
		this.senderReference = senderReference;
		this.preparationDate = preparationDate;
		this.version = version;
		this.msgLob = msgLob;
		this.messageId = messageId;
		this.receivedDate = receivedDate;
		this.receivedTime = receivedTime;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.errorCodeOid = errorCodeOid;
		this.sdrUsercodeOid = sdrUsercodeOid;
		this.msgTypeOid = msgTypeOid;
		this.msgFunctionOid = msgFunction;
	}

	/** default constructor */
	public Message() {
	}

	public Message(String objid) {
		this.objid = objid;
	}

	public String getMsgChannel() {
		return this.msgChannel;
	}

	public void setMsgChannel(String msgChannel) {
		this.msgChannel = msgChannel;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSenderReference() {
		return this.senderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public String getPreparationDate() {
		return this.preparationDate;
	}

	public void setPreparationDate(String preparationDate) {
		this.preparationDate = preparationDate;
	}

	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public Clob getMsgLob() {
		return this.msgLob;
	}

	public void setMsgLob(Clob msgLob) {
		this.msgLob = msgLob;
	}

	public String getMessageId() {
		return this.messageId;
	}

	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}

	public String getReceivedDate() {
		return this.receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getReceivedTime() {
		return this.receivedTime;
	}

	public void setReceivedTime(String receivedTime) {
		this.receivedTime = receivedTime;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getApiType() {
		return apiType;
	}

	public void setApiType(String apiType) {
		this.apiType = apiType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Message))
			return false;
		Message castOther = (Message) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	/**
	 * @return
	 */
	public String getSdrUsercodeOid() {
		return sdrUsercodeOid;
	}

	/**
	 * @param string
	 */
	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	/**
	 * @param string
	 */
	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}

	/**
	 * @param string
	 */
	public void setSdrUsercodeOid(String string) {
		this.sdrUsercodeOid = string;
	}

	/**
	 * @return Returns the messageFlag.
	 */
	public String getMessageFlag() {
		return messageFlag;
	}

	/**
	 * @param messageFlag The messageFlag to set.
	 */
	public void setMessageFlag(String messageFlag) {
		this.messageFlag = messageFlag;
	}

	public Clob getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(Clob returnMessage) {
		this.returnMessage = returnMessage;
	}

	public void setReturnMessage(String returnMessage) throws Exception {
		this.returnMessage = HibernateUtil.stringToClob(returnMessage);
	}
}