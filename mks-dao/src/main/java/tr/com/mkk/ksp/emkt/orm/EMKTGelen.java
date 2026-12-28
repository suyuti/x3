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
@Table(name = "EMKT_GELEN")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTGelen implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ALAN_KATILIMCI_KODU")
	private String alanKatilimciKodu;

	@Column(name = "ALAN_SUBE_KODU")
	private String alanSubeKodu;

	@Column(name = "DURUM")
	private String durum;

	@Column(name = "GIRIS_ZAMANI")
	private String girisZamani;

	@Column(name = "GONDEREN_KATILIMCI_KODU")
	private String gonderenKatilimciKodu;

	@Column(name = "GONDEREN_SUBE_KODU")
	private String gonderenSubeKodu;

	@Column(name = "HATA")
	private String hata;

	@Column(name = "HATA_ACIKLAMA")
	private String hataAciklama;

	@Column(name = "ISLEM_ZAMANI")
	private String islemZamani;

	@Column(name = "ISTEM_NUMARASI")
	private int istemNumarasi;

	@Column(name = "MESAJ_KODU")
	private String mesajKodu;

	@Column(name = "MESAJ_OID")
	private String mesajOid;

	@Column(name = "ONCELIK")
	private String oncelik;

	@Column(name = "SERVIS_PARAMETRE")
	private Clob servisParametre;

	@Column(name = "SORGU_NUMARASI")
	private String sorguNumarasi;

	@Column(name = "TARIH")
	private Date tarih;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SERVIS_ADI")
	private String servisAdi;

	/** full constructor */
	public EMKTGelen(String alanKatilimciKodu, String alanSubeKodu, String durum, String girisZamani, String gonderenKatilimciKodu,
	        String gonderenSubeKodu, String hata, String islemZamani, int istemNumarasi, String mesajKodu, String mesajOid, String oncelik,
	        Clob servisParametre, String sorguNumarasi, Date tarih, String recordStatus) {
		this.alanKatilimciKodu = alanKatilimciKodu;
		this.alanSubeKodu = alanSubeKodu;
		this.durum = durum;
		this.girisZamani = girisZamani;
		this.gonderenKatilimciKodu = gonderenKatilimciKodu;
		this.gonderenSubeKodu = gonderenSubeKodu;
		this.hata = hata;
		this.islemZamani = islemZamani;
		this.istemNumarasi = istemNumarasi;
		this.mesajKodu = mesajKodu;
		this.mesajOid = mesajOid;
		this.oncelik = oncelik;
		this.servisParametre = servisParametre;
		this.sorguNumarasi = sorguNumarasi;
		this.tarih = tarih;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EMKTGelen() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getDurum() {
		return this.durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public String getGirisZamani() {
		return this.girisZamani;
	}

	public void setGirisZamani(String girisZamani) {
		this.girisZamani = girisZamani;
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

	public String getHata() {
		return this.hata;
	}

	public void setHata(String hata) {
		this.hata = hata;
	}

	public String getIslemZamani() {
		return this.islemZamani;
	}

	public void setIslemZamani(String islemZamani) {
		this.islemZamani = islemZamani;
	}

	public int getIstemNumarasi() {
		return this.istemNumarasi;
	}

	public void setIstemNumarasi(int istemNumarasi) {
		this.istemNumarasi = istemNumarasi;
	}

	public String getMesajKodu() {
		return this.mesajKodu;
	}

	public void setMesajKodu(String mesajKodu) {
		this.mesajKodu = mesajKodu;
	}

	public String getMesajOid() {
		return this.mesajOid;
	}

	public void setMesajOid(String mesajOid) {
		this.mesajOid = mesajOid;
	}

	public String getOncelik() {
		return this.oncelik;
	}

	public void setOncelik(String oncelik) {
		this.oncelik = oncelik;
	}

	public Clob getServisParametre() {
		return this.servisParametre;
	}

	public void setServisParametre(Clob servisParametre) {
		this.servisParametre = servisParametre;
	}

	public String getSorguNumarasi() {
		return this.sorguNumarasi;
	}

	public void setSorguNumarasi(String sorguNumarasi) {
		this.sorguNumarasi = sorguNumarasi;
	}

	public Date getTarih() {
		return this.tarih;
	}

	public void setTarih(Date tarih) {
		this.tarih = tarih;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getServisAdi() {
		return servisAdi;
	}

	public void setServisAdi(String servisAdi) {
		this.servisAdi = servisAdi;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public String getHataAciklama() {
		return hataAciklama;
	}

	public void setHataAciklama(String hataAciklama) {
		this.hataAciklama = hataAciklama;
	}

	public boolean equals(Object other) {
		if (!(other instanceof EMKTGelen))
			return false;
		EMKTGelen castOther = (EMKTGelen) other;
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
