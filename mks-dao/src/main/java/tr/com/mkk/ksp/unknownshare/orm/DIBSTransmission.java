/*
 * Created on 13.Ara.2006
 *
 */
package tr.com.mkk.ksp.unknownshare.orm;

/**
 * @author meroglu
 */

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
@Table(name = "DIBS_TRANSMISSION")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSTransmission implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_TRANSMISSION] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[DIBS_TRANSMISSION] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[DIBS_TRANSMISSION] tablosundaki [DIBS_TRNS_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "DIBS_TRNS_REF_NO")
	private BigDecimal refNo;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "INV_REG_NO_OID")
	private String invRegNoOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public DIBSTransmission() {
	}

	/**
	 * @return Returns the addDefOid.
	 */
	public String getAddDefOid() {
		return addDefOid;
	}

	/**
	 * @param addDefOid The addDefOid to set.
	 */
	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	/**
	 * @return Returns the amount.
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount The amount to set.
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * @return Returns the csdAccIdOid.
	 */
	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	/**
	 * @param csdAccIdOid The csdAccIdOid to set.
	 */
	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	/**
	 * @return Returns the invRegNoOid.
	 */
	public String getInvRegNoOid() {
		return invRegNoOid;
	}

	/**
	 * @param invRegNoOid The invRegNoOid to set.
	 */
	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	/**
	 * @return Returns the msgSeqNo.
	 */
	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	/**
	 * @param msgSeqNo The msgSeqNo to set.
	 */
	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the rcvMbrOid.
	 */
	public String getRcvMbrOid() {
		return rcvMbrOid;
	}

	/**
	 * @param rcvMbrOid The rcvMbrOid to set.
	 */
	public void setRcvMbrOid(String rcvMbrOid) {
		this.rcvMbrOid = rcvMbrOid;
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
	 * @return Returns the refNo.
	 */
	public BigDecimal getRefNo() {
		return refNo;
	}

	/**
	 * @param refNo The refNo to set.
	 */
	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	/***************************************************/
	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSTransmission))
			return false;
		DIBSTransmission castOther = (DIBSTransmission) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}
	/*******************************************************/
}
