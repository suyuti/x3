package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_CPT_INCREASES")
@Where(clause = "RECORD_STATUS='A'")
public class MfundCptIncreases implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_CPT_INCREASES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_CPT_INCREASES] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@Column(name = "INC_DATE")
	private Date incDate;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "BS_FLAG")
	private String bsFlag;

	/** nullable persistent field */
	@Column(name = "MF_INC_AMOUNT")
	private BigDecimal mfIncAmount;

	/** nullable persistent field */
	@Column(name = "MF_PREV_AMOUNT")
	private BigDecimal mfPrevAmount;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "OP_REASON")
	private String opReason;

	/** nullable persistent field */
	@Column(name = "EXPLANATION")
	private String explanation;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** full constructor */
	public MfundCptIncreases(String msgIdOid, BigDecimal msgSeqNo, Date incDate, String isinMicOid, String addDefCodeOid, String bsFlag,
	        BigDecimal mfIncAmount, BigDecimal mfPrevAmount, String opStat, String recordStatus, String opReason, String explanation,
	        String mbrIdOid) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.incDate = incDate;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.bsFlag = bsFlag;
		this.mfIncAmount = mfIncAmount;
		this.mfPrevAmount = mfPrevAmount;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.opReason = opReason;
		this.explanation = explanation;
		this.mbrIdOid = mbrIdOid;
	}

	/** default constructor */
	public MfundCptIncreases() {
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public Date getIncDate() {
		return this.incDate;
	}

	public void setIncDate(Date incDate) {
		this.incDate = incDate;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getBsFlag() {
		return this.bsFlag;
	}

	public void setBsFlag(String bsFlag) {
		this.bsFlag = bsFlag;
	}

	public BigDecimal getMfIncAmount() {
		return this.mfIncAmount;
	}

	public void setMfIncAmount(BigDecimal mfIncAmount) {
		this.mfIncAmount = mfIncAmount;
	}

	public BigDecimal getMfPrevAmount() {
		return this.mfPrevAmount;
	}

	public void setMfPrevAmount(BigDecimal mfPrevAmount) {
		this.mfPrevAmount = mfPrevAmount;
	}

	public String getOpReason() {
		return this.opReason;
	}

	public void setOpReason(String opReason) {
		this.opReason = opReason;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundCptIncreases))
			return false;
		MfundCptIncreases castOther = (MfundCptIncreases) other;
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
