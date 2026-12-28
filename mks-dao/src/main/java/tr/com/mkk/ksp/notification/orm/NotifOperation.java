package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_OPERATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class NotifOperation implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[NOTIF_OPERATIONS] tablosundaki [NOTIF_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_STAT")
	private String notifStat;

	@NotNull(message = "[NOTIF_OPERATIONS] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "NOTIF_ERROR_DESC")
	private String notifErrorDesc;

	@Column(name = "NOTIF_REASON")
	private String notifReason;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	@NotNull(message = "[NOTIF_OPERATIONS] tablosundaki [NOTIFICATION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIFICATION_OID")
	private String notificationOid;

	@NotNull(message = "[NOTIF_OPERATIONS] tablosundaki [NOTIF_CHANNEL] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CHANNEL")
	private String notifChannel;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[NOTIF_OPERATIONS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	/** default constructor */
	public NotifOperation() {
	}

	public boolean equals(Object other) {
		if (!(other instanceof NotifOperation))
			return false;
		NotifOperation castOther = (NotifOperation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getNotifStat() {
		return notifStat;
	}

	public void setNotifStat(String notifStat) {
		this.notifStat = notifStat;
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getNotifErrorDesc() {
		return notifErrorDesc;
	}

	public void setNotifErrorDesc(String notifErrorDesc) {
		this.notifErrorDesc = notifErrorDesc;
	}

	public String getNotifReason() {
		return notifReason;
	}

	public void setNotifReason(String notifReason) {
		this.notifReason = notifReason;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getNotificationOid() {
		return notificationOid;
	}

	public void setNotificationOid(String notificationOid) {
		this.notificationOid = notificationOid;
	}

	public String getNotifChannel() {
		return notifChannel;
	}

	public void setNotifChannel(String notifChannel) {
		this.notifChannel = notifChannel;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

}