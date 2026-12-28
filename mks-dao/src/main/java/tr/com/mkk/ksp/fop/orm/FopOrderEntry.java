package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "FOP_ORDER_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class FopOrderEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "ORDER_SEQ_NO")
	private String orderSeqNo;

	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@Column(name = "SDR_INV_ACC_OID")
	private String sdrInvAccOid;

	@Column(name = "SDR_INV_SUB_ACC_OID")
	private String sdrInvSubAccOid;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@Column(name = "RCV_INV_ACC_OID")
	private String rcvInvAccOid;

	@Column(name = "RCV_INV_SUB_ACC_OID")
	private String rcvInvSubAccOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "TRADE_DATE")
	private Date tradeDate;

	@Column(name = "VALOR_DATE")
	private Date valorDate;

	@Column(name = "SDR_INV_REF")
	private String sdrInvRef;

	@Column(name = "FOP_MSG_REF")
	private String fopMsgRef;

	@Column(name = "ACC_EXT_ID_OID")
	private String accExtIdOid;

	@Column(name = "SUB_ACC_EXT_CODE_OID")
	private String subAccExtCodeOid;

	@Column(name = "PLACE_OF_SETTL_EXT")
	private String placeOfSettlExt;

	@Column(name = "IE_FLAG")
	private String intExtFlag;

	@Column(name = "FOP_95P")
	private String fop95P;

	@Column(name = "FOP_97A")
	private String fop97A;

	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transferAmount;

	@Column(name = "TRANS_REASON")
	private String transferReason;

	@Column(name = "EXPIRY_DATE")
	private Date latestExpiryDate;

	@Column(name = "PIECE_TRANSFER")
	private String pieceTransfer;

	@Column(name = "MBR_PRIORITY")
	private String memberPriority;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "FOP_MSG_TYPE")
	private String fopMsgType;

	@Column(name = "ACC_MSG_ID_OID")
	private String acceptMsgIdOid;

	@Column(name = "MSG_CHANNEL")
	private String msgChannel;

	@Column(name = "SDR_INV_TAX_NO")
	private String sdrInvTaxNo;

	@Column(name = "TAX_RATE")
	private BigDecimal taxRate;

	@Column(name = "PURCHASING_DATE")
	private Date purchasingDate;

	@Column(name = "PURCHASING_COST")
	private BigDecimal purchasingCost;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SVE_DTLS_OID")
	private String sveDtlOid;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "EXPL")
	private String expl;

	@Column(name = "TLRN_FLAG")
	private String tlrnFlag;

	@Column(name = "CASH_AMOUNT")
	private BigDecimal cashAmount;

	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FOP_ORDER_OID")
	private FopOrder fopOrder;

	public FopOrderEntry(String objid, String errorCodeOid, String orderSeqNo, String sdrMbrIdOid, String sdrInvAccOid, String sdrInvSubAccOid, String rcvMbrIdOid, String rcvInvAccOid,
	        String rcvInvSubAccOid, String addDefCodeOid, Date tradeDate, Date valorDate, String sdrInvRef, String fopMsgRef, BigDecimal transferAmount, String transferReason, Date latestExpiryDate,
	        String pieceTransfer,
	        String memberPriority, String isinMicOid, String msgIdOid, String fopMsgType, String acceptMsgIdOid, String msgChannel, String sdrInvTaxNo, BigDecimal taxRate, Date purchasingDate,
	        BigDecimal purchasingCost, String accExtIdOid, String subAccExtCodeOid, String placeOfSettlExt, String intExtFlag, String fop97a, String fop95p, String opStat, String recordStatus,
	        String sveDtlOid,
	        String currCodeOid, String expl, String tlrnFlag, BigDecimal cashAmount, FopOrder fopOrder, Date creationDate) {
		super();
		this.objid = objid;
		this.errorCodeOid = errorCodeOid;
		this.orderSeqNo = orderSeqNo;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.sdrInvAccOid = sdrInvAccOid;
		this.sdrInvSubAccOid = sdrInvSubAccOid;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.rcvInvAccOid = rcvInvAccOid;
		this.rcvInvSubAccOid = rcvInvSubAccOid;
		this.addDefCodeOid = addDefCodeOid;
		this.tradeDate = tradeDate;
		this.valorDate = valorDate;
		this.sdrInvRef = sdrInvRef;
		this.fopMsgRef = fopMsgRef;
		this.transferAmount = transferAmount;
		this.transferReason = transferReason;
		this.latestExpiryDate = latestExpiryDate;
		this.pieceTransfer = pieceTransfer;
		this.memberPriority = memberPriority;
		this.isinMicOid = isinMicOid;
		this.msgIdOid = msgIdOid;
		this.fopMsgType = fopMsgType;
		this.acceptMsgIdOid = acceptMsgIdOid;
		this.msgChannel = msgChannel;
		this.sdrInvTaxNo = sdrInvTaxNo;
		this.taxRate = taxRate;
		this.purchasingDate = purchasingDate;
		this.purchasingCost = purchasingCost;
		this.accExtIdOid = accExtIdOid;
		this.subAccExtCodeOid = subAccExtCodeOid;
		this.placeOfSettlExt = placeOfSettlExt;
		this.intExtFlag = intExtFlag;
		fop97A = fop97a;
		fop95P = fop95p;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.sveDtlOid = sveDtlOid;
		this.currCodeOid = currCodeOid;
		this.expl = expl;
		this.tlrnFlag = tlrnFlag;
		this.cashAmount = cashAmount;
		this.fopOrder = fopOrder;
		this.creationDate = creationDate;
	}

	/** default constructor */
	public FopOrderEntry() {
	}

	/** minimal constructor */
	public FopOrderEntry(tr.com.mkk.ksp.fop.orm.FopOrder fopOrder) {
		this.fopOrder = fopOrder;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getOrderSeqNo() {
		return this.orderSeqNo;
	}

	public void setOrderSeqNo(String orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
	}

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getSdrInvAccOid() {
		return this.sdrInvAccOid;
	}

	public void setSdrInvAccOid(String sdrInvAccOid) {
		this.sdrInvAccOid = sdrInvAccOid;
	}

	public String getSdrInvSubAccOid() {
		return this.sdrInvSubAccOid;
	}

	public void setSdrInvSubAccOid(String sdrInvSubAccOid) {
		this.sdrInvSubAccOid = sdrInvSubAccOid;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getRcvInvAccOid() {
		return this.rcvInvAccOid;
	}

	public void setRcvInvAccOid(String rcvInvAccOid) {
		this.rcvInvAccOid = rcvInvAccOid;
	}

	public String getRcvInvSubAccOid() {
		return this.rcvInvSubAccOid;
	}

	public void setRcvInvSubAccOid(String rcvInvSubAccOid) {
		this.rcvInvSubAccOid = rcvInvSubAccOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public Date getTradeDate() {
		return this.tradeDate;
	}

	public void setTradeDate(Date tradeDate) {
		this.tradeDate = tradeDate;
	}

	public Date getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(Date valorDate) {
		this.valorDate = valorDate;
	}

	public String getSdrInvRef() {
		return this.sdrInvRef;
	}

	public void setSdrInvRef(String sdrInvRef) {
		this.sdrInvRef = sdrInvRef;
	}

	public String getFopMsgRef() {
		return this.fopMsgRef;
	}

	public void setFopMsgRef(String fopMsgRef) {
		this.fopMsgRef = fopMsgRef;
	}

	public BigDecimal getTransferAmount() {
		return this.transferAmount;
	}

	public void setTransferAmount(BigDecimal transferAmount) {
		this.transferAmount = transferAmount;
	}

	public String getTransferReason() {
		return this.transferReason;
	}

	public void setTransferReason(String transferReason) {
		this.transferReason = transferReason;
	}

	public Date getLatestExpiryDate() {
		return this.latestExpiryDate;
	}

	public void setLatestExpiryDate(Date latestExpiryDate) {
		this.latestExpiryDate = latestExpiryDate;
	}

	public String getPieceTransfer() {
		return this.pieceTransfer;
	}

	public void setPieceTransfer(String pieceTransfer) {
		this.pieceTransfer = pieceTransfer;
	}

	public String getMemberPriority() {
		return this.memberPriority;
	}

	public void setMemberPriority(String memberPriority) {
		this.memberPriority = memberPriority;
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

	public String getFopMsgType() {
		return this.fopMsgType;
	}

	public void setFopMsgType(String fopMsgType) {
		this.fopMsgType = fopMsgType;
	}

	public String getAcceptMsgIdOid() {
		return this.acceptMsgIdOid;
	}

	public void setAcceptMsgIdOid(String acceptMsgIdOid) {
		this.acceptMsgIdOid = acceptMsgIdOid;
	}

	public String getMsgChannel() {
		return this.msgChannel;
	}

	public void setMsgChannel(String msgChannel) {
		this.msgChannel = msgChannel;
	}

	public String getSdrInvTaxNo() {
		return this.sdrInvTaxNo;
	}

	public void setSdrInvTaxNo(String sdrInvTaxNo) {
		this.sdrInvTaxNo = sdrInvTaxNo;
	}

	public BigDecimal getTaxRate() {
		return this.taxRate;
	}

	public void setTaxRate(BigDecimal taxRate) {
		this.taxRate = taxRate;
	}

	public Date getPurchasingDate() {
		return this.purchasingDate;
	}

	public void setPurchasingDate(Date purchasingDate) {
		this.purchasingDate = purchasingDate;
	}

	public BigDecimal getPurchasingCost() {
		return this.purchasingCost;
	}

	public void setPurchasingCost(BigDecimal purchasingCost) {
		this.purchasingCost = purchasingCost;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getAccExtIdOid() {
		return this.accExtIdOid;
	}

	public void setAccExtIdOid(String accExtIdOid) {
		this.accExtIdOid = accExtIdOid;
	}

	public String getSubAccExtCodeOid() {
		return this.subAccExtCodeOid;
	}

	public void setSubAccExtCodeOid(String subAccExtCodeOid) {
		this.subAccExtCodeOid = subAccExtCodeOid;
	}

	public String getPlaceOfSettlExt() {
		return this.placeOfSettlExt;
	}

	public void setPlaceOfSettlExt(String placeOfSettlExt) {
		this.placeOfSettlExt = placeOfSettlExt;
	}

	public String getIntExtFlag() {
		return this.intExtFlag;
	}

	public void setIntExtFlag(String intExtFlag) {
		this.intExtFlag = intExtFlag;
	}

	public String getFop97A() {
		return fop97A;
	}

	public void setFop97A(String fop97A) {
		this.fop97A = fop97A;
	}

	public String getFop95P() {
		return fop95P;
	}

	public void setFop95P(String fop95P) {
		this.fop95P = fop95P;
	}

	public String getSveDtlOid() {
		return sveDtlOid;
	}

	public void setSveDtlOid(String sveDtlOid) {
		this.sveDtlOid = sveDtlOid;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public String getExpl() {
		return expl;
	}

	public void setExpl(String expl) {
		this.expl = expl;
	}

	public String getTlrnFlag() {
		return tlrnFlag;
	}

	public void setTlrnFlag(String tlrnFlag) {
		this.tlrnFlag = tlrnFlag;
	}

	public BigDecimal getCashAmount() {
		return cashAmount;
	}

	public void setCashAmount(BigDecimal cashAmount) {
		this.cashAmount = cashAmount;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.fop.orm.FopOrder getFopOrder() {
		return this.fopOrder;
	}

	public void setFopOrder(tr.com.mkk.ksp.fop.orm.FopOrder fopOrder) {
		this.fopOrder = fopOrder;
	}

	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FopOrderEntry))
			return false;
		FopOrderEntry castOther = (FopOrderEntry) other;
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
