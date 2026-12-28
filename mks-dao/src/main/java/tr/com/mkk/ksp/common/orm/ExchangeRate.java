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
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EXCHANGE_RATES")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeRate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EXCHANGE_RATES] tablosundaki [CURRENCY_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "CURRENCY_DATE")
	private Date currencyDate;

	@Column(name = "FOREX_BUYING")
	private BigDecimal forexBuying;

	@Column(name = "FOREX_SELLING")
	private BigDecimal forexSelling;

	@Column(name = "BANKNOTE_BUYING")
	private BigDecimal banknoteBuying;

	@Column(name = "BANKNOTE_SELLING")
	private BigDecimal banknoteSelling;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CURRENCY_CODE_OID")
	private Currency currency;

	/** full constructor */
	public ExchangeRate(Date currencyDate, BigDecimal forexBuying, BigDecimal forexSelling, BigDecimal banknoteBuying, BigDecimal banknoteSelling,
	        String recordStatus, tr.com.mkk.ksp.common.orm.Currency currency) {
		this.currencyDate = currencyDate;
		this.forexBuying = forexBuying;
		this.forexSelling = forexSelling;
		this.banknoteBuying = banknoteBuying;
		this.banknoteSelling = banknoteSelling;
		this.recordStatus = recordStatus;
		this.currency = currency;
	}

	/** default constructor */
	public ExchangeRate() {
	}

	/** minimal constructor */
	public ExchangeRate(Date currencyDate) {
		this.currencyDate = currencyDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getCurrencyDate() {
		return this.currencyDate;
	}

	public void setCurrencyDate(Date currencyDate) {
		this.currencyDate = currencyDate;
	}

	public BigDecimal getForexBuying() {
		return this.forexBuying;
	}

	public void setForexBuying(BigDecimal forexBuying) {
		this.forexBuying = forexBuying;
	}

	public BigDecimal getForexSelling() {
		return this.forexSelling;
	}

	public void setForexSelling(BigDecimal forexSelling) {
		this.forexSelling = forexSelling;
	}

	public BigDecimal getBanknoteBuying() {
		return this.banknoteBuying;
	}

	public void setBanknoteBuying(BigDecimal banknoteBuying) {
		this.banknoteBuying = banknoteBuying;
	}

	public BigDecimal getBanknoteSelling() {
		return this.banknoteSelling;
	}

	public void setBanknoteSelling(BigDecimal banknoteSelling) {
		this.banknoteSelling = banknoteSelling;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.orm.Currency getCurrency() {
		return this.currency;
	}

	public void setCurrency(tr.com.mkk.ksp.common.orm.Currency currency) {
		this.currency = currency;
	}

	public String getCurrencyObjid() {
		return this.currency.getObjid();
	}

	public void setCurrencyObjid(String currencyObjid) throws DaoException {
		Currency currency = (Currency) HibernateUtil.getSession().get(Currency.class, currencyObjid);
		this.currency = currency;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchangeRate))
			return false;
		ExchangeRate castOther = (ExchangeRate) other;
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
