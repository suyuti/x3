package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "CROSS_LISTING_ISINS")
@Where(clause = "RECORD_STATUS='A'")
public class CrossListingIsin implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "NOMINAL_VALUE")
	private BigDecimal nominalValue;

	@Column(name = "DIGIT")
	private BigDecimal digit;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public CrossListingIsin(String isinMicOid, BigDecimal nominalValue, BigDecimal digit, String recordStatus, String currCodeOid) {
		this.isinMicOid = isinMicOid;
		this.nominalValue = nominalValue;
		this.digit = digit;
		this.recordStatus = recordStatus;
		this.currCodeOid = currCodeOid;
	}

	/** default constructor */
	public CrossListingIsin() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getisinMicOid() {
		return this.isinMicOid;
	}

	public void setisinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getNominalValue() {
		return this.nominalValue;
	}

	public void setNominalValue(BigDecimal nominalValue) {
		this.nominalValue = nominalValue;
	}

	public BigDecimal getDigit() {
		return this.digit;
	}

	public void setDigit(BigDecimal digit) {
		this.digit = digit;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CrossListingIsin))
			return false;
		CrossListingIsin castOther = (CrossListingIsin) other;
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
