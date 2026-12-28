package tr.com.mkk.ksp.fop.orm;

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
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "FOP_ORDER_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class FopOrderLog implements Serializable {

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

	@Column(name = "FOP_MSG_REF")
	private String fopMsgRef;

	@Column(name = "SDR_INV_REF")
	private String sdrInvRef;

	@Column(name = "RCV_ACC_EXT_ID_OID")
	private String rcvAccExtIdOid;

	@Column(name = "RCV_SUB_ACC_EXT_CODE_OID")
	private String rcvSubAccExtCodeOid;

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

	@Column(name = "SVE_DTLS_OID")
	private String sveDtlOid;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "EXPL")
	private String expl;

	@Column(name = "TLRN_FLAG")
	private String tlrnFlag;

	@Column(name = "FOP_TYPE")
	private String fopType;

	@Column(name = "CASH_AMOUNT")
	private BigDecimal cashAmount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public FopOrderLog(String errorCodeOid, String orderSeqNo, String sdrMbrIdOid, String sdrInvAccOid, String sdrInvSubAccOid, String rcvMbrIdOid,
	        String rcvInvAccOid,
	        String rcvInvSubAccOid, String addDefCodeOid, Date tradeDate, Date valorDate, String sdrInvRef, String fopMsgRef,
	        BigDecimal transferAmount, Date latestExpiryDate,
	        String pieceTransfer, String memberPriority, String isinMicOid, String msgIdOid, String fopMsgType, String acceptMsgIdOid,
	        String sdrInvTaxNo, BigDecimal taxRate,
	        Date purchasingDate, BigDecimal purchasingCost, String opStat, String recordStatus, String rcvAccExtIdOid, String rcvSubAccExtCodeOid,
	        String placeOfSettlExt, String intExtFlag,
	        String fop97A, String fop95P) {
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
		this.latestExpiryDate = latestExpiryDate;
		this.pieceTransfer = pieceTransfer;
		this.memberPriority = memberPriority;
		this.isinMicOid = isinMicOid;
		this.msgIdOid = msgIdOid;
		this.fopMsgType = fopMsgType;
		this.acceptMsgIdOid = acceptMsgIdOid;
		this.sdrInvTaxNo = sdrInvTaxNo;
		this.taxRate = taxRate;
		this.purchasingDate = purchasingDate;
		this.purchasingCost = purchasingCost;
		this.rcvAccExtIdOid = rcvAccExtIdOid;
		this.rcvSubAccExtCodeOid = rcvSubAccExtCodeOid;
		this.placeOfSettlExt = placeOfSettlExt;
		this.intExtFlag = intExtFlag;
		this.fop97A = fop97A;
		this.fop95P = fop95P;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public FopOrderLog() {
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

	public BigDecimal getTransferAmount() {
		return this.transferAmount;
	}

	public void setTransferAmount(BigDecimal transferAmount) {
		this.transferAmount = transferAmount;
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

	public String getRcvAccExtIdOid() {
		return this.rcvAccExtIdOid;
	}

	public void setRcvAccExtIdOid(String rcvAccExtIdOid) {
		this.rcvAccExtIdOid = rcvAccExtIdOid;
	}

	public String getRcvSubAccExtCodeOid() {
		return this.rcvSubAccExtCodeOid;
	}

	public void setRcvSubAccExtCodeOid(String rcvSubAccExtCodeOid) {
		this.rcvSubAccExtCodeOid = rcvSubAccExtCodeOid;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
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

	public String getFopMsgRef() {
		return fopMsgRef;
	}

	public void setFopMsgRef(String fopMsgRef) {
		this.fopMsgRef = fopMsgRef;
	}

	public void setFopType(String fopType) {
		this.fopType = fopType;
	}

	public String getFopType() {
		return fopType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FopOrderLog))
			return false;
		FopOrderLog castOther = (FopOrderLog) other;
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
