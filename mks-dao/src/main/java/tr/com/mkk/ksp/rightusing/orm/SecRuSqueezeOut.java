package tr.com.mkk.ksp.rightusing.orm;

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

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RU_SQUEEZE_OUT")
@Where(clause = "RECORD_STATUS='A'")
public class SecRuSqueezeOut implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@Column(name = "SQU_OUT_AMOUNT")
	private BigDecimal squOutAmount;

	@Column(name = "SQU_OUT_DECREASE_RATIO")
	private BigDecimal squOutDecreaseRatio;

	@Column(name = "SQU_OUT_NET_RATIO")
	private BigDecimal squOutNetRatio;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuRefOid() {
		return ruRefOid;
	}

	public void setRuRefOid(String ruRefOid) {
		this.ruRefOid = ruRefOid;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public BigDecimal getSquOutAmount() {
		return squOutAmount;
	}

	public void setSquOutAmount(BigDecimal squOutAmount) {
		this.squOutAmount = squOutAmount;
	}

	public BigDecimal getSquOutDecreaseRatio() {
		return squOutDecreaseRatio;
	}

	public void setSquOutDecreaseRatio(BigDecimal squOutDecreaseRatio) {
		this.squOutDecreaseRatio = squOutDecreaseRatio;
	}

	public BigDecimal getSquOutNetRatio() {
		return squOutNetRatio;
	}

	public void setSquOutNetRatio(BigDecimal squOutNetRatio) {
		this.squOutNetRatio = squOutNetRatio;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public SecRuSqueezeOut(String objid, String ruRefOid, BigDecimal squOutAmount, BigDecimal squOutDecreaseRatio, BigDecimal squOutNetRatio,
	        String opStat, String swiftProcessRef, String currCodeOid) {
		super();
		this.objid = objid;
		this.ruRefOid = ruRefOid;
		this.squOutAmount = squOutAmount;
		this.squOutDecreaseRatio = squOutDecreaseRatio;
		this.squOutNetRatio = squOutNetRatio;
		this.opStat = opStat;
		this.swiftProcessRef = swiftProcessRef;
		this.currCodeOid = currCodeOid;
	}

	public SecRuSqueezeOut() {

	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecRuSqueezeOut))
			return false;
		SecRuSqueezeOut castOther = (SecRuSqueezeOut) other;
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
		if (columnName.equals("squOutAmount"))
			return this.squOutAmount != null ? String.valueOf(this.squOutAmount.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("squOutDecreaseRatio"))
			return this.squOutDecreaseRatio != null ? String.valueOf(this.squOutDecreaseRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("squOutNetRatio"))
			return this.squOutNetRatio != null ? String.valueOf(this.squOutNetRatio.setScale(BigDecimal.ROUND_UNNECESSARY)) : "";
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("swiftProcessRef"))
			return this.swiftProcessRef;
		if (columnName.equals("currCodeOid"))
			return this.currCodeOid;

		return "undefined columnName";
	}

}
