package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GENERAL_PARAM_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class GeneralParamEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;
	
	@Column(name = "GENERAL_PARAM_OID")
	private String generalParamOid;

	@NotNull(message = "[GENERAL_PARAM_ENTRIES] tablosundaki [KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_CODE")
	private String keyCode;

	@Column(name = "KEY_VALUE")
	private String keyValue;

	@Column(name = "KEY_DESC")
	private String keyDesc;

	@Column(name = "ENCRYPTED")
	private String encrypted;
	
	@Column(name = "PARAM_TYPE")
	private String paramType;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;
	
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_OID")
	private String entryMsgIdOid;
	
	@Column(name = "APPROVE_MSG_OID")
	private String approveMsgIdOid;
	
	@Column(name = "UPDATE_REASON")
	private String updateReason;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getGeneralParamOid() {
		return generalParamOid;
	}

	public void setGeneralParamOid(String generalParamOid) {
		this.generalParamOid = generalParamOid;
	}

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getKeyValue() {
		return keyValue;
	}

	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}

	public String getKeyDesc() {
		return keyDesc;
	}

	public void setKeyDesc(String keyDesc) {
		this.keyDesc = keyDesc;
	}

	public String getEncrypted() {
		return encrypted;
	}

	public void setEncrypted(String encrypted) {
		this.encrypted = encrypted;
	}

	public String getParamType() {
		return paramType;
	}

	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}
	
	public String getUpdateReason() {
		return updateReason;
	}

	public void setUpdateReason(String updateReason) {
		this.updateReason = updateReason;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
	
}