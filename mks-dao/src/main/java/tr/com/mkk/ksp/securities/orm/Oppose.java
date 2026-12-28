package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "OPPOSES")
@Where(clause = "RECORD_STATUS='A'")
public class Oppose implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "NOTIF_DATE")
	@Convert(converter = DateStringConverter.class)
	private String notificationDate;

	@Column(name = "COURT_NAME")
	private String courtName;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@Column(name = "TOTAL_AMOUNT")
	private BigDecimal totalAmount;

	@Column(name = "OPPOSE_REFNO")
	private BigDecimal opposeRefNo;

	@Column(name = "FILE_NO")
	private String fileNo;

	@Column(name = "OPPOSE_STAT")
	private String statCode;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "DEN_OBJID")
	private String denomOid;

	@Column(name = "DEN_ISIN_OID")
	private String denIsinOid;

	@Column(name = "DEN_START_SERIALNO")
	private BigDecimal denStartSerialNo;

	@Column(name = "DEN_END_SERIALNO")
	private BigDecimal denEndSerialNo;

	@Column(name = "DEN_SERIES")
	private String denSeries;

	@Column(name = "DEN_SERIES_GROUP")
	private String denSeriesGroup;

	@Column(name = "DEN_KUPUR")
	private BigDecimal denKupur;

	@Column(name = "DEN_NOMINEE_BEARER")
	private String denNomineeBearer;

	@Column(name = "DEN_DIVIDENT_COUPONNO")
	private String denDividentCouponno;

	@Column(name = "DEN_PREEMPTIVE_COUPONNO")
	private String denPreemptiveCouponno;

	@Column(name = "DEN_CIRCULATION_STAT")
	private String denCirculationStat;

	@Column(name = "DEN_DESTRUCTION_STAT")
	private String denDestructionStat;

	@Column(name = "DEN_DEMATERIALIZATION_STAT")
	private String denDematerializationStat;

	@Column(name = "DEN_CMB_REC_STAT")
	private String denCmbRecStat;

	@Column(name = "DEN_AMOUNT")
	private BigDecimal denAmount;

	@Column(name = "DEN_ADD_DEF_CODE_OID")
	private String denAddefCodeOid;

	@Column(name = "DEN_PAYMENT_BAN_STAT")
	private String denPaymentBanStat;

	@Column(name = "DEN_CURR_CODE_OID")
	private String denCurrCodeOid;

	@Column(name = "SEC_STAT")
	private String secStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Oppose(String notificationDate, String courtName, String mbrIdOid, String isinOid, String addDefOid, String invAccIdOid,
	        BigDecimal totalAmount, BigDecimal opposeRefNo, String statCode, String fileNo, String secStat) {
		this.notificationDate = notificationDate;
		this.courtName = courtName;
		this.mbrIdOid = mbrIdOid;
		this.isinOid = isinOid;
		this.addDefOid = addDefOid;
		this.invAccIdOid = invAccIdOid;
		this.totalAmount = totalAmount;
		this.opposeRefNo = opposeRefNo;
		this.statCode = statCode;
		this.fileNo = fileNo;
		this.secStat = secStat;
	}

	/** default constructor */
	public Oppose() {
	}

	/**
	 * @return Returns the addDefOid.
	 */
	public String getAddDefOid() {
		return addDefOid;
	}

	/**
	 * @param addDefOid The addDefOid to set.
	 */
	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	/**
	 * @return Returns the courtName.
	 */
	public String getCourtName() {
		return courtName;
	}

	/**
	 * @param courtName The courtName to set.
	 */
	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}

	/**
	 * @return Returns the denAddefCodeOid.
	 */
	public String getDenAddefCodeOid() {
		return denAddefCodeOid;
	}

	/**
	 * @param denAddefCodeOid The denAddefCodeOid to set.
	 */
	public void setDenAddefCodeOid(String denAddefCodeOid) {
		this.denAddefCodeOid = denAddefCodeOid;
	}

	/**
	 * @return Returns the denAmount.
	 */
	public BigDecimal getDenAmount() {
		return denAmount;
	}

	/**
	 * @param denAmount The denAmount to set.
	 */
	public void setDenAmount(BigDecimal denAmount) {
		this.denAmount = denAmount;
	}

	/**
	 * @return Returns the denCirculationStat.
	 */
	public String getDenCirculationStat() {
		return denCirculationStat;
	}

	/**
	 * @param denCirculationStat The denCirculationStat to set.
	 */
	public void setDenCirculationStat(String denCirculationStat) {
		this.denCirculationStat = denCirculationStat;
	}

	/**
	 * @return Returns the denCmbRecStat.
	 */
	public String getDenCmbRecStat() {
		return denCmbRecStat;
	}

	/**
	 * @param denCmbRecStat The denCmbRecStat to set.
	 */
	public void setDenCmbRecStat(String denCmbRecStat) {
		this.denCmbRecStat = denCmbRecStat;
	}

	/**
	 * @return Returns the denCurrCodeOid.
	 */
	public String getDenCurrCodeOid() {
		return denCurrCodeOid;
	}

	/**
	 * @param denCurrCodeOid The denCurrCodeOid to set.
	 */
	public void setDenCurrCodeOid(String denCurrCodeOid) {
		this.denCurrCodeOid = denCurrCodeOid;
	}

	/**
	 * @return Returns the denDematerializationStat.
	 */
	public String getDenDematerializationStat() {
		return denDematerializationStat;
	}

	/**
	 * @param denDematerializationStat The denDematerializationStat to set.
	 */
	public void setDenDematerializationStat(String denDematerializationStat) {
		this.denDematerializationStat = denDematerializationStat;
	}

	/**
	 * @return Returns the denDestructionStat.
	 */
	public String getDenDestructionStat() {
		return denDestructionStat;
	}

	/**
	 * @param denDestructionStat The denDestructionStat to set.
	 */
	public void setDenDestructionStat(String denDestructionStat) {
		this.denDestructionStat = denDestructionStat;
	}

	/**
	 * @return Returns the denDividentCouponno.
	 */
	public String getDenDividentCouponno() {
		return denDividentCouponno;
	}

	/**
	 * @param denDividentCouponno The denDividentCouponno to set.
	 */
	public void setDenDividentCouponno(String denDividentCouponno) {
		this.denDividentCouponno = denDividentCouponno;
	}

	/**
	 * @return Returns the denEndSerialno.
	 */
	public BigDecimal getDenEndSerialNo() {
		return denEndSerialNo;
	}

	/**
	 * @param denEndSerialno The denEndSerialno to set.
	 */
	public void setDenEndSerialNo(BigDecimal denEndSerialNo) {
		this.denEndSerialNo = denEndSerialNo;
	}

	/**
	 * @return Returns the denIsinOid.
	 */
	public String getDenIsinOid() {
		return denIsinOid;
	}

	/**
	 * @param denIsinOid The denIsinOid to set.
	 */
	public void setDenIsinOid(String denIsinOid) {
		this.denIsinOid = denIsinOid;
	}

	/**
	 * @return Returns the denKupur.
	 */
	public BigDecimal getDenKupur() {
		return denKupur;
	}

	/**
	 * @param denKupur The denKupur to set.
	 */
	public void setDenKupur(BigDecimal denKupur) {
		this.denKupur = denKupur;
	}

	/**
	 * @return Returns the denNomineeBearer.
	 */
	public String getDenNomineeBearer() {
		return denNomineeBearer;
	}

	/**
	 * @param denNomineeBearer The denNomineeBearer to set.
	 */
	public void setDenNomineeBearer(String denNomineeBearer) {
		this.denNomineeBearer = denNomineeBearer;
	}

	/**
	 * @return Returns the denomOid.
	 */
	public String getDenomOid() {
		return denomOid;
	}

	/**
	 * @param denomOid The denomOid to set.
	 */
	public void setDenomOid(String denomOid) {
		this.denomOid = denomOid;
	}

	/**
	 * @return Returns the denPaymentBanStat.
	 */
	public String getDenPaymentBanStat() {
		return denPaymentBanStat;
	}

	/**
	 * @param denPaymentBanStat The denPaymentBanStat to set.
	 */
	public void setDenPaymentBanStat(String denPaymentBanStat) {
		this.denPaymentBanStat = denPaymentBanStat;
	}

	/**
	 * @return Returns the denPreemptiveCouponno.
	 */
	public String getDenPreemptiveCouponno() {
		return denPreemptiveCouponno;
	}

	/**
	 * @param denPreemptiveCouponno The denPreemptiveCouponno to set.
	 */
	public void setDenPreemptiveCouponno(String denPreemptiveCouponno) {
		this.denPreemptiveCouponno = denPreemptiveCouponno;
	}

	/**
	 * @return Returns the denSeries.
	 */
	public String getDenSeries() {
		return denSeries;
	}

	/**
	 * @param denSeries The denSeries to set.
	 */
	public void setDenSeries(String denSeries) {
		this.denSeries = denSeries;
	}

	/**
	 * @return Returns the denSeriesGroup.
	 */
	public String getDenSeriesGroup() {
		return denSeriesGroup;
	}

	/**
	 * @param denSeriesGroup The denSeriesGroup to set.
	 */
	public void setDenSeriesGroup(String denSeriesGroup) {
		this.denSeriesGroup = denSeriesGroup;
	}

	/**
	 * @return Returns the denStartSerialno.
	 */
	public BigDecimal getDenStartSerialNo() {
		return denStartSerialNo;
	}

	/**
	 * @param denStartSerialno The denStartSerialno to set.
	 */
	public void setDenStartSerialNo(BigDecimal denStartSerialNo) {
		this.denStartSerialNo = denStartSerialNo;
	}

	/**
	 * @return Returns the fileNo.
	 */
	public String getFileNo() {
		return fileNo;
	}

	/**
	 * @param fileNo The fileNo to set.
	 */
	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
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
	 * @return Returns the isinOid.
	 */
	public String getIsinOid() {
		return isinOid;
	}

	/**
	 * @param isinOid The isinOid to set.
	 */
	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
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
	 * @return Returns the notificationDate.
	 */
	public String getNotificationDate() {
		return notificationDate;
	}

	/**
	 * @param notificationDate The notificationDate to set.
	 */
	public void setNotificationDate(String notificationDate) {
		this.notificationDate = notificationDate;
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
	 * @return Returns the opposeRefNo.
	 */
	public BigDecimal getOpposeRefNo() {
		return opposeRefNo;
	}

	/**
	 * @param opposeRefNo The opposeRefNo to set.
	 */
	public void setOpposeRefNo(BigDecimal opposeRefNo) {
		this.opposeRefNo = opposeRefNo;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the statCode.
	 */
	public String getStatCode() {
		return statCode;
	}

	/**
	 * @param statCode The statCode to set.
	 */
	public void setStatCode(String statCode) {
		this.statCode = statCode;
	}

	/**
	 * @return Returns the totalAmount.
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @param totalAmount The totalAmount to set.
	 */
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public boolean equals(Object other) {
		if (!(other instanceof Oppose))
			return false;
		Oppose castOther = (Oppose) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getSecStat() {
		return secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

}
