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
@Table(name = "DISTRESS_SECURITY_PRICES")
@Where(clause = "RECORD_STATUS='A'")
public class DistressSecurityPrice implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DISTRESS_SECURITY_PRICES] tablosundaki [EXCH_PRICE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "EXCH_PRICE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String exchPriceDate;

	@Column(name = "DISTRESS_PRICE")
	private BigDecimal distressPrice;

	@NotNull(message = "[DISTRESS_SECURITY_PRICES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[DISTRESS_SECURITY_PRICES] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currCode;

	@Column(name = "ORIGINAL_PRICE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String originalDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DistressSecurityPrice(String exchPriceDate, String originalDate, String isinMicOid, String currCode, BigDecimal distressPrice,
	        String msgIdOid) {
		this.exchPriceDate = exchPriceDate;
		this.originalDate = originalDate;
		this.isinMicOid = isinMicOid;
		this.currCode = currCode;
		this.distressPrice = distressPrice;
		this.msgIdOid = msgIdOid;
	}

	/** default constructor */
	public DistressSecurityPrice() {
	}

	/** minimal constructor */
	public DistressSecurityPrice(String exchPriceDate, String isinMicOid) {
		this.exchPriceDate = exchPriceDate;
		this.isinMicOid = isinMicOid;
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

	public BigDecimal getDistressPrice() {
		return distressPrice;
	}

	public void setDistressPrice(BigDecimal distressPrice) {
		this.distressPrice = distressPrice;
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

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressSecurityPrice))
			return false;
		DistressSecurityPrice castOther = (DistressSecurityPrice) other;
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
