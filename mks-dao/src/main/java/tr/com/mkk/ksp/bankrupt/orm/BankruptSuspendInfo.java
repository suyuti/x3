package tr.com.mkk.ksp.bankrupt.orm;

import java.io.Serializable;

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
@DynamicInsert
@DynamicUpdate
@Table(name = "BANKRUPT_SUSPEND_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class BankruptSuspendInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "REGISTRY_NO_OID")
	private String investorOid;

	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	@Column(name = "DECISION_NUMBER")
	private String decisionNumber;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "MBR_USERCODE")
	private String mbrUserCode;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "DELETE_ENTRY_MSG_ID_OID")
	private String deleteMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getInvestorOid() {
		return investorOid;
	}

	public void setInvestorOid(String investorOid) {
		this.investorOid = investorOid;
	}

	public String getExecutiveOffice() {
		return executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public String getDecisionNumber() {
		return decisionNumber;
	}

	public void setDecisionNumber(String decisionNumber) {
		this.decisionNumber = decisionNumber;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMbrUserCode() {
		return mbrUserCode;
	}

	public void setMbrUserCode(String mbrUserCode) {
		this.mbrUserCode = mbrUserCode;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getDeleteMsgIdOid() {
		return deleteMsgIdOid;
	}

	public void setDeleteMsgIdOid(String deleteMsgIdOid) {
		this.deleteMsgIdOid = deleteMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * OBJID VARCHAR2(32) MBR_ID_OID VARCHAR2(32) REGISTRY_NO_OID VARCHAR2(32) EXECUTIVE_OFFICE VARCHAR2(100) DECISION_NUMBER VARCHAR2(50) OP_STAT VARCHAR2(2) MBR_USERCODE VARCHAR2(10)
	 * ENTRY_MSG_ID_OID VARCHAR2(32) DELETE_ENTRY_MSG_ID_OID VARCHAR2(32) APPROVE_MSG_ID_OID VARCHAR2(32) CANCEL_MSG_ID_OID VARCHAR2(32)
	 */
}
