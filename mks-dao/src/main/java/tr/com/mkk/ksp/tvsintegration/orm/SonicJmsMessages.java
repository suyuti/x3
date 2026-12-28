package tr.com.mkk.ksp.tvsintegration.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SONIC_JMS_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class SonicJmsMessages implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "JMS_MSG_ID")
	private String jmsMessageId;

	@Column(name = "JMS_FLAG")
	private String jmsFlag;

	@Column(name = "MSG_TEXT")
	private Clob messageText;

	@Column(name = "JMS_DESTINATION")
	private String jmsDestination;

	@Column(name = "JMS_MSG_SEND_TIME")
	private String jmsMessageSendTime;

	@Column(name = "JMS_MSG_RCV_TIME")
	private String jmsMessageReceiveTime;

	@NotNull(message = "[SONIC_JMS_MESSAGES] tablosundaki [SENDER_REFERENCE] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER_REFERENCE")
	private String senderReference;

	@Column(name = "PREPARATION_DATE")
	private Date preparationDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SENDER_MEMBER")
	private String senderMember;

	@Column(name = "RECEIVER_MEMBER")
	private String receiverMember;

	@Column(name = "MSG_TYPE")
	private String msgType;

	@Column(name = "MSG_PURPOSE")
	private String msgPurpose;

	@Column(name = "SENDER_USER")
	private String senderUser;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	public SonicJmsMessages() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getJmsMessageId() {
		return jmsMessageId;
	}

	public void setJmsMessageId(String jmsMessageId) {
		this.jmsMessageId = jmsMessageId;
	}

	public String getJmsFlag() {
		return jmsFlag;
	}

	public void setJmsFlag(String jmsFlag) {
		this.jmsFlag = jmsFlag;
	}

	public Clob getMessageText() {
		return messageText;
	}

	public void setMessageText(Clob messageText) {
		this.messageText = messageText;
	}

	public String getJmsDestination() {
		return jmsDestination;
	}

	public void setJmsDestination(String jmsDestination) {
		this.jmsDestination = jmsDestination;
	}

	public String getJmsMessageSendTime() {
		return jmsMessageSendTime;
	}

	public void setJmsMessageSendTime(String jmsMessageSendTime) {
		this.jmsMessageSendTime = jmsMessageSendTime;
	}

	public String getJmsMessageReceiveTime() {
		return jmsMessageReceiveTime;
	}

	public void setJmsMessageReceiveTime(String jmsMessageReceiveTime) {
		this.jmsMessageReceiveTime = jmsMessageReceiveTime;
	}

	public String getSenderReference() {
		return senderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public Date getPreparationDate() {
		return preparationDate;
	}

	public void setPreparationDate(Date preparationDate) {
		this.preparationDate = preparationDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSenderMember() {
		return senderMember;
	}

	public void setSenderMember(String senderMember) {
		this.senderMember = senderMember;
	}

	public String getReceiverMember() {
		return receiverMember;
	}

	public void setReceiverMember(String receiverMember) {
		this.receiverMember = receiverMember;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgPurpose() {
		return msgPurpose;
	}

	public void setMsgPurpose(String msgPurpose) {
		this.msgPurpose = msgPurpose;
	}

	public String getSenderUser() {
		return senderUser;
	}

	public void setSenderUser(String senderUser) {
		this.senderUser = senderUser;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

}
