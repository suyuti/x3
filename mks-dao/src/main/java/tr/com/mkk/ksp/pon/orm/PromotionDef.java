package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "PROMOTION_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class PromotionDef implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[PROMOTION_DEFS] tablosundaki [PROMOTION_REFERENCE] kolonu zorunlu bir alandır.")
	@Column(name = "PROMOTION_REFERENCE")
	private String promotionReference;

	@NotNull(message = "[PROMOTION_DEFS] tablosundaki [PROMOTION_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PROMOTION_TYPE")
	private String promotionType;

	@Column(name = "PROMOTION_INV_TYPES")
	private String promotionInvTypes;

	@Column(name = "REQUEST_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String requestStartDate;

	@Column(name = "REQUEST_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String requestEndDate;

	@Column(name = "BNS_SDR_MBR_OID")
	private String bonusSdrMbrIdOid;

	@Column(name = "BNS_SDR_CSD_ACC_OID")
	private String bonusSdrCsdAccIdOid;

	@Column(name = "HOLD_START_DATE")
	private Date holdStartDate;

	@Column(name = "HOLD_END_DATE")
	private Date holdEndDate;

	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrIdOid;

	@Column(name = "PUBOFF_TYPE")
	private String puboffType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "PRO_DESC")
	private String proDesc;

	@Column(name = "REFUSE_REASON")
	private String refuseReason;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgIdOid;

	@Column(name = "COMMISION_TYPE")
	private String comissionType;

	@Column(name = "BONUS_RATIO")
	private BigDecimal bonusRatio;

	@Column(name = "BONUS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String bonusDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PromotionDef(String isinMicOid, String promotionReference,
	        String promotionType, String promotionInvTypes,
	        String requestStartDate, String requestEndDate,
	        String bonusSdrMbrIdOid, String bonusSdrCsdAccIdOid,
	        BigDecimal bonusRatio, String bonusDate, String recordStatus) {
		this.isinMicOid = isinMicOid;
		this.promotionReference = promotionReference;
		this.promotionType = promotionType;
		this.promotionInvTypes = promotionInvTypes;
		this.requestStartDate = requestStartDate;
		this.requestEndDate = requestEndDate;
		this.bonusSdrMbrIdOid = bonusSdrMbrIdOid;
		this.bonusSdrCsdAccIdOid = bonusSdrCsdAccIdOid;
		this.bonusRatio = bonusRatio;
		this.bonusDate = bonusDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public PromotionDef() {
	}

	/** minimal constructor */
	public PromotionDef(String promotionReference, String promotionType) {
		this.promotionReference = promotionReference;
		this.promotionType = promotionType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getPromotionReference() {
		return this.promotionReference;
	}

	public void setPromotionReference(String promotionReference) {
		this.promotionReference = promotionReference;
	}

	public String getPromotionType() {
		return this.promotionType;
	}

	public void setPromotionType(String promotionType) {
		this.promotionType = promotionType;
	}

	public String getPromotionInvTypes() {
		return this.promotionInvTypes;
	}

	public void setPromotionInvTypes(String promotionInvTypes) {
		this.promotionInvTypes = promotionInvTypes;
	}

	public String getRequestStartDate() {
		return this.requestStartDate;
	}

	public void setRequestStartDate(String requestStartDate) {
		this.requestStartDate = requestStartDate;
	}

	public String getRequestEndDate() {
		return this.requestEndDate;
	}

	public void setRequestEndDate(String requestEndDate) {
		this.requestEndDate = requestEndDate;
	}

	public String getBonusSdrMbrIdOid() {
		return this.bonusSdrMbrIdOid;
	}

	public void setBonusSdrMbrIdOid(String bonusSdrMbrIdOid) {
		this.bonusSdrMbrIdOid = bonusSdrMbrIdOid;
	}

	public String getBonusSdrCsdAccIdOid() {
		return this.bonusSdrCsdAccIdOid;
	}

	public void setBonusSdrCsdAccIdOid(String bonusSdrCsdAccIdOid) {
		this.bonusSdrCsdAccIdOid = bonusSdrCsdAccIdOid;
	}

	public BigDecimal getBonusRatio() {
		return this.bonusRatio;
	}

	public void setBonusRatio(BigDecimal bonusRatio) {
		this.bonusRatio = bonusRatio;
	}

	public String getBonusDate() {
		return this.bonusDate;
	}

	public void setBonusDate(String bonusDate) {
		this.bonusDate = bonusDate;
	}

	public Date getHoldStartDate() {
		return holdStartDate;
	}

	public void setHoldStartDate(Date holdStartDate) {
		this.holdStartDate = holdStartDate;
	}

	public Date getHoldEndDate() {
		return holdEndDate;
	}

	public void setHoldEndDate(Date holdEndDate) {
		this.holdEndDate = holdEndDate;
	}

	public String getProDesc() {
		return proDesc;
	}

	public void setProDesc(String proDesc) {
		this.proDesc = proDesc;
	}

	public String getRefuseReason() {
		return refuseReason;
	}

	public void setRefuseReason(String refuseReason) {
		this.refuseReason = refuseReason;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getConfirmMsgIdOid() {
		return confirmMsgIdOid;
	}

	public void setConfirmMsgIdOid(String confirmMsgIdOid) {
		this.confirmMsgIdOid = confirmMsgIdOid;
	}

	public String getComissionType() {
		return comissionType;
	}

	public void setComissionType(String comissionType) {
		this.comissionType = comissionType;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setIssuerMbrIdOid(String issuerMbrIdOid) {
		this.issuerMbrIdOid = issuerMbrIdOid;
	}

	public String getIssuerMbrIdOid() {
		return issuerMbrIdOid;
	}

	public void setPuboffType(String puboffType) {
		this.puboffType = puboffType;
	}

	public String getPuboffType() {
		return puboffType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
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

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PromotionDef))
			return false;
		PromotionDef castOther = (PromotionDef) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
