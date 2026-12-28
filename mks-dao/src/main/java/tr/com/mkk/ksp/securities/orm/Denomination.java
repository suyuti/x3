package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "DENOMINATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class Denomination implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DENOMINATIONS] tablosundaki [START_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "START_SERIALNO")
	private BigDecimal startSerialno;

	@NotNull(message = "[DENOMINATIONS] tablosundaki [END_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "END_SERIALNO")
	private BigDecimal endSerialno;

	@Column(name = "SERIES")
	private String series;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@NotNull(message = "[DENOMINATIONS] tablosundaki [KUPUR] kolonu zorunlu bir alandır.")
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

	@Column(name = "PAYMENT_BAN_STAT")
	private String paymentBanStat;

	@Column(name = "CURR_CODE_OID")
	private String currCode;

	@Column(name = "OPPOSE_ID_OID")
	private String opposeIdOid;

	@NotNull(message = "[DENOMINATIONS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isin;

	@Column(name = "ADD_DEF_CODE_OID")
	private String secAdditionalDef;

	@Column(name = "PAYMENT_BAN_STAT_DESC")
	private String paymentBanStatDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Denomination(BigDecimal startSerialno, BigDecimal endSerialno, String series, String seriesGroup, BigDecimal kupur, String nomineeBearer,
	        BigDecimal dividentCouponno, BigDecimal preemptiveCouponno, String cancelStat, String destructionStat, String dematerializationStat,
	        String cmbRecStat, BigDecimal amount, String paymentBanStat, String currCode, String opposeIdOid, String isin, String secAdditionalDef,
	        String paymentBanStatDesc, String recordStatus) {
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
		this.paymentBanStat = paymentBanStat;
		this.currCode = currCode;
		this.opposeIdOid = opposeIdOid;
		this.isin = isin;
		this.secAdditionalDef = secAdditionalDef;
		this.paymentBanStatDesc = paymentBanStatDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public Denomination() {
	}

	/** minimal constructor */
	public Denomination(BigDecimal startSerialno, BigDecimal endSerialno, BigDecimal kupur) {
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

	public String getPaymentBanStat() {
		return this.paymentBanStat;
	}

	public void setPaymentBanStat(String paymentBanStat) {
		this.paymentBanStat = paymentBanStat;
	}

	public String getCurrCode() {
		return this.currCode;
	}

	public void setCurrCode(String currCode) {
		this.currCode = currCode;
	}

	public String getOpposeIdOid() {
		return this.opposeIdOid;
	}

	public void setOpposeIdOid(String opposeIdOid) {
		this.opposeIdOid = opposeIdOid;
	}

	public String getIsin() {
		return this.isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getSecAdditionalDef() {
		return this.secAdditionalDef;
	}

	public void setSecAdditionalDef(String secAdditionalDef) {
		this.secAdditionalDef = secAdditionalDef;
	}

	public String getPaymentBanStatDesc() {
		return this.paymentBanStatDesc;
	}

	public void setPaymentBanStatDesc(String paymentBanStatDesc) {
		this.paymentBanStatDesc = paymentBanStatDesc;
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
		if (!(other instanceof Denomination))
			return false;
		Denomination castOther = (Denomination) other;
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
