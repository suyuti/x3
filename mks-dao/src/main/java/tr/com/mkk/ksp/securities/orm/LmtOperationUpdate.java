package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "LMT_OPERATION_UPDATE")
@Where(clause = "RECORD_STATUS='A'")
public class LmtOperationUpdate implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;
	
	@Column(name = "OLD_LMT_ISSUE_LIMIT_OID")
	private String oldLmtIssueLimitOid;
	
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@Column(name = "NEW_LMT_ISSUE_LIMIT_OID")
	private String newLmtIssueLimitOid;
	
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;
	
	@Column(name = "AMOUNT")
	private BigDecimal amount;
	
	@Column(name = "OP_STAT")
	private String opStat;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	public LmtOperationUpdate(){
		
	}
	
	

	public LmtOperationUpdate(String objid, String oldLmtIssueLimitOid, String isinMicOid, String newLmtIssueLimitOid, String entMsgIdOid, String appMsgIdOid, BigDecimal amount, String opStat,
	        String recordStatus) {
		super();
		this.objid = objid;
		this.oldLmtIssueLimitOid = oldLmtIssueLimitOid;
		this.isinMicOid = isinMicOid;
		this.newLmtIssueLimitOid = newLmtIssueLimitOid;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.amount = amount;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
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
	 * @return the oldLmtIssueLimitOid
	 */
	public String getOldLmtIssueLimitOid() {
		return oldLmtIssueLimitOid;
	}

	/**
	 * @param oldLmtIssueLimitOid the oldLmtIssueLimitOid to set
	 */
	public void setOldLmtIssueLimitOid(String oldLmtIssueLimitOid) {
		this.oldLmtIssueLimitOid = oldLmtIssueLimitOid;
	}

	/**
	 * @return the isinMicOid
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid the isinMicOid to set
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return the newLmtIssueLimitOid
	 */
	public String getNewLmtIssueLimitOid() {
		return newLmtIssueLimitOid;
	}

	/**
	 * @param newLmtIssueLimitOid the newLmtIssueLimitOid to set
	 */
	public void setNewLmtIssueLimitOid(String newLmtIssueLimitOid) {
		this.newLmtIssueLimitOid = newLmtIssueLimitOid;
	}

	/**
	 * @return the entMsgIdOid
	 */
	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	/**
	 * @param entMsgIdOid the entMsgIdOid to set
	 */
	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	/**
	 * @return the appMsgIdOid
	 */
	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	/**
	 * @param appMsgIdOid the appMsgIdOid to set
	 */
	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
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
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
}
