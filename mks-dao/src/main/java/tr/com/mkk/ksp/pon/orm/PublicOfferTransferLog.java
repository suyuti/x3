package tr.com.mkk.ksp.pon.orm;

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
@Table(name = "PUBOFF_TRANSFER_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferTransferLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [OP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_CODE")
	private String stateCode;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [PUB_OFF_TRANS_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "PUB_OFF_TRANS_REF_NO")
	private String publicOfferReferenceNumber;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal publicOfferAmount;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrCodeOid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [ISSUER_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_ACC_ID_OID")
	private String issuerAccountOid;

	@Column(name = "MBR_CODE_OID")
	private String memberCodeOid;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [INV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_ACC_ID_OID")
	private String investorAccountOid;

	@Column(name = "DEMAND_NO")
	private BigDecimal demandNumber;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@Column(name = "TRANSFER_FLAG")
	private String transferFlag;

	@Column(name = "REFUSE_REASON")
	private String refuseReason;

	@NotNull(message = "[PUBOFF_TRANSFER_LOGS] tablosundaki [PUBOFF_TRANS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PUBOFF_TRANS_OID")
	private String ponTransferOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PublicOfferTransferLog(
	        String recordStatus,
	        BigDecimal msgSeqNo,
	        String msgIdOid,
	        String isinMicOid,
	        String addDefCodeOid,
	        BigDecimal publicOfferAmount,
	        String publicOfferReferenceNumber,
	        String stateCode,
	        String issuerMbrCodeOid,
	        String processDate,
	        String memberCodeOid,
	        String investorAccountOid,
	        BigDecimal demandNumber,
	        String transferFlag,
	        String refuseReason,
	        String ponTransferOid) {
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.publicOfferAmount = publicOfferAmount;
		this.publicOfferReferenceNumber = publicOfferReferenceNumber;
		this.stateCode = stateCode;
		this.issuerMbrCodeOid = issuerMbrCodeOid;
		this.processDate = processDate;
		this.memberCodeOid = memberCodeOid;
		this.investorAccountOid = investorAccountOid;
		this.demandNumber = demandNumber;
		this.transferFlag = transferFlag;
		this.refuseReason = refuseReason;
		this.ponTransferOid = ponTransferOid;
	}

	/** default constructor */
	public PublicOfferTransferLog() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PublicOfferTransferLog))
			return false;
		PublicOfferTransferLog castOther = (PublicOfferTransferLog) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @return
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @return
	 */
	public String getIssuerMbrCodeOid() {
		return issuerMbrCodeOid;
	}

	/**
	 * @return
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @return
	 */
	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	/**
	 * @return
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @return
	 */
	public BigDecimal getPublicOfferAmount() {
		return publicOfferAmount;
	}

	/**
	 * @return
	 */
	public String getPublicOfferReferenceNumber() {
		return publicOfferReferenceNumber;
	}

	/**
	 * @return
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @return
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 * @param string
	 */
	public void setAddDefCodeOid(String string) {
		addDefCodeOid = string;
	}

	/**
	 * @param string
	 */
	public void setIsinMicOid(String string) {
		isinMicOid = string;
	}

	/**
	 * @param string
	 */
	public void setIssuerMbrCodeOid(String string) {
		issuerMbrCodeOid = string;
	}

	/**
	 * @param string
	 */
	public void setMsgIdOid(String string) {
		msgIdOid = string;
	}

	/**
	 * @param decimal
	 */
	public void setMsgSeqNo(BigDecimal decimal) {
		msgSeqNo = decimal;
	}

	/**
	 * @param string
	 */
	public void setObjid(String string) {
		objid = string;
	}

	/**
	 * @param decimal
	 */
	public void setPublicOfferAmount(BigDecimal decimal) {
		publicOfferAmount = decimal;
	}

	/**
	 * @param decimal
	 */
	public void setPublicOfferReferenceNumber(String decimal) {
		publicOfferReferenceNumber = decimal;
	}

	/**
	 * @param string
	 */
	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/**
	 * @param string
	 */
	public void setStateCode(String string) {
		stateCode = string;
	}

	/**
	 * @return
	 */
	public String getProcessDate() {
		return processDate;
	}

	/**
	 * @param string
	 */
	public void setProcessDate(String string) {
		processDate = string;
	}

	/**
	 * @return
	 */
	public BigDecimal getDemandNumber() {
		return demandNumber;
	}

	/**
	 * @return
	 */
	public String getInvestorAccountOid() {
		return investorAccountOid;
	}

	/**
	 * @return
	 */
	public String getMemberCodeOid() {
		return memberCodeOid;
	}

	/**
	 * @param decimal
	 */
	public void setDemandNumber(BigDecimal decimal) {
		demandNumber = decimal;
	}

	/**
	 * @param string
	 */
	public void setInvestorAccountOid(String string) {
		investorAccountOid = string;
	}

	/**
	 * @param string
	 */
	public void setMemberCodeOid(String string) {
		memberCodeOid = string;
	}

	/**
	 * @return
	 */
	public String getTransferFlag() {
		return transferFlag;
	}

	/**
	 * @param string
	 */
	public void setTransferFlag(String string) {
		transferFlag = string;
	}

	/**
	 * @return Returns the issuerAccountOid.
	 */
	public String getIssuerAccountOid() {
		return issuerAccountOid;
	}

	/**
	 * @param issuerAccountOid The issuerAccountOid to set.
	 */
	public void setIssuerAccountOid(String issuerAccountOid) {
		this.issuerAccountOid = issuerAccountOid;
	}

	/**
	 * @return
	 */
	public String getRefuseReason() {
		return refuseReason;
	}

	/**
	 * @param string
	 */
	public void setRefuseReason(String string) {
		refuseReason = string;
	}

	/**
	 * @return
	 */
	public String getPonTransferOid() {
		return ponTransferOid;
	}

	/**
	 * @param string
	 */
	public void setPonTransferOid(String string) {
		ponTransferOid = string;
	}
}
