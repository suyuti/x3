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
@Table(name = "INCOME_SEG_DETAIL_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeSegDetailEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "LEVEL_INDEX")
	private BigDecimal levelIndex;

	@Column(name = "START_VALUE")
	private BigDecimal startValue;

	@Column(name = "END_VALUE")
	private BigDecimal endValue;

	@Column(name = "MIN_AMOUNT")
	private BigDecimal minValue;

	@Column(name = "MAX_AMOUNT")
	private BigDecimal maxAmount;

	@Column(name = "INC_AMOUNT")
	private BigDecimal incAmount;

	@Column(name = "INC_RATIO")
	private BigDecimal incRatio;

	@Column(name = "SEG_ADD_AMOUNT")
	private BigDecimal segAddAmount;

	@Column(name = "INC_SEG_OID")
	private String incomeSegOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeSegDetailEntry(BigDecimal levelIndex, BigDecimal startValue, BigDecimal endValue, BigDecimal minValue, BigDecimal maxAmount,
	        BigDecimal incAmount, BigDecimal incRatio, BigDecimal segAddAmount, String recordStatus, String incomeSegOid) {
		this.levelIndex = levelIndex;
		this.startValue = startValue;
		this.endValue = endValue;
		this.minValue = minValue;
		this.maxAmount = maxAmount;
		this.incAmount = incAmount;
		this.incRatio = incRatio;
		this.segAddAmount = segAddAmount;
		this.recordStatus = recordStatus;
		this.incomeSegOid = incomeSegOid;
	}

	/** default constructor */
	public IncomeSegDetailEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public BigDecimal getMinValue() {
		return this.minValue;
	}

	public void setMinValue(BigDecimal minValue) {
		this.minValue = minValue;
	}

	public BigDecimal getMaxAmount() {
		return this.maxAmount;
	}

	public void setMaxAmount(BigDecimal maxAmount) {
		this.maxAmount = maxAmount;
	}

	public BigDecimal getIncAmount() {
		return this.incAmount;
	}

	public void setIncAmount(BigDecimal incAmount) {
		this.incAmount = incAmount;
	}

	public BigDecimal getIncRatio() {
		return this.incRatio;
	}

	public void setIncRatio(BigDecimal incRatio) {
		this.incRatio = incRatio;
	}

	public BigDecimal getSegAddAmount() {
		return this.segAddAmount;
	}

	public void setSegAddAmount(BigDecimal segAddAmount) {
		this.segAddAmount = segAddAmount;
	}

	public String getIncomeSegOid() {
		return this.incomeSegOid;
	}

	public void setIncomeSegOid(String incomeSegOid) {
		this.incomeSegOid = incomeSegOid;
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
		if (!(other instanceof IncomeSegDetailEntry))
			return false;
		IncomeSegDetailEntry castOther = (IncomeSegDetailEntry) other;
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
