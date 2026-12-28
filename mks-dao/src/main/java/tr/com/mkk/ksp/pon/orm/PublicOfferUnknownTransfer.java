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
@Table(name = "PUBOFF_TRANS_UNKNOWNS")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferUnknownTransfer implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [OP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_CODE")
	private String stateCode;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [UTRANS_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "UTRANS_REF_NO")
	private String unknownTransferReferenceNumber;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal unknownTransferAmount;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[PUBOFF_TRANS_UNKNOWNS] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PublicOfferUnknownTransfer(
	        String recordStatus,
	        BigDecimal msgSeqNo,
	        String msgIdOid,
	        String isinMicOid,
	        String addDefCodeOid,
	        BigDecimal unknownTransferAmount,
	        String unknownTransferReferenceNumber,
	        String stateCode,
	        String issuerMbrCodeOid) {
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.unknownTransferAmount = unknownTransferAmount;
		this.unknownTransferReferenceNumber = unknownTransferReferenceNumber;
		this.stateCode = stateCode;
		this.issuerMbrCodeOid = issuerMbrCodeOid;

	}

	/**
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid The addDefCodeOid to set.
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return Returns the isinOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinOid The isinOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the issuerMbrCodeOid.
	 */
	public String getIssuerMbrCodeOid() {
		return issuerMbrCodeOid;
	}

	/**
	 * @param issuerMbrCodeOid The issuerMbrCodeOid to set.
	 */
	public void setIssuerMbrCodeOid(String issuerMbrCodeOid) {
		this.issuerMbrCodeOid = issuerMbrCodeOid;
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
	 * @return Returns the stateCode.
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 * @param stateCode The stateCode to set.
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return Returns the unknownTransferAmount.
	 */
	public BigDecimal getUnknownTransferAmount() {
		return unknownTransferAmount;
	}

	/**
	 * @param unknownTransferAmount The unknownTransferAmount to set.
	 */
	public void setUnknownTransferAmount(BigDecimal unknownTransferAmount) {
		this.unknownTransferAmount = unknownTransferAmount;
	}

	/**
	 * @return Returns the unknownTransferReferenceNumber.
	 */
	public String getUnknownTransferReferenceNumber() {
		return unknownTransferReferenceNumber;
	}

	/**
	 * @param unknownTransferReferenceNumber The unknownTransferReferenceNumber to set.
	 */
	public void setUnknownTransferReferenceNumber(
	        String unknownTransferReferenceNumber) {
		this.unknownTransferReferenceNumber = unknownTransferReferenceNumber;
	}

	/** default constructor */
	public PublicOfferUnknownTransfer() {

	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PublicOfferUnknownTransfer))
			return false;
		PublicOfferUnknownTransfer castOther = (PublicOfferUnknownTransfer) other;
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
