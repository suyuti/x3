package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.Column;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MBR_PORTFOLIOS")
@Where(clause = "RECORD_STATUS='A'")
public class Portfolio implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [PORTFOLIO_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "PORTFOLIO_CODE")
	private String portfolioCode;

	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [PORTFOLIO_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "PORTFOLIO_DESC")
	private String portfolioDesc;

	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String memberCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Portfolio(String portfolioCode, String portfolioDesc, String memberCodeOid) {
		this.portfolioCode = portfolioCode;
		this.portfolioDesc = portfolioDesc;
		this.memberCodeOid = memberCodeOid;
	}

	/** default constructor */
	public Portfolio() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Portfolio))
			return false;
		Portfolio castOther = (Portfolio) other;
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
	 * @return Returns the memberCodeOid.
	 */
	public String getMemberCodeOid() {
		return memberCodeOid;
	}

	/**
	 * @param memberCodeOid The memberCodeOid to set.
	 */
	public void setMemberCodeOid(String memberCodeOid) {
		this.memberCodeOid = memberCodeOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the portfolioCode.
	 */
	public String getPortfolioCode() {
		return portfolioCode;
	}

	/**
	 * @param portfolioCode The portfolioCode to set.
	 */
	public void setPortfolioCode(String portfolioCode) {
		this.portfolioCode = portfolioCode;
	}

	/**
	 * @return Returns the portfolioDesc.
	 */
	public String getPortfolioDesc() {
		return portfolioDesc;
	}

	/**
	 * @param portfolioDesc The portfolioDesc to set.
	 */
	public void setPortfolioDesc(String portfolioDesc) {
		this.portfolioDesc = portfolioDesc;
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