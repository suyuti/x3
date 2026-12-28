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
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "NotifPrivateKeyCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_PRIVATE_KEYS")
@Where(clause = "RECORD_STATUS='A' and KEY_STATUS='A'")
public class NotifPrivateKey implements Serializable {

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
	@MksIndexedField
	@MksDisplayField(header = "Kod")
	@NotNull(message = "[NOTIF_PRIVATE_KEYS] tablosundaki [PRIVATE_KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "PRIVATE_KEY_CODE")
	private String privateKeyCode;

	/** persistent field */
	@MksDisplayField(header = "Değer")
	@NotNull(message = "[NOTIF_PRIVATE_KEYS] tablosundaki [KEY_VALUE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_VALUE")
	private String keyValue;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_PRIVATE_KEYS] tablosundaki [START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "START_DATE")
	private Date startDate;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_PRIVATE_KEYS] tablosundaki [END_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "END_DATE")
	private Date endDate;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_PRIVATE_KEYS] tablosundaki [KEY_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_STATUS")
	private String keyStatus;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public NotifPrivateKey(String privateKeyCode, String keyValue, String keyStatus, String recordStatus) {
		this.privateKeyCode = privateKeyCode;
		this.keyValue = keyValue;
		this.keyStatus = keyStatus;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public NotifPrivateKey() {
	}

	public String getPrivateKeyCode() {
		return privateKeyCode;
	}

	public void setPrivateKeyCode(String privateKeyCode) {
		this.privateKeyCode = privateKeyCode;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getKeyStatus() {
		return keyStatus;
	}

	public void setKeyStatus(String keyStatus) {
		this.keyStatus = keyStatus;
	}

	public String getKeyValue() {
		return keyValue;
	}

	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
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

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	/** minimal constructor */
	public NotifPrivateKey(String keyValue) {
		this.keyValue = keyValue;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof NotifPrivateKey))
			return false;
		NotifPrivateKey castOther = (NotifPrivateKey) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}