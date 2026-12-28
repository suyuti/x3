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
@Table(name = "SEC_RU_INFO_DIVIDENT")
@Where(clause = "RECORD_STATUS='A'")
public class RuInfoDivident implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_RU_INFO_DIVIDENT] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@Column(name = "DIVIDENT_RATIO")
	private BigDecimal dividentRatio;

	@Column(name = "DIVIDENT_BRUT_RATIO")
	private BigDecimal dividentBrutRatio;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "COUPON_NO")
	private String couponNo;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "IS_ADVANCE")
	private Boolean isAdvance;

	/** full constructor */
	public RuInfoDivident(String ruRefOid, BigDecimal dividentRatio, BigDecimal dividentBrutRatio, String opStat, String swiftProcessRef,
	        String couponNo, String currCodeOid) {
		this.ruRefOid = ruRefOid;
		this.dividentRatio = dividentRatio;
		this.dividentBrutRatio = dividentBrutRatio;
		this.opStat = opStat;
		this.swiftProcessRef = swiftProcessRef;
		this.couponNo = couponNo;
		this.currCodeOid = currCodeOid;
	}

	/** default constructor */
	public RuInfoDivident() {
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

	public BigDecimal getDividentRatio() {
		return this.dividentRatio;
	}

	public void setDividentRatio(BigDecimal dividentRatio) {
		this.dividentRatio = dividentRatio;
	}

	public BigDecimal getDividentBrutRatio() {
		return this.dividentBrutRatio;
	}

	public void setDividentBrutRatio(BigDecimal dividentBrutRatio) {
		this.dividentBrutRatio = dividentBrutRatio;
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

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public Boolean getIsAdvance() {
		return isAdvance == null ? Boolean.FALSE : isAdvance;
	}

	public void setIsAdvance(Boolean isAdvance) {
		this.isAdvance = isAdvance;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RuInfoDivident))
			return false;
		RuInfoDivident castOther = (RuInfoDivident) other;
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
		if (columnName.equals("dividentRatio"))
			return this.dividentRatio != null ? String.valueOf(this.dividentRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("dividentBrutRatio"))
			return this.dividentBrutRatio != null ? String.valueOf(this.dividentBrutRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;
		if (columnName.equals("couponNo"))
			return this.couponNo;
		if (columnName.equals("currCodeOid"))
			return this.currCodeOid;
		if (columnName.equals("swiftProcessRef"))
			return this.swiftProcessRef;

		return "undefined columnName";

	}

}
