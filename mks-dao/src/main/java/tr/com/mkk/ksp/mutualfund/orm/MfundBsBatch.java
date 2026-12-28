package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_BS_BATCH")
@Where(clause = "RECORD_STATUS='A'")
public class MfundBsBatch implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "SDR_MBR_ID_OID")
	private String senderMemberOid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccOid;

	/** nullable persistent field */
	@Column(name = "INST_ID")
	private BigDecimal instId;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_BATCH] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_BATCH] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "SUB_ACC_CODE_OID")
	private String invSubAccNoOid;

	/** nullable persistent field */
	@Column(name = "BUY_INST_CODE_OID")
	private String buyInstCodeOid;

	/** nullable persistent field */
	@Column(name = "SELL_INST_CODE_OID")
	private String sellInstCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_BATCH] tablosundaki [MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID")
	private String mbrId;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_BATCH] tablosundaki [MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ACC_NO")
	private String invAccNo;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	/** nullable persistent field */
	@Column(name = "BS_FLAG")
	private String bsFlag;

	/** nullable persistent field */
	@Column(name = "ORDER_NO")
	private BigDecimal orderNo;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "PURPOSE")
	private String purpose;

	/** nullable persistent field */
	@Column(name = "SDR_REF")
	private String senderReference;

	/** nullable persistent field */
	@Column(name = "SDR_MBR_ID")
	private String senderMember;

	/** nullable persistent field */
	@Column(name = "SDR_MBR_USERCODE")
	private String sender;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE")
	private String errorCode;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_BS_BATCH] tablosundaki [STATUS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS_CODE")
	private String statusCode;

	/** nullable persistent field */
	@Column(name = "CSV_ROW")
	private String csvRow;

	/** nullable persistent field */
	@Column(name = "MBR_PROC_DATE")
	private Date mbrProcDate;

	@Column(name = "PACKAGE_NAME")
	private String packageName;

	@Column(name = "NOTIF_FLAG")
	private String notif;

	@Column(name = "OP_DATE")
	private Date opDate;

	/** full constructor */
	public MfundBsBatch(String senderMemberOid, String mbrIdOid, String sdrAccOid, BigDecimal instId, String isinMicOid, String msgIdOid,
	        String addDefCodeOid, String invSubAccNoOid, String buyInstCodeOid, String sellInstCodeOid, String mbrId, String invAccNo,
	        String addDefCode, String bsFlag, BigDecimal orderNo, BigDecimal amount, String purpose, String senderReference, String senderMember,
	        String sender, String errorCode, String statusCode, String csvRow, Date mbrProcDate, String notif) {
		this.senderMemberOid = senderMemberOid;
		this.mbrIdOid = mbrIdOid;
		this.sdrAccOid = sdrAccOid;
		this.instId = instId;
		this.isinMicOid = isinMicOid;
		this.msgIdOid = msgIdOid;
		this.addDefCodeOid = addDefCodeOid;
		this.invSubAccNoOid = invSubAccNoOid;
		this.buyInstCodeOid = buyInstCodeOid;
		this.sellInstCodeOid = sellInstCodeOid;
		this.mbrId = mbrId;
		this.invAccNo = invAccNo;
		this.addDefCode = addDefCode;
		this.bsFlag = bsFlag;
		this.orderNo = orderNo;
		// this.orderIndex = orderIndex;
		this.amount = amount;
		this.purpose = purpose;
		this.senderReference = senderReference;
		this.senderMember = senderMember;
		this.sender = sender;
		this.errorCode = errorCode;
		this.statusCode = statusCode;
		this.csvRow = csvRow;
		this.mbrProcDate = mbrProcDate;
		this.notif = notif;
	}

	/** default constructor */
	public MfundBsBatch() {
	}

	public Date getMbrProcDate() {
		return mbrProcDate;
	}

	public void setMbrProcDate(Date mbrProcDate) {
		this.mbrProcDate = mbrProcDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSenderMemberOid() {
		return this.senderMemberOid;
	}

	public void setSenderMemberOid(String senderMemberOid) {
		this.senderMemberOid = senderMemberOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getSdrAccOid() {
		return this.sdrAccOid;
	}

	public void setSdrAccOid(String sdrAccOid) {
		this.sdrAccOid = sdrAccOid;
	}

	public BigDecimal getInstId() {
		return this.instId;
	}

	public void setInstId(BigDecimal instId) {
		this.instId = instId;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getInvSubAccNoOid() {
		return this.invSubAccNoOid;
	}

	public void setInvSubAccNoOid(String invSubAccNoOid) {
		this.invSubAccNoOid = invSubAccNoOid;
	}

	public String getBuyInstCodeOid() {
		return this.buyInstCodeOid;
	}

	public void setBuyInstCodeOid(String buyInstCodeOid) {
		this.buyInstCodeOid = buyInstCodeOid;
	}

	public String getSellInstCodeOid() {
		return this.sellInstCodeOid;
	}

	public void setSellInstCodeOid(String sellInstCodeOid) {
		this.sellInstCodeOid = sellInstCodeOid;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getInvAccNo() {
		return this.invAccNo;
	}

	public void setInvAccNo(String invAccNo) {
		this.invAccNo = invAccNo;
	}

	public String getAddDefCode() {
		return this.addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public String getBsFlag() {
		return this.bsFlag;
	}

	public void setBsFlag(String bsFlag) {
		this.bsFlag = bsFlag;
	}

	public BigDecimal getOrderNo() {
		return this.orderNo;
	}

	public void setOrderNo(BigDecimal orderNo) {
		this.orderNo = orderNo;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPurpose() {
		return this.purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getSenderReference() {
		return this.senderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public String getSenderMember() {
		return this.senderMember;
	}

	public void setSenderMember(String senderMember) {
		this.senderMember = senderMember;
	}

	public String getSender() {
		return this.sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getStatusCode() {
		return this.statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getCsvRow() {
		return this.csvRow;
	}

	public void setCsvRow(String csvRow) {
		this.csvRow = csvRow;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getNotif() {
		return notif;
	}

	public void setNotif(String notif) {
		this.notif = notif;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundBsBatch))
			return false;
		MfundBsBatch castOther = (MfundBsBatch) other;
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
