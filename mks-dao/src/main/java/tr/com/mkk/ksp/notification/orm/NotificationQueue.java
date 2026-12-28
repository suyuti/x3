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
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "NotifQueueCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_QUEUES")
@Where(clause = "RECORD_STATUS='A'")
public class NotificationQueue implements Serializable {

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
	@MksDisplayField(header = "Üye Kodu")
	@NotNull(message = "[NOTIF_QUEUES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@MksDisplayField(header = "Kuyruk Adı")
	@NotNull(message = "[NOTIF_QUEUES] tablosundaki [QUEUE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "QUEUE_NAME")
	private String queueName;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public NotificationQueue(String mbrIdOid, String queueName, String recordStatus,   String userCreated) {
		this.mbrIdOid = mbrIdOid;
		this.queueName = queueName;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public NotificationQueue() {
	}

	/** minimal constructor */
	public NotificationQueue(String mbrIdOid, String queueName) {
		this.mbrIdOid = mbrIdOid;
		this.queueName = queueName;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getQueueName() {
		return this.queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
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
		if (!(other instanceof NotificationQueue))
			return false;
		NotificationQueue castOther = (NotificationQueue) other;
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
