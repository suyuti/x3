package tr.com.mkk.ksp.kapintegration.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "KAP_CA_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class KAPCaMessage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[KAP_CA_MESSAGES] tablosundaki [SENDER_REFERENCE] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER_REFERENCE")
	private String senderReference;

	@Column(name = "ANNOUNCEMENT_ID")
	private BigDecimal announcementId;

	@Column(name = "ISSUER_TITLE")
	private String issuerTitle;

	@Column(name = "ANNOUNCEMENT_CATEGORY")
	private String announcementCategory;

	@Column(name = "ANNOUNCEMENT_TYPE")
	private String announcementType;

	@Column(name = "EVENT_TYPE")
	private String eventType;

	@Column(name = "SUB_EVENT_TYPE")
	private String subEventType;

	@Column(name = "EVENT_ID")
	private BigDecimal eventId;

	@Column(name = "UPDATE_FLAG")
	private String updateFlag;

	@Column(name = "CORRECTION_FLAG")
	private String correctionFlag;

	@Column(name = "CANCEL_FLAG")
	private String cancelFlag;

	@Column(name = "CA_MESSAGE")
	private Clob caMessage;

	@Column(name = "TYPE")
	private String messageType;

	@Column(name = "PURPOSE")
	private String messagePurpose;

	@Column(name = "RECEIVED_DATE")
	private Date receivedDate;

	@Column(name = "MSG_STATE")
	private String messageState;
	
	@Column(name = "ERROR_CODE")
	private String errorCode;
	
	@Column(name = "ERROR_DESC")
	private String errorDesc;
	
	@Column(name = "ERROR_DETAILS")
	private Clob errorDetails;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSenderReference() {
		return senderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public BigDecimal getAnnouncementId() {
		return announcementId;
	}

	public void setAnnouncementId(BigDecimal announcementId) {
		this.announcementId = announcementId;
	}

	public String getIssuerTitle() {
		return issuerTitle;
	}

	public void setIssuerTitle(String issuerTitle) {
		this.issuerTitle = issuerTitle;
	}

	public String getAnnouncementCategory() {
		return announcementCategory;
	}

	public void setAnnouncementCategory(String announcementCategory) {
		this.announcementCategory = announcementCategory;
	}

	public String getAnnouncementType() {
		return announcementType;
	}

	public void setAnnouncementType(String announcementType) {
		this.announcementType = announcementType;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getSubEventType() {
		return subEventType;
	}

	public void setSubEventType(String subEventType) {
		this.subEventType = subEventType;
	}

	public BigDecimal getEventId() {
		return eventId;
	}

	public void setEventId(BigDecimal eventId) {
		this.eventId = eventId;
	}

	public String getUpdateFlag() {
		return updateFlag;
	}

	public void setUpdateFlag(String updateFlag) {
		this.updateFlag = updateFlag;
	}

	public String getCorrectionFlag() {
		return correctionFlag;
	}

	public void setCorrectionFlag(String correctionFlag) {
		this.correctionFlag = correctionFlag;
	}

	public String getCancelFlag() {
		return cancelFlag;
	}

	public void setCancelFlag(String cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public Clob getCaMessage() {
		return caMessage;
	}

	public void setCaMessage(Clob caMessage) {
		this.caMessage = caMessage;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public String getMessagePurpose() {
		return messagePurpose;
	}

	public void setMessagePurpose(String messagePurpose) {
		this.messagePurpose = messagePurpose;
	}

	public Date getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getMessageState() {
		return messageState;
	}

	public void setMessageState(String messageState) {
		this.messageState = messageState;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public Clob getErrorDetails() {
		return errorDetails;
	}

	public void setErrorDetails(Clob errorDetails) {
		this.errorDetails = errorDetails;
	}

}