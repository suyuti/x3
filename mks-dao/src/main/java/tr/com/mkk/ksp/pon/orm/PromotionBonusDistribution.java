package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "PROMOTION_BONUS_DISTS")
@Where(clause = "RECORD_STATUS='A'")
public class PromotionBonusDistribution implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BONUS_AMOUNT")
	private BigDecimal bonusAmount;

	@Column(name = "INST_OID")
	private String instOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROMO_RU_OWNER_OID")
	private PromotionRuOwner promoRuOwner;

	/** full constructor */
	public PromotionBonusDistribution(BigDecimal bonusAmount, String instOid, String recordStatus,
	        tr.com.mkk.ksp.pon.orm.PromotionRuOwner promoRuOwner) {
		this.bonusAmount = bonusAmount;
		this.instOid = instOid;
		this.recordStatus = recordStatus;
		this.promoRuOwner = promoRuOwner;
	}

	/** default constructor */
	public PromotionBonusDistribution() {
	}

	/** minimal constructor */
	public PromotionBonusDistribution(tr.com.mkk.ksp.pon.orm.PromotionRuOwner promoRuOwner) {
		this.promoRuOwner = promoRuOwner;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getBonusAmount() {
		return this.bonusAmount;
	}

	public void setBonusAmount(BigDecimal bonusAmount) {
		this.bonusAmount = bonusAmount;
	}

	public String getInstOid() {
		return this.instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.pon.orm.PromotionRuOwner getPromoRuOwner() {
		return this.promoRuOwner;
	}

	public void setPromoRuOwner(tr.com.mkk.ksp.pon.orm.PromotionRuOwner promoRuOwner) {
		this.promoRuOwner = promoRuOwner;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PromotionBonusDistribution))
			return false;
		PromotionBonusDistribution castOther = (PromotionBonusDistribution) other;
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
