package tr.com.mkk.ksp.retention.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "RETENTIONS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class RetentionEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_ID_OID")
	private String accIdOid;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "RETEN_REFNO")
	private BigDecimal retenRefNo;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "RETEN_COMMENT")
	private String retenComment;

	@Column(name = "CANCEL_REASON_CODE_OID")
	private String cancelReasonCodeOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "APP_USERCODE")
	private String appUserCode;

	@Column(name = "ENT_USERCODE")
	private String entUserCode;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RETEN_DATE")
	private Date retenDate;

	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[RETENTIONS_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** full constructor */
	public RetentionEntry(String accIdOid, String subAccCodeOid, String isinMicOid, String addDefCodeOid, BigDecimal retenRefNo, BigDecimal amount,
	        String retenComment, String cancelReasonCodeOid, String opStat, String recordStatus, String appUserCode, String entUserCode,
	        String msgIdOid, Date retenDate, String opType,    String mbrIdOid) {
		this.accIdOid = accIdOid;
		this.subAccCodeOid = subAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.retenRefNo = retenRefNo;
		this.amount = amount;
		this.retenComment = retenComment;
		this.cancelReasonCodeOid = cancelReasonCodeOid;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.appUserCode = appUserCode;
		this.entUserCode = entUserCode;
		this.msgIdOid = msgIdOid;
		this.retenDate = retenDate;
		this.opType = opType;
		this.mbrIdOid = mbrIdOid;
	}

	/** default constructor */
	public RetentionEntry() {
	}

	/** minimal constructor */
	public RetentionEntry(String accIdOid, String subAccCodeOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String msgIdOid,
	        String mbrIdOid) {
		this.accIdOid = accIdOid;
		this.subAccCodeOid = subAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.msgIdOid = msgIdOid;
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getSubAccCodeOid() {
		return this.subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getRetenRefNo() {
		return this.retenRefNo;
	}

	public void setRetenRefNo(BigDecimal retenRefNo) {
		this.retenRefNo = retenRefNo;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getRetenComment() {
		return this.retenComment;
	}

	public void setRetenComment(String retenComment) {
		this.retenComment = retenComment;
	}

	public String getCancelReasonCodeOid() {
		return this.cancelReasonCodeOid;
	}

	public void setCancelReasonCodeOid(String cancelReasonCodeOid) {
		this.cancelReasonCodeOid = cancelReasonCodeOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAppUserCode() {
		return this.appUserCode;
	}

	public void setAppUserCode(String appUserCode) {
		this.appUserCode = appUserCode;
	}

	public String getEntUserCode() {
		return this.entUserCode;
	}

	public void setEntUserCode(String entUserCode) {
		this.entUserCode = entUserCode;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getRetenDate() {
		return this.retenDate;
	}

	public void setRetenDate(Date retenDate) {
		this.retenDate = retenDate;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RetentionEntry))
			return false;
		RetentionEntry castOther = (RetentionEntry) other;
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
