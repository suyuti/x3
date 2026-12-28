package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.common.orm.ErrorCode;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INV_SETTLEMENT_DC")
@Where(clause = "RECORD_STATUS='A'")
public class InvSettlementDc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INV_SETTLEMENT_DC] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private long msgSeqNo;

	@Column(name = "DC_FLAG")
	private String dcFlag;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "II_MBR_ID_OID")
	private String iiMbrIdOid;

	@Column(name = "CI_MBR_ID_OID")
	private String ciMbrIdOid;

	@Column(name = "II_CI_ACC_ID_OID")
	private String iiCiAccIdOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[INV_SETTLEMENT_DC] tablosundaki [SETTLEMENT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@NotNull(message = "[INV_SETTLEMENT_DC] tablosundaki [II_MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "II_MBR_ACC_NO")
	private String iiMbrAccNo;

	@NotNull(message = "[INV_SETTLEMENT_DC] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@Column(name = "ISIN_CODE")
	private String isinCode;

	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	@Column(name = "INST_ID")
	private long instId;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "II_MBR_ACC_NO_UPDATE")
	private String iiMbrAccNoUpdate;

	@Column(name = "II_CSD_ACC_ID_OID")
	private String iiCsdAccIdOid;

	@Column(name = "SETTLEMENT_TYPE")
	private String settlementType;

	@Column(name = "NETTING_FLAG")
	private String nettingFlag;

	@Column(name = "CCP_FLAG")
	private String ccpFlag;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "NETTING_DATE")
	private Date nettingDate;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ERROR_CODE_OID")
	private ErrorCode errorCode;
	
	@Column(name = "BP_FLAG")
	private String bpFlag;
	
	/** full constructor */
	public InvSettlementDc(long msgSeqNo, String dcFlag, BigDecimal amount, String iiMbrIdOid, String ciMbrIdOid, String iiCiAccIdOid,
	        String addDefCodeOid, String settlementDate, String iiMbrAccNo, String msgIdOid, String opStat, String isinMicOid, String instDate,
	        long instId, String recordStatus, String iiMbrAccNoUpdate, String iiCsdAccIdOid, String settlementType, ErrorCode errorCode, String read, String nettingFlag) {
		this.msgSeqNo = msgSeqNo;
		this.dcFlag = dcFlag;
		this.amount = amount;
		this.iiMbrIdOid = iiMbrIdOid;
		this.ciMbrIdOid = ciMbrIdOid;
		this.iiCiAccIdOid = iiCiAccIdOid;
		this.addDefCodeOid = addDefCodeOid;
		this.settlementDate = settlementDate;
		this.iiMbrAccNo = iiMbrAccNo;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.isinMicOid = isinMicOid;
		this.instDate = instDate;
		this.instId = instId;
		this.recordStatus = recordStatus;
		this.iiMbrAccNoUpdate = iiMbrAccNoUpdate;
		this.iiCsdAccIdOid = iiCsdAccIdOid;
		this.settlementType = settlementType;
		this.errorCode = errorCode;
		this.nettingFlag = nettingFlag;
	}

	/** default constructor */
	public InvSettlementDc() {
	}

	/** minimal constructor */
	public InvSettlementDc(ErrorCode errorCode) {
		this.errorCode = errorCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public long getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(long msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getDcFlag() {
		return this.dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getIiMbrIdOid() {
		return this.iiMbrIdOid;
	}

	public void setIiMbrIdOid(String iiMbrIdOid) {
		this.iiMbrIdOid = iiMbrIdOid;
	}

	public String getCiMbrIdOid() {
		return this.ciMbrIdOid;
	}

	public void setCiMbrIdOid(String ciMbrIdOid) {
		this.ciMbrIdOid = ciMbrIdOid;
	}

	public String getIiCiAccIdOid() {
		return this.iiCiAccIdOid;
	}

	public void setIiCiAccIdOid(String iiCiAccIdOid) {
		this.iiCiAccIdOid = iiCiAccIdOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getIiMbrAccNo() {
		return this.iiMbrAccNo;
	}

	public void setIiMbrAccNo(String iiMbrAccNo) {
		this.iiMbrAccNo = iiMbrAccNo;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getIsinCode() {
		return isinCode;
	}

	public void setIsinCode(String isinCode) {
		this.isinCode = isinCode;
	}

	public String getInstDate() {
		return this.instDate;
	}

	public void setInstDate(String instDate) {
		this.instDate = instDate;
	}

	public long getInstId() {
		return this.instId;
	}

	public void setInstId(long instId) {
		this.instId = instId;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIiMbrAccNoUpdate() {
		return this.iiMbrAccNoUpdate;
	}

	public void setIiMbrAccNoUpdate(String iiMbrAccNoUpdate) {
		this.iiMbrAccNoUpdate = iiMbrAccNoUpdate;
	}

	public String getIiCsdAccIdOid() {
		return this.iiCsdAccIdOid;
	}

	public void setIiCsdAccIdOid(String iiCsdAccIdOid) {
		this.iiCsdAccIdOid = iiCsdAccIdOid;
	}

	public String getSettlementType() {
		return this.settlementType;
	}

	public void setSettlementType(String settlementType) {
		this.settlementType = settlementType;
	}

	public ErrorCode getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(ErrorCode errorCode) {
		this.errorCode = errorCode;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getCcpFlag() {
		return this.ccpFlag;
	}

	public void setCcpFlag(String ccpFlag) {
		this.ccpFlag = ccpFlag;
	}

	public String getNettingFlag() {
		return this.nettingFlag;
	}

	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}

	public Date getNettingDate() {
		return this.nettingDate;
	}

	public void setNettingDate(Date nettingDate) {
		this.nettingDate = nettingDate;
	}

	/**
	 * @return the bpFlag
	 */
	public String getBpFlag() {
		return bpFlag;
	}

	/**
	 * @param bpFlag the bpFlag to set
	 */
	public void setBpFlag(String bpFlag) {
		this.bpFlag = bpFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvSettlementDc))
			return false;
		InvSettlementDc castOther = (InvSettlementDc) other;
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