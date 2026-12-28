package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "BORCLANMA_OTC_ISLEM")
@Where(clause = "RECORD_STATUS='A'")
public class BorclanmaOtcIslem implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BILDIREN_UYE")
	private String bildirenUye;

	@Column(name = "MESAJ_OID")
	private String mesajOid;

	@Column(name = "SILEN_MESAJ_OID")
	private String silenMesajOid;

	@Column(name = "SIRA_NO")
	private long siraNo;

	@Column(name = "RAPORLAMA_TARIHI")
	private Date raporlamaTarihi;

	@Column(name = "ISLEM_AMACI")
	private String islemAmaci;

	@Column(name = "ISLEM_PLATFORMU")
	private String islemPlatformu;

	@Column(name = "ISLEM_PLATFORM_KODU")
	private String islemPlatformKodu;

	@Column(name = "ISLEM_TARIHI")
	private Date islemTarihi;

	@Column(name = "ISLEM_SAATI")
	private String islemSaati;

	@Column(name = "ISLEM_VALOR_TARIHI")
	private Date islemValorTarihi;

	@Column(name = "ISLEM_VADE_TARIHI")
	private Date islemVadeTarihi;

	@Column(name = "ISLEM_PIYASA_DEGERI")
	private BigDecimal islemPiyasaDegeri;

	@Column(name = "ISLEM_PIYASA_DEGERI_TL")
	private BigDecimal islemPiyasaDegeriTL;

	@Column(name = "ISLEM_PIYASA_DEGERI_PARA_BRM")
	private String islemPiyasaDegeriParaBirimi;

	@Column(name = "ISLEM_NOMINAL_DEGERI")
	private BigDecimal islemNominalDegeri;

	@Column(name = "ISLEM_NOMINAL_DEGERI_TL")
	private BigDecimal islemNominalDegeriTL;

	@Column(name = "ISLEM_NOMINAL_DEGERI_PARA_BRM")
	private String islemNominalDegeriParaBirimi;

	@Column(name = "MK_ALAN_KIMLIK_KODU_TURU")
	private String mkAlanKimlikKoduTuru;

	@Column(name = "MK_ALAN_KIMLIK_KODU")
	private String mkAlanKimlikKodu;

	@Column(name = "MK_ALAN_UNVAN_AD")
	private String mkAlanUnvanAd;

	@Column(name = "MK_ALAN_ULKE_KODU")
	private String mkAlanUlkeKodu;

	@Column(name = "MK_ALAN_NF_KIMLIK_KODU_TURU")
	private String mkAlanNfKimlikKoduTuru;

	@Column(name = "MK_ALAN_NF_KIMLIK_KODU")
	private String mkAlanNfKimlikKodu;

	@Column(name = "MK_ALAN_NF_UNVAN_AD")
	private String mkAlanNfUnvanAd;

	@Column(name = "MK_ALAN_NF_ULKE_KODU")
	private String mkAlanNfUlkeKodu;

	@Column(name = "MK_SATAN_KIMLIK_KODU_TURU")
	private String mkSatanKimlikKoduTuru;

	@Column(name = "MK_SATAN_KIMLIK_KODU")
	private String mkSatanKimlikKodu;

	@Column(name = "MK_SATAN_UNVAN_AD")
	private String mkSatanUnvanAd;

	@Column(name = "MK_SATAN_ULKE_KODU")
	private String mkSatanUlkeKodu;

	@Column(name = "MK_SATAN_NF_KIMLIK_KODU_TURU")
	private String mkSatanNfKimlikKoduTuru;

	@Column(name = "MK_SATAN_NF_KIMLIK_KODU")
	private String mkSatanNfKimlikKodu;

	@Column(name = "MK_SATAN_NF_UNVAN_AD")
	private String mkSatanNfUnvanAd;

	@Column(name = "MK_SATAN_NF_ULKE_KODU")
	private String mkSatanNfUlkeKodu;

	@Column(name = "MK_IHRAC_TUR_KODU")
	private String mkIhracTurKodu;

	@Column(name = "MK_ISIN_KODU")
	private String mkIsinKodu;

	@Column(name = "MK_IHRACCI_KIMLIK_KODU_TURU")
	private String mkIhracciKimlikKoduTuru;

	@Column(name = "MK_IHRACCI_KIMLIK_KODU")
	private String mkIhracciKimlikKodu;

	@Column(name = "MK_IHRACCI_UNVANI")
	private String mkIhracciUnvani;

	@Column(name = "MK_MK_ITFA_TARIHI")
	private Date mkItfaTarihi;

	@Column(name = "MK_KIYMET_CINSI")
	private String mkKiymetCinsi;

	@Column(name = "KUPON_ODEME_SIKLIGI")
	private int kuponOdemeYogunlugu;

	@Column(name = "MK_OPSIYON_KOSULU")
	private String mkOpsiyonKosulu;

	@Column(name = "MK_OPSIYON_TIPI")
	private String mkOpsiyonTipi;

	@Column(name = "PARA_BIRIMI_KODU")
	private String paraBirimiKodu;

	@Column(name = "ENDEKS")
	private String endeks;

	@Column(name = "BILANCO_ICI_DISI")
	private String bilancoIciDisi;

	@Column(name = "ISLEM_SONUCU_SAKLAMA_KURULUSU")
	private String islemSonucuSaklamaKurulusu;

	@Column(name = "MK_NIHAI_SAKLAMA_KURULUSU")
	private String mkNihaiSaklamaKurulusu;

	@Column(name = "KUPON_FAIZ_ORANI")
	private BigDecimal kuponFaizOrani;

	@Column(name = "SABIT_KUPONLU_REFERANS_FAIZ")
	private String sabitKuponluReferansFaiz;

	@Column(name = "DEGISKEN_KUPONLU_REFERANS_FAIZ")
	private String degiskenKuponluReferansFaiz;

	@Column(name = "DEGISKEN_KUPONLU_EK_FAIZ_ORANI")
	private BigDecimal degiskenKuponluEkFaizOrani;

	@Column(name = "REESKONT_FAIZ_ORANI")
	private BigDecimal reeskontFaizOrani;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBildirenUye() {
		return bildirenUye;
	}

	public void setBildirenUye(String bildirenUye) {
		this.bildirenUye = bildirenUye;
	}

	public String getMesajOid() {
		return mesajOid;
	}

	public void setMesajOid(String mesajOid) {
		this.mesajOid = mesajOid;
	}

	public long getSiraNo() {
		return siraNo;
	}

	public void setSiraNo(long siraNo) {
		this.siraNo = siraNo;
	}

	public Date getRaporlamaTarihi() {
		return raporlamaTarihi;
	}

	public void setRaporlamaTarihi(Date raporlamaTarihi) {
		this.raporlamaTarihi = raporlamaTarihi;
	}

	public String getIslemAmaci() {
		return islemAmaci;
	}

	public void setIslemAmaci(String islemAmaci) {
		this.islemAmaci = islemAmaci;
	}

	public Date getIslemTarihi() {
		return islemTarihi;
	}

	public void setIslemTarihi(Date islemTarihi) {
		this.islemTarihi = islemTarihi;
	}

	public Date getIslemValorTarihi() {
		return islemValorTarihi;
	}

	public void setIslemValorTarihi(Date islemValorTarihi) {
		this.islemValorTarihi = islemValorTarihi;
	}

	public Date getIslemVadeTarihi() {
		return islemVadeTarihi;
	}

	public void setIslemVadeTarihi(Date islemVadeTarihi) {
		this.islemVadeTarihi = islemVadeTarihi;
	}

	public BigDecimal getIslemPiyasaDegeri() {
		return islemPiyasaDegeri;
	}

	public void setIslemPiyasaDegeri(BigDecimal islemPiyasaDegeri) {
		this.islemPiyasaDegeri = islemPiyasaDegeri;
	}

	public String getIslemPiyasaDegeriParaBirimi() {
		return islemPiyasaDegeriParaBirimi;
	}

	public void setIslemPiyasaDegeriParaBirimi(String islemPiyasaDegeriParaBirimi) {
		this.islemPiyasaDegeriParaBirimi = islemPiyasaDegeriParaBirimi;
	}

	public BigDecimal getIslemNominalDegeri() {
		return islemNominalDegeri;
	}

	public void setIslemNominalDegeri(BigDecimal islemNominalDegeri) {
		this.islemNominalDegeri = islemNominalDegeri;
	}

	public String getIslemNominalDegeriParaBirimi() {
		return islemNominalDegeriParaBirimi;
	}

	public void setIslemNominalDegeriParaBirimi(String islemNominalDegeriParaBirimi) {
		this.islemNominalDegeriParaBirimi = islemNominalDegeriParaBirimi;
	}

	public String getMkAlanKimlikKoduTuru() {
		return mkAlanKimlikKoduTuru;
	}

	public void setMkAlanKimlikKoduTuru(String mkAlanKimlikKoduTuru) {
		this.mkAlanKimlikKoduTuru = mkAlanKimlikKoduTuru;
	}

	public String getMkAlanKimlikKodu() {
		return mkAlanKimlikKodu;
	}

	public void setMkAlanKimlikKodu(String mkAlanKimlikKodu) {
		this.mkAlanKimlikKodu = mkAlanKimlikKodu;
	}

	public String getMkAlanUnvanAd() {
		return mkAlanUnvanAd;
	}

	public void setMkAlanUnvanAd(String mkAlanUnvanAd) {
		this.mkAlanUnvanAd = mkAlanUnvanAd;
	}

	public String getMkAlanNfKimlikKoduTuru() {
		return mkAlanNfKimlikKoduTuru;
	}

	public void setMkAlanNfKimlikKoduTuru(String mkAlanNfKimlikKoduTuru) {
		this.mkAlanNfKimlikKoduTuru = mkAlanNfKimlikKoduTuru;
	}

	public String getMkAlanNfKimlikKodu() {
		return mkAlanNfKimlikKodu;
	}

	public void setMkAlanNfKimlikKodu(String mkAlanNfKimlikKodu) {
		this.mkAlanNfKimlikKodu = mkAlanNfKimlikKodu;
	}

	public String getMkAlanNfUnvanAd() {
		return mkAlanNfUnvanAd;
	}

	public void setMkAlanNfUnvanAd(String mkAlanNfUnvanAd) {
		this.mkAlanNfUnvanAd = mkAlanNfUnvanAd;
	}

	public String getMkSatanKimlikKoduTuru() {
		return mkSatanKimlikKoduTuru;
	}

	public void setMkSatanKimlikKoduTuru(String mkSatanKimlikKoduTuru) {
		this.mkSatanKimlikKoduTuru = mkSatanKimlikKoduTuru;
	}

	public String getMkSatanKimlikKodu() {
		return mkSatanKimlikKodu;
	}

	public void setMkSatanKimlikKodu(String mkSatanKimlikKodu) {
		this.mkSatanKimlikKodu = mkSatanKimlikKodu;
	}

	public String getMkSatanUnvanAd() {
		return mkSatanUnvanAd;
	}

	public void setMkSatanUnvanAd(String mkSatanUnvanAd) {
		this.mkSatanUnvanAd = mkSatanUnvanAd;
	}

	public String getMkSatanNfKimlikKoduTuru() {
		return mkSatanNfKimlikKoduTuru;
	}

	public void setMkSatanNfKimlikKoduTuru(String mkSatanNfKimlikKoduTuru) {
		this.mkSatanNfKimlikKoduTuru = mkSatanNfKimlikKoduTuru;
	}

	public String getMkSatanNfKimlikKodu() {
		return mkSatanNfKimlikKodu;
	}

	public void setMkSatanNfKimlikKodu(String mkSatanNfKimlikKodu) {
		this.mkSatanNfKimlikKodu = mkSatanNfKimlikKodu;
	}

	public String getMkSatanNfUnvanAd() {
		return mkSatanNfUnvanAd;
	}

	public void setMkSatanNfUnvanAd(String mkSatanNfUnvanAd) {
		this.mkSatanNfUnvanAd = mkSatanNfUnvanAd;
	}

	public String getMkIsinKodu() {
		return mkIsinKodu;
	}

	public void setMkIsinKodu(String mkIsinKodu) {
		this.mkIsinKodu = mkIsinKodu;
	}

	public String getMkIhracciKimlikKoduTuru() {
		return mkIhracciKimlikKoduTuru;
	}

	public void setMkIhracciKimlikKoduTuru(String mkIhracciKimlikKoduTuru) {
		this.mkIhracciKimlikKoduTuru = mkIhracciKimlikKoduTuru;
	}

	public String getMkIhracciKimlikKodu() {
		return mkIhracciKimlikKodu;
	}

	public void setMkIhracciKimlikKodu(String mkIhracciKimlikKodu) {
		this.mkIhracciKimlikKodu = mkIhracciKimlikKodu;
	}

	public String getMkIhracciUnvani() {
		return mkIhracciUnvani;
	}

	public void setMkIhracciUnvani(String mkIhracciUnvani) {
		this.mkIhracciUnvani = mkIhracciUnvani;
	}

	public Date getMkItfaTarihi() {
		return mkItfaTarihi;
	}

	public void setMkItfaTarihi(Date mkItfaTarihi) {
		this.mkItfaTarihi = mkItfaTarihi;
	}

	public String getMkKiymetCinsi() {
		return mkKiymetCinsi;
	}

	public void setMkKiymetCinsi(String mkKiymetCinsi) {
		this.mkKiymetCinsi = mkKiymetCinsi;
	}

	public String getMkOpsiyonKosulu() {
		return mkOpsiyonKosulu;
	}

	public void setMkOpsiyonKosulu(String mkOpsiyonKosulu) {
		this.mkOpsiyonKosulu = mkOpsiyonKosulu;
	}

	public String getMkOpsiyonTipi() {
		return mkOpsiyonTipi;
	}

	public void setMkOpsiyonTipi(String mkOpsiyonTipi) {
		this.mkOpsiyonTipi = mkOpsiyonTipi;
	}

	public String getMkNihaiSaklamaKurulusu() {
		return mkNihaiSaklamaKurulusu;
	}

	public void setMkNihaiSaklamaKurulusu(String mkNihaiSaklamaKurulusu) {
		this.mkNihaiSaklamaKurulusu = mkNihaiSaklamaKurulusu;
	}

	public String getIslemPlatformu() {
		return islemPlatformu;
	}

	public void setIslemPlatformu(String islemPlatformu) {
		this.islemPlatformu = islemPlatformu;
	}

	public String getIslemPlatformKodu() {
		return islemPlatformKodu;
	}

	public void setIslemPlatformKodu(String islemPlatformKodu) {
		this.islemPlatformKodu = islemPlatformKodu;
	}

	public String getIslemSaati() {
		return islemSaati;
	}

	public void setIslemSaati(String islemSaati) {
		this.islemSaati = islemSaati;
	}

	public BigDecimal getIslemPiyasaDegeriTL() {
		return islemPiyasaDegeriTL;
	}

	public void setIslemPiyasaDegeriTL(BigDecimal islemPiyasaDegeriTL) {
		this.islemPiyasaDegeriTL = islemPiyasaDegeriTL;
	}

	public BigDecimal getIslemNominalDegeriTL() {
		return islemNominalDegeriTL;
	}

	public void setIslemNominalDegeriTL(BigDecimal islemNominalDegeriTL) {
		this.islemNominalDegeriTL = islemNominalDegeriTL;
	}

	public String getMkAlanUlkeKodu() {
		return mkAlanUlkeKodu;
	}

	public void setMkAlanUlkeKodu(String mkAlanUlkeKodu) {
		this.mkAlanUlkeKodu = mkAlanUlkeKodu;
	}

	public String getMkAlanNfUlkeKodu() {
		return mkAlanNfUlkeKodu;
	}

	public void setMkAlanNfUlkeKodu(String mkAlanNfUlkeKodu) {
		this.mkAlanNfUlkeKodu = mkAlanNfUlkeKodu;
	}

	public String getMkSatanUlkeKodu() {
		return mkSatanUlkeKodu;
	}

	public void setMkSatanUlkeKodu(String mkSatanUlkeKodu) {
		this.mkSatanUlkeKodu = mkSatanUlkeKodu;
	}

	public String getMkSatanNfUlkeKodu() {
		return mkSatanNfUlkeKodu;
	}

	public void setMkSatanNfUlkeKodu(String mkSatanNfUlkeKodu) {
		this.mkSatanNfUlkeKodu = mkSatanNfUlkeKodu;
	}

	public String getMkIhracTurKodu() {
		return mkIhracTurKodu;
	}

	public void setMkIhracTurKodu(String mkIhracTurKodu) {
		this.mkIhracTurKodu = mkIhracTurKodu;
	}

	public int getKuponOdemeYogunlugu() {
		return kuponOdemeYogunlugu;
	}

	public void setKuponOdemeYogunlugu(int kuponOdemeYogunlugu) {
		this.kuponOdemeYogunlugu = kuponOdemeYogunlugu;
	}

	public String getParaBirimiKodu() {
		return paraBirimiKodu;
	}

	public void setParaBirimiKodu(String paraBirimiKodu) {
		this.paraBirimiKodu = paraBirimiKodu;
	}

	public String getEndeks() {
		return endeks;
	}

	public void setEndeks(String endeks) {
		this.endeks = endeks;
	}

	public String getBilancoIciDisi() {
		return bilancoIciDisi;
	}

	public void setBilancoIciDisi(String bilancoIciDisi) {
		this.bilancoIciDisi = bilancoIciDisi;
	}

	public String getIslemSonucuSaklamaKurulusu() {
		return islemSonucuSaklamaKurulusu;
	}

	public void setIslemSonucuSaklamaKurulusu(String islemSonucuSaklamaKurulusu) {
		this.islemSonucuSaklamaKurulusu = islemSonucuSaklamaKurulusu;
	}

	public BigDecimal getKuponFaizOrani() {
		return kuponFaizOrani;
	}

	public void setKuponFaizOrani(BigDecimal kuponFaizOrani) {
		this.kuponFaizOrani = kuponFaizOrani;
	}

	public String getSabitKuponluReferansFaiz() {
		return sabitKuponluReferansFaiz;
	}

	public void setSabitKuponluReferansFaiz(String sabitKuponluReferansFaiz) {
		this.sabitKuponluReferansFaiz = sabitKuponluReferansFaiz;
	}

	public String getDegiskenKuponluReferansFaiz() {
		return degiskenKuponluReferansFaiz;
	}

	public void setDegiskenKuponluReferansFaiz(String degiskenKuponluReferansFaiz) {
		this.degiskenKuponluReferansFaiz = degiskenKuponluReferansFaiz;
	}

	public BigDecimal getDegiskenKuponluEkFaizOrani() {
		return degiskenKuponluEkFaizOrani;
	}

	public void setDegiskenKuponluEkFaizOrani(BigDecimal degiskenKuponluEkFaizOrani) {
		this.degiskenKuponluEkFaizOrani = degiskenKuponluEkFaizOrani;
	}

	public BigDecimal getReeskontFaizOrani() {
		return reeskontFaizOrani;
	}

	public void setReeskontFaizOrani(BigDecimal reeskontFaizOrani) {
		this.reeskontFaizOrani = reeskontFaizOrani;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSilenMesajOid() {
		return silenMesajOid;
	}

	public void setSilenMesajOid(String silenMesajOid) {
		this.silenMesajOid = silenMesajOid;
	}
}