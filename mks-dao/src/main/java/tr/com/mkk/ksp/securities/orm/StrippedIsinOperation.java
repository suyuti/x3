package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "STRIPPED_ISIN_OPS")
@Where(clause = "RECORD_STATUS='A'")
public class StrippedIsinOperation implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "AP_FLAG")
	private String apFlag;

	@Column(name = "CSD_ACC_NO_OID")
	private String csdAccNoOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transAmount;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * @return the addDefCodeOid
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid the addDefCodeOid to set
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return the apFlag
	 */
	public String getApFlag() {
		return apFlag;
	}

	/**
	 * @param apFlag the apFlag to set
	 */
	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	/**
	 * @return the csdAccNoOid
	 */
	public String getCsdAccNoOid() {
		return csdAccNoOid;
	}

	/**
	 * @param csdAccNoOid the csdAccNoOid to set
	 */
	public void setCsdAccNoOid(String csdAccNoOid) {
		this.csdAccNoOid = csdAccNoOid;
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
	 * @return the mbrIdOid
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid the mbrIdOid to set
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return the msgIdOid
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid the msgIdOid to set
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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
	 * @return the processDate
	 */
	public Date getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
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
	 * @return the subAccCodeOid
	 */
	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	/**
	 * @param subAccCodeOid the subAccCodeOid to set
	 */
	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	/**
	 * @return the transAmount
	 */
	public BigDecimal getTransAmount() {
		return transAmount;
	}

	/**
	 * @param transAmount the transAmount to set
	 */
	public void setTransAmount(BigDecimal transAmount) {
		this.transAmount = transAmount;
	}

	public StrippedIsinOperation(String addDefCodeOid, String apFlag,
	        String csdAccNoOid, String isinMicOid, String mbrIdOid,
	        String msgIdOid, String opStat, String opType,
	        String subAccCodeOid, BigDecimal transAmount, Date processDate,
	        String recordStatus) {

		this.addDefCodeOid = addDefCodeOid;
		this.apFlag = apFlag;
		this.csdAccNoOid = csdAccNoOid;
		this.isinMicOid = isinMicOid;
		this.mbrIdOid = mbrIdOid;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.opType = opType;
		this.subAccCodeOid = subAccCodeOid;
		this.transAmount = transAmount;
		this.processDate = processDate;
		this.recordStatus = recordStatus;
	}

	public StrippedIsinOperation(String objid) {
		this.objid = objid;
	}

	public StrippedIsinOperation() {
		super();
	}

	public boolean equals(Object other) {
		if (!(other instanceof StrippedIsinOperation))
			return false;
		StrippedIsinOperation castOther = (StrippedIsinOperation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
