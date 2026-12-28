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
@Table(name = "DIBS_BUL_PRICES")
@Where(clause = "RECORD_STATUS='A'")
public class DibsBulPrice implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "CURRENCY")
	private String currCodeOid;

	@Column(name = "VALOR_DATE")
	private Date valorDate;

	@Column(name = "VKG")
	private BigDecimal vkg;

	@Column(name = "KKG")
	private BigDecimal kkg;

	@Column(name = "ACCRUED_INTEREST")
	private BigDecimal accruedInterest;

	@Column(name = "OPENING_PRICE")
	private BigDecimal openingPrice;

	@Column(name = "MIN_PRICE")
	private BigDecimal minPrice;

	@Column(name = "MAX_PRICE")
	private BigDecimal maxPrice;

	@Column(name = "CLOSING_PRICE")
	private BigDecimal closingPrice;

	@Column(name = "WEG_AVG_EXC_PRICE")
	private BigDecimal weightedAvgExcPrice;

	@Column(name = "WEIGHTED_AVG_PRICE")
	private BigDecimal weightedAvgPrice;

	@Column(name = "PRE_PROCESS_DATE")
	private Date preProcessDate;

	@Column(name = "PRE_WEG_AVG_PRICE")
	private BigDecimal preWeightedAvgPrice;

	@Column(name = "PRE_CLOSING_PRICE")
	private BigDecimal preClosingPrice;

	@Column(name = "OPN_SMP_PRICE")
	private BigDecimal opnSmpPrice;

	@Column(name = "MIN_SMP_PRICE")
	private BigDecimal minSmpPrice;

	@Column(name = "MAX_SMP_PRICE")
	private BigDecimal maxSmpPrice;

	@Column(name = "CLO_SMP_RETURN")
	private BigDecimal cloSmpReturn;

	@Column(name = "WEG_AVG_SMP_RETURN")
	private BigDecimal weightedAvgSmpReturn;

	@Column(name = "CLO_COMP_RETURN")
	private BigDecimal cloCompReturn;

	@Column(name = "WEG_AVG_COMP_RETURN")
	private BigDecimal weightedAvgCompReturn;

	@Column(name = "CLO_PRICE_CHANGE")
	private BigDecimal cloPriceChange;

	@Column(name = "WEG_AVG_PRICE_CHANGE")
	private BigDecimal weightedAvgPriceChange;

	@Column(name = "CLO_COMP_INT_CHANGE")
	private BigDecimal cloCompIntChange;

	@Column(name = "WEG_AVG_COMP_INT_CHANGE")
	private BigDecimal weightedAvgCompIntChange;

	@Column(name = "NOM_PROCESS_AMOUNT")
	private BigDecimal nomProcessAmount;

	@Column(name = "PROCESS_VOLUME")
	private BigDecimal processVolume;

	@Column(name = "CONTRACT_COUNT")
	private BigDecimal contractCount;

	@Column(name = "CUM_NOM_PRO_AMOUNT")
	private BigDecimal cumNomProAmount;

	@Column(name = "CUM_PROCESS_AMOUNT")
	private BigDecimal cumProcessAmount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DibsBulPrice(Date processDate, String isinMicOid, String currCodeOid, Date valorDate, BigDecimal vkg, BigDecimal kkg,
	        BigDecimal accruedInterest, BigDecimal openingPrice, BigDecimal minPrice, BigDecimal maxPrice, BigDecimal closingPrice,
	        BigDecimal weightedAvgExcPrice, BigDecimal weightedAvgPrice, Date preProcessDate, BigDecimal preWeightedAvgPrice,
	        BigDecimal preClosingPrice, BigDecimal opnSmpPrice, BigDecimal minSmpPrice, BigDecimal maxSmpPrice, BigDecimal cloSmpReturn,
	        BigDecimal weightedAvgSmpReturn, BigDecimal cloCompReturn, BigDecimal weightedAvgCompReturn, BigDecimal cloPriceChange,
	        BigDecimal weightedAvgPriceChange, BigDecimal cloCompIntChange, BigDecimal weightedAvgCompIntChange, BigDecimal nomProcessAmount,
	        BigDecimal processVolume, BigDecimal contractCount, BigDecimal cumNomProAmount, BigDecimal cumProcessAmount, String recordStatus) {
		this.processDate = processDate;
		this.isinMicOid = isinMicOid;
		this.currCodeOid = currCodeOid;
		this.valorDate = valorDate;
		this.vkg = vkg;
		this.kkg = kkg;
		this.accruedInterest = accruedInterest;
		this.openingPrice = openingPrice;
		this.minPrice = minPrice;
		this.maxPrice = maxPrice;
		this.closingPrice = closingPrice;
		this.weightedAvgExcPrice = weightedAvgExcPrice;
		this.weightedAvgPrice = weightedAvgPrice;
		this.preProcessDate = preProcessDate;
		this.preWeightedAvgPrice = preWeightedAvgPrice;
		this.preClosingPrice = preClosingPrice;
		this.opnSmpPrice = opnSmpPrice;
		this.minSmpPrice = minSmpPrice;
		this.maxSmpPrice = maxSmpPrice;
		this.cloSmpReturn = cloSmpReturn;
		this.weightedAvgSmpReturn = weightedAvgSmpReturn;
		this.cloCompReturn = cloCompReturn;
		this.weightedAvgCompReturn = weightedAvgCompReturn;
		this.cloPriceChange = cloPriceChange;
		this.weightedAvgPriceChange = weightedAvgPriceChange;
		this.cloCompIntChange = cloCompIntChange;
		this.weightedAvgCompIntChange = weightedAvgCompIntChange;
		this.nomProcessAmount = nomProcessAmount;
		this.processVolume = processVolume;
		this.contractCount = contractCount;
		this.cumNomProAmount = cumNomProAmount;
		this.cumProcessAmount = cumProcessAmount;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DibsBulPrice() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public Date getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(Date valorDate) {
		this.valorDate = valorDate;
	}

	public BigDecimal getVkg() {
		return this.vkg;
	}

	public void setVkg(BigDecimal vkg) {
		this.vkg = vkg;
	}

	public BigDecimal getKkg() {
		return this.kkg;
	}

	public void setKkg(BigDecimal kkg) {
		this.kkg = kkg;
	}

	public BigDecimal getAccruedInterest() {
		return this.accruedInterest;
	}

	public void setAccruedInterest(BigDecimal accruedInterest) {
		this.accruedInterest = accruedInterest;
	}

	public BigDecimal getOpeningPrice() {
		return this.openingPrice;
	}

	public void setOpeningPrice(BigDecimal openingPrice) {
		this.openingPrice = openingPrice;
	}

	public BigDecimal getMinPrice() {
		return this.minPrice;
	}

	public void setMinPrice(BigDecimal minPrice) {
		this.minPrice = minPrice;
	}

	public BigDecimal getMaxPrice() {
		return this.maxPrice;
	}

	public void setMaxPrice(BigDecimal maxPrice) {
		this.maxPrice = maxPrice;
	}

	public BigDecimal getClosingPrice() {
		return this.closingPrice;
	}

	public void setClosingPrice(BigDecimal closingPrice) {
		this.closingPrice = closingPrice;
	}

	public BigDecimal getWeightedAvgExcPrice() {
		return this.weightedAvgExcPrice;
	}

	public void setWeightedAvgExcPrice(BigDecimal weightedAvgExcPrice) {
		this.weightedAvgExcPrice = weightedAvgExcPrice;
	}

	public BigDecimal getWeightedAvgPrice() {
		return this.weightedAvgPrice;
	}

	public void setWeightedAvgPrice(BigDecimal weightedAvgPrice) {
		this.weightedAvgPrice = weightedAvgPrice;
	}

	public Date getPreProcessDate() {
		return this.preProcessDate;
	}

	public void setPreProcessDate(Date preProcessDate) {
		this.preProcessDate = preProcessDate;
	}

	public BigDecimal getPreWeightedAvgPrice() {
		return this.preWeightedAvgPrice;
	}

	public void setPreWeightedAvgPrice(BigDecimal preWeightedAvgPrice) {
		this.preWeightedAvgPrice = preWeightedAvgPrice;
	}

	public BigDecimal getPreClosingPrice() {
		return this.preClosingPrice;
	}

	public void setPreClosingPrice(BigDecimal preClosingPrice) {
		this.preClosingPrice = preClosingPrice;
	}

	public BigDecimal getOpnSmpPrice() {
		return this.opnSmpPrice;
	}

	public void setOpnSmpPrice(BigDecimal opnSmpPrice) {
		this.opnSmpPrice = opnSmpPrice;
	}

	public BigDecimal getMinSmpPrice() {
		return this.minSmpPrice;
	}

	public void setMinSmpPrice(BigDecimal minSmpPrice) {
		this.minSmpPrice = minSmpPrice;
	}

	public BigDecimal getMaxSmpPrice() {
		return this.maxSmpPrice;
	}

	public void setMaxSmpPrice(BigDecimal maxSmpPrice) {
		this.maxSmpPrice = maxSmpPrice;
	}

	public BigDecimal getCloSmpReturn() {
		return this.cloSmpReturn;
	}

	public void setCloSmpReturn(BigDecimal cloSmpReturn) {
		this.cloSmpReturn = cloSmpReturn;
	}

	public BigDecimal getWeightedAvgSmpReturn() {
		return this.weightedAvgSmpReturn;
	}

	public void setWeightedAvgSmpReturn(BigDecimal weightedAvgSmpReturn) {
		this.weightedAvgSmpReturn = weightedAvgSmpReturn;
	}

	public BigDecimal getCloCompReturn() {
		return this.cloCompReturn;
	}

	public void setCloCompReturn(BigDecimal cloCompReturn) {
		this.cloCompReturn = cloCompReturn;
	}

	public BigDecimal getWeightedAvgCompReturn() {
		return this.weightedAvgCompReturn;
	}

	public void setWeightedAvgCompReturn(BigDecimal weightedAvgCompReturn) {
		this.weightedAvgCompReturn = weightedAvgCompReturn;
	}

	public BigDecimal getCloPriceChange() {
		return this.cloPriceChange;
	}

	public void setCloPriceChange(BigDecimal cloPriceChange) {
		this.cloPriceChange = cloPriceChange;
	}

	public BigDecimal getWeightedAvgPriceChange() {
		return this.weightedAvgPriceChange;
	}

	public void setWeightedAvgPriceChange(BigDecimal weightedAvgPriceChange) {
		this.weightedAvgPriceChange = weightedAvgPriceChange;
	}

	public BigDecimal getCloCompIntChange() {
		return this.cloCompIntChange;
	}

	public void setCloCompIntChange(BigDecimal cloCompIntChange) {
		this.cloCompIntChange = cloCompIntChange;
	}

	public BigDecimal getWeightedAvgCompIntChange() {
		return this.weightedAvgCompIntChange;
	}

	public void setWeightedAvgCompIntChange(BigDecimal weightedAvgCompIntChange) {
		this.weightedAvgCompIntChange = weightedAvgCompIntChange;
	}

	public BigDecimal getNomProcessAmount() {
		return this.nomProcessAmount;
	}

	public void setNomProcessAmount(BigDecimal nomProcessAmount) {
		this.nomProcessAmount = nomProcessAmount;
	}

	public BigDecimal getProcessVolume() {
		return this.processVolume;
	}

	public void setProcessVolume(BigDecimal processVolume) {
		this.processVolume = processVolume;
	}

	public BigDecimal getContractCount() {
		return this.contractCount;
	}

	public void setContractCount(BigDecimal contractCount) {
		this.contractCount = contractCount;
	}

	public BigDecimal getCumNomProAmount() {
		return this.cumNomProAmount;
	}

	public void setCumNomProAmount(BigDecimal cumNomProAmount) {
		this.cumNomProAmount = cumNomProAmount;
	}

	public BigDecimal getCumProcessAmount() {
		return this.cumProcessAmount;
	}

	public void setCumProcessAmount(BigDecimal cumProcessAmount) {
		this.cumProcessAmount = cumProcessAmount;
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
		if (!(other instanceof DibsBulPrice))
			return false;
		DibsBulPrice castOther = (DibsBulPrice) other;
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
