package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
@Table(name = "NOTIF_LISTS")
@Where(clause = "RECORD_STATUS='A'")
public class NotificationList implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [NOTIF_LIST_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_LIST_REFNO")
	private BigDecimal notifListRefNo;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [NOTIF_RULE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_RULE_OID")
	private String notifRuleOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [SEND_START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String sendStartDate;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [SEND_END_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String sendEndDate;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [SEND_START_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_START_TIME")
	private String sendStartTime;

	/** nullable persistent field */
	@Column(name = "TO_MBR_ID_OID")
	private String toMbrOid;

	/** nullable persistent field */
	@Column(name = "TO_USERCODE_OID")
	private String toUserCodeOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [TO_NOTIF_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "TO_NOTIF_TYPE")
	private String toNotifType;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_LISTS] tablosundaki [TO_NOTIF_ADDRESS] kolonu zorunlu bir alandır.")
	@Column(name = "TO_NOTIF_ADDRESS")
	private String toNotifAdress;

	/** persistent field */
	@Column(name = "NOTIF_STAT")
	private String notifStat;

	/** nullable persistent field */
	@Column(name = "SEND_TIME")
	private Date sendTime;

	/** nullable persistent field */
	@Column(name = "NOTIF_SUBJECT")
	private String notifSubject;

	/** nullable persistent field */
	@Column(name = "NOTIF_BODY")
	private Clob notifBody;

	/** nullable persistent field */
	@Column(name = "PACKAGE_ID")
	private String packageId;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NOTIFICATIONS_OID")
	private Notification notification;

	/** nullable persistent field */
	@Column(name = "ACK_STAT")
	private String confirmStat;

	/** nullable persistent field */
	@Column(name = "ACK_JMS_MSG_ID")
	private String confirmJmsMsgId;

	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgIdOid;

	@Column(name = "CONFIRM_TIME")
	private Date confirmTime;

	@Column(name = "CONFIRM_ERROR_CODE_OID")
	private String confirmErrorCodeOid;

	@Column(name = "ACK_RCV_TIME")
	private String ackReceiveTime;

	@Column(name = "NOTIF_LIST_REASON")
	private String notifListReason;

	@Column(name = "LIST_SEQ_NO")
	private long listSeqNo;

	@Column(name = "ADDITIONAL_SERVICE_PARAM")
	private Clob additionalServiceParam;
	
	@Column(name = "CATEGORY")
	private String category;

	/** full constructor */
	public NotificationList(BigDecimal notifListRefNo, String notifRuleOid,
	        String sendStartDate, String sendEndDate, String sendStartTime,
	        String toMbrOid, String toUserCodeOid, String toNotifType,
	        String toNotifAdress, String notifStat, Date sendTime,
	        String notifSubject, Clob notifBody, String packageId,
	        String recordStatus,  Notification notification, String category) {
		this.notifListRefNo = notifListRefNo;
		this.notifRuleOid = notifRuleOid;
		this.sendStartDate = sendStartDate;
		this.sendEndDate = sendEndDate;
		this.sendStartTime = sendStartTime;
		this.toMbrOid = toMbrOid;
		this.toUserCodeOid = toUserCodeOid;
		this.toNotifType = toNotifType;
		this.toNotifAdress = toNotifAdress;
		this.notifStat = notifStat;
		this.sendTime = sendTime;
		this.notifSubject = notifSubject;
		this.notifBody = notifBody;
		this.packageId = packageId;
		this.recordStatus = recordStatus;
		this.category = category;
		this.notification = notification;
	}

	/** default constructor */
	public NotificationList() {
	}

	public String getConfirmErrorCodeOid() {
		return this.confirmErrorCodeOid;
	}

	public void setConfirmErrorCodeOid(String confirmErrorCodeOid) {
		this.confirmErrorCodeOid = confirmErrorCodeOid;
	}

	public String getConfirmMsgIdOid() {
		return this.confirmMsgIdOid;
	}

	public void setConfirmMsgIdOid(String confirmMsgIdOid) {
		this.confirmMsgIdOid = confirmMsgIdOid;
	}

	public Date getConfirmTime() {
		return this.confirmTime;
	}

	public void setConfirmTime(Date confirmTime) {
		this.confirmTime = confirmTime;
	}

	/** minimal constructor */
	public NotificationList(BigDecimal notifListRefNo, String notifRuleOid,
	        String sendStartDate, String sendEndDate, String sendStartTime,
	        String toNotifType, String notifStat) {
		this.notifListRefNo = notifListRefNo;
		this.notifRuleOid = notifRuleOid;
		this.sendStartDate = sendStartDate;
		this.sendEndDate = sendEndDate;
		this.sendStartTime = sendStartTime;
		this.toNotifType = toNotifType;
		this.notifStat = notifStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getNotifListRefNo() {
		return this.notifListRefNo;
	}

	public void setNotifListRefNo(BigDecimal notifListRefNo) {
		this.notifListRefNo = notifListRefNo;
	}

	public String getNotifRuleOid() {
		return this.notifRuleOid;
	}

	public void setNotifRuleOid(String notifRuleOid) {
		this.notifRuleOid = notifRuleOid;
	}

	public String getSendStartDate() {
		return this.sendStartDate;
	}

	public void setSendStartDate(String sendStartDate) {
		this.sendStartDate = sendStartDate;
	}

	public String getSendEndDate() {
		return this.sendEndDate;
	}

	public void setSendEndDate(String sendEndDate) {
		this.sendEndDate = sendEndDate;
	}

	public String getSendStartTime() {
		return this.sendStartTime;
	}

	public void setSendStartTime(String sendStartTime) {
		this.sendStartTime = sendStartTime;
	}

	public String getToMbrOid() {
		return this.toMbrOid;
	}

	public void setToMbrOid(String toMbrOid) {
		this.toMbrOid = toMbrOid;
	}

	public String getToUserCodeOid() {
		return this.toUserCodeOid;
	}

	public void setToUserCodeOid(String toUserCodeOid) {
		this.toUserCodeOid = toUserCodeOid;
	}

	public String getToNotifType() {
		return this.toNotifType;
	}

	public void setToNotifType(String toNotifType) {
		this.toNotifType = toNotifType;
	}

	public String getToNotifAdress() {
		return this.toNotifAdress;
	}

	public void setToNotifAdress(String toNotifAdress) {
		this.toNotifAdress = toNotifAdress;
	}

	public String getNotifStat() {
		return this.notifStat;
	}

	public void setNotifStat(String notifStat) {
		this.notifStat = notifStat;
	}

	public java.util.Date getSendTime() {
		return this.sendTime;
	}

	public void setSendTime(java.util.Date sendTime) {
		this.sendTime = sendTime;
	}

	public String getNotifSubject() {
		return this.notifSubject;
	}

	public void setNotifSubject(String notifSubject) {
		this.notifSubject = notifSubject;
	}

	public Clob getNotifBody() {
		return this.notifBody;
	}

	public void setNotifBody(Clob notifBody) {
		this.notifBody = notifBody;
	}

	public String getPackageId() {
		return this.packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Notification getNotification() {
		return this.notification;
	}

	public void setNotification(Notification notification) {
		this.notification = notification;
	}

	/**
	 * @return Returns the confirmJmsMsgId.
	 */
	public String getConfirmJmsMsgId() {
		return confirmJmsMsgId;
	}

	/**
	 * @param confirmJmsMsgId The confirmJmsMsgId to set.
	 */
	public void setConfirmJmsMsgId(String confirmJmsMsgId) {
		this.confirmJmsMsgId = confirmJmsMsgId;
	}

	/**
	 * @return Returns the confirmStat.
	 */
	public String getConfirmStat() {
		return confirmStat;
	}

	/**
	 * @param confirmStat The confirmStat to set.
	 */
	public void setConfirmStat(String confirmStat) {
		this.confirmStat = confirmStat;
	}

	/**
	 * @return Returns the ackReceiveTime.
	 */
	public String getAckReceiveTime() {
		return ackReceiveTime;
	}

	/**
	 * @param ackReceiveTime The ackReceiveTime to set.
	 */
	public void setAckReceiveTime(String ackReceiveTime) {
		this.ackReceiveTime = ackReceiveTime;
	}

	/**
	 * @param notifListReason The notifListReason to set.
	 */
	public String getNotifListReason() {
		return notifListReason;
	}

	public void setNotifListReason(String notifListReason) {
		this.notifListReason = notifListReason;
	}

	public long getListSeqNo() {
		return listSeqNo;
	}

	public void setListSeqNo(long listSeqNo) {
		this.listSeqNo = listSeqNo;
	}

	public Clob getAdditionalServiceParam() {
		return additionalServiceParam;
	}

	public void setAdditionalServiceParam(Clob additionalServiceParam) {
		this.additionalServiceParam = additionalServiceParam;
	}

	/**
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(String category) {
		this.category = category;
	}
}
