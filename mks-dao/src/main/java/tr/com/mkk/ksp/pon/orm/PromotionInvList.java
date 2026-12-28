package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "PROMOTION_INV_LIST")
@Where(clause = "RECORD_STATUS='A'")
public class PromotionInvList implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "PROMOTION_REFERENCE")
	private String promotionReference;

	@Column(name = "PROMOTION_TYPE")
	private String promotionType;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OP_DATE")
	private Date opDate;

	/** full constructor */
	public PromotionInvList(BigDecimal msgSeqNo, String promotionReference, String promotionType, String registryNoOid, BigDecimal amount,
	        String errorCodeOid, String recordStatus) {
		this.msgSeqNo = msgSeqNo;
		this.promotionReference = promotionReference;
		this.promotionType = promotionType;
		this.registryNoOid = registryNoOid;
		this.amount = amount;
		this.errorCodeOid = errorCodeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public PromotionInvList() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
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

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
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
		if (!(other instanceof PromotionInvList))
			return false;
		PromotionInvList castOther = (PromotionInvList) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

}
