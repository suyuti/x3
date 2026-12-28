package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CH_MBR_CODE_UPDATES")
@Where(clause = "RECORD_STATUS='A'")
public class CHMbrCodeUpdate implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** identifier field */
	@NotNull(message = "[CH_MBR_CODE_UPDATES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** identifier field */
	@NotNull(message = "[CH_MBR_CODE_UPDATES] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** identifier field */
	@NotNull(message = "[CH_MBR_CODE_UPDATES] tablosundaki [ACC_CLASS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_CLASS_OID")
	private String accClassOid;

	/** identifier field */
	@Column(name = "NEW_CH_MBR_CODE")
	private String newChMbrCode;

	/** identifier field */
	@NotNull(message = "[CH_MBR_CODE_UPDATES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** identifier field */
	@Column(name = "ENTRANCE_DATE")
	private Date entranceDate;

	/** identifier field */
	@Column(name = "APPROVAL_DATE")
	private Date approvalDate;

	/** identifier field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** identifier field */
	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** full constructor */
	public CHMbrCodeUpdate(String mbrIdOid, String csdAccIdOid, String accClassOid, String newChMbrCode, String opStat, Date entranceDate,
	        Date approvalDate, String entryMsgIdOid, String approveMsgIdOid, String recordStatus,  String userCreated) {
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.accClassOid = accClassOid;
		this.newChMbrCode = newChMbrCode;
		this.opStat = opStat;
		this.entranceDate = entranceDate;
		this.approvalDate = approvalDate;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public CHMbrCodeUpdate() {
	}

	public String getObjid() {
		return this.objid;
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

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getAccClassOid() {
		return accClassOid;
	}

	public void setAccClassOid(String accClassOid) {
		this.accClassOid = accClassOid;
	}

	public String getNewChMbrCode() {
		return newChMbrCode;
	}

	public void setNewChMbrCode(String newChMbrCode) {
		this.newChMbrCode = newChMbrCode;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getEntranceDate() {
		return entranceDate;
	}

	public void setEntranceDate(Date entranceDate) {
		this.entranceDate = entranceDate;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
