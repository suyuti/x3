package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;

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
@Table(name = "TRADEPACKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class TradePackages implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[TRADEPACKAGES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String messageOid;

	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "MBR_ID_OID")
	private String mbrOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "CONTENT")
	private Clob content;

	@Column(name = "ORDER_COUNT")
	private BigDecimal orderCount;

	@Column(name = "ISPROCESSED")
	private String isProcessed;

	@Column(name = "ERROR_DESC")
	private String errorDesc;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public TradePackages(String messageOid, String settlementDate, String mbrOid, String isinMicOid, Clob content, BigDecimal orderCount,
	        String isProcessed, String errorDesc) {
		this.messageOid = messageOid;
		this.settlementDate = settlementDate;
		this.mbrOid = mbrOid;
		this.isinMicOid = isinMicOid;
		this.content = content;
		this.orderCount = orderCount;
		this.isProcessed = isProcessed;
		this.errorDesc = errorDesc;
	}

	/** default constructor */
	public TradePackages() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMessageOid() {
		return this.messageOid;
	}

	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getMbrOid() {
		return this.mbrOid;
	}

	public void setMbrOid(String mbrOid) {
		this.mbrOid = mbrOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public Clob getContent() {
		return this.content;
	}

	public void setContent(Clob content) {
		this.content = content;
	}

	public BigDecimal getOrderCount() {
		return this.orderCount;
	}

	public void setOrderCount(BigDecimal orderCount) {
		this.orderCount = orderCount;
	}

	public String getIsProcessed() {
		return this.isProcessed;
	}

	public void setIsProcessed(String isProcessed) {
		this.isProcessed = isProcessed;
	}

	public String getErrorDesc() {
		return this.errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	
	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof TradePackages))
			return false;
		TradePackages castOther = (TradePackages) other;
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
