package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EVEDO_ISLEM")
@Where(clause = "RECORD_STATUS='A'")
public class EvedoIslem implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2539398581458908408L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MUSTERININ_KIMLIK_KODU_TURU")
	private String musteriKimlikKoduTuru;

	@Column(name = "MUSTERININ_KIMLIK_KODU")
	private String musteriKimlikKodu;

	@Column(name = "MUSTERI_ADI")
	private String musteriAdi;

	@Column(name = "SEKTOR_VE_OFF_SHORE_KODU")
	private String sektorOffShoreKodu;

	@Column(name = "RISK_GRUBU_KODU")
	private String riskGrubuKodu;

	@Column(name = "ISLEM_TUR_KODU")
	private String islemTurKodu;

	@Column(name = "ULKE_KODU")
	private String ulkeKodu;

	@Column(name = "PARA_KODU")
	private String paraKodu;

	@Column(name = "ORJINAL_PARA_TUTARI")
	private BigDecimal orjParaTutari;

	@Column(name = "TL_KARSILIGI")
	private BigDecimal tlKarsiligi;

	@Column(name = "REFERANS_FAIZ_ORANI")
	private String refFaizOrani;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "ISLEM_TARIHI")
	private Date islemTarihi;

	@Column(name = "VADE_TARIHI")
	private Date vadeTarihi;

	@Column(name = "KARSI_PARA_KODU")
	private String karsiParaKodu;

	@Column(name = "SPOT_KUR")
	private BigDecimal spotKur;

	@Column(name = "FORWARD_KUR")
	private BigDecimal forwardKur;

	@Column(name = "DEPOZIT")
	private BigDecimal depozit;

	@Column(name = "REESKONT_TUTARI")
	private BigDecimal reeskontTutari;

	@Column(name = "CARI_PIYASA_DEGERI")
	private BigDecimal cariPiyasaDegeri;

	@Column(name = "DELTA")
	private String delta;

	@Column(name = "GAMA")
	private String gama;

	@Column(name = "ISLEM_AMACI")
	private BigDecimal islemAmaci;

	@Column(name = "KARSI_TARAFIN_ISLEM_AMACI")
	private BigDecimal karsiTarafIslemAmaci;

	@Column(name = "ALT_TUR_KODU")
	private String altTurKodu;

	@Column(name = "OPSIYON_SARTI")
	private String opsiyonSarti;

	@Column(name = "ORJINAL_PARA_TUTARI_DEGISIMI")
	private String orjinalParaTutariDegisimi;

	@Column(name = "ISLEMIN_YAPILDIGI_PIYASA")
	private BigDecimal yapildigiPiyasa;

	@Column(name = "ISLEMI_GERCEKLESTIREN_BIRIM")
	private String gerceklestirenBirim;

	@Column(name = "ISLEM_NO")
	private String islemNo;

	@Column(name = "VALOR_TARIHI")
	private Date valorTarihi;

	@Column(name = "ISLEMIN_YAPILIS_AMACI")
	private BigDecimal yapilisAmaci;

	@Column(name = "TEMINAT_PORTFOYU_1")
	private BigDecimal teminatPortfoyu1;

	@Column(name = "TEMINAT_PORTFOYU_2")
	private BigDecimal teminatPortfoyu2;

	@Column(name = "TEMINAT_PORTFOYU_3")
	private BigDecimal teminatPortfoyu3;

	@Column(name = "TOPLAM_TEMINAT_PORTFOYU")
	private BigDecimal toplamTeminatPortfoyu;

	@Column(name = "MUSTERI_LIMITI")
	private BigDecimal musteriLimiti;

	@Column(name = "TUREV_ISLEM_SINIRLAMASI")
	private BigDecimal turevIslemSinirlamasi;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "REFERENCE")
	private BigDecimal reference;

	@Column(name = "BILDIREN_UYE")
	private String bildirenUye;

	@Column(name = "BILDIRIM_TARIHI")
	private Date bildirimTarihi;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMusteriKimlikKoduTuru() {
		return musteriKimlikKoduTuru;
	}

	public void setMusteriKimlikKoduTuru(String musteriKimlikKoduTuru) {
		this.musteriKimlikKoduTuru = musteriKimlikKoduTuru;
	}

	public String getMusteriKimlikKodu() {
		return musteriKimlikKodu;
	}

	public void setMusteriKimlikKodu(String musteriKimlikKodu) {
		this.musteriKimlikKodu = musteriKimlikKodu;
	}

	public String getMusteriAdi() {
		return musteriAdi;
	}

	public void setMusteriAdi(String musteriAdi) {
		this.musteriAdi = musteriAdi;
	}

	public String getSektorOffShoreKodu() {
		return sektorOffShoreKodu;
	}

	public void setSektorOffShoreKodu(String sektorOffShoreKodu) {
		this.sektorOffShoreKodu = sektorOffShoreKodu;
	}

	public String getRiskGrubuKodu() {
		return riskGrubuKodu;
	}

	public void setRiskGrubuKodu(String riskGrubuKodu) {
		this.riskGrubuKodu = riskGrubuKodu;
	}

	public String getIslemTurKodu() {
		return islemTurKodu;
	}

	public void setIslemTurKodu(String islemTurKodu) {
		this.islemTurKodu = islemTurKodu;
	}

	public String getUlkeKodu() {
		return ulkeKodu;
	}

	public void setUlkeKodu(String ulkeKodu) {
		this.ulkeKodu = ulkeKodu;
	}

	public String getParaKodu() {
		return paraKodu;
	}

	public void setParaKodu(String paraKodu) {
		this.paraKodu = paraKodu;
	}

	public BigDecimal getOrjParaTutari() {
		return orjParaTutari;
	}

	public void setOrjParaTutari(BigDecimal orjParaTutari) {
		this.orjParaTutari = orjParaTutari;
	}

	public BigDecimal getTlKarsiligi() {
		return tlKarsiligi;
	}

	public void setTlKarsiligi(BigDecimal tlKarsiligi) {
		this.tlKarsiligi = tlKarsiligi;
	}

	public String getRefFaizOrani() {
		return refFaizOrani;
	}

	public void setRefFaizOrani(String refFaizOrani) {
		this.refFaizOrani = refFaizOrani;
	}

	public BigDecimal getFaizOrani() {
		return faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public Date getIslemTarihi() {
		return islemTarihi;
	}

	public void setIslemTarihi(Date islemTarihi) {
		this.islemTarihi = islemTarihi;
	}

	public Date getVadeTarihi() {
		return vadeTarihi;
	}

	public void setVadeTarihi(Date vadeTarihi) {
		this.vadeTarihi = vadeTarihi;
	}

	public String getKarsiParaKodu() {
		return karsiParaKodu;
	}

	public void setKarsiParaKodu(String karsiParaKodu) {
		this.karsiParaKodu = karsiParaKodu;
	}

	public BigDecimal getSpotKur() {
		return spotKur;
	}

	public void setSpotKur(BigDecimal spotKur) {
		this.spotKur = spotKur;
	}

	public BigDecimal getForwardKur() {
		return forwardKur;
	}

	public void setForwardKur(BigDecimal forwardKur) {
		this.forwardKur = forwardKur;
	}

	public BigDecimal getDepozit() {
		return depozit;
	}

	public void setDepozit(BigDecimal depozit) {
		this.depozit = depozit;
	}

	public BigDecimal getReeskontTutari() {
		return reeskontTutari;
	}

	public void setReeskontTutari(BigDecimal reeskontTutari) {
		this.reeskontTutari = reeskontTutari;
	}

	public BigDecimal getCariPiyasaDegeri() {
		return cariPiyasaDegeri;
	}

	public void setCariPiyasaDegeri(BigDecimal cariPiyasaDegeri) {
		this.cariPiyasaDegeri = cariPiyasaDegeri;
	}

	public String getDelta() {
		return delta;
	}

	public void setDelta(String delta) {
		this.delta = delta;
	}

	public String getGama() {
		return gama;
	}

	public void setGama(String gama) {
		this.gama = gama;
	}

	public BigDecimal getIslemAmaci() {
		return islemAmaci;
	}

	public void setIslemAmaci(BigDecimal islemAmaci) {
		this.islemAmaci = islemAmaci;
	}

	public BigDecimal getKarsiTarafIslemAmaci() {
		return karsiTarafIslemAmaci;
	}

	public void setKarsiTarafIslemAmaci(BigDecimal karsiTarafIslemAmaci) {
		this.karsiTarafIslemAmaci = karsiTarafIslemAmaci;
	}

	public String getAltTurKodu() {
		return altTurKodu;
	}

	public void setAltTurKodu(String altTurKodu) {
		this.altTurKodu = altTurKodu;
	}

	public String getOpsiyonSarti() {
		return opsiyonSarti;
	}

	public void setOpsiyonSarti(String opsiyonSarti) {
		this.opsiyonSarti = opsiyonSarti;
	}

	public String getOrjinalParaTutariDegisimi() {
		return orjinalParaTutariDegisimi;
	}

	public void setOrjinalParaTutariDegisimi(String orjinalParaTutariDegisimi) {
		this.orjinalParaTutariDegisimi = orjinalParaTutariDegisimi;
	}

	public BigDecimal getYapildigiPiyasa() {
		return yapildigiPiyasa;
	}

	public void setYapildigiPiyasa(BigDecimal yapildigiPiyasa) {
		this.yapildigiPiyasa = yapildigiPiyasa;
	}

	public String getGerceklestirenBirim() {
		return gerceklestirenBirim;
	}

	public void setGerceklestirenBirim(String gerceklestirenBirim) {
		this.gerceklestirenBirim = gerceklestirenBirim;
	}

	public String getIslemNo() {
		return islemNo;
	}

	public void setIslemNo(String islemNo) {
		this.islemNo = islemNo;
	}

	public Date getValorTarihi() {
		return valorTarihi;
	}

	public void setValorTarihi(Date valorTarihi) {
		this.valorTarihi = valorTarihi;
	}

	public BigDecimal getYapilisAmaci() {
		return yapilisAmaci;
	}

	public void setYapilisAmaci(BigDecimal yapilisAmaci) {
		this.yapilisAmaci = yapilisAmaci;
	}

	public BigDecimal getTeminatPortfoyu1() {
		return teminatPortfoyu1;
	}

	public void setTeminatPortfoyu1(BigDecimal teminatPortfoyu1) {
		this.teminatPortfoyu1 = teminatPortfoyu1;
	}

	public BigDecimal getTeminatPortfoyu2() {
		return teminatPortfoyu2;
	}

	public void setTeminatPortfoyu2(BigDecimal teminatPortfoyu2) {
		this.teminatPortfoyu2 = teminatPortfoyu2;
	}

	public BigDecimal getTeminatPortfoyu3() {
		return teminatPortfoyu3;
	}

	public void setTeminatPortfoyu3(BigDecimal teminatPortfoyu3) {
		this.teminatPortfoyu3 = teminatPortfoyu3;
	}

	public BigDecimal getToplamTeminatPortfoyu() {
		return toplamTeminatPortfoyu;
	}

	public void setToplamTeminatPortfoyu(BigDecimal toplamTeminatPortfoyu) {
		this.toplamTeminatPortfoyu = toplamTeminatPortfoyu;
	}

	public BigDecimal getMusteriLimiti() {
		return musteriLimiti;
	}

	public void setMusteriLimiti(BigDecimal musteriLimiti) {
		this.musteriLimiti = musteriLimiti;
	}

	public BigDecimal getTurevIslemSinirlamasi() {
		return turevIslemSinirlamasi;
	}

	public void setTurevIslemSinirlamasi(BigDecimal turevIslemSinirlamasi) {
		this.turevIslemSinirlamasi = turevIslemSinirlamasi;
	}

	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getReference() {
		return reference;
	}

	public void setReference(BigDecimal reference) {
		this.reference = reference;
	}

	public String getBildirenUye() {
		return bildirenUye;
	}

	public void setBildirenUye(String bildirenUye) {
		this.bildirenUye = bildirenUye;
	}

	public Date getBildirimTarihi() {
		return bildirimTarihi;
	}

	public void setBildirimTarihi(Date bildirimTarihi) {
		this.bildirimTarihi = bildirimTarihi;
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
		if (!(other instanceof EvedoIslem))
			return false;
		EvedoIslem castOther = (EvedoIslem) other;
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
