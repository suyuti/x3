package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "PUBOFF_NOTIFIES")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferNotification implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [OP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_CODE")
	private String stateCode;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [PUB_OFF_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "PUB_OFF_REF_NO")
	private String publicOfferReferenceNumber;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal publicOfferAmount;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrCodeOid;

	@NotNull(message = "[PUBOFF_NOTIFIES] tablosundaki [PUB_PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PUB_PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OPERATION_DESC")
	private String explanation;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "CURR_AMOUNT")
	private BigDecimal currAmount;

	@Column(name = "BOARD_PRICE")
	private BigDecimal boardPrice;

	@Column(name = "PAID_PRICE")
	private BigDecimal paidPrice;

	@Column(name = "RECEIPT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String receiptDate;

	@Column(name = "RECEIPT_AMOUNT")
	private BigDecimal receiptAmount;

	@Column(name = "CURR_DATE")
	private Date currDate;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "LMT_ISSUE_LIMIT_OBJID")
	private LmtIssueLimit issueLimit;

	/** full constructor */
	public PublicOfferNotification(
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
	        String opType,
	        String explanation,
	        BigDecimal currAmount,
	        String receiptDate,LmtIssueLimit issueLimit) {
		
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
		this.opType = opType;
		this.explanation = explanation;
		this.currAmount = currAmount;
		this.receiptDate = receiptDate;
		this.issueLimit = issueLimit;

	}

	/** default constructor */
	public PublicOfferNotification() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PublicOfferNotification))
			return false;
		PublicOfferNotification castOther = (PublicOfferNotification) other;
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
	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String string) {
		processDate = string;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public BigDecimal getReceiptAmount() {
		return receiptAmount;
	}

	public void setReceiptAmount(BigDecimal receiptAmount) {
		this.receiptAmount = receiptAmount;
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
	 * @param string
	 */
	public void setPublicOfferReferenceNumber(String string) {
		publicOfferReferenceNumber = string;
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

	public String getExplanation() {
		return explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public BigDecimal getCurrAmount() {
		return currAmount;
	}

	public void setCurrAmount(BigDecimal currAmount) {
		this.currAmount = currAmount;
	}

	public BigDecimal getBoardPrice() {
		return boardPrice;
	}

	public void setBoardPrice(BigDecimal boardPrice) {
		this.boardPrice = boardPrice;
	}

	public BigDecimal getPaidPrice() {
		return paidPrice;
	}

	public void setPaidPrice(BigDecimal paidPrice) {
		this.paidPrice = paidPrice;
	}

	public Date getCurrDate() {
		return currDate;
	}

	public void setCurrDate(Date currDate) {
		this.currDate = currDate;
	}

	public LmtIssueLimit getIssueLimit() {
		return issueLimit;
	}

	public void setIssueLimit(LmtIssueLimit issueLimit) {
		this.issueLimit = issueLimit;
	}
	
	
}
