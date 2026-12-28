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
@Table(name = "INFO_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class InfoMessage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INFO_MESSAGES] tablosundaki [INFO_MSG_ID] kolonu zorunlu bir alandır.")
	@Column(name = "INFO_MSG_ID")
	private String infoMsgId;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUsercodeOid;

	@Column(name = "MSG_SUBJECT")
	private String msgSubject;

	@Column(name = "MESSAGE")
	private String message;

	@NotNull(message = "[INFO_MESSAGES] tablosundaki [MSG_PRIORITY] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_PRIORITY")
	private String msgPriority;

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

	@Column(name = "READ_STAT")
	private String read;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ANNOUNCEMENT_TYPE")
	private String announcementType;

	/** full constructor */
	public InfoMessage(String infoMsgId, String mbrUsercodeOid, String msgSubject, String message, String msgPriority, String entryUsercodeOid,
	        Date entryDate, String approveUsercodeOid, Date approveDate, String oldSubject, String oldMessage, String guncelStat, String opStat,
	        String read, String recordStatus, String announcementType) {
		this.infoMsgId = infoMsgId;
		this.mbrUsercodeOid = mbrUsercodeOid;
		this.msgSubject = msgSubject;
		this.message = message;
		this.msgPriority = msgPriority;
		this.entryUsercodeOid = entryUsercodeOid;
		this.entryDate = entryDate;
		this.approveUsercodeOid = approveUsercodeOid;
		this.approveDate = approveDate;
		this.oldSubject = oldSubject;
		this.oldMessage = oldMessage;
		this.guncelStat = guncelStat;
		this.opStat = opStat;
		this.read = read;
		this.recordStatus = recordStatus;
		this.announcementType = announcementType;
	}

	/** default constructor */
	public InfoMessage() {
	}

	/** minimal constructor */
	public InfoMessage(String read) {
		this.read = read;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInfoMsgId() {
		return this.infoMsgId;
	}

	public void setInfoMsgId(String infoMsgId) {
		this.infoMsgId = infoMsgId;
	}

	public String getMbrUsercodeOid() {
		return this.mbrUsercodeOid;
	}

	public void setMbrUsercodeOid(String mbrUsercodeOid) {
		this.mbrUsercodeOid = mbrUsercodeOid;
	}

	public String getMsgSubject() {
		return this.msgSubject;
	}

	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}

	public String getMessage() {
		return this.message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getMsgPriority() {
		return this.msgPriority;
	}

	public void setMsgPriority(String msgPriority) {
		this.msgPriority = msgPriority;
	}

	public String getEntryUsercodeOid() {
		return this.entryUsercodeOid;
	}

	public void setEntryUsercodeOid(String entryUsercodeOid) {
		this.entryUsercodeOid = entryUsercodeOid;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public String getApproveUsercodeOid() {
		return this.approveUsercodeOid;
	}

	public void setApproveUsercodeOid(String approveUsercodeOid) {
		this.approveUsercodeOid = approveUsercodeOid;
	}

	public Date getApproveDate() {
		return this.approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public String getOldSubject() {
		return this.oldSubject;
	}

	public void setOldSubject(String oldSubject) {
		this.oldSubject = oldSubject;
	}

	public String getOldMessage() {
		return this.oldMessage;
	}

	public void setOldMessage(String oldMessage) {
		this.oldMessage = oldMessage;
	}

	public String getGuncelStat() {
		return this.guncelStat;
	}

	public void setGuncelStat(String guncelStat) {
		this.guncelStat = guncelStat;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRead() {
		return this.read;
	}

	public void setRead(String read) {
		this.read = read;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAnnouncementType() {
		return this.announcementType;
	}

	public void setAnnouncementType(String announcementType) {
		this.announcementType = announcementType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InfoMessage))
			return false;
		InfoMessage castOther = (InfoMessage) other;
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
