package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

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
@Table(name = "SECURITY_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class SecurityEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [CFI] kolonu zorunlu bir alandır.")
	@Column(name = "CFI")
	private String cfi;

	@Column(name = "LEI")
	private String lei;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_DESC")
	private String isinDesc;

	@Column(name = "CAPITAL")
	private BigDecimal capital;

	@Column(name = "IHRAC_DOVIZ_KURU")
	private BigDecimal ihracDovizKuru;

	@Column(name = "VADESI")
	@Convert(converter = DateStringConverter.class)
	private String vadesi;

	@Column(name = "BAGLI_GRUP_DESC")
	private String bagliGrupDesc;

	@Column(name = "ALOMKK")
	private BigDecimal alomkk;

	@Column(name = "TTSG_NO")
	private String ttsgNo;

	@Column(name = "TTSG_DATE")
	@Convert(converter = DateStringConverter.class)
	private String ttsgDate;

	@Column(name = "KIYMET_YONETICISI")
	private String kiymetYoneticisi;

	@Column(name = "SERMAYE_TURU")
	private String sermayeTuru;

	@Column(name = "REG_CAPITAL_CEILING")
	private BigDecimal regCapitalCeiling;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [DET_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "DET_CLASS_CODE")
	private String detClassCode;

	@Column(name = "IVR_CODE")
	private String ivrCode;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@Column(name = "EXCH_CODE")
	private String exchCode;

	@Column(name = "CH_SEC_CODE")
	private String chSecCode;

	@Column(name = "GROUP_CODE")
	private String groupCode;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currCode;

	@NotNull(message = "[SECURITY_ENTRIES] tablosundaki [SEC_BAN_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_BAN_STAT")
	private String secBanStat;

	@Column(name = "SEC_STAT")
	private String secStat;

	@Column(name = "MIN_OP_NUMBER")
	private BigDecimal minOpNumber;

	@Column(name = "STATE")
	private String state;

	@Column(name = "VALIDITY")
	private Date validity;

	@Column(name = "COMMISSION_STATE")
	private String commissionState;

	@Column(name = "INVALIDITY")
	private Date invalidity;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "REG_FEE_TYPE")
	private String regFeeType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "PRIV_PLACEMENT_FLAG")
	private String satisSekli;

	@Column(name = "KITLE_FONLAMA")
	private String kitleFonlama;

	@Column(name = "JOINT_DECLARATION_CODE")
	private String jointDeclarationCode;

	@Column(name = "ODEME_TURU")
	private String odemeTuru;

	@Column(name = "KUPON_SAYISI")
	private BigDecimal kuponSayisi;

	@Column(name = "TAKSIT_SAYISI")
	private BigDecimal taksitSayisi;

	@Column(name = "REG_VALUE")
	private BigDecimal regValue;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "APPROVAL_DATE")
	private Date approvelDate;

	@Column(name = "EXP_DATE")
	private Date exportDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MARKET_TYPE")
	private String marketType;

	@Column(name = "VADE_BASLANGIC_TARIHI")
	@Convert(converter = DateStringConverter.class)
	private String maturityStartDate;

	@Column(name = "KAYDI_IHRAC")
	private String kaydiIhrac;

	@Column(name = "SALE_PLACE")
	private String salePlace;

	@Column(name = "YYF_CODE")
	private String yyfCode;
	
	@Column(name = "SPAN_REF")
	private String spanRef;
	
	@Column(name = "IS_FROM_KAP")
	private String isFromKap;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "XMARKET_CODE_OID")
	private Xmarket xmarket;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MIC_OID")
	private Mic mic;
	
	@Column(name = "CREATION_DATE")
	private Date creationDate;
	
	@Column(name = "IS_KAP_CHECK")
	private Boolean isKapCheck;
	
	@Column(name = "PROJECT_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String projectStartDate;
	
	@Column(name = "PROJECT_ID")
	private String projectId;

	public Date getExportDate() {
		return exportDate;
	}

	public void setExportDate(Date exportDate) {
		this.exportDate = exportDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public SecurityEntry(String cfi, String isin, String lei, String mbrIdOid, String isinDesc, BigDecimal capital, String vadesi, String bagliGrupDesc,
	        BigDecimal alomkk, String ttsgNo, String ttsgDate, String kiymetYoneticisi, String sermayeTuru, BigDecimal regCapitalCeiling,
	        String detClassCode, Set isinsMics, Set denominations, BigDecimal regValue, String exchCode, String chSecCode, String groupCode,
	        String currCode,
	        String secBanStat, String secStat, BigDecimal minOpNumber,
	        tr.com.mkk.ksp.securities.orm.Xmarket xmarket,
	        tr.com.mkk.ksp.securities.orm.Mic mic,
	        Set temptradePermissions, String state, Date validity,
	        Date invalidity, String commissionState, String opStat, String entryMsgIdOid, String appMsgIdOid, String satisSekli, Date entryDate,
	        Date approvelDate, String maturityStartDate, BigDecimal ihracDovizKuru, String regFeeType, String kitleFonlama) {
		this.cfi = cfi;
		this.isin = isin;
		this.lei = lei;
		this.mbrIdOid = mbrIdOid;
		this.isinDesc = isinDesc;
		this.capital = capital;
		this.vadesi = vadesi;
		this.bagliGrupDesc = bagliGrupDesc;
		this.alomkk = alomkk;
		this.ttsgNo = ttsgNo;
		this.ttsgDate = ttsgDate;
		this.kiymetYoneticisi = kiymetYoneticisi;
		this.sermayeTuru = sermayeTuru;
		this.regCapitalCeiling = regCapitalCeiling;
		this.detClassCode = detClassCode;
		this.regValue = regValue;
		// ISIN_MIC
		this.exchCode = exchCode;
		this.chSecCode = chSecCode;
		this.groupCode = groupCode;
		this.currCode = currCode;
		this.secBanStat = secBanStat;
		this.secStat = secStat;
		this.minOpNumber = minOpNumber;
		this.xmarket = xmarket;
		this.isin = isin;
		this.mic = mic;
		this.state = state;
		this.validity = validity;
		this.commissionState = commissionState;
		this.invalidity = invalidity;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.satisSekli = satisSekli;
		this.entryDate = entryDate;
		this.approvelDate = approvelDate;
		this.maturityStartDate = maturityStartDate;
		this.ihracDovizKuru = ihracDovizKuru;
		this.regFeeType = regFeeType;
		this.kitleFonlama = kitleFonlama;
	}

	/** default constructor */
	public SecurityEntry() {
	}

	/** minimal constructor */
	public SecurityEntry(String cfi, String isin, String lei, String mbrIdOid, String isinDesc, Set isinsMics, Set denominations, String exchCode,
	        String groupCode, String currCode, String secBanStat, tr.com.mkk.ksp.securities.orm.Xmarket xmarket,
	        tr.com.mkk.ksp.securities.orm.Mic mic, Set temptradePermissions, String opStat) {
		this.cfi = cfi;
		this.isin = isin;
		this.lei = lei;
		this.mbrIdOid = mbrIdOid;
		this.isinDesc = isinDesc;
		this.exchCode = exchCode;
		this.groupCode = groupCode;
		this.currCode = currCode;
		this.secBanStat = secBanStat;
		this.xmarket = xmarket;
		this.isin = isin;
		this.mic = mic;
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCfi() {
		return this.cfi;
	}

	public void setCfi(String cfi) {
		this.cfi = cfi;
	}

	public String getIsin() {
		return this.isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getLei() {
		return lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinDesc() {
		return this.isinDesc;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public BigDecimal getCapital() {
		return this.capital;
	}

	public void setCapital(BigDecimal capital) {
		this.capital = capital;
	}

	public String getVadesi() {
		return this.vadesi;
	}

	public void setVadesi(String vadesi) {
		this.vadesi = vadesi;
	}

	public String getBagliGrupDesc() {
		return this.bagliGrupDesc;
	}

	public void setBagliGrupDesc(String bagliGrupDesc) {
		this.bagliGrupDesc = bagliGrupDesc;
	}

	public BigDecimal getAlomkk() {
		return this.alomkk;
	}

	public void setAlomkk(BigDecimal alomkk) {
		this.alomkk = alomkk;
	}

	public String getIvrCode() {
		return ivrCode;
	}

	public void setIvrCode(String ivrCode) {
		this.ivrCode = ivrCode;
	}

	public String getTtsgNo() {
		return this.ttsgNo;
	}

	public void setTtsgNo(String ttsgNo) {
		this.ttsgNo = ttsgNo;
	}

	public String getTtsgDate() {
		return this.ttsgDate;
	}

	public void setTtsgDate(String ttsgDate) {
		this.ttsgDate = ttsgDate;
	}

	public String getKiymetYoneticisi() {
		return this.kiymetYoneticisi;
	}

	public void setKiymetYoneticisi(String kiymetYoneticisi) {
		this.kiymetYoneticisi = kiymetYoneticisi;
	}

	public String getSermayeTuru() {
		return this.sermayeTuru;
	}

	public void setSermayeTuru(String sermayeTuru) {
		this.sermayeTuru = sermayeTuru;
	}

	public BigDecimal getRegCapitalCeiling() {
		return this.regCapitalCeiling;
	}

	public void setRegCapitalCeiling(BigDecimal regCapitalCeiling) {
		this.regCapitalCeiling = regCapitalCeiling;
	}

	public String getDetClassCode() {
		return this.detClassCode;
	}

	public void setDetClassCode(String detClassCode) {
		this.detClassCode = detClassCode;
	}

	///// ISIN_MIC
	public String getExchCode() {
		return this.exchCode;
	}

	public void setExchCode(String exchCode) {
		this.exchCode = exchCode;
	}

	public String getChSecCode() {
		return this.chSecCode;
	}

	public void setChSecCode(String chSecCode) {
		this.chSecCode = chSecCode;
	}

	public String getGroupCode() {
		return this.groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getCurrCode() {
		return this.currCode;
	}

	public void setCurrCode(String currCode) {
		this.currCode = currCode;
	}

	public String getSecBanStat() {
		return this.secBanStat;
	}

	public void setSecBanStat(String secBanStat) {
		this.secBanStat = secBanStat;
	}

	public String getSecStat() {
		return this.secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	public BigDecimal getMinOpNumber() {
		return this.minOpNumber;
	}

	public void setMinOpNumber(BigDecimal minOpNumber) {
		this.minOpNumber = minOpNumber;
	}

	public tr.com.mkk.ksp.securities.orm.Xmarket getXmarket() {
		return this.xmarket;
	}

	public void setXmarket(tr.com.mkk.ksp.securities.orm.Xmarket xmarket) {
		this.xmarket = xmarket;
	}

	public tr.com.mkk.ksp.securities.orm.Mic getMic() {
		return this.mic;
	}

	public void setMic(tr.com.mkk.ksp.securities.orm.Mic mic) {
		this.mic = mic;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Date getValidity() {
		return validity;
	}

	public void setValidity(Date validity) {
		this.validity = validity;
	}

	public String getCommissionState() {
		return commissionState;
	}

	public void setCommissionState(String commissionState) {
		this.commissionState = commissionState;
	}

	public Date getInvalidity() {
		return invalidity;
	}

	public void setInvalidity(Date invalidity) {
		this.invalidity = invalidity;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return this.appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMaturityStartDate() {
		return this.maturityStartDate;
	}

	public void setMaturityStartDate(String maturityStartDate) {
		this.maturityStartDate = maturityStartDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public BigDecimal getIhracDovizKuru() {
		return this.ihracDovizKuru;
	}

	public void setIhracDovizKuru(BigDecimal ihracDovizKuru) {
		this.ihracDovizKuru = ihracDovizKuru;
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecurityEntry))
			return false;
		SecurityEntry castOther = (SecurityEntry) other;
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
	 * @return Returns the regValue.
	 */
	public BigDecimal getRegValue() {
		return regValue;
	}

	/**
	 * @param regValue The regValue to set.
	 */
	public void setRegValue(BigDecimal regValue) {
		this.regValue = regValue;
	}

	public String getSeriesGroup() {
		return seriesGroup;
	}

	public void setSeriesGroup(String seriesGroup) {
		this.seriesGroup = seriesGroup;
	}

	public String getSatisSekli() {
		return satisSekli;
	}

	public void setSatisSekli(String satisSekli) {
		this.satisSekli = satisSekli;
	}

	public String getJointDeclarationCode() {
		return jointDeclarationCode;
	}

	public void setJointDeclarationCode(String jointCeclarationCode) {
		this.jointDeclarationCode = jointCeclarationCode;
	}

	public String getOdemeTuru() {
		return odemeTuru;
	}

	public void setOdemeTuru(String odemeTuru) {
		this.odemeTuru = odemeTuru;
	}

	public BigDecimal getKuponSayisi() {
		return kuponSayisi;
	}

	public void setKuponSayisi(BigDecimal kuponSayisi) {
		this.kuponSayisi = kuponSayisi;
	}

	public BigDecimal getTaksitSayisi() {
		return taksitSayisi;
	}

	public void setTaksitSayisi(BigDecimal taksitSayisi) {
		this.taksitSayisi = taksitSayisi;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getEntryDate() {
		return entryDate;
	}

	public void setApprovelDate(Date approvelDate) {
		this.approvelDate = approvelDate;
	}

	public Date getApprovelDate() {
		return approvelDate;
	}

	public String getMarketType() {
		return marketType;
	}

	public void setMarketType(String marketType) {
		this.marketType = marketType;
	}

	public void setKaydiIhrac(String kaydiIhrac) {
		this.kaydiIhrac = kaydiIhrac;
	}

	public String getKaydiIhrac() {
		return kaydiIhrac;
	}

	public void setSalePlace(String salePlace) {
		this.salePlace = salePlace;
	}

	public String getSalePlace() {
		return salePlace;
	}

	public void setYyfCode(String yyfCode) {
		this.yyfCode = yyfCode;
	}

	public String getYyfCode() {
		return yyfCode;
	}

	public void setRegFeeType(String regFeeType) {
		this.regFeeType = regFeeType;
	}

	public String getRegFeeType() {
		return regFeeType;
	}

	public String getKitleFonlama() {
		return kitleFonlama;
	}

	public void setKitleFonlama(String kitleFonlama) {
		this.kitleFonlama = kitleFonlama;
	}

	public String getSpanRef() {
		return spanRef;
	}

	public void setSpanRef(String spanRef) {
		this.spanRef = spanRef;
	}

	public String getIsFromKap() {
		return isFromKap;
	}

	public void setIsFromKap(String isFromKap) {
		this.isFromKap = isFromKap;
	}

	/**
	 * @return the creationDate
	 */
	public Date getCreationDate() {
		return creationDate;
	}

	/**
	 * @param creationDate the creationDate to set
	 */
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	/**
	 * @return the isKapCheck
	 */
	public Boolean getIsKapCheck() {
		return isKapCheck;
	}

	/**
	 * @param isKapCheck the isKapCheck to set
	 */
	public void setIsKapCheck(Boolean isKapCheck) {
		this.isKapCheck = isKapCheck;
	}

	/**
	 * @return the projectStartDate
	 */
	public String getProjectStartDate() {
		return projectStartDate;
	}

	/**
	 * @param projectStartDate the projectStartDate to set
	 */
	public void setProjectStartDate(String projectStartDate) {
		this.projectStartDate = projectStartDate;
	}

	/**
	 * @return the projectId
	 */
	public String getProjectId() {
		return projectId;
	}

	/**
	 * @param projectId the projectId to set
	 */
	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}

}