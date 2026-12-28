package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INCOME_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeDef implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [INC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "INC_CODE")
	private String incomeCode;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [INC_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "INC_DESC")
	private String incomeDesc;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [INC_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_TYPE_OID")
	private String incomeTypeOid;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [MBR_CLASS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_CLASS_OID")
	private String mbrClassOid;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [MBR_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_TYPE_OID")
	private String mbrTypeOid;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [SEC_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_OID")
	private String secClassCode;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [GERCEK_TUZEL] kolonu zorunlu bir alandır.")
	@Column(name = "GERCEK_TUZEL")
	private String gercekTuzel;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [CALC_PERIOD] kolonu zorunlu bir alandır.")
	@Column(name = "CALC_PERIOD")
	private String calcPeriod;

	@Column(name = "CALC_DATE")
	@Convert(converter = DateStringConverter.class)
	private String calcDate;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [INC_SEG_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_SEG_OID")
	private String incomeSegOid;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [BSMV] kolonu zorunlu bir alandır.")
	@Column(name = "BSMV")
	private String bsmv;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [STOPAJ] kolonu zorunlu bir alandır.")
	@Column(name = "STOPAJ")
	private String stopaj;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [DAMGA_VERGISI] kolonu zorunlu bir alandır.")
	@Column(name = "DAMGA_VERGISI")
	private String damgaVergisi;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "IS_CALCULATED")
	private String isCalculated;

	@Column(name = "OPEN_CLOSE_FLAG")
	private String openCloseFlag;

	@Column(name = "TALI_ACC_NO")
	private String taliAccNo;

	@Column(name = "DETAIL_ACC_NO")
	private String detailAccNo;

	@NotNull(message = "[INCOME_DEFS] tablosundaki [PERS_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "PERS_ACC_NO")
	private String persAccNo;

	@Column(name = "INC_ACC_DESC")
	private String incAccDesc;

	@Column(name = "INC_SUB_TYPE")
	private String incSubType;

	@Column(name = "SEC_KIND")
	private String secKind;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STOCK_SERVICE_OBJID")
	private StockService stockService;

	/** full constructor */
	public IncomeDef(String incomeCode, String incomeDesc, String incomeTypeOid, String mbrClassOid, String mbrTypeOid, String secClassCode,
	        String gercekTuzel, String calcPeriod, String calcDate, String incomeSegOid, String bsmv, String stopaj, String damgaVergisi,
	        String recordStatus, String creationDate, String lastChangeDate,  String isCalculated, String openCloseFlag,
	        String secKind , StockService stockService) {
		this.incomeCode = incomeCode;
		this.incomeDesc = incomeDesc;
		this.incomeTypeOid = incomeTypeOid;
		this.mbrClassOid = mbrClassOid;
		this.mbrTypeOid = mbrTypeOid;
		this.secClassCode = secClassCode;
		this.gercekTuzel = gercekTuzel;
		this.calcPeriod = calcPeriod;
		this.calcDate = calcDate;
		this.incomeSegOid = incomeSegOid;
		this.bsmv = bsmv;
		this.stopaj = stopaj;
		this.damgaVergisi = damgaVergisi;
		this.recordStatus = recordStatus;
		this.isCalculated = isCalculated;
		this.openCloseFlag = openCloseFlag;
		this.secKind = secKind;
		this.stockService = stockService;
	}

	/** default constructor */
	public IncomeDef() {
	}

	/**
	 * @return Returns the detailAccNo.
	 */
	public String getDetailAccNo() {
		return detailAccNo;
	}

	/**
	 * @param detailAccNo The detailAccNo to set.
	 */
	public void setDetailAccNo(String detailAccNo) {
		this.detailAccNo = detailAccNo;
	}

	/**
	 * @return Returns the incAccDesc.
	 */
	public String getIncAccDesc() {
		return incAccDesc;
	}

	/**
	 * @param incAccDesc The incAccDesc to set.
	 */
	public void setIncAccDesc(String incAccDesc) {
		this.incAccDesc = incAccDesc;
	}

	/**
	 * @return Returns the incSubType.
	 */
	public String getIncSubType() {
		return incSubType;
	}

	/**
	 * @param incSubType The incSubType to set.
	 */
	public void setIncSubType(String incSubType) {
		this.incSubType = incSubType;
	}

	/**
	 * @return Returns the persAccNo.
	 */
	public String getPersAccNo() {
		return persAccNo;
	}

	/**
	 * @param persAccNo The persAccNo to set.
	 */
	public void setPersAccNo(String persAccNo) {
		this.persAccNo = persAccNo;
	}

	/**
	 * @return Returns the taliAccNo.
	 */
	public String getTaliAccNo() {
		return taliAccNo;
	}

	/**
	 * @param taliAccNo The taliAccNo to set.
	 */
	public void setTaliAccNo(String taliAccNo) {
		this.taliAccNo = taliAccNo;
	}

	/** minimal constructor */
	public IncomeDef(String incomeCode, String incomeDesc, String incomeTypeOid, String mbrClassOid, String mbrTypeOid, String secClassCode,
	        String gercekTuzel, String calcPeriod, String incomeSegOid, String bsmv, String stopaj, String damgaVergisi, String openCloseFlag, StockService stockService) {
		this.incomeCode = incomeCode;
		this.incomeDesc = incomeDesc;
		this.incomeTypeOid = incomeTypeOid;
		this.mbrClassOid = mbrClassOid;
		this.mbrTypeOid = mbrTypeOid;
		this.secClassCode = secClassCode;
		this.gercekTuzel = gercekTuzel;
		this.calcPeriod = calcPeriod;
		this.incomeSegOid = incomeSegOid;
		this.bsmv = bsmv;
		this.stopaj = stopaj;
		this.damgaVergisi = damgaVergisi;
		this.openCloseFlag = openCloseFlag;
		this.stockService = stockService;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncomeCode() {
		return this.incomeCode;
	}

	public void setIncomeCode(String incomeCode) {
		this.incomeCode = incomeCode;
	}

	public String getIncomeDesc() {
		return this.incomeDesc;
	}

	public void setIncomeDesc(String incomeDesc) {
		this.incomeDesc = incomeDesc;
	}

	public String getIncomeTypeOid() {
		return this.incomeTypeOid;
	}

	public void setIncomeTypeOid(String incomeTypeOid) {
		this.incomeTypeOid = incomeTypeOid;
	}

	public String getMbrClassOid() {
		return this.mbrClassOid;
	}

	public void setMbrClassOid(String mbrClassOid) {
		this.mbrClassOid = mbrClassOid;
	}

	public String getMbrTypeOid() {
		return this.mbrTypeOid;
	}

	public void setMbrTypeOid(String mbrTypeOid) {
		this.mbrTypeOid = mbrTypeOid;
	}

	public String getSecClassCode() {
		return this.secClassCode;
	}

	public void setSecClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
	}

	public String getGercekTuzel() {
		return this.gercekTuzel;
	}

	public String getOpenCloseFlag() {
		return this.openCloseFlag;
	}

	public void setGercekTuzel(String gercekTuzel) {
		this.gercekTuzel = gercekTuzel;
	}

	public void setOpenCloseFlag(String openCloseFlag) {
		this.openCloseFlag = openCloseFlag;
	}

	public String getCalcPeriod() {
		return this.calcPeriod;
	}

	public void setCalcPeriod(String calcPeriod) {
		this.calcPeriod = calcPeriod;
	}

	public String getCalcDate() {
		return this.calcDate;
	}

	public void setCalcDate(String calcDate) {
		this.calcDate = calcDate;
	}

	public String getIncomeSegOid() {
		return this.incomeSegOid;
	}

	public void setIncomeSegOid(String incomeSegOid) {
		this.incomeSegOid = incomeSegOid;
	}

	public String getBsmv() {
		return this.bsmv;
	}

	public void setBsmv(String bsmv) {
		this.bsmv = bsmv;
	}

	public String getStopaj() {
		return this.stopaj;
	}

	public void setStopaj(String stopaj) {
		this.stopaj = stopaj;
	}

	public String getDamgaVergisi() {
		return this.damgaVergisi;
	}

	public void setDamgaVergisi(String damgaVergisi) {
		this.damgaVergisi = damgaVergisi;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsCalculated() {
		return this.isCalculated;
	}

	public void setIsCalculated(String isCalculated) {
		this.isCalculated = isCalculated;
	}

	public String getSecKind() {
		return secKind;
	}

	public void setSecKind(String secKind) {
		this.secKind = secKind;
	}
	
	public StockService getStockService() {
		return stockService;
	}

	public void setStockServiceObjid(StockService stockService) {
		this.stockService = stockService;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeDef))
			return false;
		IncomeDef castOther = (IncomeDef) other;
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
