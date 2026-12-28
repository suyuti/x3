package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RU_INFO_WOP")
@Where(clause = "RECORD_STATUS='A'")
public class RuInfoWOPrice implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_RU_INFO_WOP] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@Column(name = "INC_AMOUNT")
	private BigDecimal incAmount;

	@Column(name = "RU_RATIO")
	private BigDecimal ruRatio;

	@Column(name = "RU_ISIN_MIC_OID")
	private String ruIsinMicOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "TEMETTU_RU_RATIO")
	private BigDecimal temettuRuRatio;

	@Column(name = "OTHER_RU_RATIO")
	private BigDecimal otherRuRatio;

	@Column(name = "COUPON_NO")
	private String couponNo;

	@Column(name = "WOPD_RETAINED_EARNINGS")
	private BigDecimal wopdRetainedEarnings;

	@Column(name = "WOPD_PROFIT_FOR_PERIOD")
	private BigDecimal wopdProfitForPeriod;

	@Column(name = "WOPD_INCREASED_COST_FUND")
	private BigDecimal wopdIncreasedCostFund;

	@Column(name = "WOPD_APPRECIATION_PROCEED")
	private BigDecimal wopdAppreciationProceed;

	@Column(name = "WOPD_REVALUATION_FUND")
	private BigDecimal wopdRevaluationFund;

	@Column(name = "WOPD_EMISSION_PREMIUM")
	private BigDecimal wopdEmissionPremium;

	@Column(name = "WOPD_PROFIT_OF_PS_RP_SOLD")
	private BigDecimal wopdProfitOfPsRpSold;

	@Column(name = "WOPD_OTHER")
	private BigDecimal wopdOther;

	@Column(name = "WOPD_INFLATION_EQUITY_ADJUST")
	private BigDecimal wopdInflationEquityAdjust;

	@Column(name = "WOPD_GROWTH_FUNDS")
	private BigDecimal wopdGrowthFunds;

	@Column(name = "WOPD_SPECIAL_FUNDS")
	private BigDecimal wopdSpecialFunds;

	@Column(name = "WOPD_OTHER_CAPITAL_RESERVES")
	private BigDecimal wopdOtherCapitalReserves;

	@Column(name = "WOPD_OTHER_PROFIT_RESERVES")
	private BigDecimal wopdOtherProfitReserves;

	@Column(name = "WORP_PROFIT_LAST_YEAR")
	private BigDecimal worpProfitLastYear;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	/** full constructor */
	public RuInfoWOPrice(String ruRefOid, BigDecimal incAmount, BigDecimal ruRatio, String ruIsinMicOid, String opStat, String swiftProcessRef,
	        BigDecimal temettuRuRatio, BigDecimal otherRuRatio, String couponNo, BigDecimal wopdProfitForPeriod, BigDecimal wopdIncreasedCostFund,
	        BigDecimal wopdAppreciationProceed, BigDecimal wopdRevaluationFund, BigDecimal wopdEmissionPremium, BigDecimal wopdProfitOfPsRpSold,
	        BigDecimal wopdOther, BigDecimal wopdInflationEquityAdjust, BigDecimal wopdGrowthFunds, BigDecimal wopdSpecialFunds,
	        BigDecimal wopdOtherCapitalReserves, BigDecimal wopdOtherProfitReserves) {
		this.ruRefOid = ruRefOid;
		this.incAmount = incAmount;
		this.ruRatio = ruRatio;
		this.ruIsinMicOid = ruIsinMicOid;
		this.opStat = opStat;
		this.swiftProcessRef = swiftProcessRef;
		this.temettuRuRatio = temettuRuRatio;
		this.otherRuRatio = otherRuRatio;
		this.couponNo = couponNo;
		this.wopdProfitForPeriod = wopdProfitForPeriod;
		this.wopdIncreasedCostFund = wopdIncreasedCostFund;
		this.wopdAppreciationProceed = wopdAppreciationProceed;
		this.wopdRevaluationFund = wopdRevaluationFund;
		this.wopdEmissionPremium = wopdEmissionPremium;
		this.wopdProfitOfPsRpSold = wopdProfitOfPsRpSold;
		this.wopdOther = wopdOther;
		this.wopdInflationEquityAdjust = wopdInflationEquityAdjust;
		this.wopdGrowthFunds = wopdGrowthFunds;
		this.wopdSpecialFunds = wopdSpecialFunds;
		this.wopdOtherCapitalReserves = wopdOtherCapitalReserves;
		this.wopdOtherProfitReserves = wopdOtherProfitReserves;
	}

	/**
	 * @return Returns the wopdAppreciationProceed.
	 */
	public BigDecimal getWopdAppreciationProceed() {
		return wopdAppreciationProceed;
	}

	/**
	 * @param wopdAppreciationProceed The wopdAppreciationProceed to set.
	 */
	public void setWopdAppreciationProceed(BigDecimal wopdAppreciationProceed) {
		this.wopdAppreciationProceed = wopdAppreciationProceed;
	}

	/**
	 * @return Returns the wopdEmissionPremium.
	 */
	public BigDecimal getWopdEmissionPremium() {
		return wopdEmissionPremium;
	}

	/**
	 * @param wopdEmissionPremium The wopdEmissionPremium to set.
	 */
	public void setWopdEmissionPremium(BigDecimal wopdEmissionPremium) {
		this.wopdEmissionPremium = wopdEmissionPremium;
	}

	/**
	 * @return Returns the wopdIncreasedCostFund.
	 */
	public BigDecimal getWopdIncreasedCostFund() {
		return wopdIncreasedCostFund;
	}

	/**
	 * @param wopdIncreasedCostFund The wopdIncreasedCostFund to set.
	 */
	public void setWopdIncreasedCostFund(BigDecimal wopdIncreasedCostFund) {
		this.wopdIncreasedCostFund = wopdIncreasedCostFund;
	}

	/**
	 * @return Returns the wopdOther.
	 */
	public BigDecimal getWopdOther() {
		return wopdOther;
	}

	/**
	 * @param wopdOther The wopdOther to set.
	 */
	public void setWopdOther(BigDecimal wopdOther) {
		this.wopdOther = wopdOther;
	}

	/**
	 * @return Returns the wopdProfitForPeriod.
	 */
	public BigDecimal getWopdProfitForPeriod() {
		return wopdProfitForPeriod;
	}

	/**
	 * @param wopdProfitForPeriod The wopdProfitForPeriod to set.
	 */
	public void setWopdProfitForPeriod(BigDecimal wopdProfitForPeriod) {
		this.wopdProfitForPeriod = wopdProfitForPeriod;
	}

	/**
	 * @return Returns the wopdProfitOfPsRpSold.
	 */
	public BigDecimal getWopdProfitOfPsRpSold() {
		return wopdProfitOfPsRpSold;
	}

	/**
	 * @param wopdProfitOfPsRpSold The wopdProfitOfPsRpSold to set.
	 */
	public void setWopdProfitOfPsRpSold(BigDecimal wopdProfitOfPsRpSold) {
		this.wopdProfitOfPsRpSold = wopdProfitOfPsRpSold;
	}

	/**
	 * @return Returns the wopdRetainedEarnings.
	 */
	public BigDecimal getWopdRetainedEarnings() {
		return wopdRetainedEarnings;
	}

	/**
	 * @param wopdRetainedEarnings The wopdRetainedEarnings to set.
	 */
	public void setWopdRetainedEarnings(BigDecimal wopdRetainedEarnings) {
		this.wopdRetainedEarnings = wopdRetainedEarnings;
	}

	/**
	 * @return Returns the wopdRevaluationFund.
	 */
	public BigDecimal getWopdRevaluationFund() {
		return wopdRevaluationFund;
	}

	/**
	 * @param wopdRevaluationFund The wopdRevaluationFund to set.
	 */
	public void setWopdRevaluationFund(BigDecimal wopdRevaluationFund) {
		this.wopdRevaluationFund = wopdRevaluationFund;
	}

	/** default constructor */
	public RuInfoWOPrice() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuRefOid() {
		return this.ruRefOid;
	}

	public void setRuRefOid(String ruRefOid) {
		this.ruRefOid = ruRefOid;
	}

	public BigDecimal getIncAmount() {
		return this.incAmount;
	}

	public void setIncAmount(BigDecimal incAmount) {
		this.incAmount = incAmount;
	}

	public BigDecimal getRuRatio() {
		return this.ruRatio;
	}

	public void setRuRatio(BigDecimal ruRatio) {
		this.ruRatio = ruRatio;
	}

	public String getRuIsinMicOid() {
		return this.ruIsinMicOid;
	}

	public void setRuIsinMicOid(String ruIsinMicOid) {
		this.ruIsinMicOid = ruIsinMicOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getTemettuRuRatio() {
		return this.temettuRuRatio;
	}

	public void setTemettuRuRatio(BigDecimal temettuRuRatio) {
		this.temettuRuRatio = temettuRuRatio;
	}

	public BigDecimal getOtherRuRatio() {
		return this.otherRuRatio;
	}

	public void setOtherRuRatio(BigDecimal otherRuRatio) {
		this.otherRuRatio = otherRuRatio;
	}

	public String getCouponNo() {
		return this.couponNo;
	}

	public void setCouponNo(String couponNo) {
		this.couponNo = couponNo;
	}

	public BigDecimal getWopdInflationEquityAdjust() {
		return wopdInflationEquityAdjust;
	}

	public void setWopdInflationEquityAdjust(BigDecimal wopdInflationEquityAdjust) {
		this.wopdInflationEquityAdjust = wopdInflationEquityAdjust;
	}

	public BigDecimal getWopdGrowthFunds() {
		return wopdGrowthFunds;
	}

	public void setWopdGrowthFunds(BigDecimal wopdGrowthFunds) {
		this.wopdGrowthFunds = wopdGrowthFunds;
	}

	public BigDecimal getWopdSpecialFunds() {
		return wopdSpecialFunds;
	}

	public void setWopdSpecialFunds(BigDecimal wopdSpecialFunds) {
		this.wopdSpecialFunds = wopdSpecialFunds;
	}

	public BigDecimal getWopdOtherCapitalReserves() {
		return wopdOtherCapitalReserves;
	}

	public void setWopdOtherCapitalReserves(BigDecimal wopdOtherCapitalReserves) {
		this.wopdOtherCapitalReserves = wopdOtherCapitalReserves;
	}

	public BigDecimal getWopdOtherProfitReserves() {
		return wopdOtherProfitReserves;
	}

	public void setWopdOtherProfitReserves(BigDecimal wopdOtherProfitReserves) {
		this.wopdOtherProfitReserves = wopdOtherProfitReserves;
	}

	public void setWorpProfitLastYear(BigDecimal worpProfitLastYear) {
		this.worpProfitLastYear = worpProfitLastYear;
	}

	public BigDecimal getWorpProfitLastYear() {
		return worpProfitLastYear;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RuInfoWOPrice))
			return false;
		RuInfoWOPrice castOther = (RuInfoWOPrice) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}

	public String getByColumnName(String columnName) {

		if (columnName.equals("objid"))
			return this.objid;
		if (columnName.equals("ruRefOid"))
			return this.ruRefOid;
		if (columnName.equals("incAmount"))
			return this.incAmount != null ? String.valueOf(this.incAmount.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("ruRatio"))
			return this.ruRatio != null ? String.valueOf(this.ruRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("ruIsinMicOid"))
			return this.ruIsinMicOid;
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;

		if (columnName.equals("couponNo"))
			return this.couponNo;

		if (columnName.equals("temettuRuRatio"))
			return this.temettuRuRatio != null ? String.valueOf(this.temettuRuRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("otherRuRatio"))
			return this.otherRuRatio != null ? String.valueOf(this.otherRuRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";

		if (columnName.equals("wopdRetainedEarnings"))
			return this.wopdRetainedEarnings != null ? String.valueOf(this.wopdRetainedEarnings.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdProfitForPeriod"))
			return this.wopdProfitForPeriod != null ? String.valueOf(this.wopdProfitForPeriod.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdIncreasedCostFund"))
			return this.wopdIncreasedCostFund != null ? String.valueOf(this.wopdIncreasedCostFund.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdAppreciationProceed"))
			return this.wopdAppreciationProceed != null ? String.valueOf(this.wopdAppreciationProceed.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdRevaluationFund"))
			return this.wopdRevaluationFund != null ? String.valueOf(this.wopdRevaluationFund.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdEmissionPremium"))
			return this.wopdEmissionPremium != null ? String.valueOf(this.wopdEmissionPremium.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdProfitOfPsRpSold"))
			return this.wopdProfitOfPsRpSold != null ? String.valueOf(this.wopdProfitOfPsRpSold.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdOther"))
			return this.wopdOther != null ? String.valueOf(this.wopdOther.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdInflationEquityAdjust"))
			return this.wopdInflationEquityAdjust != null ? String.valueOf(this.wopdInflationEquityAdjust.setScale(BigDecimal.ROUND_UNNECESSARY))
			        : "";
		if (columnName.equals("wopdGrowthFunds"))
			return this.wopdGrowthFunds != null ? String.valueOf(this.wopdGrowthFunds.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdSpecialFunds"))
			return this.wopdSpecialFunds != null ? String.valueOf(this.wopdSpecialFunds.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdOtherCapitalReserves"))
			return this.wopdOtherCapitalReserves != null ? String.valueOf(this.wopdOtherCapitalReserves.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("wopdOtherProfitReserves"))
			return this.wopdOtherProfitReserves != null ? String.valueOf(this.wopdOtherProfitReserves.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("swiftProcessRef"))
			return this.swiftProcessRef;

		return "undefined columnName";

	}

}
