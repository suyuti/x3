package tr.com.mkk.ksp.swiftintegration.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SWIFT_OUT")
@Where(clause = "RECORD_STATUS='A'")
public class SwiftOut implements Serializable {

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
	private BigDecimal msgType;

	@Column(name = "SESSION_NUMBER")
	private String sessionNumber;

	@Column(name = "SERIAL_NUMBER")
	private String serialNumber;

	@Column(name = "MKK_SEND_DATE")
	@Convert(converter = DateStringConverter.class)
	private String mkkSendDate;

	@Column(name = "MKK_SEND_TIME")
	private Date mkkSendTime;

	@Column(name = "ACK_NACK_TIME")
	private String ackNackTime;

	@Column(name = "MSG_BODY_MX")
	private Clob msgBodyMX;

	@Column(name = "MSG_BODY_MT")
	private Clob msgBodyMT;

	@Column(name = "RESULT_CODE")
	private String resultCode;

	@Column(name = "REASON_CODE")
	private String reasonCode;

	@Column(name = "REASON_DESC")
	private String reasonDesc;

	@Column(name = "READ")
	private BigDecimal read;

	@Column(name = "MSG_STATE")
	private String msgState;

	@Column(name = "NOTIF_LIST_OID")
	private String notifListOid;

	@Column(name = "OP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String opDate;

	/** default constructor */
	public SwiftOut() {
	}

	/** full constructor */
	public SwiftOut(String senderBic, String receiverBic, String sendRef, String swiftProcessRef, BigDecimal msgType, String sessionNumber,
	        String serialNumber, String mkkSendDate, Date mkkSendTime, String ackNackTime, Clob msgBodyMX, Clob msgBodyMT, String resultCode,
	        String reasonCode, BigDecimal read, String msgState, String notifListOid, String opDate) {
		this.senderBic = senderBic;
		this.receiverBic = receiverBic;
		this.sendRef = sendRef;
		this.swiftProcessRef = swiftProcessRef;
		this.msgType = msgType;
		this.sessionNumber = sessionNumber;
		this.serialNumber = serialNumber;
		this.mkkSendDate = mkkSendDate;
		this.mkkSendTime = mkkSendTime;
		this.ackNackTime = ackNackTime;
		this.msgBodyMX = msgBodyMX;
		this.msgBodyMT = msgBodyMT;
		this.resultCode = resultCode;
		this.reasonCode = reasonCode;
		this.read = read;
		this.msgState = msgState;
		this.notifListOid = notifListOid;
		this.opDate = opDate;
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

	public BigDecimal getMsgType() {
		return msgType;
	}

	public void setMsgType(BigDecimal msgType) {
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

	public String getMkkSendDate() {
		return mkkSendDate;
	}

	public void setMkkSendDate(String mkkSendDate) {
		this.mkkSendDate = mkkSendDate;
	}

	public Date getMkkSendTime() {
		return mkkSendTime;
	}

	public void setMkkSendTime(Date mkkSendTime) {
		this.mkkSendTime = mkkSendTime;
	}

	public String getAckNackTime() {
		return ackNackTime;
	}

	public void setAckNackTime(String ackNackTime) {
		this.ackNackTime = ackNackTime;
	}

	public Clob getMsgBodyMX() {
		return msgBodyMX;
	}

	public void setMsgBodyMX(Clob msgBodyMX) {
		this.msgBodyMX = msgBodyMX;
	}

	public Clob getMsgBodyMT() {
		return msgBodyMT;
	}

	public void setMsgBodyMT(Clob msgBodyMT) {
		this.msgBodyMT = msgBodyMT;
	}

	public String getResultCode() {
		return resultCode;
	}

	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}

	public String getReasonCode() {
		return reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}

	public String getReasonDesc() {
		return reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}

	public BigDecimal getRead() {
		return read;
	}

	public void setRead(BigDecimal read) {
		this.read = read;
	}

	public String getMsgState() {
		return msgState;
	}

	public void setMsgState(String msgState) {
		this.msgState = msgState;
	}

	public String getNotifListOid() {
		return notifListOid;
	}

	public void setNotifListOid(String notifListOid) {
		this.notifListOid = notifListOid;
	}

	public String getOpDate() {
		return opDate;
	}

	public void setOpDate(String opDate) {
		this.opDate = opDate;
	}
}
