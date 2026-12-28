package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "FON_COUPON_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class FonCouponDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INTR_PAY_DATE")
	private Date intrPayDate;

	@Column(name = "INTR_RATE")
	private BigDecimal intrRate;

	@Column(name = "RDMP_RATE")
	private BigDecimal rdmpRate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_OID")
	private Isin isin;

	/** full constructor */
	public FonCouponDesc(Date intrPayDate, BigDecimal intrRate, BigDecimal rdmpRate, String recordStatus,
	        tr.com.mkk.ksp.securities.orm.Isin isin) {
		this.intrPayDate = intrPayDate;
		this.intrRate = intrRate;
		this.rdmpRate = rdmpRate;
		this.recordStatus = recordStatus;
		this.isin = isin;
	}

	/** default constructor */
	public FonCouponDesc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getIntrPayDate() {
		return this.intrPayDate;
	}

	public void setIntrPayDate(Date intrPayDate) {
		this.intrPayDate = intrPayDate;
	}

	public BigDecimal getIntrRate() {
		return this.intrRate;
	}

	public void setIntrRate(BigDecimal intrRate) {
		this.intrRate = intrRate;
	}

	public BigDecimal getRdmpRate() {
		return this.rdmpRate;
	}

	public void setRdmpRate(BigDecimal rdmpRate) {
		this.rdmpRate = rdmpRate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.securities.orm.Isin getIsin() {
		return this.isin;
	}

	public void setIsin(tr.com.mkk.ksp.securities.orm.Isin isin) {
		this.isin = isin;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FonCouponDesc))
			return false;
		FonCouponDesc castOther = (FonCouponDesc) other;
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
