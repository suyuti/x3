package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MERSIS_TEMSILCI_BILGISI")
@Where(clause = "RECORD_STATUS='A'")
public class MersisTemsilciBilgisi implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ADI_SOYAD_UNVAN")
	private String adSoyadUnvan;

	@Column(name = "KIMLIK_NO")
	private String kimlikNo;

	@Column(name = "PASAPORT_NO")
	private String pasaportNo;

	@Column(name = "KISI_TIPI")
	private String kisiTipi;

	@Column(name = "AD_HAR_EDEN_KISI")
	private String adinaHareketEdenKisi;

	@Column(name = "AD_HAR_EDEN_KISI_KIMLIK_NO")
	private String adinaHareketEdenKisiKimlikNo;

	@Column(name = "AD_HAR_EDEN_KISI_PASAPORT_NO")
	private String adinaHareketEdenKisiPasaportNo;

	@Column(name = "UYRUGU")
	private String uyrugu;

	@Column(name = "YETKI_SURESI_GUN")
	private String yetkiSuresiGun;

	@Column(name = "YETKI_SURESI_AY")
	private String yetkiSuresiAy;

	@Column(name = "YETKI_SURESI_YIL")
	private String yetkiSuresiYıl;

	@Column(name = "SINIRSIZ_MI")
	private String sinirsizMi;

	@Column(name = "TEMSIL_YETKI_SEKLI")
	private String temsilYetkiSekli;

	@Column(name = "BASLANGIC_TARIHI")
	private String baslangicTarihi;

	@Column(name = "BITIS_TARIHI")
	private String bitisTarihi;

	@Column(name = "AKTIF_PASIF")
	private String aktifPasif;

	@NotNull(message = "[MERSIS_TEMSILCI_BILGISI] tablosundaki [MERSIS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MERSIS_OID")
	private String mersisOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAdSoyadUnvan() {
		return adSoyadUnvan;
	}

	public void setAdSoyadUnvan(String adSoyadUnvan) {
		this.adSoyadUnvan = adSoyadUnvan;
	}

	public String getKimlikNo() {
		return kimlikNo;
	}

	public void setKimlikNo(String kimlikNo) {
		this.kimlikNo = kimlikNo;
	}

	public String getPasaportNo() {
		return pasaportNo;
	}

	public void setPasaportNo(String pasaportNo) {
		this.pasaportNo = pasaportNo;
	}

	public String getKisiTipi() {
		return kisiTipi;
	}

	public void setKisiTipi(String kisiTipi) {
		this.kisiTipi = kisiTipi;
	}

	public String getAdinaHareketEdenKisi() {
		return adinaHareketEdenKisi;
	}

	public void setAdinaHareketEdenKisi(String adinaHareketEdenKisi) {
		this.adinaHareketEdenKisi = adinaHareketEdenKisi;
	}

	public String getAdinaHareketEdenKisiKimlikNo() {
		return adinaHareketEdenKisiKimlikNo;
	}

	public void setAdinaHareketEdenKisiKimlikNo(String adinaHareketEdenKisiKimlikNo) {
		this.adinaHareketEdenKisiKimlikNo = adinaHareketEdenKisiKimlikNo;
	}

	public String getAdinaHareketEdenKisiPasaportNo() {
		return adinaHareketEdenKisiPasaportNo;
	}

	public void setAdinaHareketEdenKisiPasaportNo(String adinaHareketEdenKisiPasaportNo) {
		this.adinaHareketEdenKisiPasaportNo = adinaHareketEdenKisiPasaportNo;
	}

	public String getUyrugu() {
		return uyrugu;
	}

	public void setUyrugu(String uyrugu) {
		this.uyrugu = uyrugu;
	}

	public String getYetkiSuresiGun() {
		return yetkiSuresiGun;
	}

	public void setYetkiSuresiGun(String yetkiSuresiGun) {
		this.yetkiSuresiGun = yetkiSuresiGun;
	}

	public String getYetkiSuresiAy() {
		return yetkiSuresiAy;
	}

	public void setYetkiSuresiAy(String yetkiSuresiAy) {
		this.yetkiSuresiAy = yetkiSuresiAy;
	}

	public String getYetkiSuresiYıl() {
		return yetkiSuresiYıl;
	}

	public void setYetkiSuresiYıl(String yetkiSuresiYıl) {
		this.yetkiSuresiYıl = yetkiSuresiYıl;
	}

	public String getSinirsizMi() {
		return sinirsizMi;
	}

	public void setSinirsizMi(String sinirsizMi) {
		this.sinirsizMi = sinirsizMi;
	}

	public String getTemsilYetkiSekli() {
		return temsilYetkiSekli;
	}

	public void setTemsilYetkiSekli(String temsilYetkiSekli) {
		this.temsilYetkiSekli = temsilYetkiSekli;
	}

	public String getBaslangicTarihi() {
		return baslangicTarihi;
	}

	public void setBaslangicTarihi(String baslangicTarihi) {
		this.baslangicTarihi = baslangicTarihi;
	}

	public String getBitisTarihi() {
		return bitisTarihi;
	}

	public void setBitisTarihi(String bitisTarihi) {
		this.bitisTarihi = bitisTarihi;
	}

	public String getAktifPasif() {
		return aktifPasif;
	}

	public void setAktifPasif(String aktifPasif) {
		this.aktifPasif = aktifPasif;
	}

	public String getMersisOid() {
		return mersisOid;
	}

	public void setMersisOid(String mersisOid) {
		this.mersisOid = mersisOid;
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
		if (!(other instanceof MersisTemsilciBilgisi))
			return false;
		MersisTemsilciBilgisi castOther = (MersisTemsilciBilgisi) other;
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
