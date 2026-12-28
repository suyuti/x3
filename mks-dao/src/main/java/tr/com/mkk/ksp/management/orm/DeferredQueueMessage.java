package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DEFERRED_QUEUE_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class DeferredQueueMessage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "QUEUE_NAME")
	private String queueName;

	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "MESSAGE_ID")
	private Long messageID;

	@Column(name = "MBR_ID")
	private String mbrID;

	@Column(name = "PURPOSE")
	private String purpose;

	@Column(name = "JMS_MESSAGE_ID")
	private String jmsMessageID;

	@Column(name = "TID")
	private String tid;

	@Column(name = "RECEIVED_DATE")
	private Date receivedDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "MESSAGE_SP")
	private Clob messageSP;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public Long getMessageID() {
		return messageID;
	}

	public void setMessageID(Long messageID) {
		this.messageID = messageID;
	}

	public String getMbrID() {
		return mbrID;
	}

	public void setMbrID(String mbrID) {
		this.mbrID = mbrID;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getJmsMessageID() {
		return jmsMessageID;
	}

	public void setJmsMessageID(String jmsMessageID) {
		this.jmsMessageID = jmsMessageID;
	}

	public String getTid() {
		return tid;
	}

	public void setTid(String tid) {
		this.tid = tid;
	}

	public Date getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Clob getMessageSP() {
		return messageSP;
	}

	public void setMessageSP(Clob messageSP) {
		this.messageSP = messageSP;
	}
}