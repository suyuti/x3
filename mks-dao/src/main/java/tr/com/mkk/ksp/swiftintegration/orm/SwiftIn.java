package tr.com.mkk.ksp.swiftintegration.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "SWIFT_IN")
@Where(clause = "RECORD_STATUS='A'")
public class SwiftIn implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SENDER_BIC")
	private String senderBic;

	@Column(name = "RECEIVER_BIC")
	private String receiverBic;

	@Column(name = "SEND_REF")
	private String sendRef;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "MSG_TYPE")
	private int msgType;

	@Column(name = "SESSION_NUMBER")
	private String sessionNumber;

	@Column(name = "SERIAL_NUMBER")
	private String serialNumber;

	@Column(name = "SWIFT_OUTPUT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String swiftOutputDate;

	@Column(name = "SWIFT_OUTPUT_TIME")
	private Date swiftOutputTime;

	@Column(name = "MSG_INPUT_REF")
	private String msgInputRef;

	@Column(name = "MSG_BODY_MX")
	private Clob msgBodyMx;

	@Column(name = "MSG_BODY_MT")
	private Clob msgBodyMt;

	private int read;
	@Column(name = "RECEIVED_DATE")
	private Date receivedDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "MSG_FUNCTION")
	private String msgFunction;

	/** default constructor */
	public SwiftIn() {
	}

	public SwiftIn(String objid, String senderBic, String receiverBic,
	        String sendRef, String swiftProcessRef, int msgType,
	        String sessionNumber, String serialNumber, String swiftOutputDate,
	        Date swiftOutputTime, String msgInputRef, Clob msgBodyMx,
	        Clob msgBodyMt, int read, Date receivedDate, String msgIdOid,
	        String errorCodeOid, String msgFunction) {
		super();
		this.objid = objid;
		this.senderBic = senderBic;
		this.receiverBic = receiverBic;
		this.sendRef = sendRef;
		this.swiftProcessRef = swiftProcessRef;
		this.msgType = msgType;
		this.sessionNumber = sessionNumber;
		this.serialNumber = serialNumber;
		this.swiftOutputDate = swiftOutputDate;
		this.swiftOutputTime = swiftOutputTime;
		this.msgInputRef = msgInputRef;
		this.msgBodyMx = msgBodyMx;
		this.msgBodyMt = msgBodyMt;
		this.read = read;
		this.receivedDate = receivedDate;
		this.msgIdOid = msgIdOid;
		this.errorCodeOid = errorCodeOid;
		this.msgFunction = msgFunction;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSenderBic() {
		return senderBic;
	}

	public void setSenderBic(String senderBic) {
		this.senderBic = senderBic;
	}

	public String getReceiverBic() {
		return receiverBic;
	}

	public void setReceiverBic(String receiverBic) {
		this.receiverBic = receiverBic;
	}

	public String getSendRef() {
		return sendRef;
	}

	public void setSendRef(String sendRef) {
		this.sendRef = sendRef;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public int getMsgType() {
		return msgType;
	}

	public void setMsgType(int msgType) {
		this.msgType = msgType;
	}

	public String getSessionNumber() {
		return sessionNumber;
	}

	public void setSessionNumber(String sessionNumber) {
		this.sessionNumber = sessionNumber;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getSwiftOutputDate() {
		return swiftOutputDate;
	}

	public void setSwiftOutputDate(String swiftOutputDate) {
		this.swiftOutputDate = swiftOutputDate;
	}

	public Date getSwiftOutputTime() {
		return swiftOutputTime;
	}

	public void setSwiftOutputTime(Date swiftOutputTime) {
		this.swiftOutputTime = swiftOutputTime;
	}

	public String getMsgInputRef() {
		return msgInputRef;
	}

	public void setMsgInputRef(String msgInputRef) {
		this.msgInputRef = msgInputRef;
	}

	public Clob getMsgBodyMx() {
		return msgBodyMx;
	}

	public void setMsgBodyMx(Clob msgBodyMx) {
		this.msgBodyMx = msgBodyMx;
	}

	public Clob getMsgBodyMt() {
		return msgBodyMt;
	}

	public void setMsgBodyMt(Clob msgBodyMt) {
		this.msgBodyMt = msgBodyMt;
	}

	public int getRead() {
		return read;
	}

	public void setRead(int read) {
		this.read = read;
	}

	public Date getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	public void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SwiftIn))
			return false;
		SwiftIn castOther = (SwiftIn) other;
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
