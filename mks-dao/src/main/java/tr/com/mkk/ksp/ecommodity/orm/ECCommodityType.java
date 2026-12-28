package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.interfaces.SSCommonDao;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_COMMODITY_TYPES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ECCommodityTypeCache")
public class ECCommodityType implements Serializable, SSCommonDao {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_COMMODITY_TYPES] tablosundaki [COMM_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "COMM_CODE")
	@MksDisplayField(header = "Kod")
	private String commCode;

	@Column(name = "COMM_DESC")
	@MksDisplayField(header = "Açıklama")
	private String commDesc;

	@NotNull(message = "[EC_COMMODITY_TYPES] tablosundaki [COMM_UNIT] kolonu zorunlu bir alandır.")
	@Column(name = "COMM_UNIT")
	private String commUnit;

	@NotNull(message = "[EC_COMMODITY_TYPES] tablosundaki [COMM_OP_COEFFICIENT] kolonu zorunlu bir alandır.")
	@Column(name = "COMM_OP_COEFFICIENT")
	private BigDecimal commOpCoefficient;

	@NotNull(message = "[EC_COMMODITY_TYPES] tablosundaki [MINIMUM_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "MINIMUM_AMOUNT")
	private BigDecimal minimumAmount;

	@Column(name = "SEC_TYPE_CODE_OID")
	private String secTypeCode;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "STATUS")
	@MksDisplayField(header = "Durum")
	private String status;
	
	@Column(name = "ORIGIN")
	@MksDisplayField(header = "Menşei")
	private String origin;

	/** full constructor */
	public ECCommodityType(String commCode, String commDesc, String commUnit, BigDecimal commOpCoefficient, BigDecimal minimumAmount, String secTypeCode, String origin, String recordStatus) {
		this.commCode = commCode;
		this.commDesc = commDesc;
		this.commUnit = commUnit;
		this.commOpCoefficient = commOpCoefficient;
		this.minimumAmount = minimumAmount;
		this.secTypeCode = secTypeCode;
		this.recordStatus = recordStatus;
		this.origin = origin;
	}

	/** default constructor */
	public ECCommodityType() {
	}

	/** minimal constructor */
	public ECCommodityType(String commCode, String commUnit, BigDecimal commOpCoefficient, BigDecimal minimumAmount) {
		this.commCode = commCode;
		this.commUnit = commUnit;
		this.commOpCoefficient = commOpCoefficient;
		this.minimumAmount = minimumAmount;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCommCode() {
		return this.commCode;
	}

	public void setCommCode(String commCode) {
		this.commCode = commCode;
	}

	public String getCommDesc() {
		return this.commDesc;
	}

	public void setCommDesc(String commDesc) {
		this.commDesc = commDesc;
	}

	public String getCommUnit() {
		return this.commUnit;
	}

	public void setCommUnit(String commUnit) {
		this.commUnit = commUnit;
	}

	public BigDecimal getCommOpCoefficient() {
		return this.commOpCoefficient;
	}

	public void setCommOpCoefficient(BigDecimal commOpCoefficient) {
		this.commOpCoefficient = commOpCoefficient;
	}

	public BigDecimal getMinimumAmount() {
		return this.minimumAmount;
	}

	public void setMinimumAmount(BigDecimal minimumAmount) {
		this.minimumAmount = minimumAmount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public String getSecTypeCode() {
		return this.secTypeCode;
	}

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getOrigin() {
		return origin;
	}
	
	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public boolean isActive() {
		return StringUtils.equals(this.status, "A");
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECCommodityType))
			return false;
		ECCommodityType castOther = (ECCommodityType) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCustomSQL(List<String> paramList) {
		String customSQL = "select " + DAO_IDENTIFIER + " from " + getClass().getSimpleName() + " " + DAO_IDENTIFIER + " where 1=1";
		if (paramList.contains("secTypeCode"))
			customSQL += " and " + DAO_IDENTIFIER + ".secTypeCode " + " = :secTypeCode ";

		return customSQL;
	}
}