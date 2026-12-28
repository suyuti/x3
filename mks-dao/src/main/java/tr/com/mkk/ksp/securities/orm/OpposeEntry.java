package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "OPPOSE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class OpposeEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "NOTIF_DATE")
	@Convert(converter = DateStringConverter.class)
	private String notifDate;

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
	private String opType;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "DEN_OBJID")
	private String denomOid;

	@Column(name = "DEN_SERIES")
	private String denSeries;

	@Column(name = "DEN_SERIES_GROUP")
	private String denSeriesGroup;

	@Column(name = "DEN_KUPUR")
	private BigDecimal denKupur;

	@Column(name = "DEN_NOMINEE_BEARER")
	private String denNomineeBearer;

	@Column(name = "DEN_DIVIDENT_COUPON_NO")
	private String denDividentCouponNo;

	@Column(name = "DEN_PREEMPTIVE_COUPON_NO")
	private String denPreemptiveCouponNo;

	@Column(name = "DEN_START_SERIALNO")
	private BigDecimal denStartSerialNo;

	@Column(name = "DEN_END_SERIALNO")
	private BigDecimal denEndSerialNo;

	@Column(name = "DEN_AMOUNT")
	private BigDecimal denAmount;

	@Column(name = "DEN_PAYMENT_BAN_STAT")
	private String denPaymentBanStat;

	@Column(name = "DEN_CURR_CODE_OID")
	private String denCurrCodeOid;

	@Column(name = "DEN_ADD_DEF_CODE_OID")
	private String denAddefCodeOid;

	@Column(name = "DEN_SEC_STAT")
	private String secStat;

	@Column(name = "DEN_OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public OpposeEntry() {

	}

	public String getAddDefOid() {
		return addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getCourtName() {
		return courtName;
	}

	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}

	public String getDenAddefCodeOid() {
		return denAddefCodeOid;
	}

	public void setDenAddefCodeOid(String denAddefCodeOid) {
		this.denAddefCodeOid = denAddefCodeOid;
	}

	public BigDecimal getDenAmount() {
		return denAmount;
	}

	public void setDenAmount(BigDecimal denAmount) {
		this.denAmount = denAmount;
	}

	public String getDenCurrCodeOid() {
		return denCurrCodeOid;
	}

	public void setDenCurrCodeOid(String denCurrCodeOid) {
		this.denCurrCodeOid = denCurrCodeOid;
	}

	public String getDenDividentCouponNo() {
		return denDividentCouponNo;
	}

	public void setDenDividentCouponNo(String denDividentCouponNo) {
		this.denDividentCouponNo = denDividentCouponNo;
	}

	public BigDecimal getDenEndSerialNo() {
		return denEndSerialNo;
	}

	public void setDenEndSerialNo(BigDecimal denEndSerialNo) {
		this.denEndSerialNo = denEndSerialNo;
	}

	public BigDecimal getDenKupur() {
		return denKupur;
	}

	public void setDenKupur(BigDecimal denKupur) {
		this.denKupur = denKupur;
	}

	public String getDenNomineeBearer() {
		return denNomineeBearer;
	}

	public void setDenNomineeBearer(String denNomineeBearer) {
		this.denNomineeBearer = denNomineeBearer;
	}

	public String getDenomOid() {
		return denomOid;
	}

	public void setDenomOid(String denomOid) {
		this.denomOid = denomOid;
	}

	public String getDenPaymentBanStat() {
		return denPaymentBanStat;
	}

	public void setDenPaymentBanStat(String denPaymentBanStat) {
		this.denPaymentBanStat = denPaymentBanStat;
	}

	public String getDenPreemptiveCouponNo() {
		return denPreemptiveCouponNo;
	}

	public void setDenPreemptiveCouponNo(String denPreemptiveCouponNo) {
		this.denPreemptiveCouponNo = denPreemptiveCouponNo;
	}

	public String getDenSeries() {
		return denSeries;
	}

	public void setDenSeries(String denSeries) {
		this.denSeries = denSeries;
	}

	public String getDenSeriesGroup() {
		return denSeriesGroup;
	}

	public void setDenSeriesGroup(String denSeriesGroup) {
		this.denSeriesGroup = denSeriesGroup;
	}

	public BigDecimal getDenStartSerialNo() {
		return denStartSerialNo;
	}

	public void setDenStartSerialNo(BigDecimal denStartSerialNo) {
		this.denStartSerialNo = denStartSerialNo;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getFileNo() {
		return fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getInvAccIdOid() {
		return invAccIdOid;
	}

	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getNotifDate() {
		return notifDate;
	}

	public void setNotifDate(String notifDate) {
		this.notifDate = notifDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getOpposeRefNo() {
		return opposeRefNo;
	}

	public void setOpposeRefNo(BigDecimal opposeRefNo) {
		this.opposeRefNo = opposeRefNo;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecStat() {
		return secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

}
