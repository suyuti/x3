/**
 * 
 */
package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author ebitik
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MSG_USERTYPE_AUTH_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MsgMbrMatrixEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTIONS_ENTRIES_OID")
	private MsgFunctionEntries msgFunction;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[MSG_USERTYPE_AUTH_ENTRIES] tablosundaki [USER_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "USER_TYPE")
	private String userType;

	@NotNull(message = "[MSG_USERTYPE_AUTH_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[MSG_USERTYPE_AUTH_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "MSG_USERTYPE_AUTH_OID")
	private String msgUsertypeAuthEntriesOid;
	// bunu onay sırasında set
	// edeceksin

	@NotNull(message = "[MSG_USERTYPE_AUTH_ENTRIES] tablosundaki [ENTRANCE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_TIME")
	private String entranceTime;

	@Column(name = "APPROVAL_TIME")
	private String approvalTime;

	@Column(name = "ENTRANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entranceDate;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "ENTRANCE_MESSAGE_ID_OID")
	private String entranceMsg;

	@Column(name = "APPROVE_MESSAGE_ID_OID")
	private String approvalMsg;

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
	 * @return the msgUsertypeAuthEntriesOid
	 */
	public String getMsgUsertypeAuthEntriesOid() {
		return msgUsertypeAuthEntriesOid;
	}

	/**
	 * @param msgUsertypeAuthEntries the msgUsertypeAuthEntries to set
	 */
	public void setMsgUsertypeAuthEntriesOid(String msgUsertypeAuthEntriesOid) {
		this.msgUsertypeAuthEntriesOid = msgUsertypeAuthEntriesOid;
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
	 * @return the msgFunction
	 */
	public MsgFunctionEntries getMsgFunction() {
		return msgFunction;
	}

	/**
	 * @param msgFunction the msgFunction to set
	 */
	public void setMsgFunction(MsgFunctionEntries msgFunction) {
		this.msgFunction = msgFunction;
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
	 * @return the userType
	 */
	public String getUserType() {
		return userType;
	}

	/**
	 * @param userType the userType to set
	 */
	public void setUserType(String userType) {
		this.userType = userType;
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

}
