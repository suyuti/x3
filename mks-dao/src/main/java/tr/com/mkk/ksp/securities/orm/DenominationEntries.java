package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "DENOMINATION_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class DenominationEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "REF_NO")
	private String refNo;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [STATUS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS_CODE")
	private String statusCode;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [ENTRY_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entryDate;

	@Column(name = "OPERATION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String operationDate;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [ENTRY_MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_MBR_USERCODE_OID")
	private String entryMbrUserCodeOid;

	@Column(name = "OP_MBR_USERCODE_OID")
	private String opMbrUserCodeOid;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [START_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "START_SERIALNO")
	private BigDecimal startSerialno;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [END_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "END_SERIALNO")
	private BigDecimal endSerialno;

	@Column(name = "SERIES")
	private String series;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@NotNull(message = "[DENOMINATION_ENTRIES] tablosundaki [KUPUR] kolonu zorunlu bir alandır.")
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

	@Column(name = "PAYMENT_BAN_STAT_DESC")
	private String paymentBanStatDesc;

	@Column(name = "OPPOSE_ID_OID")
	private String opposeIdOid;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "NOMINAL")
	private BigDecimal nominal;

	@Column(name = "DENOM_OID")
	private String denomOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DenominationEntries(String refNo, String statusCode, String entryDate, String operationDate, String entryMbrUserCodeOid,
	        String opMbrUserCodeOid, String isinOid, BigDecimal startSerialno, BigDecimal endSerialno, String series, String seriesGroup,
	        BigDecimal kupur, String nomineeBearer, BigDecimal dividentCouponno, BigDecimal preemptiveCouponno, String cancelStat,
	        String destructionStat, String dematerializationStat, String cmbRecStat, BigDecimal amount, String addDefCodeOid, String paymentBanStat,
	        String opposeIdOid, String currCodeOid, String recordStatus, String paymentBanStatDesc, String denomOid) {
		this.refNo = refNo;
		this.statusCode = statusCode;
		this.entryDate = entryDate;
		this.operationDate = operationDate;
		this.entryMbrUserCodeOid = entryMbrUserCodeOid;
		this.opMbrUserCodeOid = opMbrUserCodeOid;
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
		this.recordStatus = recordStatus;
		this.paymentBanStatDesc = paymentBanStatDesc;
		this.denomOid = denomOid;
	}

	/** default constructor */
	public DenominationEntries() {
	}

	/**
	 * @return Returns the nominal.
	 */
	public BigDecimal getNominal() {
		return this.nominal;
	}

	/**
	 * @param nominal The nominal to set.
	 */
	public void setNominal(BigDecimal nominal) {
		this.nominal = nominal;
	}

	/** minimal constructor */
	public DenominationEntries(BigDecimal startSerialno, BigDecimal endSerialno, BigDecimal kupur) {
		this.startSerialno = startSerialno;
		this.endSerialno = endSerialno;
		this.kupur = kupur;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getStatusCode() {
		return this.statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(String entryDate) {
		this.entryDate = entryDate;
	}

	public String getOperationDate() {
		return this.operationDate;
	}

	public void setOperationDate(String operationDate) {
		this.operationDate = operationDate;
	}

	public String getEntryMbrUserCodeOid() {
		return this.entryMbrUserCodeOid;
	}

	public void setEntryMbrUserCodeOid(String entryMbrUserCodeOid) {
		this.entryMbrUserCodeOid = entryMbrUserCodeOid;
	}

	public String getOpMbrUserCodeOid() {
		return this.opMbrUserCodeOid;
	}

	public void setOpMbrUserCodeOid(String opMbrUserCodeOid) {
		this.opMbrUserCodeOid = opMbrUserCodeOid;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getPaymentBanStatDesc() {
		return paymentBanStatDesc;
	}

	public void setPaymentBanStatDesc(String paymentBanStatDesc) {
		this.paymentBanStatDesc = paymentBanStatDesc;
	}

	public String getDenomOid() {
		return denomOid;
	}

	public void setDenomOid(String denomOid) {
		this.denomOid = denomOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DenominationEntries))
			return false;
		DenominationEntries castOther = (DenominationEntries) other;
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
