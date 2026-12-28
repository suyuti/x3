package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "DBA_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class DBADesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DBA_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "IHRAC_TARIHI")
	private Date ihracTarihi;

	@Column(name = "IHRAC_TURU")
	private String ihracTuru;

	@Column(name = "IHALE_BASL_FIYATI")
	private BigDecimal ihaleBaslFiyati;

	@Column(name = "IHALE_TARIHI")
	private Date ihaleTarihi;

	@Column(name = "ITFA_HAK_SAHIPLIGI_TARIHI")
	private Date itfaHakSahipligiTarihi;

	@Column(name = "IHALE_NO")
	private BigDecimal ihaleNo;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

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

	@NotNull(message = "[DBA_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[DBA_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "KIYMET_NEVI")
	private String kiymetNevi;

	@Column(name = "STRIP_UST_ISIN_OID")
	private String stripUstIsinOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "BORSA_ISLEM_DURUMU")
	private String borsaIslemDurumu;

	@Column(name = "TOPLAM_IHRAC_NOMINALI")
	private BigDecimal toplamIhracNominali;

	@Column(name = "ITFA_ODEME_TARIHI")
	private Date itfaOdemeTarihi;

	@Column(name = "FAIZ_DAGITIM_ORANI")
	private String faizDagitimOrani;

	@Column(name = "IHRAC_GERCEKLESEN_ULKE")
	private String ihracGerceklesenUlke;

	@Column(name = "MERKEZI_SAKLAMACI")
	private String merkeziSaklamaci;

	public String getGecersizlikGost() {
		return gecersizlikGost;
	}

	public void setGecersizlikGost(String gecersizlikGost) {
		this.gecersizlikGost = gecersizlikGost;
	}

	public Date getItfaOdemeTarihi() {
		return itfaOdemeTarihi;
	}

	public void setItfaOdemeTarihi(Date itfaOdemeTarihi) {
		this.itfaOdemeTarihi = itfaOdemeTarihi;
	}

	public String getDispSayGost() {
		return dispSayGost;
	}

	public void setDispSayGost(String dispSayGost) {
		this.dispSayGost = dispSayGost;
	}

	public String getSatilmazlikGost() {
		return satilmazlikGost;
	}

	public void setSatilmazlikGost(String satilmazlikGost) {
		this.satilmazlikGost = satilmazlikGost;
	}

	/** full constructor */
	public DBADesc(String isinOid, Date ihracTarihi, String ihracTuru, BigDecimal ihaleBaslFiyati, Date ihaleTarihi,
	        BigDecimal ihaleNo, BigDecimal itfaKuru, BigDecimal vergiOrani,
	        String kuponSikligi, String faizOraniTuru, BigDecimal faizOrani, String faizOraniDegismezi, BigDecimal fiyatlandirmaTabani,
	        String aciklama, String opStat, String opType, String entMsgIdOid, String appMsgIdOid, String kiymetNevi, String stripUstIsinOid,
	        String recordStatus, String borsaIslemDurumu, Date itfaHakSahipligiTarihi, BigDecimal toplamIhracNominali, String faizDagitimOrani) {
		this.isinOid = isinOid;
		this.ihracTarihi = ihracTarihi;
		this.ihracTuru = ihracTuru;
		this.ihaleBaslFiyati = ihaleBaslFiyati;
		this.ihaleTarihi = ihaleTarihi;
		this.ihaleNo = ihaleNo;
		this.itfaKuru = itfaKuru;
		this.vergiOrani = vergiOrani;
		this.kuponSikligi = kuponSikligi;
		this.faizOraniTuru = faizOraniTuru;
		this.faizOrani = faizOrani;
		this.faizOraniDegismezi = faizOraniDegismezi;
		this.fiyatlandirmaTabani = fiyatlandirmaTabani;
		this.aciklama = aciklama;
		this.opStat = opStat;
		this.opType = opType;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.kiymetNevi = kiymetNevi;
		this.stripUstIsinOid = stripUstIsinOid;
		this.recordStatus = recordStatus;
		this.borsaIslemDurumu = borsaIslemDurumu;
		this.itfaHakSahipligiTarihi = itfaHakSahipligiTarihi;
		this.toplamIhracNominali = toplamIhracNominali;
		this.faizDagitimOrani = faizDagitimOrani;
	}

	/** default constructor */
	public DBADesc() {
	}

	/** minimal constructor */
	public DBADesc(String isinOid, String opStat, String opType, String recordStatus) {
		this.isinOid = isinOid;
		this.opStat = opStat;
		this.opType = opType;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getBorsaIslemDurumu() {
		return borsaIslemDurumu;
	}

	public void setBorsaIslemDurumu(String borsaIslemDurumu) {
		this.borsaIslemDurumu = borsaIslemDurumu;
	}

	public Date getItfaHakSahipligiTarihi() {
		return itfaHakSahipligiTarihi;
	}

	public void setItfaHakSahipligiTarihi(Date itfaHakSahipligiTarihi) {
		this.itfaHakSahipligiTarihi = itfaHakSahipligiTarihi;
	}

	public Date getIhracTarihi() {
		return this.ihracTarihi;
	}

	public void setIhracTarihi(Date ihracTarihi) {
		this.ihracTarihi = ihracTarihi;
	}

	public String getIhracTuru() {
		return this.ihracTuru;
	}

	public void setIhracTuru(String ihracTuru) {
		this.ihracTuru = ihracTuru;
	}

	public BigDecimal getIhaleBaslFiyati() {
		return this.ihaleBaslFiyati;
	}

	public void setIhaleBaslFiyati(BigDecimal ihaleBaslFiyati) {
		this.ihaleBaslFiyati = ihaleBaslFiyati;
	}

	public Date getIhaleTarihi() {
		return this.ihaleTarihi;
	}

	public void setIhaleTarihi(Date ihaleTarihi) {
		this.ihaleTarihi = ihaleTarihi;
	}

	public BigDecimal getIhaleNo() {
		return this.ihaleNo;
	}

	public void setIhaleNo(BigDecimal ihaleNo) {
		this.ihaleNo = ihaleNo;
	}

	public BigDecimal getItfaKuru() {
		return this.itfaKuru;
	}

	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
	}

	public BigDecimal getVergiOrani() {
		return this.vergiOrani;
	}

	public void setVergiOrani(BigDecimal vergiOrani) {
		this.vergiOrani = vergiOrani;
	}

	public String getKuponSikligi() {
		return this.kuponSikligi;
	}

	public void setKuponSikligi(String kuponSikligi) {
		this.kuponSikligi = kuponSikligi;
	}

	public String getFaizOraniTuru() {
		return this.faizOraniTuru;
	}

	public void setFaizOraniTuru(String faizOraniTuru) {
		this.faizOraniTuru = faizOraniTuru;
	}

	public BigDecimal getFaizOrani() {
		return this.faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public String getFaizOraniDegismezi() {
		return this.faizOraniDegismezi;
	}

	public void setFaizOraniDegismezi(String faizOraniDegismezi) {
		this.faizOraniDegismezi = faizOraniDegismezi;
	}

	public BigDecimal getFiyatlandirmaTabani() {
		return this.fiyatlandirmaTabani;
	}

	public void setFiyatlandirmaTabani(BigDecimal fiyatlandirmaTabani) {
		this.fiyatlandirmaTabani = fiyatlandirmaTabani;
	}

	public String getAciklama() {
		return this.aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getEntMsgIdOid() {
		return this.entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return this.appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getKiymetNevi() {
		return this.kiymetNevi;
	}

	public void setKiymetNevi(String kiymetNevi) {
		this.kiymetNevi = kiymetNevi;
	}

	public String getStripUstIsinOid() {
		return this.stripUstIsinOid;
	}

	public void setStripUstIsinOid(String stripUstIsinOid) {
		this.stripUstIsinOid = stripUstIsinOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getToplamIhracNominali() {
		return this.toplamIhracNominali;
	}

	public void setToplamIhracNominali(BigDecimal toplamIhracNominali) {
		this.toplamIhracNominali = toplamIhracNominali;
	}

	public String getFaizDagitimOrani() {
		return faizDagitimOrani;
	}

	public void setFaizDagitimOrani(String faizDagitimOrani) {
		this.faizDagitimOrani = faizDagitimOrani;
	}

	public String getIhracGerceklesenUlke() {
		return ihracGerceklesenUlke;
	}

	public void setIhracGerceklesenUlke(String ihracGerceklesenUlke) {
		this.ihracGerceklesenUlke = ihracGerceklesenUlke;
	}

	public String getMerkeziSaklamaci() {
		return merkeziSaklamaci;
	}

	public void setMerkeziSaklamaci(String merkeziSaklamaci) {
		this.merkeziSaklamaci = merkeziSaklamaci;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DBADesc))
			return false;
		DBADesc castOther = (DBADesc) other;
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
