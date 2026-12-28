package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "SECURITY_PRICE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class SecurityPriceLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SECURITY_PRICE_LOGS] tablosundaki [EXCH_PRICE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "EXCH_PRICE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String exchPriceDate;

	@Column(name = "WEIGHTED_AVG_PRICE")
	private BigDecimal weightedAvgPrice;

	@Column(name = "CLOSING_PRICE_S1")
	private BigDecimal closingPriceS1;

	@Column(name = "CLOSING_PRICE_S2")
	private BigDecimal closingPriceS2;

	@Column(name = "DAILY_AVG_PRICE")
	private BigDecimal dailyAvgPrice;

	@NotNull(message = "[SECURITY_PRICE_LOGS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "CURR_CODE_OID")
	private String currCode;

	@Column(name = "ORIGINAL_PRICE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String originalDate;

	@NotNull(message = "[SECURITY_PRICE_LOGS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SECURITY_PRICE_LOGS] tablosundaki [REC_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "REC_STAT")
	private String recStat;

	@NotNull(message = "[SECURITY_PRICE_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "PURPOSE")
	private String purpose;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecurityPriceLog(String exchPriceDate, String originalDate, BigDecimal weightedAvgPrice, BigDecimal closingPriceS1,
	        String isinMicOid, String currCode, BigDecimal closingPriceS2, String opStat,
	        String recStat, String msgIdOid, String purpose, BigDecimal dailyAvgPrice) {
		this.exchPriceDate = exchPriceDate;
		this.originalDate = originalDate;
		this.weightedAvgPrice = weightedAvgPrice;
		this.closingPriceS1 = closingPriceS1;
		this.isinMicOid = isinMicOid;
		this.currCode = currCode;
		this.closingPriceS2 = closingPriceS2;
		this.opStat = opStat;
		this.recStat = recStat;
		this.msgIdOid = msgIdOid;
		this.purpose = purpose;
		this.dailyAvgPrice = dailyAvgPrice;
	}

	/** default constructor */
	public SecurityPriceLog() {
	}

	/** minimal constructor */
	public SecurityPriceLog(String exchPriceDate, String isinMicOid) {
		this.exchPriceDate = exchPriceDate;
		this.isinMicOid = isinMicOid;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecStat() {
		return recStat;
	}

	public void setRecStat(String recStat) {
		this.recStat = recStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getExchPriceDate() {
		return this.exchPriceDate;
	}

	public void setExchPriceDate(String exchPriceDate) {
		this.exchPriceDate = exchPriceDate;
	}

	public String getOriginalDate() {
		return originalDate;
	}

	public void setOriginalDate(String originalDate) {
		this.originalDate = originalDate;
	}

	public BigDecimal getWeightedAvgPrice() {
		return this.weightedAvgPrice;
	}

	public void setWeightedAvgPrice(BigDecimal weightedAvgPrice) {
		this.weightedAvgPrice = weightedAvgPrice;
	}

	public BigDecimal getClosingPriceS1() {
		return this.closingPriceS1;
	}

	public void setClosingPriceS1(BigDecimal closingPriceS1) {
		this.closingPriceS1 = closingPriceS1;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getCurrCode() {
		return this.currCode;
	}

	public void setCurrCode(String currCode) {
		this.currCode = currCode;
	}

	public BigDecimal getClosingPriceS2() {
		return this.closingPriceS2;
	}

	public void setClosingPriceS2(BigDecimal closingPriceS2) {
		this.closingPriceS2 = closingPriceS2;
	}

	public BigDecimal getDailyAvgPrice() {
		return dailyAvgPrice;
	}

	public void setDailyAvgPrice(BigDecimal dailyAvgPrice) {
		this.dailyAvgPrice = dailyAvgPrice;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecurityPriceLog))
			return false;
		SecurityPriceLog castOther = (SecurityPriceLog) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
}
