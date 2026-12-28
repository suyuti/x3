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

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_TCMB_MKK_BAKIYE")
@Where(clause = "RECORD_STATUS='A'")
public class DibsTCMBMKKBakiye implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [BAKIYE_TARIHI] kolonu zorunlu bir alandır.")
	@Column(name = "BAKIYE_TARIHI")
	private Date bakiyeTarihi;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [DEPO_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "DEPO_KODU")
	private String depoKodu;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [GUN_BASI_MIKTARI] kolonu zorunlu bir alandır.")
	@Column(name = "GUN_BASI_MIKTARI")
	private BigDecimal gunbasiMiktari;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [ALACAKLANDIRILAN_MIKTAR] kolonu zorunlu bir alandır.")
	@Column(name = "ALACAKLANDIRILAN_MIKTAR")
	private BigDecimal alacaklandirilanMiktar;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [BORCLANDIRILAN_MIKTAR] kolonu zorunlu bir alandır.")
	@Column(name = "BORCLANDIRILAN_MIKTAR")
	private BigDecimal borclandirilanMiktar;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [DONDURULMUS_MIKTAR] kolonu zorunlu bir alandır.")
	@Column(name = "DONDURULMUS_MIKTAR")
	private BigDecimal dondurulmusMiktar;

	@NotNull(message = "[DIBS_TCMB_MKK_BAKIYE] tablosundaki [KALAN_MIKTAR] kolonu zorunlu bir alandır.")
	@Column(name = "KALAN_MIKTAR")
	private BigDecimal kalanMiktar;

	@Column(name = "FZKBOH_BAKIYE")
	private BigDecimal fzkbohBakiye;

	@Column(name = "OMNIBUS_BAKIYE")
	private BigDecimal omnibusBakiye;

	@Column(name = "DOLASIM_BAKIYE")
	private BigDecimal dolasimBakiye;

	@Column(name = "CAPITAL")
	private BigDecimal capital;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public DibsTCMBMKKBakiye() {

	}

	/**
	 * minumum constructor
	 */
	public DibsTCMBMKKBakiye(Date bakiyeTarihi, String isinMicOid,
	        String depoKodu, BigDecimal gunbasiMiktari,
	        BigDecimal alacaklandirilanMiktar, BigDecimal borclandirilanMiktar,
	        BigDecimal dondurulmusMiktar, BigDecimal kalanMiktar) {
		this.bakiyeTarihi = bakiyeTarihi;
		this.isinMicOid = isinMicOid;
		this.depoKodu = depoKodu;
		this.gunbasiMiktari = gunbasiMiktari;
		this.alacaklandirilanMiktar = alacaklandirilanMiktar;
		this.borclandirilanMiktar = borclandirilanMiktar;
		this.dondurulmusMiktar = dondurulmusMiktar;
		this.kalanMiktar = kalanMiktar;
	}

	/**
	 * full contructor
	 */
	public DibsTCMBMKKBakiye(Date bakiyeTarihi, String isinMicOid,
	        String depoKodu, BigDecimal gunbasiMiktari,
	        BigDecimal alacaklandirilanMiktar, BigDecimal borclandirilanMiktar,
	        BigDecimal dondurulmusMiktar, BigDecimal kalanMiktar,
	        String recordStatus) {

		this.bakiyeTarihi = bakiyeTarihi;
		this.isinMicOid = isinMicOid;
		this.depoKodu = depoKodu;
		this.gunbasiMiktari = gunbasiMiktari;
		this.alacaklandirilanMiktar = alacaklandirilanMiktar;
		this.borclandirilanMiktar = borclandirilanMiktar;
		this.dondurulmusMiktar = dondurulmusMiktar;
		this.kalanMiktar = kalanMiktar;
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the alacaklandirilanMiktar.
	 */
	public BigDecimal getAlacaklandirilanMiktar() {
		return alacaklandirilanMiktar;
	}

	/**
	 * @param alacaklandirilanMiktar The alacaklandirilanMiktar to set.
	 */
	public void setAlacaklandirilanMiktar(BigDecimal alacaklandirilanMiktar) {
		this.alacaklandirilanMiktar = alacaklandirilanMiktar;
	}

	/**
	 * @return Returns the borclandirilanMiktar.
	 */
	public BigDecimal getBorclandirilanMiktar() {
		return borclandirilanMiktar;
	}

	/**
	 * @param borclandirilanMiktar The borclandirilanMiktar to set.
	 */
	public void setBorclandirilanMiktar(BigDecimal borclandirilanMiktar) {
		this.borclandirilanMiktar = borclandirilanMiktar;
	}

	/**
	 * @return Returns the depoKodu.
	 */
	public String getDepoKodu() {
		return depoKodu;
	}

	/**
	 * @param depoKodu The depoKodu to set.
	 */
	public void setDepoKodu(String depoKodu) {
		this.depoKodu = depoKodu;
	}

	/**
	 * @return Returns the dondurulmusMiktar.
	 */
	public BigDecimal getDondurulmusMiktar() {
		return dondurulmusMiktar;
	}

	/**
	 * @param dondurulmusMiktar The dondurulmusMiktar to set.
	 */
	public void setDondurulmusMiktar(BigDecimal dondurulmusMiktar) {
		this.dondurulmusMiktar = dondurulmusMiktar;
	}

	/**
	 * @return Returns the gunbasiMiktari.
	 */
	public BigDecimal getGunbasiMiktari() {
		return gunbasiMiktari;
	}

	/**
	 * @param gunbasiMiktari The gunbasiMiktari to set.
	 */
	public void setGunbasiMiktari(BigDecimal gunbasiMiktari) {
		this.gunbasiMiktari = gunbasiMiktari;
	}

	/**
	 * @return Returns the isinCodeOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinCodeOid The isinCodeOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the kalanMiktar.
	 */
	public BigDecimal getKalanMiktar() {
		return kalanMiktar;
	}

	/**
	 * @param kalanMiktar The kalanMiktar to set.
	 */
	public void setKalanMiktar(BigDecimal kalanMiktar) {
		this.kalanMiktar = kalanMiktar;
	}

	/**
	 * @return Returns the dolasimBakiye.
	 */
	public BigDecimal getDolasimBakiye() {
		return dolasimBakiye;
	}

	/**
	 * @param dolasimBakiye The dolasimBakiye to set.
	 */
	public void setDolasimBakiye(BigDecimal dolasimBakiye) {
		this.dolasimBakiye = dolasimBakiye;
	}

	/**
	 * @return Returns the fzkbohBakiye.
	 */
	public BigDecimal getFzkbohBakiye() {
		return fzkbohBakiye;
	}

	/**
	 * @param fzkbohBakiye The fzkbohBakiye to set.
	 */
	public void setFzkbohBakiye(BigDecimal fzkbohBakiye) {
		this.fzkbohBakiye = fzkbohBakiye;
	}

	/**
	 * @return Returns the omnibusBakiye.
	 */
	public BigDecimal getOmnibusBakiye() {
		return omnibusBakiye;
	}

	/**
	 * @param omnibusBakiye The omnibusBakiye to set.
	 */
	public void setOmnibusBakiye(BigDecimal omnibusBakiye) {
		this.omnibusBakiye = omnibusBakiye;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the tarih.
	 */
	public Date getBakiyeTarihi() {
		return bakiyeTarihi;
	}

	/**
	 * @param tarih The tarih to set.
	 */
	public void setBakiyeTarihi(Date bakiyeTarihi) {
		this.bakiyeTarihi = bakiyeTarihi;
	}

	public BigDecimal getCapital() {
		return this.capital;
	}

	public void setCapital(BigDecimal capital) {
		this.capital = capital;
	}

}
