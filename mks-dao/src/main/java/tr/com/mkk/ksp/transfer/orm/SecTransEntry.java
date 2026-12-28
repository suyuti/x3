package tr.com.mkk.ksp.transfer.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_TRANS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class SecTransEntry implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "SDR_INV_SUBACC_NO_OID")
	private String sdrInvSubaccNoOid;

	@Column(name = "RCV_INV_SUBACC_NO_OID")
	private String rcvInvSubaccNoOid;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [SEC_TRANS_OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TRANS_OP_TYPE")
	private String secTransOpType;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [TRANS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "TRANS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transDate;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [VALOR_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@Column(name = "SDR_REF")
	private String sdrRef;

	@Column(name = "SDR_REF_KEY")
	private String sdrRefKey;

	@Column(name = "SDR_MBR_TEXT")
	private String sdrMbrText;

	@Column(name = "SDR_INV_TEXT")
	private String sdrInvText;

	@Column(name = "RCV_REF")
	private String rcvRef;

	@Column(name = "RCV_FNAME")
	private String rcvFname;

	@Column(name = "RCV_LNAME")
	private String rcvLname;

	@Column(name = "RCV_REG_NO")
	private BigDecimal rcvRegNo;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [TRANS_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transAmount;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [TRANS_REASON] kolonu zorunlu bir alandır.")
	@Column(name = "TRANS_REASON")
	private String transReason;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [BLOCKAGE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "BLOCKAGE_CODE")
	private String blockageCode;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [PARCALI_BLOKAJ] kolonu zorunlu bir alandır.")
	@Column(name = "PARCALI_BLOKAJ")
	private String parcaliBlokaj;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [EARLIEST_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "EARLIEST_TIME")
	private String earliestTime;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [LATEST_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "LATEST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String latestDate;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [LATEST_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "LATEST_TIME")
	private String latestTime;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [PARCALI_TRANS] kolonu zorunlu bir alandır.")
	@Column(name = "PARCALI_TRANS")
	private String parcaliTrans;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [GUARANTEED] kolonu zorunlu bir alandır.")
	@Column(name = "GUARANTEED")
	private String guaranteed;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [MBR_PRIORITY] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_PRIORITY")
	private BigDecimal mbrPriority;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "TRANS_COMMENTS")
	private String transferComment;

	@Column(name = "SDR_INV_ACC_ID_OID")
	private String sdrInvAccNoOid;

	@Column(name = "RCV_INV_ACC_ID_OID")
	private String rcvInvAccNoOid;

	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@Column(name = "RELATED_STENTRY_OID")
	private String relatedSecTransEntry;

	@Column(name = "RCV_TITLE")
	private String rcvTitle;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [ORDER_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_TYPE")
	private String orderType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PARTIAL_COMPLETED")
	private String partialCompleted;

	@Column(name = "IMMEDIATE_TRANSFER")
	private String immediateTransfer;

	@Column(name = "CANCELED_SEC_TRANS_OID")
	private String canceledSecTransOid;

	@NotNull(message = "[SEC_TRANS_ENTRIES] tablosundaki [ERROR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_CODE_OID")
	private String errorCode;

	@Column(name = "MIX_TYPE")
	private String mixType;

	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgIdOid;

	@Column(name = "ISSUER_CONFIRM_MSG_ID_OID")
	private String issuerConfirmMsgIdOid;

	@Column(name = "ISSUER_REJECT_MSG_ID_OID")
	private String issuerRejectMsgIdOid;

	@Column(name = "BROKERAGE_CANCEL_MSG_ID_OID")
	private String brokerageCancelMsgIdOid;

	@Column(name = "ACCEPT_MSG_ID_OID")
	private String acceptMsgIdOid;

	/**
	 * @return Returns the mixType.
	 */
	public String getMixType() {
		return mixType;
	}

	/**
	 * @param mixType The mixType to set.
	 */
	public void setMixType(String mixType) {
		this.mixType = mixType;
	}

	/** default constructor */
	public SecTransEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getPartialCompleted() {
		return this.partialCompleted;
	}

	public void setPartialCompleted(String partialCompleted) {
		this.partialCompleted = partialCompleted;
	}

	public String getSdrInvSubaccNoOid() {
		return this.sdrInvSubaccNoOid;
	}

	public void setSdrInvSubaccNoOid(String sdrInvSubaccNoOid) {
		this.sdrInvSubaccNoOid = sdrInvSubaccNoOid;
	}

	public String getRcvInvSubaccNoOid() {
		return this.rcvInvSubaccNoOid;
	}

	public void setRcvInvSubaccNoOid(String rcvInvSubaccNoOid) {
		this.rcvInvSubaccNoOid = rcvInvSubaccNoOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getSecTransOpType() {
		return this.secTransOpType;
	}

	public void setSecTransOpType(String secTransOpType) {
		this.secTransOpType = secTransOpType;
	}

	public String getTransDate() {
		return this.transDate;
	}

	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getSdrRef() {
		return this.sdrRef;
	}

	public void setSdrRef(String sdrRef) {
		this.sdrRef = sdrRef;
	}

	public String getSdrRefKey() {
		return this.sdrRefKey;
	}

	public void setSdrRefKey(String sdrRefKey) {
		this.sdrRefKey = sdrRefKey;
	}

	public String getSdrMbrText() {
		return this.sdrMbrText;
	}

	public void setSdrMbrText(String sdrMbrText) {
		this.sdrMbrText = sdrMbrText;
	}

	public String getSdrInvText() {
		return this.sdrInvText;
	}

	public void setSdrInvText(String sdrInvText) {
		this.sdrInvText = sdrInvText;
	}

	public String getRcvRef() {
		return this.rcvRef;
	}

	public void setRcvRef(String rcvRef) {
		this.rcvRef = rcvRef;
	}

	public String getRcvFname() {
		return this.rcvFname;
	}

	public void setRcvFname(String rcvFname) {
		this.rcvFname = rcvFname;
	}

	public String getRcvLname() {
		return this.rcvLname;
	}

	public void setRcvLname(String rcvLname) {
		this.rcvLname = rcvLname;
	}

	public BigDecimal getRcvRegNo() {
		return this.rcvRegNo;
	}

	public void setRcvRegNo(BigDecimal rcvRegNo) {
		this.rcvRegNo = rcvRegNo;
	}

	public BigDecimal getTransAmount() {
		return this.transAmount;
	}

	public void setTransAmount(BigDecimal transAmount) {
		this.transAmount = transAmount;
	}

	public String getTransReason() {
		return this.transReason;
	}

	public void setTransReason(String transReason) {
		this.transReason = transReason;
	}

	public String getBlockageCode() {
		return this.blockageCode;
	}

	public void setBlockageCode(String blockageCode) {
		this.blockageCode = blockageCode;
	}

	public String getParcaliBlokaj() {
		return this.parcaliBlokaj;
	}

	public void setParcaliBlokaj(String parcaliBlokaj) {
		this.parcaliBlokaj = parcaliBlokaj;
	}

	public String getEarliestTime() {
		return this.earliestTime;
	}

	public void setEarliestTime(String earliestTime) {
		this.earliestTime = earliestTime;
	}

	public String getLatestDate() {
		return this.latestDate;
	}

	public void setLatestDate(String latestDate) {
		this.latestDate = latestDate;
	}

	public String getLatestTime() {
		return this.latestTime;
	}

	public void setLatestTime(String latestTime) {
		this.latestTime = latestTime;
	}

	public String getParcaliTrans() {
		return this.parcaliTrans;
	}

	public void setParcaliTrans(String parcaliTrans) {
		this.parcaliTrans = parcaliTrans;
	}

	public String getGuaranteed() {
		return this.guaranteed;
	}

	public void setGuaranteed(String guaranteed) {
		this.guaranteed = guaranteed;
	}

	public BigDecimal getMbrPriority() {
		return this.mbrPriority;
	}

	public void setMbrPriority(BigDecimal mbrPriority) {
		this.mbrPriority = mbrPriority;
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

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getTransferComment() {
		return this.transferComment;
	}

	public void setTransferComment(String transferComment) {
		this.transferComment = transferComment;
	}

	public String getSdrInvAccNoOid() {
		return this.sdrInvAccNoOid;
	}

	public void setSdrInvAccNoOid(String sdrInvAccNoOid) {
		this.sdrInvAccNoOid = sdrInvAccNoOid;
	}

	public String getRcvInvAccNoOid() {
		return this.rcvInvAccNoOid;
	}

	public void setRcvInvAccNoOid(String rcvInvAccNoOid) {
		this.rcvInvAccNoOid = rcvInvAccNoOid;
	}

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getOrderType() {
		return this.orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getRcvTitle() {
		return this.rcvTitle;
	}

	public void setRcvTitle(String rcvTitle) {
		this.rcvTitle = rcvTitle;
	}

	public String getRelatedSecTransEntry() {
		return this.relatedSecTransEntry;
	}

	public void setRelatedSecTransEntry(String relatedSecTransEntry) {
		this.relatedSecTransEntry = relatedSecTransEntry;
	}

	public String getCanceledSecTransOid() {
		return this.canceledSecTransOid;
	}

	public void setCanceledSecTransOid(String canceledSecTransOid) {
		this.canceledSecTransOid = canceledSecTransOid;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecTransEntry))
			return false;
		SecTransEntry castOther = (SecTransEntry) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	/**
	 * @return Returns the immediateTransfer.
	 */
	public String getImmediateTransfer() {
		return immediateTransfer;
	}

	/**
	 * @param immediateTransfer The immediateTransfer to set.
	 */
	public void setImmediateTransfer(String immediateTransfer) {
		this.immediateTransfer = immediateTransfer;
	}

	public String getAcceptMsgIdOid() {
		return acceptMsgIdOid;
	}

	public void setAcceptMsgIdOid(String acceptMsgIdOid) {
		this.acceptMsgIdOid = acceptMsgIdOid;
	}

	public String getConfirmMsgIdOid() {
		return confirmMsgIdOid;
	}

	public void setConfirmMsgIdOid(String confirmMsgIdOid) {
		this.confirmMsgIdOid = confirmMsgIdOid;
	}

	public String getIssuerConfirmMsgIdOid() {
		return issuerConfirmMsgIdOid;
	}

	public void setIssuerConfirmMsgIdOid(String issuerConfirmMsgIdOid) {
		this.issuerConfirmMsgIdOid = issuerConfirmMsgIdOid;
	}

	public String getIssuerRejectMsgIdOid() {
		return issuerRejectMsgIdOid;
	}

	public void setIssuerRejectMsgIdOid(String issuerRejectMsgIdOid) {
		this.issuerRejectMsgIdOid = issuerRejectMsgIdOid;
	}

	public String getBrokerageCancelMsgIdOid() {
		return brokerageCancelMsgIdOid;
	}

	public void setBrokerageCancelMsgIdOid(String brokerageCancelMsgIdOid) {
		this.brokerageCancelMsgIdOid = brokerageCancelMsgIdOid;
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}
}
