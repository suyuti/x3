package tr.com.mkk.ksp.common.orm;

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
@Table(name = "EXCHANGE_RATE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeRateLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "OLD_CURRENCY_DATE")
	private Date oldCurrencyDate;

	@Column(name = "NEW_CURRENCY_DATE")
	private Date newCurrencyDate;

	@Column(name = "OLD_FOREX_BUYING")
	private BigDecimal oldForexBuying;

	@Column(name = "NEW_FOREX_BUYING")
	private BigDecimal newForexBuying;

	@Column(name = "OLD_FOREX_SELLING")
	private BigDecimal oldForexSelling;

	@Column(name = "NEW_FOREX_SELLING")
	private BigDecimal newForexSelling;

	@Column(name = "OLD_BANKNOTE_BUYING")
	private BigDecimal oldBanknoteBuying;

	@Column(name = "NEW_BANKNOTE_BUYING")
	private BigDecimal newBanknoteBuying;

	@Column(name = "OLD_BANKNOTE_SELLING")
	private BigDecimal oldBanknoteSelling;

	@Column(name = "NEW_BANKNOTE_SELLING")
	private BigDecimal newBanknoteSelling;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OLD_REC_STAT")
	private String oldRecStat;

	@Column(name = "NEW_REC_STAT")
	private String newRecStat;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EXCHANGE_RATE_OID")
	private ExchangeRate exchangeRate;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_CURRENCY_CODE_OID")
	private Currency oldCurrency;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_CURRENCY_CODE_OID")
	private Currency newCurrency;

	/** full constructor */
	public ExchangeRateLog(String msgIdOid, Date oldCurrencyDate, Date newCurrencyDate, BigDecimal oldForexBuying, BigDecimal newForexBuying,
	        BigDecimal oldForexSelling, BigDecimal newForexSelling, BigDecimal oldBanknoteBuying, BigDecimal newBanknoteBuying,
	        BigDecimal oldBanknoteSelling, BigDecimal newBanknoteSelling, String recordStatus, String oldRecStat, String newRecStat,
	        tr.com.mkk.ksp.common.orm.ExchangeRate exchangeRate, tr.com.mkk.ksp.common.orm.Currency oldCurrency,
	        tr.com.mkk.ksp.common.orm.Currency newCurrency) {
		this.msgIdOid = msgIdOid;
		this.oldCurrencyDate = oldCurrencyDate;
		this.newCurrencyDate = newCurrencyDate;
		this.oldForexBuying = oldForexBuying;
		this.newForexBuying = newForexBuying;
		this.oldForexSelling = oldForexSelling;
		this.newForexSelling = newForexSelling;
		this.oldBanknoteBuying = oldBanknoteBuying;
		this.newBanknoteBuying = newBanknoteBuying;
		this.oldBanknoteSelling = oldBanknoteSelling;
		this.newBanknoteSelling = newBanknoteSelling;
		this.recordStatus = recordStatus;
		this.oldRecStat = oldRecStat;
		this.newRecStat = newRecStat;
		this.exchangeRate = exchangeRate;
		this.oldCurrency = oldCurrency;
		this.newCurrency = newCurrency;
	}

	/** default constructor */
	public ExchangeRateLog() {
	}

	/** minimal constructor */
	public ExchangeRateLog(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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

	public Date getOldCurrencyDate() {
		return this.oldCurrencyDate;
	}

	public void setOldCurrencyDate(Date oldCurrencyDate) {
		this.oldCurrencyDate = oldCurrencyDate;
	}

	public Date getNewCurrencyDate() {
		return this.newCurrencyDate;
	}

	public void setNewCurrencyDate(Date newCurrencyDate) {
		this.newCurrencyDate = newCurrencyDate;
	}

	public BigDecimal getOldForexBuying() {
		return this.oldForexBuying;
	}

	public void setOldForexBuying(BigDecimal oldForexBuying) {
		this.oldForexBuying = oldForexBuying;
	}

	public BigDecimal getNewForexBuying() {
		return this.newForexBuying;
	}

	public void setNewForexBuying(BigDecimal newForexBuying) {
		this.newForexBuying = newForexBuying;
	}

	public BigDecimal getOldForexSelling() {
		return this.oldForexSelling;
	}

	public void setOldForexSelling(BigDecimal oldForexSelling) {
		this.oldForexSelling = oldForexSelling;
	}

	public BigDecimal getNewForexSelling() {
		return this.newForexSelling;
	}

	public void setNewForexSelling(BigDecimal newForexSelling) {
		this.newForexSelling = newForexSelling;
	}

	public BigDecimal getOldBanknoteBuying() {
		return this.oldBanknoteBuying;
	}

	public void setOldBanknoteBuying(BigDecimal oldBanknoteBuying) {
		this.oldBanknoteBuying = oldBanknoteBuying;
	}

	public BigDecimal getNewBanknoteBuying() {
		return this.newBanknoteBuying;
	}

	public void setNewBanknoteBuying(BigDecimal newBanknoteBuying) {
		this.newBanknoteBuying = newBanknoteBuying;
	}

	public BigDecimal getOldBanknoteSelling() {
		return this.oldBanknoteSelling;
	}

	public void setOldBanknoteSelling(BigDecimal oldBanknoteSelling) {
		this.oldBanknoteSelling = oldBanknoteSelling;
	}

	public BigDecimal getNewBanknoteSelling() {
		return this.newBanknoteSelling;
	}

	public void setNewBanknoteSelling(BigDecimal newBanknoteSelling) {
		this.newBanknoteSelling = newBanknoteSelling;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOldRecStat() {
		return this.oldRecStat;
	}

	public void setOldRecStat(String oldRecStat) {
		this.oldRecStat = oldRecStat;
	}

	public String getNewRecStat() {
		return this.newRecStat;
	}

	public void setNewRecStat(String newRecStat) {
		this.newRecStat = newRecStat;
	}

	public tr.com.mkk.ksp.common.orm.ExchangeRate getExchangeRate() {
		return this.exchangeRate;
	}

	public void setExchangeRate(tr.com.mkk.ksp.common.orm.ExchangeRate exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public tr.com.mkk.ksp.common.orm.Currency getOldCurrency() {
		return this.oldCurrency;
	}

	public void setOldCurrency(tr.com.mkk.ksp.common.orm.Currency oldCurrency) {
		this.oldCurrency = oldCurrency;
	}

	public tr.com.mkk.ksp.common.orm.Currency getNewCurrency() {
		return this.newCurrency;
	}

	public void setNewCurrency(tr.com.mkk.ksp.common.orm.Currency newCurrency) {
		this.newCurrency = newCurrency;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchangeRateLog))
			return false;
		ExchangeRateLog castOther = (ExchangeRateLog) other;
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
