package tr.com.mkk.ksp.income.orm;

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
@Table(name = "INCOME_SEG_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeSegDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INC_SEG_OID")
	private String incomeSegOid;

	@Column(name = "LEVEL_INDEX")
	private BigDecimal levelIndex;

	@Column(name = "START_VALUE")
	private BigDecimal startValue;

	@Column(name = "END_VALUE")
	private BigDecimal endValue;

	@Column(name = "MIN_AMOUNT")
	private BigDecimal minAmount;

	@Column(name = "MAX_AMOUNT")
	private BigDecimal maxAmount;

	@Column(name = "INC_AMOUNT")
	private BigDecimal incomeAmount;

	@Column(name = "INC_RATIO")
	private BigDecimal incomeRatio;

	@Column(name = "SEG_ADD_AMOUNT")
	private BigDecimal segAddAmount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeSegDetail(String incomeSegOid, BigDecimal levelIndex, BigDecimal startValue, BigDecimal endValue, BigDecimal minAmount,
	        BigDecimal maxAmount, BigDecimal incomeAmount, BigDecimal incomeRatio, BigDecimal segAddAmount, String recordStatus) {
		this.incomeSegOid = incomeSegOid;
		this.levelIndex = levelIndex;
		this.startValue = startValue;
		this.endValue = endValue;
		this.minAmount = minAmount;
		this.maxAmount = maxAmount;
		this.incomeAmount = incomeAmount;
		this.incomeRatio = incomeRatio;
		this.segAddAmount = segAddAmount;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeSegDetail() {
	}

	/** minimal constructor */
	public IncomeSegDetail(String incomeSegOid) {
		this.incomeSegOid = incomeSegOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncomeSegOid() {
		return this.incomeSegOid;
	}

	public void setIncomeSegOid(String incomeSegOid) {
		this.incomeSegOid = incomeSegOid;
	}

	public BigDecimal getLevelIndex() {
		return this.levelIndex;
	}

	public void setLevelIndex(BigDecimal levelIndex) {
		this.levelIndex = levelIndex;
	}

	public BigDecimal getStartValue() {
		return this.startValue;
	}

	public void setStartValue(BigDecimal startValue) {
		this.startValue = startValue;
	}

	public BigDecimal getEndValue() {
		return this.endValue;
	}

	public void setEndValue(BigDecimal endValue) {
		this.endValue = endValue;
	}

	public BigDecimal getMinAmount() {
		return this.minAmount;
	}

	public void setMinAmount(BigDecimal minAmount) {
		this.minAmount = minAmount;
	}

	public BigDecimal getMaxAmount() {
		return this.maxAmount;
	}

	public void setMaxAmount(BigDecimal maxAmount) {
		this.maxAmount = maxAmount;
	}

	public BigDecimal getIncomeAmount() {
		return this.incomeAmount;
	}

	public void setIncomeAmount(BigDecimal incomeAmount) {
		this.incomeAmount = incomeAmount;
	}

	public BigDecimal getIncomeRatio() {
		return this.incomeRatio;
	}

	public void setIncomeRatio(BigDecimal incomeRatio) {
		this.incomeRatio = incomeRatio;
	}

	public BigDecimal getSegAddAmount() {
		return this.segAddAmount;
	}

	public void setSegAddAmount(BigDecimal segAddAmount) {
		this.segAddAmount = segAddAmount;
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
		if (!(other instanceof IncomeSegDetail))
			return false;
		IncomeSegDetail castOther = (IncomeSegDetail) other;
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
