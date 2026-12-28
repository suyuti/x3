package tr.com.mkk.ksp.transfer.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MSG_ORDER_TAX_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class MsgOrderTaxInfos implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MSG_ORDER_TAX_INFOS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[MSG_ORDER_TAX_INFOS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "SDR_INVS_TAX_NO")
	private String senderInvsTaxNo;

	@Column(name = "PURCHASING_COST")
	private BigDecimal purchasingCost;

	@Column(name = "PURCHASING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String purchasingDate;

	@Column(name = "TAX_RATE")
	private BigDecimal taxRate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	/**
	 * @return Returns the purchasingCost.
	 */
	public BigDecimal getPurchasingCost() {
		return purchasingCost;
	}

	/**
	 * @param purchasingCost The purchasingCost to set.
	 */
	public void setPurchasingCost(BigDecimal purchasingCost) {
		this.purchasingCost = purchasingCost;
	}

	/**
	 * @return Returns the purchasingDate.
	 */
	public String getPurchasingDate() {
		return purchasingDate;
	}

	/**
	 * @param purchasingDate The purchasingDate to set.
	 */
	public void setPurchasingDate(String purchasingDate) {
		this.purchasingDate = purchasingDate;
	}

	/**
	 * @return Returns the rcvInvsTaxNo.
	 */
	public String getSenderInvsTaxNo() {
		return senderInvsTaxNo;
	}

	/**
	 * @param rcvInvsTaxNo The rcvInvsTaxNo to set.
	 */
	public void setSenderInvsTaxNo(String senderInvsTaxNo) {
		this.senderInvsTaxNo = senderInvsTaxNo;
	}

	/**
	 * @return Returns the taxRate.
	 */
	public BigDecimal getTaxRate() {
		return taxRate;
	}

	/**
	 * @param taxRate The taxRate to set.
	 */
	public void setTaxRate(BigDecimal taxRate) {
		this.taxRate = taxRate;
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

	/** minimal constructor */
	public MsgOrderTaxInfos() {
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MsgOrderTaxInfos))
			return false;
		MsgOrderTaxInfos castOther = (MsgOrderTaxInfos) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
