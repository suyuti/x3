package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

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
@Table(name = "MSG_TYPES_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MsgTypeEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MSG_TYPES_ENTRIES] tablosundaki [MSG_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE")
	private String msgType;

	@NotNull(message = "[MSG_TYPES_ENTRIES] tablosundaki [MSG_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE_DESC")
	private String msgTypeDesc;

	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	@Column(name = "ENTRANCE_MESSAGE_ID_OID")
	private String entranceMsg;

	@Column(name = "APPROVE_MESSAGE_ID_OID")
	private String approvalMsg;

	@NotNull(message = "[MSG_TYPES_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[MSG_TYPES_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "ENTRANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entranceDate;

	@NotNull(message = "[MSG_TYPES_ENTRIES] tablosundaki [ENTRANCE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_TIME")
	private String entranceTime;

	@Column(name = "APPROVAL_TIME")
	private String approvalTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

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
	 * @return the approvalMessage
	 */
	public String getApprovalMsg() {
		return approvalMsg;
	}

	/**
	 * @param approvalMessage the approvalMessage to set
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
	 * @return the entranceMessage
	 */
	public String getEntranceMsg() {
		return entranceMsg;
	}

	/**
	 * @param entranceMessage the entranceMessage to set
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
	 * @return the msgTypeDesc
	 */
	public String getMsgTypeDesc() {
		return msgTypeDesc;
	}

	/**
	 * @param msgTypeDesc the msgTypeDesc to set
	 */
	public void setMsgTypeDesc(String msgTypeDesc) {
		this.msgTypeDesc = msgTypeDesc;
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

		return opStat;
	}

	/**
	 * @param opStat the opStat to set
	 */
	public void setOpStat(String opStat) {

		this.opStat = opStat;
	}

	/**
	 * @return the opType
	 */
	public String getOpType() {

		return opType;
	}

	/**
	 * @param opType the opType to set
	 */
	public void setOpType(String opType) {

		this.opType = opType;
	}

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
	 * @return the msgTypeOid
	 */
	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	/**
	 * @param msgTypeOid the msgTypeOid to set
	 */
	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}

	/**
	 * @param msgType the msgType to set
	 */
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgType() {
		return msgType;
	}

	/**
	 * 
	 */
	public MsgTypeEntries() {
		super();
	}

}
