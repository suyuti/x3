package tr.com.mkk.ksp.collateral.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PL_BATCH")
@Where(clause = "RECORD_STATUS='A'")
public class PlBatch implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [CSV_ROW_NO] kolonu zorunlu bir alandır.")
	@Column(name = "CSV_ROW_NO")
	private BigDecimal index;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [TO_SUB_ACC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "TO_SUB_ACC_CODE")
	private String toSubAcc;

	/** nullable persistent field */
	@Column(name = "SENDER_REF")
	private String senderRef;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [VALOR_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [FROM_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_MBR_ID")
	private String fromMbrCode;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [TO_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "TO_MBR_ID")
	private String toMbrCode;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [TO_MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "TO_MBR_ACC_NO")
	private String toAcc;

	/** persistent field */
	@Column(name = "PL_CONTRACTNO")
	private String rtRef;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MSG_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE")
	private String rtType;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [PURPOSE] kolonu zorunlu bir alandır.")
	@Column(name = "PURPOSE")
	private String rtPurpose;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [ORDER_NO] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_NO")
	private BigDecimal rtOrderNo;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MESSAGE_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MESSAGE_ID")
	private BigDecimal msgId;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFuncOid;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [SDR_MBR_USERCODE] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_USERCODE")
	private String sender;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [SDR_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID")
	private String senderMember;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MIC] kolonu zorunlu bir alandır.")
	@Column(name = "MIC")
	private String mic;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [ADD_DEF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [FROM_MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_MBR_ACC_NO")
	private String fromAcc;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [FROM_SUB_ACC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_SUB_ACC_CODE")
	private String fromSubAcc;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "PL_REASON")
	private String plReason;

	/** nullable persistent field */
	@Column(name = "PL_COMMENT")
	private String explanation;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [MBR_USER_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USER_TYPE")
	private String userType;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [CSV_ROW] kolonu zorunlu bir alandır.")
	@Column(name = "CSV_ROW")
	private String csvRow;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE")
	private String errCode;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** persistent field */
	@NotNull(message = "[PL_BATCH] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "PACKAGE_OID")
	private String packageOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SEC_PARAM")
	private String secParam;

	public String getSecParam() {
		return secParam;
	}

	public void setSecParam(String secParam) {
		this.secParam = secParam;
	}

	/** full constructor */
	public PlBatch(BigDecimal index, String toSubAcc, String senderRef, String valorDate, String fromMbrCode, String toMbrCode, String toAcc,
	        String rtRef, String rtType, String rtPurpose, BigDecimal rtOrderNo, String msgIdOid, BigDecimal msgId, String msgFuncOid, String sender,
	        String senderMember, String mic, String isin, String addDefCode, String fromAcc, String fromSubAcc, BigDecimal amount, String plreason,
	        String explanation, String userType, String csvRow, String errCode, String opType, String opStat, String recordStatus, String secParam) {
		this.index = index;
		this.toSubAcc = toSubAcc;
		this.senderRef = senderRef;
		this.valorDate = valorDate;
		this.fromMbrCode = fromMbrCode;
		this.toMbrCode = toMbrCode;
		this.toAcc = toAcc;
		this.rtRef = rtRef;
		this.rtType = rtType;
		this.rtPurpose = rtPurpose;
		this.rtOrderNo = rtOrderNo;
		this.msgIdOid = msgIdOid;
		this.msgId = msgId;
		this.msgFuncOid = msgFuncOid;
		this.sender = sender;
		this.senderMember = senderMember;
		this.mic = mic;
		this.isin = isin;
		this.addDefCode = addDefCode;
		this.fromAcc = fromAcc;
		this.fromSubAcc = fromSubAcc;
		this.amount = amount;
		this.plReason = plreason;
		this.explanation = explanation;
		this.userType = userType;
		this.csvRow = csvRow;
		this.errCode = errCode;
		this.opType = opType;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.secParam = secParam;
	}

	/** default constructor */
	public PlBatch() {
	}

	/** minimal constructor */
	public PlBatch(BigDecimal index, String toSubAcc, String senderRef, String valorDate, String fromMbrCode, String toMbrCode, String toAcc,
	        String rtRef, String rtType, String rtPurpose, BigDecimal rtOrderNo, String msgIdOid, BigDecimal msgId, String msgFuncOid, String sender,
	        String senderMember, String mic, String isin, String addDefCode, String fromAcc, String fromSubAcc, BigDecimal amount, String userType,
	        String csvRow, String opType, String opStat) {
		this.index = index;
		this.toSubAcc = toSubAcc;
		this.senderRef = senderRef;
		this.valorDate = valorDate;
		this.fromMbrCode = fromMbrCode;
		this.toMbrCode = toMbrCode;
		this.toAcc = toAcc;
		this.rtRef = rtRef;
		this.rtType = rtType;
		this.rtPurpose = rtPurpose;
		this.rtOrderNo = rtOrderNo;
		this.msgIdOid = msgIdOid;
		this.msgId = msgId;
		this.msgFuncOid = msgFuncOid;
		this.sender = sender;
		this.senderMember = senderMember;
		this.mic = mic;
		this.isin = isin;
		this.addDefCode = addDefCode;
		this.fromAcc = fromAcc;
		this.fromSubAcc = fromSubAcc;
		this.amount = amount;
		this.userType = userType;
		this.csvRow = csvRow;
		this.opType = opType;
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getIndex() {
		return this.index;
	}

	public void setIndex(BigDecimal index) {
		this.index = index;
	}

	public String getToSubAcc() {
		return this.toSubAcc;
	}

	public void setToSubAcc(String toSubAcc) {
		this.toSubAcc = toSubAcc;
	}

	public String getSenderRef() {
		return this.senderRef;
	}

	public void setSenderRef(String senderRef) {
		this.senderRef = senderRef;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getFromMbrCode() {
		return this.fromMbrCode;
	}

	public void setFromMbrCode(String fromMbrCode) {
		this.fromMbrCode = fromMbrCode;
	}

	public String getToMbrCode() {
		return this.toMbrCode;
	}

	public void setToMbrCode(String toMbrCode) {
		this.toMbrCode = toMbrCode;
	}

	public String getToAcc() {
		return this.toAcc;
	}

	public void setToAcc(String toAcc) {
		this.toAcc = toAcc;
	}

	public String getRtRef() {
		return this.rtRef;
	}

	public void setRtRef(String rtRef) {
		this.rtRef = rtRef;
	}

	public String getRtType() {
		return this.rtType;
	}

	public void setRtType(String rtType) {
		this.rtType = rtType;
	}

	public String getRtPurpose() {
		return this.rtPurpose;
	}

	public void setRtPurpose(String rtPurpose) {
		this.rtPurpose = rtPurpose;
	}

	public BigDecimal getRtOrderNo() {
		return this.rtOrderNo;
	}

	public void setRtOrderNo(BigDecimal rtOrderNo) {
		this.rtOrderNo = rtOrderNo;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgId() {
		return this.msgId;
	}

	public void setMsgId(BigDecimal msgId) {
		this.msgId = msgId;
	}

	public String getMsgFuncOid() {
		return this.msgFuncOid;
	}

	public void setMsgFuncOid(String msgFuncOid) {
		this.msgFuncOid = msgFuncOid;
	}

	public String getSender() {
		return this.sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getSenderMember() {
		return this.senderMember;
	}

	public void setSenderMember(String senderMember) {
		this.senderMember = senderMember;
	}

	public String getMic() {
		return this.mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}

	public String getIsin() {
		return this.isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getAddDefCode() {
		return this.addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public String getFromAcc() {
		return this.fromAcc;
	}

	public void setFromAcc(String fromAcc) {
		this.fromAcc = fromAcc;
	}

	public String getFromSubAcc() {
		return this.fromSubAcc;
	}

	public void setFromSubAcc(String fromSubAcc) {
		this.fromSubAcc = fromSubAcc;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPlReason() {
		return this.plReason;
	}

	public void setPlReason(String plreason) {
		this.plReason = plreason;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getUserType() {
		return this.userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getCsvRow() {
		return this.csvRow;
	}

	public void setCsvRow(String csvRow) {
		this.csvRow = csvRow;
	}

	public String getErrCode() {
		return this.errCode;
	}

	public void setErrCode(String errCode) {
		this.errCode = errCode;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getPackageOid() {
		return packageOid;
	}

	public void setPackageOid(String packageOid) {
		this.packageOid = packageOid;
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
		if (!(other instanceof PlBatch))
			return false;
		PlBatch castOther = (PlBatch) other;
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
