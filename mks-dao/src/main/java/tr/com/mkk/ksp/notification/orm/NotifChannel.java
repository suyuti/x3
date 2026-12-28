package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;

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
@MksCacheable(cacheName = "NotificationChannelCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_CHANNELS")
@Where(clause = "RECORD_STATUS='A'")
public class NotifChannel implements Serializable {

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
	@MksDisplayField(header = "Kanal Kodu")
	@NotNull(message = "[NOTIF_CHANNELS] tablosundaki [NOTIF_CHANNEL_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CHANNEL_CODE")
	private String channelCode;

	/** nullable persistent field */
	@MksDisplayField(header = "Kanal Açıklaması")
	@Column(name = "NOTIF_CHANNEL_DESC")
	private String channelDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public NotifChannel(String channelCode, String channelDesc, String recordStatus, String userCreated) {
		this.channelCode = channelCode;
		this.channelDesc = channelDesc;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public NotifChannel() {
	}

	/** minimal constructor */
	public NotifChannel(String channelCode) {
		this.channelCode = channelCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getChannelCode() {
		return this.channelCode;
	}

	public void setChannelCode(String channelCode) {
		this.channelCode = channelCode;
	}

	public String getChannelDesc() {
		return this.channelDesc;
	}

	public void setChannelDesc(String channelDesc) {
		this.channelDesc = channelDesc;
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
		if (!(other instanceof NotifChannel))
			return false;
		NotifChannel castOther = (NotifChannel) other;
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
