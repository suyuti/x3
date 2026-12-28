package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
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
@Table(name = "ISINS")
@Where(clause = "RECORD_STATUS='A'")
public class Isin implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ISINS] tablosundaki [CFI] kolonu zorunlu bir alandır.")
	@Column(name = "CFI")
	private String cfi;

	@NotNull(message = "[ISINS] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	@NotNull(message = "[ISINS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_DESC")
	private String isinDesc;

	@Column(name = "CAPITAL")
	private BigDecimal capital;

	@Column(name = "LEI")
	private String lei;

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

	@NotNull(message = "[ISINS] tablosundaki [DET_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "DET_CLASS_CODE")
	private String detClassCode;

	@Column(name = "IVR_CODE")
	private String ivrCode;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@Column(name = "PRIV_PLACEMENT_FLAG")
	private String satisSekli;

	@Column(name = "ODEME_TURU")
	private String odemeTuru;

	@Column(name = "KUPON_SAYISI")
	private BigDecimal kuponSayisi;

	@Column(name = "TAKSIT_SAYISI")
	private BigDecimal taksitSayisi;

	@Column(name = "REG_VALUE")
	private BigDecimal regValue;

	@Column(name = "NOMINAL_RATIO")
	private BigDecimal votingRightValue;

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

	@Column(name = "YYF_CODE_OID")
	private String yyfCodeOid;

	@Column(name = "REG_FEE_TYPE")
	private String regFeeType;

	@Column(name = "KITLE_FONLAMA")
	private String kitleFonlama;

	@Column(name = "IHRAC_DOVIZ_KURU")
	private BigDecimal ihracDovizKuru;
	
	@Column(name = "SPAN_REF")
	private String spanRef;

	@OneToMany(mappedBy = "isin", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	private Set<Denomination> denominations;

	@OneToOne(mappedBy = "isin")
	@PrimaryKeyJoinColumn
	private IsinsMic isinsMics;
	
	@Column(name = "PROJECT_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String projectStartDate;
	
	@Column(name = "PROJECT_ID")
	private String projectId;

	public String getYyfCodeOid() {
		return yyfCodeOid;
	}

	public void setYyfCodeOid(String yyfCodeOid) {
		this.yyfCodeOid = yyfCodeOid;
	}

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
	public Isin(String cfi, String isin, String lei, String mbrIdOid, String isinDesc, BigDecimal capital, String vadesi, String bagliGrupDesc, BigDecimal alomkk,
	        String ttsgNo, String ttsgDate, String kiymetYoneticisi, String sermayeTuru, BigDecimal regCapitalCeiling, String detClassCode,
	        IsinsMic isinsMics, Set denominations, BigDecimal regValue, String satisSekli, BigDecimal votingRightValue, String maturityStartDate, String regFeeType, String kitleFonlama) {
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
		this.isinsMics = isinsMics;
		this.denominations = denominations;
		this.regValue = regValue;
		this.satisSekli = satisSekli;
		this.votingRightValue = votingRightValue;
		this.maturityStartDate = maturityStartDate;
		this.regFeeType = regFeeType;
		this.kitleFonlama = kitleFonlama;
	}

	/** default constructor */
	public Isin() {
	}

	/** minimal constructor */
	public Isin(String cfi, String isin, String lei, String mbrIdOid, String isinDesc, IsinsMic isinsMics, Set denominations) {
		this.cfi = cfi;
		this.isin = isin;
		this.lei = lei;
		this.mbrIdOid = mbrIdOid;
		this.isinDesc = isinDesc;
		this.isinsMics = isinsMics;
		this.denominations = denominations;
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

	public void setRegCapitalCeiling(BigDecimal regCapitalCeiling) {
		this.regCapitalCeiling = regCapitalCeiling;
	}

	public String getDetClassCode() {
		return this.detClassCode;
	}

	public void setDetClassCode(String detClassCode) {
		this.detClassCode = detClassCode;
	}

	public IsinsMic getIsinsMics() {
		return this.isinsMics;
	}

	public void setIsinsMics(IsinsMic isinsMics) {
		this.isinsMics = isinsMics;
	}

	public Set getDenominations() {
		return this.denominations;
	}

	public void setDenominations(Set denominations) {
		this.denominations = denominations;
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

	public boolean equals(Object other) {
		if (!(other instanceof Isin))
			return false;
		Isin castOther = (Isin) other;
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

	public String getMarketType() {
		return marketType;
	}

	public void setMarketType(String marketType) {
		this.marketType = marketType;
	}

	public void setVotingRightValue(BigDecimal votingRightValue) {
		this.votingRightValue = votingRightValue;
	}

	public BigDecimal getVotingRightValue() {
		return votingRightValue;
	}

	public BigDecimal getIhracDovizKuru() {
		return ihracDovizKuru;
	}

	public void setIhracDovizKuru(BigDecimal ihracDovizKuru) {
		this.ihracDovizKuru = ihracDovizKuru;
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
