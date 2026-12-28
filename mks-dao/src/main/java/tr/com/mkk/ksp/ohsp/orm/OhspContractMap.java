package tr.com.mkk.ksp.ohsp.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "OHSP_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class OhspContractMap implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [CONTRACT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String contractDate;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [CONTRACTNO] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACTNO")
	private BigDecimal contractNumber;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [LEND_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "LEND_MBR_ID_OID")
	private String lendMbrCodeOid;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [LEND_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "LEND_ACC_ID_OID")
	private String lendAccountNoOid;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [BORROW_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "BORROW_MBR_ID_OID")
	private String borrowMbrCodeOid;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [BORROW_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "BORROW_ACC_ID_OID")
	private String borrowAccountNoOid;

	@Column(name = "MATURITY_DATE")
	@Convert(converter = DateStringConverter.class)
	private String maturityDate;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [COMISSION] kolonu zorunlu bir alandır.")
	@Column(name = "COMISSION")
	private BigDecimal commission;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [CONTRACT_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACT_STAT")
	private String contractStateCode;

	@Column(name = "CLOSING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String lastCloseDate;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[OHSP_CONTRACTS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "CLOSING_MSG_ID_OID")
	private String lastCloseMsgIdOid;

	@Column(name = "CLOSING_MSG_SEQ_NO")
	private BigDecimal lastCloseMsgSeqNo;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "CANCEL_MSG_SEQ_NO")
	private BigDecimal cancelMsgSeqNo;

	@Column(name = "REALIZATION_MSG_ID_OID")
	private String realztnMsgIdOid;

	@Column(name = "REALIZATION_MSG_SEQ_NO")
	private BigDecimal realztnMsgSeqNo;

	@Column(name = "VALUE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valueDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "RENEWED_CONTRACTNO_OID")
	private String renewedContractnoOid;

	/** full constructor */
	public OhspContractMap(String contractDate, BigDecimal contractNumber, String lendMbrCodeOid, String lendAccountNoOid, String borrowMbrCodeOid,
	        String borrowAccountNoOid, String maturityDate, BigDecimal commission, String contractStateCode, String lastCloseDate, String msgIdOid,
	        BigDecimal msgSeqNo, String lastCloseMsgIdOid, BigDecimal lastCloseMsgSeqNo, String cancelMsgIdOid, BigDecimal cancelMsgSeqNo,
	        String realztnMsgIdOid, BigDecimal realztnMsgSeqNo, String valueDate, String recordStatus) {
		this.contractDate = contractDate;
		this.contractNumber = contractNumber;
		this.lendMbrCodeOid = lendMbrCodeOid;
		this.lendAccountNoOid = lendAccountNoOid;
		this.borrowMbrCodeOid = borrowMbrCodeOid;
		this.borrowAccountNoOid = borrowAccountNoOid;
		this.maturityDate = maturityDate;
		this.commission = commission;
		this.contractStateCode = contractStateCode;
		this.lastCloseDate = lastCloseDate;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.lastCloseMsgIdOid = lastCloseMsgIdOid;
		this.lastCloseMsgSeqNo = lastCloseMsgSeqNo;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.cancelMsgSeqNo = cancelMsgSeqNo;
		this.realztnMsgIdOid = realztnMsgIdOid;
		this.realztnMsgSeqNo = realztnMsgSeqNo;
		this.valueDate = valueDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public OhspContractMap() {
	}

	/** minimal constructor */
	public OhspContractMap(String contractDate, BigDecimal contractNumber, String lendMbrCodeOid, String lendAccountNoOid, String borrowMbrCodeOid,
	        String borrowAccountNoOid, String maturityDate, BigDecimal commission, String contractStateCode) {
		this.contractDate = contractDate;
		this.contractNumber = contractNumber;
		this.lendMbrCodeOid = lendMbrCodeOid;
		this.lendAccountNoOid = lendAccountNoOid;
		this.borrowMbrCodeOid = borrowMbrCodeOid;
		this.borrowAccountNoOid = borrowAccountNoOid;
		this.maturityDate = maturityDate;
		this.commission = commission;
		this.contractStateCode = contractStateCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getContractDate() {
		return this.contractDate;
	}

	public void setContractDate(String contractDate) {
		this.contractDate = contractDate;
	}

	public BigDecimal getContractNumber() {
		return this.contractNumber;
	}

	public void setContractNumber(BigDecimal contractNumber) {
		this.contractNumber = contractNumber;
	}

	public String getLendMbrCodeOid() {
		return this.lendMbrCodeOid;
	}

	public void setLendMbrCodeOid(String lendMbrCodeOid) {
		this.lendMbrCodeOid = lendMbrCodeOid;
	}

	public String getLendAccountNoOid() {
		return this.lendAccountNoOid;
	}

	public void setLendAccountNoOid(String lendAccountNoOid) {
		this.lendAccountNoOid = lendAccountNoOid;
	}

	public String getBorrowMbrCodeOid() {
		return this.borrowMbrCodeOid;
	}

	public void setBorrowMbrCodeOid(String borrowMbrCodeOid) {
		this.borrowMbrCodeOid = borrowMbrCodeOid;
	}

	public String getBorrowAccountNoOid() {
		return this.borrowAccountNoOid;
	}

	public void setBorrowAccountNoOid(String borrowAccountNoOid) {
		this.borrowAccountNoOid = borrowAccountNoOid;
	}

	public String getMaturityDate() {
		return this.maturityDate;
	}

	public void setMaturityDate(String maturityDate) {
		this.maturityDate = maturityDate;
	}

	public BigDecimal getCommission() {
		return this.commission;
	}

	public void setCommission(BigDecimal commission) {
		this.commission = commission;
	}

	public String getContractStateCode() {
		return this.contractStateCode;
	}

	public void setContractStateCode(String contractStateCode) {
		this.contractStateCode = contractStateCode;
	}

	public String getLastCloseDate() {
		return this.lastCloseDate;
	}

	public void setLastCloseDate(String lastCloseDate) {
		this.lastCloseDate = lastCloseDate;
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

	public String getLastCloseMsgIdOid() {
		return this.lastCloseMsgIdOid;
	}

	public void setLastCloseMsgIdOid(String lastCloseMsgIdOid) {
		this.lastCloseMsgIdOid = lastCloseMsgIdOid;
	}

	public BigDecimal getLastCloseMsgSeqNo() {
		return this.lastCloseMsgSeqNo;
	}

	public void setLastCloseMsgSeqNo(BigDecimal lastCloseMsgSeqNo) {
		this.lastCloseMsgSeqNo = lastCloseMsgSeqNo;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public BigDecimal getCancelMsgSeqNo() {
		return this.cancelMsgSeqNo;
	}

	public void setCancelMsgSeqNo(BigDecimal cancelMsgSeqNo) {
		this.cancelMsgSeqNo = cancelMsgSeqNo;
	}

	public String getRealztnMsgIdOid() {
		return this.realztnMsgIdOid;
	}

	public void setRealztnMsgIdOid(String realztnMsgIdOid) {
		this.realztnMsgIdOid = realztnMsgIdOid;
	}

	public BigDecimal getRealztnMsgSeqNo() {
		return this.realztnMsgSeqNo;
	}

	public void setRealztnMsgSeqNo(BigDecimal realztnMsgSeqNo) {
		this.realztnMsgSeqNo = realztnMsgSeqNo;
	}

	public String getValueDate() {
		return this.valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRenewedContractnoOid() {
		return renewedContractnoOid;
	}

	public void setRenewedContractnoOid(String renewedContractnoOid) {
		this.renewedContractnoOid = renewedContractnoOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OhspContractMap))
			return false;
		OhspContractMap castOther = (OhspContractMap) other;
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
