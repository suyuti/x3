package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_EXCHANGE_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class ECExchangeContract implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "TB_NAME")
	private String commercialExchangeName;

	@Column(name = "TB_ORDER_SEQ")
	private String orderSeqNo;

	@Column(name = "FILE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String receivedDate;

	@Column(name = "TRADE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String tradeDate;

	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "INST_OID")
	private String instOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@Column(name = "SDR_CSD_ACC_ID_OID")
	private String sdrCsdAccIdOid;

	@Column(name = "RCV_CSD_ACC_ID_OID")
	private String rcvCsdAccIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "ERROR_DESC")
	private String errorDesc;

	@Column(name = "CANCEL_INST_OID")
	private String cancelInstOid;

	@Column(name = "TRADE_INST_OID")
	private String tradeInstOid;

	/** full constructor */
	public ECExchangeContract(String receivedDate, String fileName, String commercialExchangeName, String orderSeqNo, String tradeDate, String settlementDate, String instOid,
	        String recordStatus, String sdrMbrIdOid, String rcvMbrIdOid, String sdrCsdAccIdOid, String rcvCsdAccIdOid, String isinMicOid, String addDefCodeOid, BigDecimal amount,
	        String errorCodeOid, String errorDesc) {
		this.receivedDate = receivedDate;
		this.fileName = fileName;
		this.commercialExchangeName = commercialExchangeName;
		this.orderSeqNo = orderSeqNo;
		this.tradeDate = tradeDate;
		this.settlementDate = settlementDate;
		this.instOid = instOid;
		this.recordStatus = recordStatus;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.sdrCsdAccIdOid = sdrCsdAccIdOid;
		this.rcvCsdAccIdOid = rcvCsdAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.errorCodeOid = errorCodeOid;
		this.errorDesc = errorDesc;
	}

	/** default constructor */
	public ECExchangeContract() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getCommercialExchangeName() {
		return commercialExchangeName;
	}

	public void setCommercialExchangeName(String commercialExchangeName) {
		this.commercialExchangeName = commercialExchangeName;
	}

	public String getOrderSeqNo() {
		return orderSeqNo;
	}

	public void setOrderSeqNo(String orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
	}

	public String getTradeDate() {
		return tradeDate;
	}

	public void setTradeDate(String tradeDate) {
		this.tradeDate = tradeDate;
	}

	public String getSettlementDate() {
		return settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getSdrCsdAccIdOid() {
		return this.sdrCsdAccIdOid;
	}

	public void setSdrCsdAccIdOid(String sdrCsdAccIdOid) {
		this.sdrCsdAccIdOid = sdrCsdAccIdOid;
	}

	public String getRcvCsdAccIdOid() {
		return this.rcvCsdAccIdOid;
	}

	public void setRcvCsdAccIdOid(String rcvCsdAccIdOid) {
		this.rcvCsdAccIdOid = rcvCsdAccIdOid;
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

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getCancelInstOid() {
		return cancelInstOid;
	}

	public void setCancelInstOid(String cancelInstOid) {
		this.cancelInstOid = cancelInstOid;
	}

	public String getTradeInstOid() {
		return tradeInstOid;
	}

	public void setTradeInstOid(String tradeInstOid) {
		this.tradeInstOid = tradeInstOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECExchangeContract))
			return false;
		ECExchangeContract castOther = (ECExchangeContract) other;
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
