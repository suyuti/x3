package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_BS_LIST")
@Where(clause = "RECORD_STATUS='A'")
public class MfundBsList implements Serializable {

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
	@NotNull(message = "[MFUND_BS_LIST] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_LIST] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_LIST] tablosundaki [II_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "II_MBR_ID_OID")
	private String iiMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_LIST] tablosundaki [INV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_ACC_ID_OID")
	private String invAccNoOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_LIST] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "BS_FLAG")
	private String bsFlag;

	/** nullable persistent field */
	@Column(name = "MF_AMOUNT")
	private BigDecimal mfAmount;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal Amount;

	/** nullable persistent field */
	@Column(name = "CTRANS_FLAG")
	private String ctransFlag;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "CORR_MSG_ID_OID")
	private String corrMsgIdOid;

	/** nullable persistent field */
	@Column(name = "CORR_MSG_SEQ_NO")
	private BigDecimal corrMsgSeqNo;

	/** nullable persistent field */
	@Column(name = "OP_STAT_COMMENT")
	private String opStatComment;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "INV_SUBACC_NO_OID")
	private String invSubAccNoOid;

	/** nullable persistent field */
	@Column(name = "ORDER_TYPE")
	private String orderType;

	/** nullable persistent field */
	@Column(name = "MBR_PROC_DATE")
	private Date mbrProcDate;

	/** full constructor */
	public MfundBsList(String msgIdOid, BigDecimal msgSeqNo, String valorDate, String iiMbrIdOid, String invAccNoOid, String isinMicOid,
	        String addDefCodeOid, String bsFlag, BigDecimal mfAmount, BigDecimal Amount, String ctransFlag, String recordStatus, String corrMsgIdOid,
	        BigDecimal corrMsgSeqNo, String opStatComment, String opStat, String invSubAccNoOid, String orderType, Date mbrProcDate) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.valorDate = valorDate;
		this.iiMbrIdOid = iiMbrIdOid;
		this.invAccNoOid = invAccNoOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.bsFlag = bsFlag;
		this.mfAmount = mfAmount;
		this.Amount = Amount;
		this.ctransFlag = ctransFlag;
		this.recordStatus = recordStatus;
		this.corrMsgIdOid = corrMsgIdOid;
		this.corrMsgSeqNo = corrMsgSeqNo;
		this.opStatComment = opStatComment;
		this.opStat = opStat;
		this.invSubAccNoOid = invSubAccNoOid;
		this.orderType = orderType;
		this.mbrProcDate = mbrProcDate;
	}

	/** default constructor */
	public MfundBsList() {
	}

	public Date getMbrProcDate() {
		return mbrProcDate;
	}

	public void setMbrProcDate(Date mbrProcDate) {
		this.mbrProcDate = mbrProcDate;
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

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getIiMbrIdOid() {
		return this.iiMbrIdOid;
	}

	public void setIiMbrIdOid(String iiMbrIdOid) {
		this.iiMbrIdOid = iiMbrIdOid;
	}

	public String getInvAccNoOid() {
		return this.invAccNoOid;
	}

	public void setInvAccNoOid(String invAccNoOid) {
		this.invAccNoOid = invAccNoOid;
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

	public BigDecimal getMfAmount() {
		return this.mfAmount;
	}

	public void setMfAmount(BigDecimal mfAmount) {
		this.mfAmount = mfAmount;
	}

	public BigDecimal getAmount() {
		return this.Amount;
	}

	public void setAmount(BigDecimal Amount) {
		this.Amount = Amount;
	}

	public String getCtransFlag() {
		return this.ctransFlag;
	}

	public void setCtransFlag(String ctransFlag) {
		this.ctransFlag = ctransFlag;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCorrMsgIdOid() {
		return this.corrMsgIdOid;
	}

	public void setCorrMsgIdOid(String corrMsgIdOid) {
		this.corrMsgIdOid = corrMsgIdOid;
	}

	public BigDecimal getCorrMsgSeqNo() {
		return this.corrMsgSeqNo;
	}

	public void setCorrMsgSeqNo(BigDecimal corrMsgSeqNo) {
		this.corrMsgSeqNo = corrMsgSeqNo;
	}

	public String getOpStatComment() {
		return this.opStatComment;
	}

	public void setOpStatComment(String opStatComment) {
		this.opStatComment = opStatComment;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getInvSubAccNoOid() {
		return this.invSubAccNoOid;
	}

	public void setInvSubAccNoOid(String invSubAccNoOid) {
		this.invSubAccNoOid = invSubAccNoOid;
	}

	public String getOrderType() {
		return this.orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundBsList))
			return false;
		MfundBsList castOther = (MfundBsList) other;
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
