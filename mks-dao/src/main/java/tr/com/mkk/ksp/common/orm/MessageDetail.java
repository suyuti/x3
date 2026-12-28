package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;
import java.sql.Clob;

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
@Table(name = "MESSAGE_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class MessageDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MESSAGE_DETAILS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[MESSAGE_DETAILS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private long msgSeqNo;

	@NotNull(message = "[MESSAGE_DETAILS] tablosundaki [MSG_DETAIL] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_DETAIL")
	private Clob messageDetail;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "DYNAMIC_ERROR_MESSAGE")
	private String dynamicErrorMessage;

	@Column(name = "ERROR_STACK_TRACE")
	private Clob errorStackTrace;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "RETURN_MESSAGE")
	private Clob returnMessage;

	/** full constructor */
	public MessageDetail(String msgIdOid, long msgSeqNo, Clob messageDetail, String errorCodeOid, String dynamicErrorMessage) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.messageDetail = messageDetail;
		this.errorCodeOid = errorCodeOid;
		this.dynamicErrorMessage = dynamicErrorMessage;
	}

	/** default constructor */
	public MessageDetail() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public long getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(long msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public Clob getMessageDetail() {
		return messageDetail;
	}

	public void setMessageDetail(Clob messageDetail) {
		this.messageDetail = messageDetail;
	}

	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MessageDetail))
			return false;
		MessageDetail castOther = (MessageDetail) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public String getDynamicErrorMessage() {
		return dynamicErrorMessage;
	}

	public void setDynamicErrorMessage(String dynamicErrorMessage) {
		this.dynamicErrorMessage = dynamicErrorMessage;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Clob getErrorStackTrace() {
		return errorStackTrace;
	}

	public void setErrorStackTrace(Clob errorStackTrace) {
		this.errorStackTrace = errorStackTrace;
	}

	public Clob getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(Clob returnMessage) {
		this.returnMessage = returnMessage;
	}
}