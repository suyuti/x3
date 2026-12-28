package tr.com.mkk.ksp.dibs.orm;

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
@Table(name = "DIBS_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "STRIP_ISIN_OID")
	private String stripIsinOid;

	@NotNull(message = "[DIBS_DESC] tablosundaki [KIYMET_ADI] kolonu zorunlu bir alandır.")
	@Column(name = "KIYMET_ADI")
	private String kiymetAdi;

	@Column(name = "IHRAC_TARIHI")
	private Date ihracTarihi;

	@Column(name = "IHRAC_TURU")
	private String ihracTuru;

	@Column(name = "IHALE_BASL_FIYATI")
	private BigDecimal ihaleBaslFiyati;

	@Column(name = "IHALE_TARIHI")
	private Date ihaleTarihi;

	@Column(name = "IHALE_NO")
	private BigDecimal ihaleNo;

	@Column(name = "IHRAC_EDILEN_NOMINAL")
	private BigDecimal ihracEdilenNominal;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

	@Column(name = "KIYMET_NEVI")
	private String kiymetNevi;

	@Column(name = "GECERSIZLIK_GOST")
	private String gecersizlikGost;

	@Column(name = "DISP_SAY_GOST")
	private String dispSayGost;

	@Column(name = "SATILMAZLIK_GOST")
	private String satilmazlikGost;

	@Column(name = "VERGI_ORANI")
	private BigDecimal vergiOrani;

	@Column(name = "KUPON_SIKLIGI")
	private String kuponSikligi;

	@Column(name = "FAIZ_ORANI_TURU")
	private String faizOraniTuru;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "FAIZ_ORANI_DEGISMEZI")
	private String faizOraniDegismezi;

	@Column(name = "FIYATLANDIRMA_TABANI")
	private BigDecimal fiyatlandirmaTabani;

	@Column(name = "ACIKLAMA")
	private String aciklama;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OSTDESC_OID")
	private String ostDescOid;

	@Column(name = "DIBS_TURU")
	private String dibsTuru;
	
	@Column(name = "COLL_MANAGER")
	private String collManager;
	
	@Column(name = "COLL_RATE")
	private String collRate;
	
	@Column(name = "COLL_ASET_TYPE")
	private String collAsetType;
	
	@Column(name = "FLOAT_RATE_REF")
	private String floatRateRef;
	
	@Column(name = "IS_COLL_ASET_TYPE_VALUE")
	private String isCollAsetTypeValue;

	/** full constructor */
	public DIBSDesc(String isinOid, Date ihracTarihi, String ihracTuru, String kiymetNevi, BigDecimal vergiOrani, String recordStatus,
	        String ostDescOid) {
		this.isinOid = isinOid;
		this.ihracTarihi = ihracTarihi;
		this.ihracTuru = ihracTuru;
		this.kiymetNevi = kiymetNevi;
		this.vergiOrani = vergiOrani;
		this.recordStatus = recordStatus;
		this.ostDescOid = ostDescOid;
	}

	/** default constructor */
	public DIBSDesc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getFaizOrani() {
		return faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public String getDispSayGost() {
		return dispSayGost;
	}

	public void setDispSayGost(String dispSayGost) {
		this.dispSayGost = dispSayGost;
	}

	public String getFaizOraniDegismezi() {
		return faizOraniDegismezi;
	}

	public void setFaizOraniDegismezi(String faizOraniDegismezi) {
		this.faizOraniDegismezi = faizOraniDegismezi;
	}

	public String getFaizOraniTuru() {
		return faizOraniTuru;
	}

	public void setFaizOraniTuru(String faizOraniTuru) {
		this.faizOraniTuru = faizOraniTuru;
	}

	public BigDecimal getFiyatlandirmaTabani() {
		return fiyatlandirmaTabani;
	}

	public void setFiyatlandirmaTabani(BigDecimal fiyatlandirmaTabani) {
		this.fiyatlandirmaTabani = fiyatlandirmaTabani;
	}

	public String getGecersizlikGost() {
		return gecersizlikGost;
	}

	public void setGecersizlikGost(String gecersizlikGost) {
		this.gecersizlikGost = gecersizlikGost;
	}

	public BigDecimal getIhaleBaslFiyati() {
		return ihaleBaslFiyati;
	}

	public void setIhaleBaslFiyati(BigDecimal ihaleBaslFiyati) {
		this.ihaleBaslFiyati = ihaleBaslFiyati;
	}

	public BigDecimal getIhaleNo() {
		return ihaleNo;
	}

	public void setIhaleNo(BigDecimal ihaleNo) {
		this.ihaleNo = ihaleNo;
	}

	public BigDecimal getIhracEdilenNominal() {
		return ihracEdilenNominal;
	}

	public void setIhracEdilenNominal(BigDecimal ihracEdilenNominal) {
		this.ihracEdilenNominal = ihracEdilenNominal;
	}

	public Date getIhaleTarihi() {
		return ihaleTarihi;
	}

	public void setIhaleTarihi(Date ihaleTarihi) {
		this.ihaleTarihi = ihaleTarihi;
	}

	public Date getIhracTarihi() {
		return ihracTarihi;
	}

	public void setIhracTarihi(Date ihracTarihi) {
		this.ihracTarihi = ihracTarihi;
	}

	public String getIhracTuru() {
		return ihracTuru;
	}

	public void setIhracTuru(String ihracTuru) {
		this.ihracTuru = ihracTuru;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public BigDecimal getItfaKuru() {
		return itfaKuru;
	}

	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
	}

	public String getKiymetAdi() {
		return kiymetAdi;
	}

	public void setKiymetAdi(String kiymetAdi) {
		this.kiymetAdi = kiymetAdi;
	}

	public String getKiymetNevi() {
		return kiymetNevi;
	}

	public void setKiymetNevi(String kiymetNevi) {
		this.kiymetNevi = kiymetNevi;
	}

	public String getKuponSikligi() {
		return kuponSikligi;
	}

	public void setKuponSikligi(String kuponSikligi) {
		this.kuponSikligi = kuponSikligi;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSatilmazlikGost() {
		return satilmazlikGost;
	}

	public void setSatilmazlikGost(String satilmazlikGost) {
		this.satilmazlikGost = satilmazlikGost;
	}

	public BigDecimal getVergiOrani() {
		return vergiOrani;
	}

	public void setVergiOrani(BigDecimal vergiOrani) {
		this.vergiOrani = vergiOrani;
	}

	public String getOstDescOid() {
		return ostDescOid;
	}

	public void setOstDescOid(String ostDescOid) {
		this.ostDescOid = ostDescOid;
	}

	public String getDibsTuru() {
		return dibsTuru;
	}

	public void setDibsTuru(String dibsTuru) {
		this.dibsTuru = dibsTuru;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSDesc))
			return false;
		DIBSDesc castOther = (DIBSDesc) other;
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
	 * @return Returns the stripIsinOid.
	 */
	public String getStripIsinOid() {
		return stripIsinOid;
	}

	/**
	 * @param stripIsinOid The stripIsinOid to set.
	 */
	public void setStripIsinOid(String stripIsinOid) {
		this.stripIsinOid = stripIsinOid;
	}

	/**
	 * @return the collManager
	 */
	public String getCollManager() {
		return collManager;
	}

	/**
	 * @param collManager the collManager to set
	 */
	public void setCollManager(String collManager) {
		this.collManager = collManager;
	}

	/**
	 * @return the collRate
	 */
	public String getCollRate() {
		return collRate;
	}

	/**
	 * @param collRate the collRate to set
	 */
	public void setCollRate(String collRate) {
		this.collRate = collRate;
	}

	/**
	 * @return the collAsetType
	 */
	public String getCollAsetType() {
		return collAsetType;
	}

	/**
	 * @param collAsetType the collAsetType to set
	 */
	public void setCollAsetType(String collAsetType) {
		this.collAsetType = collAsetType;
	}

	/**
	 * @return the floatRateRef
	 */
	public String getFloatRateRef() {
		return floatRateRef;
	}

	/**
	 * @param floatRateRef the floatRateRef to set
	 */
	public void setFloatRateRef(String floatRateRef) {
		this.floatRateRef = floatRateRef;
	}

	/**
	 * @return the isCollAsetTypeValue
	 */
	public String getIsCollAsetTypeValue() {
		return isCollAsetTypeValue;
	}

	/**
	 * @param isCollAsetTypeValue the isCollAsetTypeValue to set
	 */
	public void setIsCollAsetTypeValue(String isCollAsetTypeValue) {
		this.isCollAsetTypeValue = isCollAsetTypeValue;
	}

}
