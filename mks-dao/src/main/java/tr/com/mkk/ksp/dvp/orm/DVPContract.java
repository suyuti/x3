package tr.com.mkk.ksp.dvp.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DVP_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class DVPContract implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[DVP_CONTRACTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@NotNull(message = "[DVP_CONTRACTS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@NotNull(message = "[DVP_CONTRACTS] tablosundaki [DVP_CONTRACTNO] kolonu zorunlu bir alandır.")
	@Column(name = "DVP_CONTRACTNO")
	private String dvpContractNo;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	/** persistent field */
	@NotNull(message = "[DVP_CONTRACTS] tablosundaki [SDR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccIdOid;

	/** nullable persistent field */
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	/** nullable persistent field */
	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccIdOid;

	/** nullable persistent field */
	@Column(name = "DVP_AMOUNT")
	private BigDecimal dvpAmount;

	/** nullable persistent field */
	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transAmount;

	/** nullable persistent field */
	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "CASH_AMOUNT")
	private BigDecimal cashAmount;

	/** nullable persistent field */
	@Column(name = "DVP_SOURCE")
	private String dvpSource;

	/** nullable persistent field */
	@Column(name = "DVP_OP_STAT")
	private String dvpOpStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "BLOCKAGE_TX_ID")
	private String blockageTxId;

	/** nullable persistent field */
	@Column(name = "REALIZE_TX_ID")
	private String realizeTxId;

	@Column(name = "EXST_TX_ID")
	private String exstTxId;

	/** nullable persistent field */
	//

	/** nullable persistent field */
	@Column(name = "RCV_SUBACC_NO_OID")
	private String rcvSubAccNoOid;

	/** nullable persistent field */
	@Column(name = "SDR_SUBACC_NO_OID")
	private String sdrSubAccNoOid;

	/** nullable persistent field */
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** persistent field */
	@Column(name = "UPDATE_MSG_ID_OID")
	private String updateMsgIdOid;

	/** persistent field */
	@Column(name = "IS_PIECE_BLOCKAGE")
	private String isPieceBlockage;

	@Column(name = "CANCEL_TX_ID")
	private String cancelTxId;

	@Column(name = "TB_ORDER_SEQ")
	private String tbOrderSeq;

	/** full constructor */
	public DVPContract(String msgIdOid, BigDecimal msgSeqNo, String dvpContractNo, String isinMicOid, String addDefCodeOid, String sdrMbrIdOid,
	        String sdrAccIdOid, String rcvMbrIdOid, String rcvAccIdOid, BigDecimal dvpAmount, String currCodeOid, BigDecimal amount, String dvpSource,
	        String dvpOpStat,
	        String recordStatus, String rcvSubAccNoOid, String sdrSubAccNoOid, String valorDate, String isPieceBlockage, String updateMsgIdOid,
	        BigDecimal cashAmount, String blockageTxId, String realizeTxId, String tbOrderSeq) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.dvpContractNo = dvpContractNo;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.sdrAccIdOid = sdrAccIdOid;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.rcvAccIdOid = rcvAccIdOid;
		this.dvpAmount = dvpAmount;
		this.currCodeOid = currCodeOid;
		this.amount = amount;
		this.dvpSource = dvpSource;
		this.dvpOpStat = dvpOpStat;
		this.recordStatus = recordStatus;
		this.rcvSubAccNoOid = rcvSubAccNoOid;
		this.sdrSubAccNoOid = sdrSubAccNoOid;
		this.valorDate = valorDate;
		this.isPieceBlockage = isPieceBlockage;
		this.updateMsgIdOid = updateMsgIdOid;
		this.cashAmount = cashAmount;
		this.blockageTxId = blockageTxId;
		this.realizeTxId = realizeTxId;
		this.tbOrderSeq = tbOrderSeq;
	}

	/** default constructor */
	public DVPContract() {
	}

	/** minimal constructor */
	public DVPContract(String msgIdOid, BigDecimal msgSeqNo, String sdrAccIdOid) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.sdrAccIdOid = sdrAccIdOid;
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

	public String getDvpContractNo() {
		return this.dvpContractNo;
	}

	public void setDvpContractNo(String dvpContractNo) {
		this.dvpContractNo = dvpContractNo;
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

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getSdrAccIdOid() {
		return this.sdrAccIdOid;
	}

	public void setSdrAccIdOid(String sdrAccIdOid) {
		this.sdrAccIdOid = sdrAccIdOid;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getRcvAccIdOid() {
		return this.rcvAccIdOid;
	}

	public void setRcvAccIdOid(String rcvAccIdOid) {
		this.rcvAccIdOid = rcvAccIdOid;
	}

	public BigDecimal getDvpAmount() {
		return this.dvpAmount;
	}

	public void setDvpAmount(BigDecimal dvpAmount) {
		this.dvpAmount = dvpAmount;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getCashAmount() {
		return this.cashAmount;
	}

	public void setCashAmount(BigDecimal cashAmount) {
		this.cashAmount = cashAmount;
	}

	public String getBlockageTxId() {
		return this.blockageTxId;
	}

	public void setBlockageTxId(String blockageTxId) {
		this.blockageTxId = blockageTxId;
	}

	public String getRealizeTxId() {
		return realizeTxId;
	}

	public void setRealizeTxId(String realizeTxId) {
		this.realizeTxId = realizeTxId;
	}

	public String getTbOrderSeq() {
		return tbOrderSeq;
	}

	public void setTbOrderSeq(String tbOrderSeq) {
		this.tbOrderSeq = tbOrderSeq;
	}

	public String getDvpSource() {
		return this.dvpSource;
	}

	public void setDvpSource(String dvpSource) {
		this.dvpSource = dvpSource;
	}

	public String getDvpOpStat() {
		return this.dvpOpStat;
	}

	public void setDvpOpStat(String dvpOpStat) {
		this.dvpOpStat = dvpOpStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRcvSubAccNoOid() {
		return this.rcvSubAccNoOid;
	}

	public void setRcvSubAccNoOid(String rcvSubAccNoOid) {
		this.rcvSubAccNoOid = rcvSubAccNoOid;
	}

	public String getSdrSubAccNoOid() {
		return this.sdrSubAccNoOid;
	}

	public void setSdrSubAccNoOid(String sdrSubAccNoOid) {
		this.sdrSubAccNoOid = sdrSubAccNoOid;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getIsPieceBlockage() {
		return isPieceBlockage;
	}

	public void setIsPieceBlockage(String isPieceBlockage) {
		this.isPieceBlockage = isPieceBlockage;
	}

	public String getUpdateMsgIdOid() {
		return updateMsgIdOid;
	}

	public void setUpdateMsgIdOid(String updateMsgIdOid) {
		this.updateMsgIdOid = updateMsgIdOid;
	}

	public String getCancelTxId() {
		return cancelTxId;
	}

	public void setCancelTxId(String cancelTxId) {
		this.cancelTxId = cancelTxId;
	}

	public String getExstTxId() {
		return exstTxId;
	}

	public void setExstTxId(String exstTxId) {
		this.exstTxId = exstTxId;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DVPContract))
			return false;
		DVPContract castOther = (DVPContract) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public BigDecimal getTransAmount() {
		return transAmount;
	}

	public void setTransAmount(BigDecimal transAmount) {
		this.transAmount = transAmount;
	}

}
