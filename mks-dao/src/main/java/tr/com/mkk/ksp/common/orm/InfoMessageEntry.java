package tr.com.mkk.ksp.common.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INFO_MESSAGE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class InfoMessageEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INFO_MESSAGE_ENTRIES] tablosundaki [INFO_MSG_ID] kolonu zorunlu bir alandır.")
	@Column(name = "INFO_MSG_ID")
	private String infoMsgId;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUsercodeOid;

	@Column(name = "MSG_SUBJECT")
	private String msgSubject;

	@Column(name = "MESSAGE")
	private String message;

	@NotNull(message = "[INFO_MESSAGE_ENTRIES] tablosundaki [MSG_PRIORITY] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_PRIORITY")
	private String msgPriority;

	@Column(name = "MBR_CLASS_OID")
	private String mbrClassOid;

	@Column(name = "MBR_TYPE_OID")
	private String mbrTypeOid;

	@Column(name = "ENTRY_USERCODE_OID")
	private String entryUsercodeOid;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "APP_MBR_USR_CODE_OID")
	private String approveUsercodeOid;

	@Column(name = "APPROVE_DATE")
	private Date approveDate;

	@Column(name = "OLD_SUBJECT")
	private String oldSubject;

	@Column(name = "OLD_MESSAGE")
	private String oldMessage;

	@Column(name = "GUNCEL_STAT")
	private String guncelStat;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ANNOUNCEMENT_TYPE")
	private String announcementType;

	/** full constructor */
	public InfoMessageEntry(String infoMsgId, String mbrIdOid, String mbrUsercodeOid, String msgSubject, String message, String msgPriority,
	        String mbrClassOid, String mbrTypeOid, String entryUsercodeOid, Date entryDate, String approveUsercodeOid, Date approveDate,
	        String oldSubject, String oldMessage, String guncelStat, String opStat, String recordStatus, String announcementType) {

		this.infoMsgId = infoMsgId;
		this.mbrIdOid = mbrIdOid;
		this.mbrUsercodeOid = mbrUsercodeOid;
		this.msgSubject = msgSubject;
		this.message = message;
		this.msgPriority = msgPriority;
		this.mbrClassOid = mbrClassOid;
		this.mbrTypeOid = mbrTypeOid;
		this.entryUsercodeOid = entryUsercodeOid;
		this.entryDate = entryDate;
		this.approveUsercodeOid = approveUsercodeOid;
		this.approveDate = approveDate;
		this.oldSubject = oldSubject;
		this.oldMessage = oldMessage;
		this.guncelStat = guncelStat;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.announcementType = announcementType;
	}

	/** default constructor */
	public InfoMessageEntry() {
	}

	public String getGuncelStat() {
		return guncelStat;
	}

	public void setGuncelStat(String guncelStat) {
		this.guncelStat = guncelStat;
	}

	public String getOldMessage() {
		return oldMessage;
	}

	public void setOldMessage(String oldMessage) {
		this.oldMessage = oldMessage;
	}

	public String getOldSubject() {
		return oldSubject;
	}

	public void setOldSubject(String oldSubject) {
		this.oldSubject = oldSubject;
	}

	/**
	 * @return Returns the approveDate.
	 */
	public Date getApproveDate() {
		return approveDate;
	}

	/**
	 * @param approveDate The approveDate to set.
	 */
	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	/**
	 * @return Returns the approveUsercodeOid.
	 */
	public String getApproveUsercodeOid() {
		return approveUsercodeOid;
	}

	/**
	 * @param approveUsercodeOid The approveUsercodeOid to set.
	 */
	public void setApproveUsercodeOid(String approveUsercodeOid) {
		this.approveUsercodeOid = approveUsercodeOid;
	}

	/**
	 * @return Returns the entryDate.
	 */
	public Date getEntryDate() {
		return entryDate;
	}

	/**
	 * @param entryDate The entryDate to set.
	 */
	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	/**
	 * @return Returns the entryUsercodeOid.
	 */
	public String getEntryUsercodeOid() {
		return entryUsercodeOid;
	}

	/**
	 * @param entryUsercodeOid The entryUsercodeOid to set.
	 */
	public void setEntryUsercodeOid(String entryUsercodeOid) {
		this.entryUsercodeOid = entryUsercodeOid;
	}

	/**
	 * @return Returns the mbrClassOid.
	 */
	public String getMbrClassOid() {
		return mbrClassOid;
	}

	/**
	 * @param mbrClassOid The mbrClassOid to set.
	 */
	public void setMbrClassOid(String mbrClassOid) {
		this.mbrClassOid = mbrClassOid;
	}

	/**
	 * @return Returns the mbrTypeOid.
	 */
	public String getMbrTypeOid() {
		return mbrTypeOid;
	}

	/**
	 * @param mbrTypeOid The mbrTypeOid to set.
	 */
	public void setMbrTypeOid(String mbrTypeOid) {
		this.mbrTypeOid = mbrTypeOid;
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the infoMsgId.
	 */
	public String getInfoMsgId() {
		return infoMsgId;
	}

	/**
	 * @param infoMsgId The infoMsgId to set.
	 */
	public void setInfoMsgId(String infoMsgId) {
		this.infoMsgId = infoMsgId;
	}

	/**
	 * @return Returns the msgSubject.
	 */
	public String getMsgSubject() {
		return msgSubject;
	}

	/**
	 * @param msgSubject The msgSubject to set.
	 */
	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}

	/**
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the mbrUsercodeOid.
	 */
	public String getMbrUsercodeOid() {
		return mbrUsercodeOid;
	}

	/**
	 * @param mbrUsercodeOid The mbrUsercodeOid to set.
	 */
	public void setMbrUsercodeOid(String mbrUsercodeOid) {
		this.mbrUsercodeOid = mbrUsercodeOid;
	}

	/**
	 * @return Returns the message.
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message The message to set.
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return Returns the objid.AnnouncementType
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the AnnouncementType
	 */
	public String getAnnouncementType() {
		return announcementType;
	}

	/**
	 * @param objid The AnnouncementType to set.
	 */
	public void setAnnouncementType(String announcementType) {
		this.announcementType = announcementType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InfoMessageEntry))
			return false;
		InfoMessageEntry castOther = (InfoMessageEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the msgPriority.
	 */
	public String getMsgPriority() {
		return msgPriority;
	}

	/**
	 * @param msgPriority The msgPriority to set.
	 */
	public void setMsgPriority(String msgPriority) {
		this.msgPriority = msgPriority;
	}
}
