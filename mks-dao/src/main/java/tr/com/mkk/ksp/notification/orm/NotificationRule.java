package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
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
@Table(name = "NOTIF_RULES")
@Where(clause = "RECORD_STATUS='A'")
public class NotificationRule implements Serializable {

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
	@NotNull(message = "[NOTIF_RULES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_RULES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_RULES] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_RULES] tablosundaki [NOTIF_CHANNEL] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CHANNEL")
	private String notifChannel;

	/** nullable persistent field */
	@Column(name = "TO_MBR_ID_OID")
	private String toMbrIdOid;

	/** nullable persistent field */
	@Column(name = "TO_MBR_PARAM")
	private String toMbrParam;

	/** nullable persistent field */
	@Column(name = "TO_CANCEL_MBR_PARAM")
	private String toCancelMbrParam;

	/** nullable persistent field */
	@Column(name = "NOTIF_DAY_PARAM")
	private String notifDayParam;

	@NotNull(message = "[NOTIF_RULES] tablosundaki [NOTIF_SEND_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_SEND_TIME")
	private String notifSendTime;

	/** persistent field */
	@NotNull(message = "[NOTIF_RULES] tablosundaki [TO_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "TO_TYPE")
	private String toType;

	/** persistent field */
	@Column(name = "NOTIF_IF_ERR")
	private String notifIfErr;

	/** nullable persistent field */
	@Column(name = "TO_USERCODE_OID")
	private String toUserCodeOid;

	/** persistent field */
	@Column(name = "PLUS_MINUS_DAY")
	private Integer plusMinusDate;

	/** persistent field */
	@Column(name = "MAX_TRY_DAY")
	private Integer maxTryDay;

	/** persistent field */
	@NotNull(message = "[NOTIF_RULES] tablosundaki [TEMPLATE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "TEMPLATE_OID")
	private String templateOid;

	/** persistent field */
	@Column(name = "MSG_CHANNEL")
	private String msgChannel;

	/** persistent field */
	@Column(name = "NOTIF_QUEUE_OID")
	private String queueOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "TO_USR_PARAM")
	private String toUsrParam;

	/** nullable persistent field */
	@Column(name = "VALIDATION")
	private String validation;

	/** nullable persistent field */
	@Column(name = "XSD_GENARATED_NAME")
	private String xsdGeneratedName;

	/** nullable persistent field */
	@Column(name = "END_POINT")
	private String endPoint;

	/** nullable persistent field */
	@Column(name = "NOTIF_SUBJECT")
	private String notifSubject;

	/** nullable persistent field */
	@Column(name = "SYNCHRONOUS")
	private int synchronous;

	/** nullable persistent field */
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	/** nullable persistent field */
	@Column(name = "FROM_TO_FLAG")
	private String fromToFlag;

	/** nullable persistent field */
	@Column(name = "SERVICE_NAME")
	private String collectInfoService;

	@Column(name = "HAS_ATTACHMENT")
	private String hasAttachment;

	@Column(name = "EXCEPTIONAL_ERROR_CODES")
	private String exceptionalErrorCodes;

	@Column(name = "SWIFT_MSG_TYPE")
	private String swiftMsgType;

	@Column(name = "IS_ONLINE_RESULT")
	private String onlineResult;

	@Column(name = "ONLINE_SERVICE_NAME")
	private String onlineServiceName;
	
	@Column(name = "OI_TEMPLATE_TYPE")
	private String oiTemplateType;

	/** full constructor */
	public NotificationRule(String mbrIdOid, String msgIdOid, String errorCodeOid, String msgFunctionOid, String notifChannel, String toMbrIdOid,
	        String toMbrParam, String notifDayParam, String toType, String toUserCodeOid, Integer plusMinusDate, Integer maxTryDay,
	        String templateOid, String recordStatus,    String validation,
	        String xsdGeneratedName, String endPoint, String notifSubject, String oiTemplateType) {
		this.mbrIdOid = mbrIdOid;
		this.msgIdOid = msgIdOid;
		this.errorCodeOid = errorCodeOid;
		this.msgFunctionOid = msgFunctionOid;
		this.notifChannel = notifChannel;
		this.toMbrIdOid = toMbrIdOid;
		this.toMbrParam = toMbrParam;
		this.notifDayParam = notifDayParam;
		this.toType = toType;
		this.toUserCodeOid = toUserCodeOid;
		this.plusMinusDate = plusMinusDate;
		this.maxTryDay = maxTryDay;
		this.templateOid = templateOid;
		this.recordStatus = recordStatus;
		this.validation = validation;
		this.xsdGeneratedName = xsdGeneratedName;
		this.endPoint = endPoint;
		this.notifSubject = notifSubject;
		this.oiTemplateType = oiTemplateType;
	}

	/** default constructor */
	public NotificationRule() {
	}

	/** minimal constructor */
	public NotificationRule(String mbrIdOid, String msgIdOid, String msgFunctionOid, String notifChannel, String toType, Integer plusMinusDate,
	        Integer maxTryDay, String templateOid, String oiTemplateType) {
		this.mbrIdOid = mbrIdOid;
		this.msgIdOid = msgIdOid;
		this.msgFunctionOid = msgFunctionOid;
		this.notifChannel = notifChannel;
		this.toType = toType;
		this.plusMinusDate = plusMinusDate;
		this.maxTryDay = maxTryDay;
		this.templateOid = templateOid;
		this.oiTemplateType = oiTemplateType;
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

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getNotifChannel() {
		return this.notifChannel;
	}

	public void setNotifChannel(String notifChannel) {
		this.notifChannel = notifChannel;
	}

	public String getToMbrIdOid() {
		return this.toMbrIdOid;
	}

	public void setToMbrIdOid(String toMbrIdOid) {
		this.toMbrIdOid = toMbrIdOid;
	}

	public String getToMbrParam() {
		return this.toMbrParam;
	}

	public void setToMbrParam(String toMbrParam) {
		this.toMbrParam = toMbrParam;
	}

	public String getToCancelMbrParam() {
		return this.toCancelMbrParam;
	}

	public void setToCancelMbrParam(String toCancelMbrParam) {
		this.toCancelMbrParam = toCancelMbrParam;
	}

	public String getNotifDayParam() {
		return this.notifDayParam;
	}

	public void setNotifDayParam(String notifDayParam) {
		this.notifDayParam = notifDayParam;
	}

	public String getToType() {
		return this.toType;
	}

	public void setToType(String toType) {
		this.toType = toType;
	}

	public String getNotifIfErr() {
		return this.notifIfErr;
	}

	public void setNotifIfErr(String notifIfErr) {
		this.notifIfErr = notifIfErr;
	}

	public String getToUserCodeOid() {
		return this.toUserCodeOid;
	}

	public void setToUserCodeOid(String toUserCodeOid) {
		this.toUserCodeOid = toUserCodeOid;
	}

	public Integer getPlusMinusDate() {
		return this.plusMinusDate;
	}

	public void setPlusMinusDate(Integer plusMinusDate) {
		this.plusMinusDate = plusMinusDate;
	}

	public Integer getMaxTryDay() {
		return this.maxTryDay;
	}

	public void setMaxTryDay(Integer maxTryDay) {
		this.maxTryDay = maxTryDay;
	}

	public String getTemplateOid() {
		return this.templateOid;
	}

	public void setTemplateOid(String templateOid) {
		this.templateOid = templateOid;
	}

	public String getQueueOid() {
		return this.queueOid;
	}

	public void setQueueOid(String queueOid) {
		this.queueOid = queueOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getValidation() {
		return validation;
	}

	public void setValidation(String validation) {
		this.validation = validation;
	}

	public String getXsdGeneratedName() {
		return xsdGeneratedName;
	}

	public void setXsdGeneratedName(String xsdGeneratedName) {
		this.xsdGeneratedName = xsdGeneratedName;
	}

	public String getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}

	public String getCollectInfoService() {
		return collectInfoService;
	}

	public void setCollectInfoService(String collectInfoService) {
		this.collectInfoService = collectInfoService;
	}

	public String getNotifSubject() {
		return notifSubject;
	}

	public void setNotifSubject(String notifSubject) {
		this.notifSubject = notifSubject;
	}

	public String getHasAttachment() {
		return hasAttachment;
	}

	public void setHasAttachment(String hasAttachment) {
		this.hasAttachment = hasAttachment;
	}

	public String getExceptionalErrorCodes() {
		return exceptionalErrorCodes;
	}

	public void setExceptionalErrorCodes(String exceptionalErrorCodes) {
		this.exceptionalErrorCodes = exceptionalErrorCodes;
	}

	public String getOiTemplateType() {
		return oiTemplateType;
	}

	public void setOiTemplateType(String oiTemplateType) {
		this.oiTemplateType = oiTemplateType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof NotificationRule))
			return false;
		NotificationRule castOther = (NotificationRule) other;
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
	 * @return Returns the msgChannel.
	 */
	public String getMsgChannel() {
		return msgChannel;
	}

	/**
	 * @param msgChannel The msgChannel to set.
	 */
	public void setMsgChannel(String msgChannel) {
		this.msgChannel = msgChannel;
	}

	public String getNotifSendTime() {
		return notifSendTime;
	}

	public void setNotifSendTime(String notifSendTime) {
		this.notifSendTime = notifSendTime;
	}

	public String getToUsrParam() {
		return toUsrParam;
	}

	public void setToUsrParam(String toUsrParam) {
		this.toUsrParam = toUsrParam;
	}

	public int getSynchronous() {
		return synchronous;
	}

	public void setSynchronous(int isSynchronous) {
		this.synchronous = isSynchronous;
	}

	public String getRcvMbrIdOid() {
		return rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getFromToFlag() {
		return fromToFlag;
	}

	public void setFromToFlag(String fromToFlag) {
		this.fromToFlag = fromToFlag;
	}

	public String getSwiftMsgType() {
		return swiftMsgType;
	}

	public void setSwiftMsgType(String swiftMsgType) {
		this.swiftMsgType = swiftMsgType;
	}

	public String getOnlineResult() {
		return onlineResult;
	}

	public Boolean isAsyncOnlineResult() {
		return StringUtils.equals(onlineResult, "1");
	}

	public void setOnlineResult(String onlineResult) {
		this.onlineResult = onlineResult;
	}

	public String getOnlineServiceName() {
		return onlineServiceName;
	}

	public void setOnlineServiceName(String onlineServiceName) {
		this.onlineServiceName = onlineServiceName;
	}
}