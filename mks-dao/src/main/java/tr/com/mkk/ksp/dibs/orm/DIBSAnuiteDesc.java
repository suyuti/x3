package tr.com.mkk.ksp.dibs.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_ANUITE_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSAnuiteDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "DIBS_DESC_OID")
	private String dibsDescOid;

	@Column(name = "PAYMENT_DATE")
	private Date paymentDate;

	@Column(name = "PAYMENT_RATE")
	private BigDecimal paymentRate;

	@Column(name = "CURRENCY_RATE")
	private BigDecimal currencyRate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DIBSAnuiteDesc(String objid, String isinOid, String dibsDescOid,
	        Date paymentDate, BigDecimal paymentRate, BigDecimal currencyRate,
	        String recordStatus) {
		super();
		this.objid = objid;
		this.isinOid = isinOid;
		this.dibsDescOid = dibsDescOid;
		this.paymentDate = paymentDate;
		this.paymentRate = paymentRate;
		this.currencyRate = currencyRate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DIBSAnuiteDesc() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getDibsDescOid() {
		return dibsDescOid;
	}

	public void setDibsDescOid(String dibsDescOid) {
		this.dibsDescOid = dibsDescOid;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public BigDecimal getPaymentRate() {
		return paymentRate;
	}

	public void setPaymentRate(BigDecimal bigDecimal) {
		this.paymentRate = bigDecimal;
	}

	public BigDecimal getCurrencyRate() {
		return currencyRate;
	}

	public void setCurrencyRate(BigDecimal currencyRate) {
		this.currencyRate = currencyRate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
