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
@Table(name = "FON_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class FonDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RDMP_PAY_DATE")
	private Date rdmpPayDate;

	@Column(name = "RDMP_PAY_RATE")
	private BigDecimal rdmpPayRate;

	@Column(name = "RDMP_RATE")
	private BigDecimal rdmpRate;

	@Column(name = "TEFAS_FLAG")
	private String tefasFlag;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_OID")
	private Isin isin;

	/** full constructor */
	public FonDesc(Date rdmpPayDate, BigDecimal rdmpPayRate, BigDecimal rdmpRate, String recordStatus, String tefasFlag,
	        tr.com.mkk.ksp.securities.orm.Isin isin) {
		this.rdmpPayDate = rdmpPayDate;
		this.rdmpPayRate = rdmpPayRate;
		this.rdmpRate = rdmpRate;
		this.recordStatus = recordStatus;
		this.tefasFlag = tefasFlag;
		this.isin = isin;
	}

	/** default constructor */
	public FonDesc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getRdmpPayDate() {
		return this.rdmpPayDate;
	}

	public void setRdmpPayDate(Date rdmpPayDate) {
		this.rdmpPayDate = rdmpPayDate;
	}

	public BigDecimal getRdmpPayRate() {
		return this.rdmpPayRate;
	}

	public void setRdmpPayRate(BigDecimal rdmpPayRate) {
		this.rdmpPayRate = rdmpPayRate;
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

	public String getTefasFlag() {
		return this.tefasFlag;
	}

	public void setTefasFlag(String tefasFlag) {
		this.tefasFlag = tefasFlag;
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
		if (!(other instanceof FonDesc))
			return false;
		FonDesc castOther = (FonDesc) other;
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
