package tr.com.mkk.ksp.onlineintegration.orm;

import java.math.BigDecimal;
import java.sql.Clob;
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
@DynamicUpdate
@DynamicInsert
@Table(name = "KEPOWNER.TURIB_OI_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class TuribOIMessage implements java.io.Serializable {

	private static final long serialVersionUID = -2380018411320541696L;
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [DP_TID] kolonu zorunlu bir alandır.")
	@Column(name = "DP_TID")
	private String dpTid;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [MEMBER_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "MEMBER_CODE")
	private String memberCode;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [SENDER_REF] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER_REF")
	private String senderRef;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [SERVICE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "CLIENT_IP")
	private String clientIp;

	@Column(name = "MESSAGE_ID")
	private BigDecimal messageId;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [MESSAGE] kolonu zorunlu bir alandır.")
	@Column(name = "INCOMING_MESSAGE")
	private Clob incomingMessage;

	@Column(name = "RETURN_MESSAGE")
	private Clob returnMessage;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [SEND_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_FLAG")
	private String sendFlag;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@NotNull(message = "[TURIB_OI_MESSAGES] tablosundaki [PROCESS_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_TIME")
	private String processTime;
	
	@Column(name = "DP_CHANNEL")
	private String dpChannel;
	
	@Column(name = "RETURN_CODE")
	private String returnCode;

	@Column(name = "RETURN_DESC")
	private String returnDesc;
	
	@Column(name = "API_TYPE")
	private String apiType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDpTid() {
		return this.dpTid;
	}

	public void setDpTid(String dpTid) {
		this.dpTid = dpTid;
	}

	public String getMemberCode() {
		return this.memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public String getSenderRef() {
		return this.senderRef;
	}

	public void setSenderRef(String senderRef) {
		this.senderRef = senderRef;
	}

	public String getServiceName() {
		return this.serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getClientIp() {
		return this.clientIp;
	}

	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	public BigDecimal getMessageId() {
		return this.messageId;
	}

	public void setMessageId(BigDecimal messageId) {
		this.messageId = messageId;
	}

	public Clob getIncomingMessage() {
		return incomingMessage;
	}

	public void setIncomingMessage(Clob incomingMessage) {
		this.incomingMessage = incomingMessage;
	}

	public Clob getReturnMessage() {
		return this.returnMessage;
	}

	public void setReturnMessage(Clob returnMessage) {
		this.returnMessage = returnMessage;
	}

	public String getSendFlag() {
		return this.sendFlag;
	}

	public void setSendFlag(String sendFlag) {
		this.sendFlag = sendFlag;
	}

	public Date getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getProcessTime() {
		return this.processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
	}
	
	public String getDpChannel() {
		return dpChannel;
	}

	public void setDpChannel(String dpChannel) {
		this.dpChannel = dpChannel;
	}
	
	public String getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(String returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnDesc() {
		return returnDesc;
	}

	public void setReturnDesc(String returnDesc) {
		this.returnDesc = returnDesc;
	}

	public String getApiType() {
		return apiType;
	}

	public void setApiType(String apiType) {
		this.apiType = apiType;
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
		if (!(other instanceof TuribOIMessage))
			return false;
		
		TuribOIMessage castOther = (TuribOIMessage) other;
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