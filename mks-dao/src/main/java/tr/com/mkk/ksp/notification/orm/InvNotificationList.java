package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.sql.Clob;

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
@Table(name = "INV_NOTIFICATION_LISTS")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotificationList implements Serializable {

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
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [SEND_START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String sendStartDate;

	/** persistent field */
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [SEND_START_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_START_TIME")
	private String sendStartTime;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** persistent field */
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [NOTIF_CHANNEL_OID] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CHANNEL_OID")
	private String notifChannel;

	/** nullable persistent field */
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [TO_NOTIF_ADDRESS] kolonu zorunlu bir alandır.")
	@Column(name = "TO_NOTIF_ADDRESS")
	private String toNotifAdress;

	/** persistent field */
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [NOTIF_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_STAT")
	private String notifStat;

	/** nullable persistent field */
	@Column(name = "SEND_DATE")
	@Convert(converter = DateStringConverter.class)
	private String sendDate;

	/** nullable persistent field */
	@Column(name = "SEND_TIME")
	private String sendTime;

	/** nullable persistent field */
	@NotNull(message = "[INV_NOTIFICATION_LISTS] tablosundaki [MSG_BODY] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_BODY")
	private Clob msgBody;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE")
	private String errorCode;

	/** nullable persistent field */
	@Column(name = "NOTIF_SUBJECT")
	private String notifSubject;

	/** nullable persistent field */
	@Column(name = "OUTGOING_OID")
	private String outgoingOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	/** nullable persistent field */
	@Column(name = "INV_NOTIFICATION_OID")
	private String invNotificationOid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_NOTIF_CHOICE_OID")
	private InvNotificationChoice invNotificationChoice;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_NOTIF_OPERATION_OID")
	private InvNotifOperation invNotifOperation;

	/** full constructor */
	public InvNotificationList(String sendStartDate, String sendStartTime, String toInvRegNoOid, String notifChannelOid,
	        String toNotifAdress, String notifStat,
	        String sendDate, String sendTime, Clob msgBody, String errorCode, String notifSubject, String outgoingOid,
	        String recordStatus, String userCreated) {
		this.sendStartDate = sendStartDate;
		this.sendStartTime = sendStartTime;
		this.notifChannel = notifChannelOid;
		this.toNotifAdress = toNotifAdress;
		this.notifStat = notifStat;
		this.sendDate = sendDate;
		this.sendTime = sendTime;
		this.msgBody = msgBody;
		this.errorCode = errorCode;
		this.notifSubject = notifSubject;
		this.outgoingOid = outgoingOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public InvNotificationList() {
	}

	/** minimal constructor */
	public InvNotificationList(String sendStartDate, String sendStartTime, String notifChannelOid, String notifStat) {
		this.sendStartDate = sendStartDate;
		this.sendStartTime = sendStartTime;
		this.notifChannel = notifChannelOid;
		this.notifStat = notifStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSendStartDate() {
		return this.sendStartDate;
	}

	public void setSendStartDate(String sendStartDate) {
		this.sendStartDate = sendStartDate;
	}

	public String getSendStartTime() {
		return this.sendStartTime;
	}

	public void setSendStartTime(String sendStartTime) {
		this.sendStartTime = sendStartTime;
	}

	public String getNotifChannel() {
		return this.notifChannel;
	}

	public void setNotifChannel(String notifChannel) {
		this.notifChannel = notifChannel;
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

	public String getSendDate() {
		return this.sendDate;
	}

	public void setSendDate(String sendDate) {
		this.sendDate = sendDate;
	}

	public String getSendTime() {
		return this.sendTime;
	}

	public void setSendTime(String sendTime) {
		this.sendTime = sendTime;
	}

	public Clob getMsgBody() {
		return this.msgBody;
	}

	public void setMsgBody(Clob msgBody) {
		this.msgBody = msgBody;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getNotifSubject() {
		return this.notifSubject;
	}

	public void setNotifSubject(String notifSubject) {
		this.notifSubject = notifSubject;
	}

	public String getOutgoingOid() {
		return this.outgoingOid;
	}

	public void setOutgoingOid(String outgoingOid) {
		this.outgoingOid = outgoingOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public tr.com.mkk.ksp.notification.orm.InvNotifOperation getInvNotifOperation() {
		return invNotifOperation;
	}

	public void setInvNotifOperation(tr.com.mkk.ksp.notification.orm.InvNotifOperation invNotifOperation) {
		this.invNotifOperation = invNotifOperation;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getInvNotificationOid() {
		return invNotificationOid;
	}

	public void setInvNotificationOid(String invNotificationOid) {
		this.invNotificationOid = invNotificationOid;
	}

	public tr.com.mkk.ksp.notification.orm.InvNotificationChoice getInvNotificationChoice() {
		return invNotificationChoice;
	}

	public void setInvNotificationChoice(tr.com.mkk.ksp.notification.orm.InvNotificationChoice invNotificationChoice) {
		this.invNotificationChoice = invNotificationChoice;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvNotificationList))
			return false;
		InvNotificationList castOther = (InvNotificationList) other;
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
