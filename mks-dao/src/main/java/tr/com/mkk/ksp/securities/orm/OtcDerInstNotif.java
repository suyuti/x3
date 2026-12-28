package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "OTC_DER_INST_NOTIF")
@Where(clause = "RECORD_STATUS='A'")
public class OtcDerInstNotif implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ORDER_NO")
	private String orderNo;

	@Column(name = "MBR_ID")
	private String mbrId;

	@Column(name = "NOTIF_PERIOD")
	private String notifPeriod;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "COUNTRY_CODE")
	private String countryCode;

	@Column(name = "CUSTOMER_CODE")
	private String customerCode;

	@Column(name = "TRAD_ASS_CODE")
	private String tradAssCode;

	@Column(name = "NUMBER_OF_TRANS")
	private String numberOfTrans;

	@Column(name = "NUM_OF_TRANS_COUNT")
	private String numberOfTransCount;

	@Column(name = "TRAD_ASS_CODE_OPP")
	private String tradeAssCodeOpp;

	@Column(name = "CONTRACT_SIZE")
	private BigDecimal contractSize;

	@Column(name = "TOTAL_TRAD_VOL")
	private BigDecimal totalTradVol;

	@Column(name = "MATURITY")
	private String maturity;

	@Column(name = "GUAR_RECEIVED")
	private String quarReceived;

	@Column(name = "GUAR_GIVEN")
	private String quarGiven;

	@Column(name = "AMOUNT_COLL_RECEIVED")
	private BigDecimal amountCollReceived;

	@Column(name = "AMOUNT_GUAR_GIVEN")
	private BigDecimal amountGuarGiven;

	@Column(name = "AMOUNT_DUES_PAID")
	private BigDecimal amountDuesPaid;

	@Column(name = "TOTAL_AMOUNT_RECEIPTS")
	private BigDecimal totalAmountReceipts;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public OtcDerInstNotif(String orderNo, String mbrId, String notifPeriod, String opType, String countryCode, String customerCode,
	        String tradAssCode, String numberOfTrans, String numberOfTransCount, String tradeAssCodeOpp, BigDecimal contractSize,
	        BigDecimal totalTradVol, String maturity, String quarReceived, String quarGiven, BigDecimal amountCollReceived,
	        BigDecimal amountGuarGiven, BigDecimal amountDuesPaid, BigDecimal totalAmountReceipts, Date processDate) {
		this.orderNo = orderNo;
		this.mbrId = mbrId;
		this.notifPeriod = notifPeriod;
		this.opType = opType;
		this.countryCode = countryCode;
		this.customerCode = customerCode;
		this.tradAssCode = tradAssCode;
		this.numberOfTrans = numberOfTrans;
		this.numberOfTransCount = numberOfTransCount;
		this.tradeAssCodeOpp = tradeAssCodeOpp;
		this.contractSize = contractSize;
		this.totalTradVol = totalTradVol;
		this.maturity = maturity;
		this.quarReceived = quarReceived;
		this.quarGiven = quarGiven;
		this.amountCollReceived = amountCollReceived;
		this.amountGuarGiven = amountGuarGiven;
		this.amountDuesPaid = amountDuesPaid;
		this.totalAmountReceipts = totalAmountReceipts;
		this.processDate = processDate;
	}

	/** default constructor */
	public OtcDerInstNotif() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOrderNo() {
		return this.orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getNotifPeriod() {
		return this.notifPeriod;
	}

	public void setNotifPeriod(String notifPeriod) {
		this.notifPeriod = notifPeriod;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getCountryCode() {
		return this.countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCustomerCode() {
		return this.customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getTradAssCode() {
		return this.tradAssCode;
	}

	public void setTradAssCode(String tradAssCode) {
		this.tradAssCode = tradAssCode;
	}

	public String getNumberOfTrans() {
		return this.numberOfTrans;
	}

	public void setNumberOfTrans(String numberOfTrans) {
		this.numberOfTrans = numberOfTrans;
	}

	public String getNumberOfTransCount() {
		return this.numberOfTransCount;
	}

	public void setNumberOfTransCount(String numberOfTransCount) {
		this.numberOfTransCount = numberOfTransCount;
	}

	public String getTradeAssCodeOpp() {
		return this.tradeAssCodeOpp;
	}

	public void setTradeAssCodeOpp(String tradeAssCodeOpp) {
		this.tradeAssCodeOpp = tradeAssCodeOpp;
	}

	public BigDecimal getContractSize() {
		return this.contractSize;
	}

	public void setContractSize(BigDecimal contractSize) {
		this.contractSize = contractSize;
	}

	public BigDecimal getTotalTradVol() {
		return this.totalTradVol;
	}

	public void setTotalTradVol(BigDecimal totalTradVol) {
		this.totalTradVol = totalTradVol;
	}

	public String getMaturity() {
		return this.maturity;
	}

	public void setMaturity(String maturity) {
		this.maturity = maturity;
	}

	public String getQuarReceived() {
		return this.quarReceived;
	}

	public void setQuarReceived(String quarReceived) {
		this.quarReceived = quarReceived;
	}

	public String getQuarGiven() {
		return this.quarGiven;
	}

	public void setQuarGiven(String quarGiven) {
		this.quarGiven = quarGiven;
	}

	public BigDecimal getAmountCollReceived() {
		return this.amountCollReceived;
	}

	public void setAmountCollReceived(BigDecimal amountCollReceived) {
		this.amountCollReceived = amountCollReceived;
	}

	public BigDecimal getAmountGuarGiven() {
		return this.amountGuarGiven;
	}

	public void setAmountGuarGiven(BigDecimal amountGuarGiven) {
		this.amountGuarGiven = amountGuarGiven;
	}

	public BigDecimal getAmountDuesPaid() {
		return this.amountDuesPaid;
	}

	public void setAmountDuesPaid(BigDecimal amountDuesPaid) {
		this.amountDuesPaid = amountDuesPaid;
	}

	public BigDecimal getTotalAmountReceipts() {
		return this.totalAmountReceipts;
	}

	public void setTotalAmountReceipts(BigDecimal totalAmountReceipts) {
		this.totalAmountReceipts = totalAmountReceipts;
	}

	public Date getProcessDate() {
		return this.processDate;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OtcDerInstNotif))
			return false;
		OtcDerInstNotif castOther = (OtcDerInstNotif) other;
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
