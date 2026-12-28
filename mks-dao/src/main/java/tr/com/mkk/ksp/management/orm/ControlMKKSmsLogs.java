package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CTRL_MKKSMS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ControlMKKSmsLogs implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_MKKSMS_LOGS] tablosundaki [USER_INFO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "USER_INFO_OID")
	private String userInfoOid;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_MKKSMS_LOGS] tablosundaki [SMS_MESSAGE] kolonu zorunlu bir alandır.")
	@Column(name = "SMS_MESSAGE")
	private String smsMessage;

	/** nullable persistent field */
	@Column(name = "SEND_DATE")
	private Date sendDate;

	/** nullable persistent field */
	@Column(name = "ITD_ERROR_CODE")
	private String itdErrorCode;

	/** nullable persistent field */
	@Column(name = "INTERACTIVE_ID")
	private BigDecimal interactiveId;

	/** nullable persistent field */
	@Column(name = "OUTGOING_OID")
	private String outgoingOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ControlMKKSmsLogs(String userInfoOid, String smsMessage, Date sendDate, String itdErrorCode, BigDecimal interactiveId, String outgoingOid,
	        String recordStatus) {
		this.userInfoOid = userInfoOid;
		this.smsMessage = smsMessage;
		this.sendDate = sendDate;
		this.itdErrorCode = itdErrorCode;
		this.interactiveId = interactiveId;
		this.outgoingOid = outgoingOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ControlMKKSmsLogs() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getUserInfoOid() {
		return this.userInfoOid;
	}

	public void setUserInfoOid(String userInfoOid) {
		this.userInfoOid = userInfoOid;
	}

	public String getSmsMessage() {
		return this.smsMessage;
	}

	public void setSmsMessage(String smsMessage) {
		this.smsMessage = smsMessage;
	}

	public Date getSendDate() {
		return this.sendDate;
	}

	public void setSendDate(Date sendDate) {
		this.sendDate = sendDate;
	}

	public String getItdErrorCode() {
		return this.itdErrorCode;
	}

	public void setItdErrorCode(String itdErrorCode) {
		this.itdErrorCode = itdErrorCode;
	}

	public BigDecimal getInteractiveId() {
		return this.interactiveId;
	}

	public void setInteractiveId(BigDecimal interactiveId) {
		this.interactiveId = interactiveId;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ControlMKKSmsLogs))
			return false;
		ControlMKKSmsLogs castOther = (ControlMKKSmsLogs) other;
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
