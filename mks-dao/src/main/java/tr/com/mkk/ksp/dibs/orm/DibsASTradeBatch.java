package tr.com.mkk.ksp.dibs.orm;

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
@Table(name = "DIBS_TRADE_BATCH")
@Where(clause = "RECORD_STATUS='A'")
public class DibsASTradeBatch implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [ORDER_NO] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_NO")
	private BigDecimal orderNo;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID")
	private String mbrId;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [INV_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_ACC_NO")
	private String invAccNo;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [MIC] kolonu zorunlu bir alandır.")
	@Column(name = "MIC")
	private String mic;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [ADD_DEF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [BS_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "BS_FLAG")
	private String bsFlag;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "PACKAGE_OID")
	private String packageOid;

	@Column(name = "DESCRIPTION")
	private String desc;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [SDR_MBR_USERCODE] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_USERCODE")
	private String sdrMbrUserCode;

	@Column(name = "ERROR_CODE")
	private String errorCode;

	@Column(name = "STATUS_CODE")
	private String statusCode;

	@Column(name = "CSV_ROW")
	private String csvRow;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [SDR_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID")
	private String senderMbrId;

	@NotNull(message = "[DIBS_TRADE_BATCH] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** full constructor */
	public DibsASTradeBatch(BigDecimal orderNo, String mbrId, String mbrIdOid, String mbrAccNo, String csdAccIdOid, String invAccNo,
	        String invAccIdOid,
	        String isin, String mic, String isinMicOid, String addDefCode, String addDefCodeOid, String bsFlag, String opType,
	        BigDecimal amount, String packageOid, String desc, String sdrMbrUserCode, String errorCode, String statusCode, String csvRow,
	        String msgIdOid) {
		this.orderNo = orderNo;
		this.mbrId = mbrId;
		this.mbrIdOid = mbrIdOid;
		this.mbrAccNo = mbrAccNo;
		this.csdAccIdOid = csdAccIdOid;
		this.invAccNo = invAccNo;
		this.invAccIdOid = invAccIdOid;
		this.isin = isin;
		this.mic = mic;
		this.isinMicOid = isinMicOid;
		this.addDefCode = addDefCode;
		this.addDefCodeOid = addDefCodeOid;
		this.bsFlag = bsFlag;
		this.opType = opType;
		this.amount = amount;
		this.packageOid = packageOid;
		this.desc = desc;
		this.sdrMbrUserCode = sdrMbrUserCode;
		this.errorCode = errorCode;
		this.csvRow = csvRow;
		this.msgIdOid = msgIdOid;
	}

	/** default constructor */
	public DibsASTradeBatch() {
	}

	/**
	 * Minimal constructor
	 */
	public DibsASTradeBatch(BigDecimal orderNo, String mbrId,
	        String mbrIdOid, String mbrAccNo, String csdAccIdOid,
	        String invAccNo, String invAccIdOid, String isin, String mic,
	        String isinMicOid, String addDefCode, String addDefCodeOid,
	        String bsFlag, String opType, BigDecimal amount) {
		super();
		this.orderNo = orderNo;
		this.mbrId = mbrId;
		this.mbrIdOid = mbrIdOid;
		this.mbrAccNo = mbrAccNo;
		this.csdAccIdOid = csdAccIdOid;
		this.invAccNo = invAccNo;
		this.invAccIdOid = invAccIdOid;
		this.isin = isin;
		this.mic = mic;
		this.isinMicOid = isinMicOid;
		this.addDefCode = addDefCode;
		this.addDefCodeOid = addDefCodeOid;
		this.bsFlag = bsFlag;
		this.opType = opType;
		this.amount = amount;
	}

	/**
	 * @return Returns the addDefCode.
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param addDefCode The addDefCode to set.
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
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
	 * @return Returns the bsFlag.
	 */
	public String getBsFlag() {
		return bsFlag;
	}

	/**
	 * @param bsFlag The bsFlag to set.
	 */
	public void setBsFlag(String bsFlag) {
		this.bsFlag = bsFlag;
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
	 * @return Returns the csvRow.
	 */
	public String getCsvRow() {
		return csvRow;
	}

	/**
	 * @param csvRow The csvRow to set.
	 */
	public void setCsvRow(String csvRow) {
		this.csvRow = csvRow;
	}

	/**
	 * @return Returns the desc.
	 */
	public String getDesc() {
		return desc;
	}

	/**
	 * @param desc The desc to set.
	 */
	public void setDesc(String desc) {
		this.desc = desc;
	}

	/**
	 * @return Returns the errorCode.
	 */
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * @param errorCode The errorCode to set.
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return Returns the invAccIdOid.
	 */
	public String getInvAccIdOid() {
		return invAccIdOid;
	}

	/**
	 * @param invAccIdOid The invAccIdOid to set.
	 */
	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
	}

	/**
	 * @return Returns the invAccNo.
	 */
	public String getInvAccNo() {
		return invAccNo;
	}

	/**
	 * @param invAccNo The invAccNo to set.
	 */
	public void setInvAccNo(String invAccNo) {
		this.invAccNo = invAccNo;
	}

	/**
	 * @return Returns the isin.
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * @param isin The isin to set.
	 */
	public void setIsin(String isin) {
		this.isin = isin;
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
	 * @return Returns the mbrAccNo.
	 */
	public String getMbrAccNo() {
		return mbrAccNo;
	}

	/**
	 * @param mbrAccNo The mbrAccNo to set.
	 */
	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	/**
	 * @return Returns the mbrId.
	 */
	public String getMbrId() {
		return mbrId;
	}

	/**
	 * @param mbrId The mbrId to set.
	 */
	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	/**
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the mic.
	 */
	public String getMic() {
		return mic;
	}

	/**
	 * @param mic The mic to set.
	 */
	public void setMic(String mic) {
		this.mic = mic;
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
	 * @return Returns the opType.
	 */
	public String getOpType() {
		return opType;
	}

	/**
	 * @param opType The opType to set.
	 */
	public void setOpType(String opType) {
		this.opType = opType;
	}

	/**
	 * @return Returns the orderNo.
	 */
	public BigDecimal getOrderNo() {
		return orderNo;
	}

	/**
	 * @param orderNo The orderNo to set.
	 */
	public void setOrderNo(BigDecimal orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * @return Returns the packageOid.
	 */
	public String getPackageOid() {
		return packageOid;
	}

	/**
	 * @param packageOid The packageOid to set.
	 */
	public void setPackageOid(String packageOid) {
		this.packageOid = packageOid;
	}

	/**
	 * @return Returns the sdrMbrUserCode.
	 */
	public String getSdrMbrUserCode() {
		return sdrMbrUserCode;
	}

	/**
	 * @param sdrMbrUserCode The sdrMbrUserCode to set.
	 */
	public void setSdrMbrUserCode(String sdrMbrUserCode) {
		this.sdrMbrUserCode = sdrMbrUserCode;
	}

	/**
	 * @return Returns the statusCode.
	 */
	public String getStatusCode() {
		return statusCode;
	}

	/**
	 * @param statusCode The statusCode to set.
	 */
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	/**
	 * @return Returns the msgFunctionOid.
	 */
	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	/**
	 * @param msgFunctionOid The msgFunctionOid to set.
	 */
	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	/**
	 * @return Returns the senderMbrId.
	 */
	public String getSenderMbrId() {
		return senderMbrId;
	}

	/**
	 * @param senderMbrId The senderMbrId to set.
	 */
	public void setSenderMbrId(String senderMbrId) {
		this.senderMbrId = senderMbrId;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DibsASTradeBatch))
			return false;
		DibsASTradeBatch castOther = (DibsASTradeBatch) other;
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
