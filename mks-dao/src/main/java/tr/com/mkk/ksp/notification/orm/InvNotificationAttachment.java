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
@Table(name = "INV_NOTIFICATION_ATTACHMENT")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotificationAttachment implements Serializable {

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
	private String invNotificationOid;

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

	/** full constructor */
	public InvNotificationAttachment(String invNotificationOid, Blob attachment, String filename, String recordStatus) {
		this.invNotificationOid = invNotificationOid;
		this.attachment = attachment;
		this.filename = filename;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public InvNotificationAttachment() {
	}

	/** minimal constructor */
	public InvNotificationAttachment(String invNotificationOid) {
		this.invNotificationOid = invNotificationOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInvNotificationOid() {
		return this.invNotificationOid;
	}

	public void setInvNotificationOid(String invNotificationOid) {
		this.invNotificationOid = invNotificationOid;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvNotificationAttachment))
			return false;
		InvNotificationAttachment castOther = (InvNotificationAttachment) other;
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
