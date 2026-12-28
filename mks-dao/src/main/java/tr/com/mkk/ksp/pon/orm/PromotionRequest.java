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
import javax.validation.constraints.NotNull;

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
@Table(name = "PROMOTION_REQUESTS")
@Where(clause = "RECORD_STATUS='A'")
public class PromotionRequest implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REQ_MBR_ID_OID")
	private String reqMbrIdOid;

	@Column(name = "REQ_CSD_ACC_ID_OID")
	private String reqCsdAccIdOid;

	@Column(name = "REQUEST_AMOUNT")
	private BigDecimal requestAmount;

	@NotNull(message = "[PROMOTION_REQUESTS] tablosundaki [PROMOTION_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PROMOTION_TYPE")
	private String promotionType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVAL_MSG_ID_OID")
	private String approvalMsgIdOid;

	@NotNull(message = "[PROMOTION_REQUESTS] tablosundaki [REQUEST_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_TYPE")
	private String requestType;

	@NotNull(message = "[PROMOTION_REQUESTS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "REL_PROMO_REQ_OID")
	private String relatedPromoReqOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROMO_RU_OWNER_OID")
	private PromotionRuOwner promoRuOwner;

	/** full constructor */
	public PromotionRequest(String reqMbrIdOid, String reqCsdAccIdOid, BigDecimal requestAmount, String promotionType, String entryMsgIdOid,
	        String approvalMsgIdOid, String requestType, String opStat, String relatedPromoReqOid, String recordStatus,
	        tr.com.mkk.ksp.pon.orm.PromotionRuOwner promoRuOwner) {
		this.reqMbrIdOid = reqMbrIdOid;
		this.reqCsdAccIdOid = reqCsdAccIdOid;
		this.requestAmount = requestAmount;
		this.promotionType = promotionType;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approvalMsgIdOid = approvalMsgIdOid;
		this.requestType = requestType;
		this.opStat = opStat;
		this.relatedPromoReqOid = relatedPromoReqOid;
		this.recordStatus = recordStatus;
		this.promoRuOwner = promoRuOwner;
	}

	/** default constructor */
	public PromotionRequest() {
	}

	/** minimal constructor */
	public PromotionRequest(String promotionType, String requestType, String opStat,
	        tr.com.mkk.ksp.pon.orm.PromotionRuOwner promoRuOwner) {
		this.promotionType = promotionType;
		this.requestType = requestType;
		this.opStat = opStat;
		this.promoRuOwner = promoRuOwner;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReqMbrIdOid() {
		return this.reqMbrIdOid;
	}

	public void setReqMbrIdOid(String reqMbrIdOid) {
		this.reqMbrIdOid = reqMbrIdOid;
	}

	public String getReqCsdAccIdOid() {
		return this.reqCsdAccIdOid;
	}

	public void setReqCsdAccIdOid(String reqCsdAccIdOid) {
		this.reqCsdAccIdOid = reqCsdAccIdOid;
	}

	public BigDecimal getRequestAmount() {
		return this.requestAmount;
	}

	public void setRequestAmount(BigDecimal requestAmount) {
		this.requestAmount = requestAmount;
	}

	public String getPromotionType() {
		return this.promotionType;
	}

	public void setPromotionType(String promotionType) {
		this.promotionType = promotionType;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApprovalMsgIdOid() {
		return this.approvalMsgIdOid;
	}

	public void setApprovalMsgIdOid(String approvalMsgIdOid) {
		this.approvalMsgIdOid = approvalMsgIdOid;
	}

	public String getRequestType() {
		return this.requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRelatedPromoReqOid() {
		return this.relatedPromoReqOid;
	}

	public void setRelatedPromoReqOid(String relatedPromoReqOid) {
		this.relatedPromoReqOid = relatedPromoReqOid;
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
		if (!(other instanceof PromotionRequest))
			return false;
		PromotionRequest castOther = (PromotionRequest) other;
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
