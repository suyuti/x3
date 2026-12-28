package tr.com.mkk.ksp.cash.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CORRBANK_ACC_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankAccTrans implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "PAYMENT_REFNO")
	private String paymentRefNo;

	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrIdOid;

	@Column(name = "ODEME_YAP_KIYMET_OID")
	private String dipsPaymentIsinOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "CORRBANK_TRANS_NO")
	private String corrBankTransNo;

	@Column(name = "CORRBANK_TRANS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String corrBankTransDate;

	@Column(name = "RU_INFOS_OID")
	private String ruOid;

	@Column(name = "TRANS_DESC")
	private String transDesc;

	@Column(name = "TRANS_TYPE")
	private String transType;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "PARENT_TRANS_OID")
	private String parentTransOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PROCESS_TIME")
	private String processTime;

	@Column(name = "EFT_INQUIRY_CODE")
	private String eftInquiryCode;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CORRBANK_ACC_OID")
	private CorrBankAccount corrBankAccount;

	public String getEftInquiryCode() {
		return eftInquiryCode;
	}

	public void setEftInquiryCode(String eftInquiryCode) {
		this.eftInquiryCode = eftInquiryCode;
	}

	/**
	 * @return Returns the dipsPaymentIsinOid.
	 */
	public String getDipsPaymentIsinOid() {
		return dipsPaymentIsinOid;
	}

	/**
	 * @param dipsPaymentIsinOid The dipsPaymentIsinOid to set.
	 */
	public void setDipsPaymentIsinOid(String dipsPaymentIsinOid) {
		this.dipsPaymentIsinOid = dipsPaymentIsinOid;
	}

	/** full constructor */
	public CorrBankAccTrans(String msgIdOid, String paymentRefNo, String valorDate, String issuerMbrIdOid, String mbrIdOid, String isinOid,
	        String currCodeOid, BigDecimal amount, String corrBankTransNo, String corrBankTransDate, String ruOid, String transDesc, String transType,
	        String opType, String opStat, String errorCodeOid, String parentTransOid, String recordStatus,  String processTime,
	        Date processDate, tr.com.mkk.ksp.cash.orm.CorrBankAccount corrBankAccount, String dipsPaymentIsinOid) {
		this.msgIdOid = msgIdOid;
		this.paymentRefNo = paymentRefNo;
		this.valorDate = valorDate;
		this.issuerMbrIdOid = issuerMbrIdOid;
		this.mbrIdOid = mbrIdOid;
		this.isinOid = isinOid;
		this.currCodeOid = currCodeOid;
		this.amount = amount;
		this.corrBankTransNo = corrBankTransNo;
		this.corrBankTransDate = corrBankTransDate;
		this.ruOid = ruOid;
		this.transDesc = transDesc;
		this.transType = transType;
		this.opType = opType;
		this.opStat = opStat;
		this.errorCodeOid = errorCodeOid;
		this.parentTransOid = parentTransOid;
		this.recordStatus = recordStatus;

		this.processTime = processTime;
		this.processDate = processDate;
		this.corrBankAccount = corrBankAccount;
		this.dipsPaymentIsinOid = dipsPaymentIsinOid;
	}

	/** default constructor */
	public CorrBankAccTrans() {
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

	public String getPaymentRefNo() {
		return this.paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getIssuerMbrIdOid() {
		return this.issuerMbrIdOid;
	}

	public void setIssuerMbrIdOid(String issuerMbrIdOid) {
		this.issuerMbrIdOid = issuerMbrIdOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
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

	public String getCorrBankTransNo() {
		return this.corrBankTransNo;
	}

	public void setCorrBankTransNo(String corrBankTransNo) {
		this.corrBankTransNo = corrBankTransNo;
	}

	public String getCorrBankTransDate() {
		return this.corrBankTransDate;
	}

	public void setCorrBankTransDate(String corrBankTransDate) {
		this.corrBankTransDate = corrBankTransDate;
	}

	public String getRuOid() {
		return this.ruOid;
	}

	public void setRuOid(String ruOid) {
		this.ruOid = ruOid;
	}

	public String getTransDesc() {
		return this.transDesc;
	}

	public void setTransDesc(String transDesc) {
		this.transDesc = transDesc;
	}

	public String getTransType() {
		return this.transType;
	}

	public void setTransType(String transType) {
		this.transType = transType;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getParentTransOid() {
		return this.parentTransOid;
	}

	public void setParentTransOid(String parentTransOid) {
		this.parentTransOid = parentTransOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getProcessTime() {
		return this.processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
	}

	public Date getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public tr.com.mkk.ksp.cash.orm.CorrBankAccount getCorrBankAccount() {
		return this.corrBankAccount;
	}

	public void setCorrBankAccount(tr.com.mkk.ksp.cash.orm.CorrBankAccount corrBankAccount) {
		this.corrBankAccount = corrBankAccount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrBankAccTrans))
			return false;
		CorrBankAccTrans castOther = (CorrBankAccTrans) other;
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
