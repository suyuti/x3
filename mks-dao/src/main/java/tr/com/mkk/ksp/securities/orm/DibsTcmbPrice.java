package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "DIBS_TCMB_PRICES")
@Where(clause = "RECORD_STATUS='A'")
public class DibsTcmbPrice implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PRICE_DATE")
	private Date priceDate;

	@Column(name = "PRICE")
	private BigDecimal price;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DibsTcmbPrice(Date priceDate, BigDecimal price, String isinMicOid, String recordStatus) {
		this.priceDate = priceDate;
		this.price = price;
		this.isinMicOid = isinMicOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DibsTcmbPrice() {
	}

	/** minimal constructor */
	public DibsTcmbPrice(Date priceDate, String isinMicOid) {
		this.priceDate = priceDate;
		this.isinMicOid = isinMicOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getPriceDate() {
		return this.priceDate;
	}

	public void setPriceDate(Date priceDate) {
		this.priceDate = priceDate;
	}

	public BigDecimal getPrice() {
		return this.price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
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
		if (!(other instanceof DibsTcmbPrice))
			return false;
		DibsTcmbPrice castOther = (DibsTcmbPrice) other;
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
