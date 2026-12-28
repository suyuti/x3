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
@Table(name = "DENOMINATIONS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class DenominationLogs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [START_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "START_SERIALNO")
	private BigDecimal startSerialno;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [END_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "END_SERIALNO")
	private BigDecimal endSerialno;

	@Column(name = "SERIES")
	private String series;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [KUPUR] kolonu zorunlu bir alandır.")
	@Column(name = "KUPUR")
	private BigDecimal kupur;

	@Column(name = "NOMINEE_BEARER")
	private String nomineeBearer;

	@Column(name = "DIVIDENT_COUPONNO")
	private BigDecimal dividentCouponno;

	@Column(name = "PREEMPTIVE_COUPONNO")
	private BigDecimal preemptiveCouponno;

	@Column(name = "CANCEL_STAT")
	private String cancelStat;

	@Column(name = "DESTRUCTION_STAT")
	private String destructionStat;

	@Column(name = "DEMATERIALIZATION_STAT")
	private String dematerializationStat;

	@Column(name = "CMB_REC_STAT")
	private String cmbRecStat;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "PAYMENT_BAN_STAT")
	private String paymentBanStat;

	@Column(name = "OPPOSE_ID_OID")
	private String opposeIdOid;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "PAYMENT_BAN_STAT_DESC")
	private String paymentBanStatDesc;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "MSG_PURPOSE")
	private String msgPurpose;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [LOG_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "LOG_DATE")
	private Date logDate;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "MBR_USERCODE")
	private String mbrUserCode;

	@NotNull(message = "[DENOMINATIONS_LOGS] tablosundaki [STATUS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS_CODE")
	private String statusCode;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DenominationLogs(String isinOid, BigDecimal startSerialno, BigDecimal endSerialno, String series, String seriesGroup, BigDecimal kupur,
	        String nomineeBearer, BigDecimal dividentCouponno, BigDecimal preemptiveCouponno, String cancelStat, String destructionStat,
	        String dematerializationStat, String cmbRecStat, BigDecimal amount, String addDefCodeOid, String paymentBanStat, String opposeIdOid,
	        String currCodeOid, String paymentBanStatDesc, String msgIdOid, String msgFunctionOid, String msgPurpose, Date logDate, String opStat,
	        String mbrUserCode, String recordStatus, String statusCode) {
		this.isinOid = isinOid;
		this.startSerialno = startSerialno;
		this.endSerialno = endSerialno;
		this.series = series;
		this.seriesGroup = seriesGroup;
		this.kupur = kupur;
		this.nomineeBearer = nomineeBearer;
		this.dividentCouponno = dividentCouponno;
		this.preemptiveCouponno = preemptiveCouponno;
		this.cancelStat = cancelStat;
		this.destructionStat = destructionStat;
		this.dematerializationStat = dematerializationStat;
		this.cmbRecStat = cmbRecStat;
		this.amount = amount;
		this.addDefCodeOid = addDefCodeOid;
		this.paymentBanStat = paymentBanStat;
		this.opposeIdOid = opposeIdOid;
		this.currCodeOid = currCodeOid;
		this.paymentBanStatDesc = paymentBanStatDesc;
		this.msgIdOid = msgIdOid;
		this.msgFunctionOid = msgFunctionOid;
		this.msgPurpose = msgPurpose;
		this.logDate = logDate;
		this.opStat = opStat;
		this.mbrUserCode = mbrUserCode;
		this.statusCode = statusCode;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DenominationLogs() {
	}

	/** minimal constructor */
	public DenominationLogs(String isinOid, BigDecimal startSerialno, BigDecimal endSerialno, BigDecimal kupur, Date logDate, String opStat,
	        String statusCode) {
		this.isinOid = isinOid;
		this.startSerialno = startSerialno;
		this.endSerialno = endSerialno;
		this.kupur = kupur;
		this.logDate = logDate;
		this.opStat = opStat;
		this.statusCode = statusCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public BigDecimal getStartSerialno() {
		return this.startSerialno;
	}

	public void setStartSerialno(BigDecimal startSerialno) {
		this.startSerialno = startSerialno;
	}

	public BigDecimal getEndSerialno() {
		return this.endSerialno;
	}

	public void setEndSerialno(BigDecimal endSerialno) {
		this.endSerialno = endSerialno;
	}

	public String getSeries() {
		return this.series;
	}

	public void setSeries(String series) {
		this.series = series;
	}

	public String getSeriesGroup() {
		return this.seriesGroup;
	}

	public void setSeriesGroup(String seriesGroup) {
		this.seriesGroup = seriesGroup;
	}

	public BigDecimal getKupur() {
		return this.kupur;
	}

	public void setKupur(BigDecimal kupur) {
		this.kupur = kupur;
	}

	public String getNomineeBearer() {
		return this.nomineeBearer;
	}

	public void setNomineeBearer(String nomineeBearer) {
		this.nomineeBearer = nomineeBearer;
	}

	public BigDecimal getDividentCouponno() {
		return this.dividentCouponno;
	}

	public void setDividentCouponno(BigDecimal dividentCouponno) {
		this.dividentCouponno = dividentCouponno;
	}

	public BigDecimal getPreemptiveCouponno() {
		return this.preemptiveCouponno;
	}

	public void setPreemptiveCouponno(BigDecimal preemptiveCouponno) {
		this.preemptiveCouponno = preemptiveCouponno;
	}

	public String getCancelStat() {
		return this.cancelStat;
	}

	public void setCancelStat(String cancelStat) {
		this.cancelStat = cancelStat;
	}

	public String getDestructionStat() {
		return this.destructionStat;
	}

	public void setDestructionStat(String destructionStat) {
		this.destructionStat = destructionStat;
	}

	public String getDematerializationStat() {
		return this.dematerializationStat;
	}

	public void setDematerializationStat(String dematerializationStat) {
		this.dematerializationStat = dematerializationStat;
	}

	public String getCmbRecStat() {
		return this.cmbRecStat;
	}

	public void setCmbRecStat(String cmbRecStat) {
		this.cmbRecStat = cmbRecStat;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getPaymentBanStat() {
		return this.paymentBanStat;
	}

	public void setPaymentBanStat(String paymentBanStat) {
		this.paymentBanStat = paymentBanStat;
	}

	public String getOpposeIdOid() {
		return this.opposeIdOid;
	}

	public void setOpposeIdOid(String opposeIdOid) {
		this.opposeIdOid = opposeIdOid;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public String getPaymentBanStatDesc() {
		return this.paymentBanStatDesc;
	}

	public void setPaymentBanStatDesc(String paymentBanStatDesc) {
		this.paymentBanStatDesc = paymentBanStatDesc;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getMsgPurpose() {
		return this.msgPurpose;
	}

	public void setMsgPurpose(String msgPurpose) {
		this.msgPurpose = msgPurpose;
	}

	public Date getLogDate() {
		return this.logDate;
	}

	public void setLogDate(Date logDate) {
		this.logDate = logDate;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getStatusCode() {
		return this.statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getMbrUserCode() {
		return this.mbrUserCode;
	}

	public void setMbrUserCode(String mbrUserCode) {
		this.mbrUserCode = mbrUserCode;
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
		if (!(other instanceof DenominationLogs))
			return false;
		DenominationLogs castOther = (DenominationLogs) other;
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
