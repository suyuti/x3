package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksCacheableColumn;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ISIN_TRANSACTION_FACTORS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "IsinTransactionFactorCache")
public class IsinTransactionFactor implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_MIC_OID")
	@MksDisplayField(header = "isinMicOid")
	@MksIndexedField
	@MksCacheableColumn
	private String isinMicOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[ISIN_TRANSACTION_FACTORS] tablosundaki [TRANSACTION_FACTOR] kolonu zorunlu bir alandır.")
	@Column(name = "TRANSACTION_FACTOR")
	@MksDisplayField(header = "transactionFactor")
	@MksCacheableColumn
	private BigDecimal transactionFactor;

	@Column(name = "PRICE_FACTOR")
	@MksDisplayField(header = "priceFactor")
	@MksCacheableColumn
	private BigDecimal priceFactor;

	public IsinTransactionFactor() {
	}

	public IsinTransactionFactor(String isinMicOid, BigDecimal transactionFactor, BigDecimal priceFactor) {
		super();
		this.isinMicOid = isinMicOid;
		this.transactionFactor = transactionFactor;
		this.priceFactor = priceFactor;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getTransactionFactor() {
		return transactionFactor;
	}

	public void setTransactionFactor(BigDecimal transactionFactor) {
		this.transactionFactor = transactionFactor;
	}

	public BigDecimal getPriceFactor() {
		return priceFactor;
	}

	public void setPriceFactor(BigDecimal priceFactor) {
		this.priceFactor = priceFactor;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
