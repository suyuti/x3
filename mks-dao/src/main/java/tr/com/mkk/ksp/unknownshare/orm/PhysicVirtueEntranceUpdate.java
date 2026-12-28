package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_DEMATERIAL_UPDATE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class PhysicVirtueEntranceUpdate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "REF_NO")
	private BigDecimal refNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [DEMAT_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "DEMAT_REF_NO")
	private BigDecimal dematRefNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [SEC_DEMAT_ENTRY_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_DEMAT_ENTRY_OID")
	private String secDematOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [INV_ACC_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_ACC_NO_OID")
	private String invAccNoOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [SERIES] kolonu zorunlu bir alandır.")
	@Column(name = "SERIES")
	private String orderName;

	@Column(name = "SERIES_GROUP")
	private String orderGroup;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [NOMINEE_BEARER] kolonu zorunlu bir alandır.")
	@Column(name = "NOMINEE_BEARER")
	private String toBearerOrToName;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [DIVIDENT_COUPONNO] kolonu zorunlu bir alandır.")
	@Column(name = "DIVIDENT_COUPONNO")
	private String divCouponNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [PREEMPTIVE_COUPONNO] kolonu zorunlu bir alandır.")
	@Column(name = "PREEMPTIVE_COUPONNO")
	private String priorCouponNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [KUPUR] kolonu zorunlu bir alandır.")
	@Column(name = "KUPUR")
	private BigDecimal shareName;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currencyOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [START_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "START_SERIALNO")
	private BigDecimal startSrNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [END_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "END_SERIALNO")
	private BigDecimal endSrNo;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [STATUS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS_CODE")
	private String statusCode;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [ENTRY_MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveCancelMsgOid;

	@NotNull(message = "[SEC_DEMATERIAL_UPDATE_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getSecDematOid() {
		return secDematOid;
	}

	public void setSecDematOid(String secDematOid) {
		this.secDematOid = secDematOid;
	}

	public String getAddDefOid() {
		return addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getApproveCancelMsgOid() {
		return approveCancelMsgOid;
	}

	public void setApproveCancelMsgOid(String approveCancelMsgOid) {
		this.approveCancelMsgOid = approveCancelMsgOid;
	}

	public String getCurrencyOid() {
		return currencyOid;
	}

	public void setCurrencyOid(String currencyOid) {
		this.currencyOid = currencyOid;
	}

	public BigDecimal getDematRefNo() {
		return dematRefNo;
	}

	public void setDematRefNo(BigDecimal dematRefNo) {
		this.dematRefNo = dematRefNo;
	}

	public String getDivCouponNo() {
		return divCouponNo;
	}

	public void setDivCouponNo(String divCouponNo) {
		this.divCouponNo = divCouponNo;
	}

	public BigDecimal getEndSrNo() {
		return endSrNo;
	}

	public void setEndSrNo(BigDecimal endSrNo) {
		this.endSrNo = endSrNo;
	}

	public String getEntryMsgOid() {
		return entryMsgOid;
	}

	public void setEntryMsgOid(String entryMsgOid) {
		this.entryMsgOid = entryMsgOid;
	}

	public String getInvAccNoOid() {
		return invAccNoOid;
	}

	public void setInvAccNoOid(String invAccNoOid) {
		this.invAccNoOid = invAccNoOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOrderGroup() {
		return orderGroup;
	}

	public void setOrderGroup(String orderGroup) {
		this.orderGroup = orderGroup;
	}

	public String getOrderName() {
		return orderName;
	}

	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}

	public String getPriorCouponNo() {
		return priorCouponNo;
	}

	public void setPriorCouponNo(String priorCouponNo) {
		this.priorCouponNo = priorCouponNo;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getRefNo() {
		return refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public BigDecimal getShareName() {
		return shareName;
	}

	public void setShareName(BigDecimal shareName) {
		this.shareName = shareName;
	}

	public BigDecimal getStartSrNo() {
		return startSrNo;
	}

	public void setStartSrNo(BigDecimal startSrNo) {
		this.startSrNo = startSrNo;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getToBearerOrToName() {
		return toBearerOrToName;
	}

	public void setToBearerOrToName(String toBearerOrToName) {
		this.toBearerOrToName = toBearerOrToName;
	}

}
