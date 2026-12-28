package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.sql.Blob;
import java.util.Date;

import javax.persistence.Column;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIFICATION_ATTACHMENT")
@Where(clause = "RECORD_STATUS='A'")
public class NotificationAttachment implements Serializable {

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
	@Column(name = "NOTIFICATION_OID")
	private String notificationOid;

	/** nullable persistent field */
	@Column(name = "ATTACHMENT")
	private Blob attachment;

	/** nullable persistent field */
	@Column(name = "FILE_NAME")
	private String filename;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "NOTIF_RULE_OID")
	private String notifRuleOid;

	/** full constructor */
	public NotificationAttachment(String notificationOid, Blob attachment, String filename, String recordStatus) {
		this.notificationOid = notificationOid;
		this.attachment = attachment;
		this.filename = filename;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public NotificationAttachment() {
	}

	/** minimal constructor */
	public NotificationAttachment(String notificationOid) {
		this.notificationOid = notificationOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getNotificationOid() {
		return this.notificationOid;
	}

	public void setNotificationOid(String notificationOid) {
		this.notificationOid = notificationOid;
	}

	public Blob getAttachment() {
		return this.attachment;
	}

	public void setAttachment(Blob attachment) {
		this.attachment = attachment;
	}

	public String getFilename() {
		return this.filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getNotifRuleOid() {
		return notifRuleOid;
	}

	public void setNotifRuleOid(String notifRuleOid) {
		this.notifRuleOid = notifRuleOid;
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
		if (!(other instanceof NotificationAttachment))
			return false;
		NotificationAttachment castOther = (NotificationAttachment) other;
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
