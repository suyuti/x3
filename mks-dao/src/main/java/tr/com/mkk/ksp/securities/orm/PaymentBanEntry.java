package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "PAYMENT_BANS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class PaymentBanEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PAYMENT_BANS_REFNO")
	private BigDecimal paymentBansRefNo;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "PAYMENT_BANS_COMMENT")
	private String paymentBansComment;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "APP_USERCODE")
	private String appUserCode;

	@Column(name = "ENT_USERCODE")
	private String entUserCode;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "PAYMENT_BANS_DATE")
	private Date paymentBanDate;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_ID_OID")
	private String accountIdOid;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccountCodeOid;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[PAYMENT_BANS_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** full constructor */
	public PaymentBanEntry(BigDecimal paymentBansRefNo, BigDecimal amount, String paymentBansComment, String opStat, String recordStatus,
	        String appUserCode, String entUserCode, String mbrIdOid, String msgIdOid, Date paymentBanDate, String opType, String accountIdOid,
	        String subAccountCodeOid, String isinMicOid, String addDefCodeOid) {
		this.paymentBansRefNo = paymentBansRefNo;
		this.amount = amount;
		this.paymentBansComment = paymentBansComment;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.appUserCode = appUserCode;
		this.entUserCode = entUserCode;
		this.mbrIdOid = mbrIdOid;
		this.msgIdOid = msgIdOid;
		this.paymentBanDate = paymentBanDate;
		this.opType = opType;
		this.accountIdOid = accountIdOid;
		this.subAccountCodeOid = subAccountCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
	}

	/** default constructor */
	public PaymentBanEntry() {
	}

	/** minimal constructor */
	public PaymentBanEntry(BigDecimal amount, String opType, String accountIdOid, String subAccountCodeOid, String isinMicOid, String addDefCodeOid) {
		this.amount = amount;
		this.opType = opType;
		this.accountIdOid = accountIdOid;
		this.subAccountCodeOid = subAccountCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getPaymentBansRefNo() {
		return this.paymentBansRefNo;
	}

	public void setPaymentBansRefNo(BigDecimal paymentBansRefNo) {
		this.paymentBansRefNo = paymentBansRefNo;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPaymentBansComment() {
		return this.paymentBansComment;
	}

	public void setPaymentBansComment(String paymentBansComment) {
		this.paymentBansComment = paymentBansComment;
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

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getPaymentBanDate() {
		return this.paymentBanDate;
	}

	public void setPaymentBanDate(Date paymentBanDate) {
		this.paymentBanDate = paymentBanDate;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getAccountIdOid() {
		return this.accountIdOid;
	}

	public void setAccountIdOid(String accountIdOid) {
		this.accountIdOid = accountIdOid;
	}

	public String getSubAccountCodeOid() {
		return this.subAccountCodeOid;
	}

	public void setSubAccountCodeOid(String subAccountCodeOid) {
		this.subAccountCodeOid = subAccountCodeOid;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PaymentBanEntry))
			return false;
		PaymentBanEntry castOther = (PaymentBanEntry) other;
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
