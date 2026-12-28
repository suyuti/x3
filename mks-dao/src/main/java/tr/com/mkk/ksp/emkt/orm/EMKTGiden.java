package tr.com.mkk.ksp.emkt.orm;

import java.io.Serializable;
import java.sql.Clob;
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
@Table(name = "EMKT_GIDEN")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTGiden implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "TARIH")
	private Date tarih;

	@Column(name = "GONDEREN_KATILIMCI_KODU")
	private String gonderenKatilimciKodu;

	@Column(name = "GONDEREN_SUBE_KODU")
	private String gonderenSubeKodu;

	@Column(name = "SORGU_NUMARASI")
	private String sorguNumarasi;

	@Column(name = "ALAN_KATILIMCI_KODU")
	private String alanKatilimciKodu;

	@Column(name = "ALAN_SUBE_KODU")
	private String alanSubeKodu;

	@Column(name = "ONCELIK")
	private String oncelik;

	@Column(name = "GIRIS_ZAMANI")
	private String girisZamani;

	@Column(name = "ISLEM_ZAMANI")
	private String islemZamani;

	@Column(name = "MESAJ_KODU")
	private String mesajKodu;

	@Column(name = "DURUM")
	private String durum;

	@Column(name = "MESAJ_OID")
	private String mesajOid;

	@Column(name = "HATA")
	private String hata;

	@Column(name = "HATA_ACIKLAMA")
	private String hataAciklama;

	@Column(name = "SERVIS_PARAMETRE")
	private Clob servisParametre;

	@Column(name = "SV_SOZLESME_NO")
	private String svSozlesmeNo;

	@Column(name = "TCMB_MESAJ_DURUM")
	private String tcmbMesajDurum;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EMKTGiden(Date tarih, String gonderenKatilimciKodu, String gonderenSubeKodu, String sorguNumarasi, String alanKatilimciKodu,
	        String alanSubeKodu, String oncelik, String girisZamani, String islemZamani, String mesajKodu, String durum, String mesajOid, String hata,
	        Clob servisParametre, String svSozlesmeNo, String tcmbMesajDurum) {
		this.tarih = tarih;
		this.gonderenKatilimciKodu = gonderenKatilimciKodu;
		this.gonderenSubeKodu = gonderenSubeKodu;
		this.sorguNumarasi = sorguNumarasi;
		this.alanKatilimciKodu = alanKatilimciKodu;
		this.alanSubeKodu = alanSubeKodu;
		this.oncelik = oncelik;
		this.girisZamani = girisZamani;
		this.islemZamani = islemZamani;
		this.mesajKodu = mesajKodu;
		this.durum = durum;
		this.mesajOid = mesajOid;
		this.hata = hata;
		this.servisParametre = servisParametre;
		this.svSozlesmeNo = svSozlesmeNo;
		this.tcmbMesajDurum = tcmbMesajDurum;
	}

	/** default constructor */
	public EMKTGiden() {
	}

	/** minimal constructor */
	public EMKTGiden(Clob servisParametre) {
		this.servisParametre = servisParametre;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getTarih() {
		return this.tarih;
	}

	public void setTarih(Date tarih) {
		this.tarih = tarih;
	}

	public String getGonderenKatilimciKodu() {
		return this.gonderenKatilimciKodu;
	}

	public void setGonderenKatilimciKodu(String gonderenKatilimciKodu) {
		this.gonderenKatilimciKodu = gonderenKatilimciKodu;
	}

	public String getGonderenSubeKodu() {
		return this.gonderenSubeKodu;
	}

	public void setGonderenSubeKodu(String gonderenSubeKodu) {
		this.gonderenSubeKodu = gonderenSubeKodu;
	}

	public String getSorguNumarasi() {
		return this.sorguNumarasi;
	}

	public void setSorguNumarasi(String sorguNumarasi) {
		this.sorguNumarasi = sorguNumarasi;
	}

	public String getAlanKatilimciKodu() {
		return this.alanKatilimciKodu;
	}

	public void setAlanKatilimciKodu(String alanKatilimciKodu) {
		this.alanKatilimciKodu = alanKatilimciKodu;
	}

	public String getAlanSubeKodu() {
		return this.alanSubeKodu;
	}

	public void setAlanSubeKodu(String alanSubeKodu) {
		this.alanSubeKodu = alanSubeKodu;
	}

	public String getOncelik() {
		return this.oncelik;
	}

	public void setOncelik(String oncelik) {
		this.oncelik = oncelik;
	}

	public String getGirisZamani() {
		return this.girisZamani;
	}

	public void setGirisZamani(String girisZamani) {
		this.girisZamani = girisZamani;
	}

	public String getIslemZamani() {
		return this.islemZamani;
	}

	public void setIslemZamani(String islemZamani) {
		this.islemZamani = islemZamani;
	}

	public String getMesajKodu() {
		return this.mesajKodu;
	}

	public void setMesajKodu(String mesajKodu) {
		this.mesajKodu = mesajKodu;
	}

	public String getDurum() {
		return this.durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public String getMesajOid() {
		return this.mesajOid;
	}

	public void setMesajOid(String mesajOid) {
		this.mesajOid = mesajOid;
	}

	public String getHata() {
		return this.hata;
	}

	public void setHata(String hata) {
		this.hata = hata;
	}

	public Clob getServisParametre() {
		return this.servisParametre;
	}

	public void setServisParametre(Clob servisParametre) {
		this.servisParametre = servisParametre;
	}

	public String getSvSozlesmeNo() {
		return this.svSozlesmeNo;
	}

	public void setSvSozlesmeNo(String svSozlesmeNo) {
		this.svSozlesmeNo = svSozlesmeNo;
	}

	public String getTcmbMesajDurum() {
		return this.tcmbMesajDurum;
	}

	public void setTcmbMesajDurum(String tcmbMesajDurum) {
		this.tcmbMesajDurum = tcmbMesajDurum;
	}

	public String getHataAciklama() {
		return hataAciklama;
	}

	public void setHataAciklama(String hataAciklama) {
		this.hataAciklama = hataAciklama;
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
		if (!(other instanceof EMKTGiden))
			return false;
		EMKTGiden castOther = (EMKTGiden) other;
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
