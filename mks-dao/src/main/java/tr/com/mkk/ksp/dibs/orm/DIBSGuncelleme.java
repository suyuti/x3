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
@Table(name = "DIBS_UPDS")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSGuncelleme implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [KIYMET_ADI] kolonu zorunlu bir alandır.")
	@Column(name = "KIYMET_ADI")
	private String kiymetAdi;

	@Column(name = "STRIP_ISIN_OID")
	private String stripIsinOid;

	@Column(name = "DIBS_TURU")
	private String dibsTuru;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [IHRAC_TARIHI] kolonu zorunlu bir alandır.")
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

	@Column(name = "IHALE_NOMINALI")
	private BigDecimal ihaleNominali;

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

	@NotNull(message = "[DIBS_UPDS] tablosundaki [VERGI_ORANI] kolonu zorunlu bir alandır.")
	@Column(name = "VERGI_ORANI")
	private BigDecimal vergiOrani;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [KUPON_SAYISI] kolonu zorunlu bir alandır.")
	@Column(name = "KUPON_SAYISI")
	private BigDecimal kuponSayisi;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [KUPON_SIKLIGI] kolonu zorunlu bir alandır.")
	@Column(name = "KUPON_SIKLIGI")
	private String kuponSikligi;

	@Column(name = "FAIZ_ORANI_TURU")
	private String faizOraniTuru;

	@Column(name = "FAIZ_ORANI_DEGISMEZI")
	private String faizOraniDegismezi;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [FIYATLANDIRMA_TABANI] kolonu zorunlu bir alandır.")
	@Column(name = "FIYATLANDIRMA_TABANI")
	private BigDecimal fiyatlandirmaTabani;

	@Column(name = "ACIKLAMA")
	private String aciklama;

	@NotNull(message = "[DIBS_UPDS] tablosundaki [DURUM_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "DURUM_KODU")
	private String durumKodu;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DIBSGuncelleme(String isinOid, Date ihracTarihi, String ihracTuru, String kiymetNevi, BigDecimal vergiOrani, BigDecimal kuponSayisi,
	        String recordStatus) {
		this.isinOid = isinOid;
		this.ihracTarihi = ihracTarihi;
		this.ihracTuru = ihracTuru;
		this.kiymetNevi = kiymetNevi;
		this.vergiOrani = vergiOrani;
		this.kuponSayisi = kuponSayisi;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DIBSGuncelleme() {
	}

	public String getDurumKodu() {
		return durumKodu;
	}

	public void setDurumKodu(String durumKodu) {
		this.durumKodu = durumKodu;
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

	public String getDibsTuru() {
		return dibsTuru;
	}

	public void setDibsTuru(String dibsTuru) {
		this.dibsTuru = dibsTuru;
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

	public BigDecimal getIhaleNominali() {
		return ihaleNominali;
	}

	public void setIhaleNominali(BigDecimal ihaleNominali) {
		this.ihaleNominali = ihaleNominali;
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

	public BigDecimal getKuponSayisi() {
		return kuponSayisi;
	}

	public void setKuponSayisi(BigDecimal kuponSayisi) {
		this.kuponSayisi = kuponSayisi;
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

	// public Date getVadeTarihi() {
	// return vadeTarihi;
	// }
	// public void setVadeTarihi(Date vadeTarihi) {
	// this.vadeTarihi = vadeTarihi;
	// }
	public BigDecimal getVergiOrani() {
		return vergiOrani;
	}

	public void setVergiOrani(BigDecimal vergiOrani) {
		this.vergiOrani = vergiOrani;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSGuncelleme))
			return false;
		DIBSGuncelleme castOther = (DIBSGuncelleme) other;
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
}
