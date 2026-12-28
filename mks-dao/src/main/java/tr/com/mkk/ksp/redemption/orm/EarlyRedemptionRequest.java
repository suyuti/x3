package tr.com.mkk.ksp.redemption.orm;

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

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ERKEN_ITFA_TALEPLERI")
@Where(clause = "RECORD_STATUS='A'")
public class EarlyRedemptionRequest implements Serializable, Cloneable {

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
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String accIdOid;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccOid;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "REQUEST_DATE")
	private Date requestDate;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "AP_FLAG")
	private String apFlag;

	/** nullable persistent field */
	@Column(name = "EXPLANATION")
	private String explanation;

	/** nullable persistent field */
	@Column(name = "MBR_USER_OID")
	private String mbrUserOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [REF_KEY] kolonu zorunlu bir alandır.")
	@Column(name = "REF_KEY")
	private BigDecimal refKey;

	@NotNull(message = "[ERKEN_ITFA_TALEPLERI] tablosundaki [IH_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "IH_MBR_ID_OID")
	private String ihMbrIdOid;

	/** full constructor */
	public EarlyRedemptionRequest(String mbrIdOid, String accIdOid, String subAccOid, String addDefCodeOid, String isinMicOid, BigDecimal amount,
	        Date requestDate, String opType, String opStat, String msgIdOid, String apFlag, String explanation, String mbrUserOid,
	        String recordStatus, BigDecimal refKey, String ihMbrIdOid) {
		this.mbrIdOid = mbrIdOid;
		this.accIdOid = accIdOid;
		this.subAccOid = subAccOid;
		this.addDefCodeOid = addDefCodeOid;
		this.isinMicOid = isinMicOid;
		this.amount = amount;
		this.requestDate = requestDate;
		this.opType = opType;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
		this.apFlag = apFlag;
		this.explanation = explanation;
		this.mbrUserOid = mbrUserOid;
		this.recordStatus = recordStatus;
		this.refKey = refKey;
		this.ihMbrIdOid = ihMbrIdOid;
	}

	/** default constructor */
	public EarlyRedemptionRequest() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getSubAccOid() {
		return this.subAccOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setSubAccOid(String subAccOid) {
		this.subAccOid = subAccOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Date getRequestDate() {
		return this.requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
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

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getApFlag() {
		return this.apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getMbrUserOid() {
		return this.mbrUserOid;
	}

	public void setMbrUserOid(String mbrUserOid) {
		this.mbrUserOid = mbrUserOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getRefKey() {
		return refKey;
	}

	public void setRefKey(BigDecimal refKey) {
		this.refKey = refKey;
	}

	public String getIhMbrIdOid() {
		return ihMbrIdOid;
	}

	public void setIhMbrIdOid(String ihMbrIdOid) {
		this.ihMbrIdOid = ihMbrIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EarlyRedemptionRequest))
			return false;
		EarlyRedemptionRequest castOther = (EarlyRedemptionRequest) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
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

}
