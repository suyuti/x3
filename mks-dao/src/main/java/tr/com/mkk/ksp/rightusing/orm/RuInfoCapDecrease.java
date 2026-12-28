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
@Table(name = "SEC_RU_CAP_DECREASE")
@Where(clause = "RECORD_STATUS='A'")
public class RuInfoCapDecrease implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_RU_CAP_DECREASE] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@Column(name = "CAP_DEC_AMOUNT")
	private BigDecimal capDecAmount;

	@Column(name = "CAP_DEC_RATIO")
	private BigDecimal capDecRatio;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public RuInfoCapDecrease(String ruRefOid, BigDecimal capDecAmount, BigDecimal capDecRatio, String opStat, String swiftProcessRef) {
		this.ruRefOid = ruRefOid;
		this.capDecAmount = capDecAmount;
		this.capDecRatio = capDecRatio;
		this.opStat = opStat;
		this.swiftProcessRef = swiftProcessRef;
	}

	/** default constructor */
	public RuInfoCapDecrease() {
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

	public BigDecimal getCapDecAmount() {
		return this.capDecAmount;
	}

	public void setCapDecAmount(BigDecimal capDecAmount) {
		this.capDecAmount = capDecAmount;
	}

	public BigDecimal getCapDecRatio() {
		return this.capDecRatio;
	}

	public void setCapDecRatio(BigDecimal capDecRatio) {
		this.capDecRatio = capDecRatio;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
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
		if (!(other instanceof RuInfoCapDecrease))
			return false;
		RuInfoCapDecrease castOther = (RuInfoCapDecrease) other;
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
		if (columnName.equals("capDecAmount"))
			return this.capDecAmount != null ? String.valueOf(this.capDecAmount.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("capDecRatio"))
			return this.capDecRatio != null ? String.valueOf(this.capDecRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("swiftProcessRef"))
			return this.swiftProcessRef;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;

		return "undefined columnName";

	}

}
