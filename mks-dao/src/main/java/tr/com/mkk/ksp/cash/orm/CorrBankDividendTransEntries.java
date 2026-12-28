package tr.com.mkk.ksp.cash.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CORRBNK_DIVIDEND_TRANS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankDividendTransEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CORRBNK_DIVIDEND_TRANS_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "CORRBANK_ACC_TRANS_OID")
	private String corrbankAccTransOid;

	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrIdOid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "DIPS_PAYMENT_ISIN_OID")
	private String dipsPaymentIsinOid;

	@Column(name = "RU_INFOS_OID")
	private String ruOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[CORRBNK_DIVIDEND_TRANS_ENTRIES] tablosundaki [PROCESS_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_TYPE")
	private String processType;

	@NotNull(message = "[CORRBNK_DIVIDEND_TRANS_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[CORRBNK_DIVIDEND_TRANS_ENTRIES] tablosundaki [AP_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "AP_FLAG")
	private String apFlag;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "PROCESS_TIME")
	private String processTime;

	public CorrBankDividendTransEntries() {
		super();
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CorrBankDividendTransEntries))
			return false;
		CorrBankDividendTransEntries castOther = (CorrBankDividendTransEntries) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getCorrbankAccTransOid() {
		return corrbankAccTransOid;
	}

	public void setCorrbankAccTransOid(String corrbankAccTransOid) {
		this.corrbankAccTransOid = corrbankAccTransOid;
	}

	public String getDipsPaymentIsinOid() {
		return dipsPaymentIsinOid;
	}

	public void setDipsPaymentIsinOid(String dipsPaymentIsinOid) {
		this.dipsPaymentIsinOid = dipsPaymentIsinOid;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getIssuerMbrIdOid() {
		return issuerMbrIdOid;
	}

	public void setIssuerMbrIdOid(String issuerMbrIdOid) {
		this.issuerMbrIdOid = issuerMbrIdOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getRuOid() {
		return ruOid;
	}

	public void setRuOid(String ruOid) {
		this.ruOid = ruOid;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getProcessTime() {
		return processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
	}

}
