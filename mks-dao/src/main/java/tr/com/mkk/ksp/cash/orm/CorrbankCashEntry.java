package tr.com.mkk.ksp.cash.orm;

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
@Table(name = "CORRBANK_CASH_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class CorrbankCashEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@NotNull(message = "[CORRBANK_CASH_ENTRIES] tablosundaki [DVP_CONTRACTNO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DVP_CONTRACTNO_OID")
	private String dvpContractNoOid;

	@NotNull(message = "[CORRBANK_CASH_ENTRIES] tablosundaki [SEC_RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_RCV_MBR_ID_OID")
	private String secRcvMbrIdOid;

	@NotNull(message = "[CORRBANK_CASH_ENTRIES] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "TRANS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transDate;

	@Column(name = "TRANS_TIME")
	private String transTime;

	@NotNull(message = "[CORRBANK_CASH_ENTRIES] tablosundaki [MBR_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_REFNO")
	private String mbrRefNo;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "REASON_CODE_OID")
	private String reasonCodeOid;

	@NotNull(message = "[CORRBANK_CASH_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public CorrbankCashEntry(String valorDate, String dvpContractNoOid, String secRcvMbrIdOid, String currCodeOid, BigDecimal amount,
	        String transDate, String transTime, String mbrRefNo, String opType, String reasonCodeOid, String msgIdOid, String recordStatus) {
		this.valorDate = valorDate;
		this.dvpContractNoOid = dvpContractNoOid;
		this.secRcvMbrIdOid = secRcvMbrIdOid;
		this.currCodeOid = currCodeOid;
		this.amount = amount;
		this.transDate = transDate;
		this.transTime = transTime;
		this.mbrRefNo = mbrRefNo;
		this.opType = opType;
		this.reasonCodeOid = reasonCodeOid;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public CorrbankCashEntry() {
	}

	/** minimal constructor */
	public CorrbankCashEntry(String dvpContractNoOid, String secRcvMbrIdOid, String currCodeOid, String mbrRefNo, String msgIdOid) {
		this.dvpContractNoOid = dvpContractNoOid;
		this.secRcvMbrIdOid = secRcvMbrIdOid;
		this.currCodeOid = currCodeOid;
		this.mbrRefNo = mbrRefNo;
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getDvpContractNoOid() {
		return this.dvpContractNoOid;
	}

	public void setDvpContractNoOid(String dvpContractNoOid) {
		this.dvpContractNoOid = dvpContractNoOid;
	}

	public String getSecRcvMbrIdOid() {
		return this.secRcvMbrIdOid;
	}

	public void setSecRcvMbrIdOid(String secRcvMbrIdOid) {
		this.secRcvMbrIdOid = secRcvMbrIdOid;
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

	public String getTransDate() {
		return this.transDate;
	}

	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	public String getTransTime() {
		return this.transTime;
	}

	public void setTransTime(String transTime) {
		this.transTime = transTime;
	}

	public String getMbrRefNo() {
		return this.mbrRefNo;
	}

	public void setMbrRefNo(String mbrRefNo) {
		this.mbrRefNo = mbrRefNo;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getReasonCodeOid() {
		return this.reasonCodeOid;
	}

	public void setReasonCodeOid(String reasonCodeOid) {
		this.reasonCodeOid = reasonCodeOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrbankCashEntry))
			return false;
		CorrbankCashEntry castOther = (CorrbankCashEntry) other;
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
