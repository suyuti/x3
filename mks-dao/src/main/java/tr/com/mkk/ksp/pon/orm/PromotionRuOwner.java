package tr.com.mkk.ksp.pon.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "PROMOTION_RU_OWNERS")
@Where(clause = "RECORD_STATUS='A'")
public class PromotionRuOwner implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REGISTRY_NO_OID")
	private String registryOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "REMAINDER")
	private BigDecimal remainder;

	@Column(name = "BONUS_FLAG")
	private String bonusFlag;

	@NotNull(message = "[PROMOTION_RU_OWNERS] tablosundaki [REQUEST_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_FLAG")
	private String requestFlag;

	@NotNull(message = "[PROMOTION_RU_OWNERS] tablosundaki [PROMOTION_REFERENCE] kolonu zorunlu bir alandır.")
	@Column(name = "PROMOTION_REFERENCE")
	private String promotionReference;

	@Column(name = "BNS_RCV_MBR_ID_OID")
	private String bonusMbrIdOid;

	@Column(name = "BNS_RCV_CSD_ACC_OID")
	private String bonusCsdAccIdOid;

	@Column(name = "PROMOTION_INV_TYPE")
	private String promotionInvType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PromotionRuOwner(String registryOid, String isinMicOid, BigDecimal amount, BigDecimal remainder, String bonusFlag, String requestFlag,
	        String promotionReference, String bonusMbrIdOid, String bonusCsdAccIdOid, String promotionInvType, String recordStatus) {
		this.registryOid = registryOid;
		this.isinMicOid = isinMicOid;
		this.amount = amount;
		this.remainder = remainder;
		this.bonusFlag = bonusFlag;
		this.requestFlag = requestFlag;
		this.promotionReference = promotionReference;
		this.bonusMbrIdOid = bonusMbrIdOid;
		this.bonusCsdAccIdOid = bonusCsdAccIdOid;
		this.promotionInvType = promotionInvType;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public PromotionRuOwner() {
	}

	/** minimal constructor */
	public PromotionRuOwner(String requestFlag, String promotionReference) {
		this.requestFlag = requestFlag;
		this.promotionReference = promotionReference;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryOid() {
		return this.registryOid;
	}

	public void setRegistryOid(String registryOid) {
		this.registryOid = registryOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getRemainder() {
		return this.remainder;
	}

	public void setRemainder(BigDecimal remainder) {
		this.remainder = remainder;
	}

	public String getBonusFlag() {
		return this.bonusFlag;
	}

	public void setBonusFlag(String bonusFlag) {
		this.bonusFlag = bonusFlag;
	}

	public String getRequestFlag() {
		return this.requestFlag;
	}

	public void setRequestFlag(String requestFlag) {
		this.requestFlag = requestFlag;
	}

	public String getPromotionReference() {
		return this.promotionReference;
	}

	public void setPromotionReference(String promotionReference) {
		this.promotionReference = promotionReference;
	}

	public String getBonusMbrIdOid() {
		return this.bonusMbrIdOid;
	}

	public void setBonusMbrIdOid(String bonusMbrIdOid) {
		this.bonusMbrIdOid = bonusMbrIdOid;
	}

	public String getBonusCsdAccIdOid() {
		return this.bonusCsdAccIdOid;
	}

	public void setBonusCsdAccIdOid(String bonusCsdAccIdOid) {
		this.bonusCsdAccIdOid = bonusCsdAccIdOid;
	}

	public String getPromotionInvType() {
		return this.promotionInvType;
	}

	public void setPromotionInvType(String promotionInvType) {
		this.promotionInvType = promotionInvType;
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
		if (!(other instanceof PromotionRuOwner))
			return false;
		PromotionRuOwner castOther = (PromotionRuOwner) other;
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
