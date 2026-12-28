package tr.com.mkk.ksp.unknownshare.orm;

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
@Table(name = "YTM_TRANSFER_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class YtmTransferEntrance implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "START_SERIALNO")
	private BigDecimal startSrNo;

	@Column(name = "END_SERIALNO")
	private BigDecimal endSrNo;

	@Column(name = "SERIES")
	private String orderName;

	@Column(name = "SERIES_GROUP")
	private String orderGroup;

	@Column(name = "DIVIDENT_COUPONNO")
	private String divCouponNo;

	@Column(name = "PREEMPTIVE_COUPONNO")
	private String priorCouponNo;

	@Column(name = "KUPUR")
	private BigDecimal shareName;

	@Column(name = "NOMINEE_BEARER")
	private String toBearerOrToName;

	@NotNull(message = "[YTM_TRANSFER_ENTRIES] tablosundaki [DEMAT_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "DEMAT_REF_NO")
	private BigDecimal refNo;

	@NotNull(message = "[YTM_TRANSFER_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ENTRY_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entryDate;

	@Column(name = "UPDATE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String updateDate;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "CURR_CODE_OID")
	private String currencyOid;

	@Column(name = "ORDER_COUNT")
	private long orderCount;

	@Column(name = "STAT_DESC")
	private String statDesc;

	@Column(name = "DIVIDENT_DEFICIENT_COUPONNO")
	private String divDeficientCouponNo;

	@Column(name = "DIVIDENT_EXTRA_COUPONNO")
	private String divExtraCouponNo;

	@Column(name = "PREEMPTIVE_DEFICIENT_COUPONNO")
	private String preDeficientCouponNo;

	@Column(name = "PREEMPTIVE_EXTRA_COUPONNO")
	private String preExtraCouponNo;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "MERNIS")
	private BigDecimal mernis;

	@Column(name = "VKN")
	private BigDecimal vkn;

	@Column(name = "REGISTRY_NO_OID")
	private String regNoOid;

	public String getStatDesc() {
		return statDesc;
	}

	public void setStatDesc(String statDesc) {
		this.statDesc = statDesc;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getMernis() {
		return mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public BigDecimal getVkn() {
		return vkn;
	}

	public void setVkn(BigDecimal vkn) {
		this.vkn = vkn;
	}

	public String getRegNoOid() {
		return regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	/**
	 * @return Returns the currencyOid.
	 */
	public String getCurrencyOid() {
		return currencyOid;
	}

	/**
	 * @param currencyOid The currencyOid to set.
	 */
	public void setCurrencyOid(String currencyOid) {
		this.currencyOid = currencyOid;
	}

	/** full constructor */
	public YtmTransferEntrance(String msgIdOid, BigDecimal msgSeqNo, String mbrIdOid, String invAccNoOid, String invSubAccIdOid, String isinMicOid,
	        String addDefOid, BigDecimal amount, BigDecimal startSrNo, BigDecimal endSrNo, String orderName, String orderGroup, String divCouponNo,
	        String priorCouponNo, BigDecimal shareName, String toBearerOrToName, BigDecimal refNo, String opStat, String recordStatus,
	        long orderCount, String entryDate, String dDeficientCouponNo, String dExtraCouponNo, String pDeficientCouponNo, String pExtraCouponNo) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.isinMicOid = isinMicOid;
		this.addDefOid = addDefOid;
		this.amount = amount;
		this.startSrNo = startSrNo;
		this.endSrNo = endSrNo;
		this.orderName = orderName;
		this.orderGroup = orderGroup;
		this.divCouponNo = divCouponNo;
		this.priorCouponNo = priorCouponNo;
		this.shareName = shareName;
		this.toBearerOrToName = toBearerOrToName;
		this.refNo = refNo;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.orderCount = orderCount;
		this.entryDate = entryDate;
		this.divDeficientCouponNo = dDeficientCouponNo;
		this.divExtraCouponNo = dExtraCouponNo;
		this.preDeficientCouponNo = pDeficientCouponNo;
		this.preExtraCouponNo = pExtraCouponNo;
	}

	/** default constructor */
	public YtmTransferEntrance() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getStartSrNo() {
		return this.startSrNo;
	}

	public void setStartSrNo(BigDecimal startSrNo) {
		this.startSrNo = startSrNo;
	}

	public BigDecimal getEndSrNo() {
		return this.endSrNo;
	}

	public void setEndSrNo(BigDecimal endSrNo) {
		this.endSrNo = endSrNo;
	}

	public String getOrderName() {
		return this.orderName;
	}

	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}

	public String getOrderGroup() {
		return this.orderGroup;
	}

	public void setOrderGroup(String orderGroup) {
		this.orderGroup = orderGroup;
	}

	public String getDivCouponNo() {
		return this.divCouponNo;
	}

	public void setDivCouponNo(String divCouponNo) {
		this.divCouponNo = divCouponNo;
	}

	public String getPriorCouponNo() {
		return this.priorCouponNo;
	}

	public void setPriorCouponNo(String priorCouponNo) {
		this.priorCouponNo = priorCouponNo;
	}

	public BigDecimal getShareName() {
		return this.shareName;
	}

	public void setShareName(BigDecimal shareName) {
		this.shareName = shareName;
	}

	public String getToBearerOrToName() {
		return this.toBearerOrToName;
	}

	public void setToBearerOrToName(String toBearerOrToName) {
		this.toBearerOrToName = toBearerOrToName;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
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

	public String getDivDeficientCouponNo() {
		return divDeficientCouponNo;
	}

	public void setDivDeficientCouponNo(String divDeficientCouponNo) {
		this.divDeficientCouponNo = divDeficientCouponNo;
	}

	public String getDivExtraCouponNo() {
		return divExtraCouponNo;
	}

	public void setDivExtraCouponNo(String divExtraCouponNo) {
		this.divExtraCouponNo = divExtraCouponNo;
	}

	public String getPreDeficientCouponNo() {
		return preDeficientCouponNo;
	}

	public void setPreDeficientCouponNo(String preDeficientCouponNo) {
		this.preDeficientCouponNo = preDeficientCouponNo;
	}

	public String getPreExtraCouponNo() {
		return preExtraCouponNo;
	}

	public void setPreExtraCouponNo(String preExtraCouponNo) {
		this.preExtraCouponNo = preExtraCouponNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof YtmTransferEntrance))
			return false;
		YtmTransferEntrance castOther = (YtmTransferEntrance) other;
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
	 * @return Returns the approveDate.
	 */
	public String getApprovalDate() {
		return approvalDate;
	}

	/**
	 * @param approveDate The approveDate to set.
	 */
	public void setApprovalDate(String approveDate) {
		this.approvalDate = approveDate;
	}

	public long getOrderCount() {
		return orderCount;
	}

	public void setOrderCount(long orderCount) {
		this.orderCount = orderCount;
	}

	public String getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}

	public String getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(String entryDate) {
		this.entryDate = entryDate;
	}

	public String getIssuerMbrIdOid() {
		return issuerMbrIdOid;
	}

	public void setIssuerMbrIdOid(String issuerMbrIdOid) {
		this.issuerMbrIdOid = issuerMbrIdOid;
	}

}
