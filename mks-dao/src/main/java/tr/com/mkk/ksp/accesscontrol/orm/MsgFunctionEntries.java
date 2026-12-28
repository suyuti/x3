package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MSG_FUNCTIONS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MsgFunctionEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MSG_FUNCTIONS_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[MSG_FUNCTIONS_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "MSG_TYPES_OID")
	private String msgType;
	// msgTypeOid için kullanılacak

	@Column(name = "MSG_FUNCTION")
	private String msgFunction;

	@Column(name = "FUNC_DESC")
	private String functionDesc;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;
	// msgFu8nctionOPid için kullanılacak.

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "ENTRANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entranceDate;

	@NotNull(message = "[MSG_FUNCTIONS_ENTRIES] tablosundaki [ENTRANCE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_TIME")
	private String entranceTime;

	@Column(name = "APPROVAL_TIME")
	private String approvalTime;

	@Column(name = "ENTRANCE_MESSAGE_ID_OID")
	private String entranceMsg;
	// mesageIdOid için kullanılacak

	@Column(name = "APPROVE_MESSAGE_ID_OID")
	private String approvalMsg;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PRIORITY")
	private BigDecimal priority;

	@Column(name = "PROCESS_TYPE")
	private String processType;

	@Column(name = "QUEUE_NAME")
	private String queueName;

	@Column(name = "MERNIS_QUERY")
	private String mernisQueryAllowed;

	@Column(name = "MALIYE_QUERY")
	private String maliyeQueryAllowed;

	/**
	 * @return the recordStatus
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus the recordStatus to set
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return the approvalDate
	 */
	public String getApprovalDate() {
		return approvalDate;
	}

	/**
	 * @param approvalDate the approvalDate to set
	 */
	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	/**
	 * @return the approvalMsg
	 */
	public String getApprovalMsg() {
		return approvalMsg;
	}

	/**
	 * @param approvalMsg the approvalMsg to set
	 */
	public void setApprovalMsg(String approvalMsg) {
		this.approvalMsg = approvalMsg;
	}

	/**
	 * @return the approvalTime
	 */
	public String getApprovalTime() {
		return approvalTime;
	}

	/**
	 * @param approvalTime the approvalTime to set
	 */
	public void setApprovalTime(String approvalTime) {
		this.approvalTime = approvalTime;
	}

	/**
	 * @return the entranceDate
	 */
	public String getEntranceDate() {
		return entranceDate;
	}

	/**
	 * @param entranceDate the entranceDate to set
	 */
	public void setEntranceDate(String entranceDate) {
		this.entranceDate = entranceDate;
	}

	/**
	 * @return the entranceMsg
	 */
	public String getEntranceMsg() {
		return entranceMsg;
	}

	/**
	 * @param entranceMsg the entranceMsg to set
	 */
	public void setEntranceMsg(String entranceMsg) {
		this.entranceMsg = entranceMsg;
	}

	/**
	 * @return the entranceTime
	 */
	public String getEntranceTime() {
		return entranceTime;
	}

	/**
	 * @param entranceTime the entranceTime to set
	 */
	public void setEntranceTime(String entranceTime) {
		this.entranceTime = entranceTime;
	}

	/**
	 * @return the functionDec
	 */
	public String getFunctionDesc() {
		return functionDesc;
	}

	/**
	 * @param functionDec the functionDec to set
	 */
	public void setFunctionDesc(String functionDesc) {
		this.functionDesc = functionDesc;
	}

	/**
	 * @return the msgType
	 */
	public String getMsgType() {
		return msgType;
	}

	/**
	 * @param msgType the msgType to set
	 */
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	/**
	 * @return the objid
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid the objid to set
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return the opStat
	 */
	public String getOpStat() {
		if (opStat == null)
			return "";
		return opStat;
	}

	/**
	 * @param opStat the opStat to set
	 */
	public void setOpStat(String opStat) {
		if (opStat == null)
			opStat = "";
		this.opStat = opStat;
	}

	/**
	 * @return the opType
	 */
	public String getOpType() {
		if (opType == null)
			return "";
		return opType;
	}

	/**
	 * @param opType the opType to set
	 */
	public void setOpType(String opType) {
		if (opType == null)
			opType = "";
		this.opType = opType;
	}

	public BigDecimal getPriority() {
		return priority;
	}

	public void setPriority(BigDecimal priority) {
		this.priority = priority;
	}

	/**
	 * @param objid
	 * @param opStat
	 * @param opType
	 * @param msgType
	 * @param msgFunction
	 * @param functionDec
	 * @param msgFunctionOid
	 * @param approvalDate
	 * @param entranceDate
	 * @param entranceTime
	 * @param approvalTime
	 * @param entranceMsg
	 * @param approvalMsg
	 * @param priority
	 */
	public MsgFunctionEntries(String objid, String opStat, String opType, String msgType, String msgFunction, String functionDesc,
	        String msgFunctionOid, String approvalDate, String entranceDate, String entranceTime, String approvalTime, String entranceMsg,
	        String approvalMsg, BigDecimal priority) {

		this.objid = objid;
		this.opStat = opStat;
		this.opType = opType;
		this.msgType = msgType;
		this.msgFunction = msgFunction;
		this.functionDesc = functionDesc;
		this.msgFunctionOid = msgFunctionOid;
		this.approvalDate = approvalDate;
		this.entranceDate = entranceDate;
		this.entranceTime = entranceTime;
		this.approvalTime = approvalTime;
		this.entranceMsg = entranceMsg;
		this.approvalMsg = approvalMsg;
		this.priority = priority;
	}

	public MsgFunctionEntries() {
	}

	/**
	 * @return the msgFunctionOid
	 */
	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	/**
	 * @param msgFunctionOid the msgFunctionOid to set
	 */
	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	/**
	 * @param msgFunction the msgFunction to set
	 */
	public void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getMernisQueryAllowed() {
		return mernisQueryAllowed;
	}

	public void setMernisQueryAllowed(String mernisQueryAllowed) {
		this.mernisQueryAllowed = mernisQueryAllowed;
	}

	public String getMaliyeQueryAllowed() {
		return maliyeQueryAllowed;
	}

	public void setMaliyeQueryAllowed(String maliyeQueryAllowed) {
		this.maliyeQueryAllowed = maliyeQueryAllowed;
	}

}
