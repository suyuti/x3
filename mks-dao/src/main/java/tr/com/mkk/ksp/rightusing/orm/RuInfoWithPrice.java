package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RU_INFO_WP")
@Where(clause = "RECORD_STATUS='A'")
public class RuInfoWithPrice implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_RU_INFO_WP] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@Column(name = "INC_AMOUNT")
	private BigDecimal incAmount;

	@Column(name = "RU_RATIO")
	private BigDecimal ruRatio;

	@Column(name = "RU_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String ruLastDate;

	@Column(name = "RU_PRICE")
	private BigDecimal ruPrice;

	@Column(name = "RU_RUCHAN_ISIN_MIC_OID")
	private String ruRuchanIsinMicOid;

	@Column(name = "RU_ISIN_MIC_OID")
	private String ruIsinMicOid;

	@Column(name = "BANK_CODE_OID")
	private String bankCodeOid;

	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchOid;

	@Column(name = "BANK_ACCOUNT_NO")
	private String bankAccNo;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "COUPON_NO")
	private String couponNo;

	@Column(name = "RU_END_TIME")
	private String ruLastTime;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	/** full constructor */
	public RuInfoWithPrice(String ruRefOid, BigDecimal incAmount, BigDecimal ruRatio, String ruLastDate, BigDecimal ruPrice,
	        String ruRuchanIsinMicOid, String ruIsinMicOid, String bankCodeOid, String bankBranchOid, String bankAccNo, String opStat,
	        String swiftProcessRef, String couponNo, String ruLastTime) {
		this.ruRefOid = ruRefOid;
		this.incAmount = incAmount;
		this.ruRatio = ruRatio;
		this.ruLastDate = ruLastDate;
		this.ruPrice = ruPrice;
		this.ruRuchanIsinMicOid = ruRuchanIsinMicOid;
		this.ruIsinMicOid = ruIsinMicOid;
		this.bankCodeOid = bankCodeOid;
		this.bankBranchOid = bankBranchOid;
		this.bankAccNo = bankAccNo;
		this.opStat = opStat;
		this.swiftProcessRef = swiftProcessRef;
		this.couponNo = couponNo;
		this.ruLastTime = ruLastTime;
	}

	/** default constructor */
	public RuInfoWithPrice() {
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

	public String getRuLastDate() {
		return this.ruLastDate;
	}

	public void setRuLastDate(String ruLastDate) {
		this.ruLastDate = ruLastDate;
	}

	public BigDecimal getRuPrice() {
		return this.ruPrice;
	}

	public void setRuPrice(BigDecimal ruPrice) {
		this.ruPrice = ruPrice;
	}

	public String getRuRuchanIsinMicOid() {
		return this.ruRuchanIsinMicOid;
	}

	public void setRuRuchanIsinMicOid(String ruRuchanIsinMicOid) {
		this.ruRuchanIsinMicOid = ruRuchanIsinMicOid;
	}

	public String getRuIsinMicOid() {
		return this.ruIsinMicOid;
	}

	public void setRuIsinMicOid(String ruIsinMicOid) {
		this.ruIsinMicOid = ruIsinMicOid;
	}

	public String getBankCodeOid() {
		return this.bankCodeOid;
	}

	public void setBankCodeOid(String bankCodeOid) {
		this.bankCodeOid = bankCodeOid;
	}

	public String getBankBranchOid() {
		return this.bankBranchOid;
	}

	public void setBankBranchOid(String bankBranchOid) {
		this.bankBranchOid = bankBranchOid;
	}

	public String getBankAccNo() {
		return this.bankAccNo;
	}

	public void setBankAccNo(String bankAccNo) {
		this.bankAccNo = bankAccNo;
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

	public String getCouponNo() {
		return this.couponNo;
	}

	public void setCouponNo(String couponNo) {
		this.couponNo = couponNo;
	}

	public String getRuLastTime() {
		return this.ruLastTime;
	}

	public void setRuLastTime(String ruLastTime) {
		this.ruLastTime = ruLastTime;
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
		if (!(other instanceof RuInfoWithPrice))
			return false;
		RuInfoWithPrice castOther = (RuInfoWithPrice) other;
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
		if (columnName.equals("ruLastDate"))
			return this.ruLastDate;
		if (columnName.equals("ruPrice"))
			return this.ruPrice != null ? String.valueOf(this.ruPrice.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("ruRuchanIsinMicOid"))
			return this.ruRuchanIsinMicOid;
		if (columnName.equals("ruIsinMicOid"))
			return this.ruIsinMicOid;
		if (columnName.equals("bankCodeOid"))
			return this.bankCodeOid;
		if (columnName.equals("bankBranchOid"))
			return this.bankBranchOid;
		if (columnName.equals("bankAccNo"))
			return this.bankAccNo;
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;
		if (columnName.equals("couponNo"))
			return this.couponNo;
		if (columnName.equals("ruLastTime"))
			return this.ruLastTime;
		if (columnName.equals("swiftProcessRef"))
			return this.swiftProcessRef;

		return "undefined columnName";

	}

}
