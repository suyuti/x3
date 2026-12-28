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
@Table(name = "VDMK_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class VDMKDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[VDMK_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "STRIP_UST_ISIN_OID")
	private String stripUstIsinOid;

	@Column(name = "IHRAC_TARIHI")
	private Date ihracTarihi;

	@Column(name = "IHRAC_TURU")
	private String ihracTuru;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "FAIZ_ORANI_TURU")
	private String faizOraniTuru;

	@Column(name = "BORSA_ISLEM_SIRASI")
	private String borsaIslemSirasi;

	@Column(name = "KIYMET_NEVI")
	private String kiymetNevi;

	@Column(name = "KURUL_KAYIT_ALINMA_TARIHI")
	private Date kurulKayitAlinmaTarihi;

	@Column(name = "TOPLAM_IHRAC_NOMINALI")
	private BigDecimal toplamIhracNominali;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

	@Column(name = "ERKEN_ITFA_ODEME_TARIHI")
	private Date erkenItfaOdemeTarihi;

	@Column(name = "ERKEN_ITFA_TALEP_BASL")
	private Date erkenItfaTalepBas;

	@Column(name = "ERKEN_ITFA_TALEP_SON")
	private Date erkenItfaTalepSon;

	@Column(name = "ERKEN_ITFA_ORANI")
	private BigDecimal erkenItfaOrani;

	@Column(name = "ACIKLAMA")
	private String aciklama;

	@NotNull(message = "[VDMK_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[VDMK_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "FAIZ_DAGITIM_ORANI")
	private String faizDagitimOrani;

	@Column(name = "KAYNAK_KURULUS")
	private String kaynakKurulus;

	@Column(name = "IHRAC_GERCEKLESEN_ULKE")
	private String ihracGerceklesenUlke;

	@Column(name = "MERKEZI_SAKLAMACI")
	private String merkeziSaklamaci;

	@Column(name = "KURUCU_KURULUS")
	private String kurucuKurulus;

	@Column(name = "YETKILI_KURULUS")
	private String yetkiliKurulus;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "FON_UNVANI")
	private String fonUnvani;
	
	@Column(name = "FON_KULLANICISI")
	private String fonKullanicisi;

	@Column(name = "GARANTOR_FLAG")
	private String garantorFlag;

	@Column(name = "GARANTOR")
	private String garantor;
	
	@Column(name = "IS_FROM_KAP")
	private String isFromKap;
	
	@Column(name = "SEC_ENTRY_OID")
	private String secEntryOid;
	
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
	public VDMKDesc(String isinOid, String stripUstIsinOid, Date ihracTarihi, String ihracTuru, BigDecimal faizOrani, String faizOraniTuru,
	        String borsaIslemSirasi, String kiymetNevi, String kiymetAdi, Date kurulKayitAlinmaTarihi, BigDecimal toplamIhracNominali,
	        BigDecimal itfaKuru, Date erkenItfaOdemeTarihi, Date erkenItfaTalepBas, Date erkenItfaTalepSon, BigDecimal erkenItfaOrani,
	        String aciklama, String opStat, String opType, String entMsgIdOid, String appMsgIdOid, String faizDagitimOrani, String recordStatus,
	        String kaynakKurulus, String kurucuKurulus, String yetkiliKurulus) {
		this.isinOid = isinOid;
		this.stripUstIsinOid = stripUstIsinOid;
		this.ihracTarihi = ihracTarihi;
		this.ihracTuru = ihracTuru;
		this.faizOrani = faizOrani;
		this.faizOraniTuru = faizOraniTuru;
		this.borsaIslemSirasi = borsaIslemSirasi;
		this.kiymetNevi = kiymetNevi;
		this.kurulKayitAlinmaTarihi = kurulKayitAlinmaTarihi;
		this.toplamIhracNominali = toplamIhracNominali;
		this.itfaKuru = itfaKuru;
		this.erkenItfaOdemeTarihi = erkenItfaOdemeTarihi;
		this.erkenItfaTalepBas = erkenItfaTalepBas;
		this.erkenItfaTalepSon = erkenItfaTalepSon;
		this.erkenItfaOrani = erkenItfaOrani;
		this.aciklama = aciklama;
		this.opStat = opStat;
		this.opType = opType;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.faizDagitimOrani = faizDagitimOrani;
		this.recordStatus = recordStatus;
		this.kaynakKurulus = kaynakKurulus;
		this.kurucuKurulus = kurucuKurulus;
		this.yetkiliKurulus = yetkiliKurulus;
	}

	/** default constructor */
	public VDMKDesc() {
	}

	/** minimal constructor */
	public VDMKDesc(String isinOid, String opStat, String opType, String recordStatus) {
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

	public String getStripUstIsinOid() {
		return this.stripUstIsinOid;
	}

	public void setStripUstIsinOid(String stripUstIsinOid) {
		this.stripUstIsinOid = stripUstIsinOid;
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

	public BigDecimal getFaizOrani() {
		return this.faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public String getFaizOraniTuru() {
		return this.faizOraniTuru;
	}

	public void setFaizOraniTuru(String faizOraniTuru) {
		this.faizOraniTuru = faizOraniTuru;
	}

	public String getBorsaIslemSirasi() {
		return this.borsaIslemSirasi;
	}

	public void setBorsaIslemSirasi(String borsaIslemSirasi) {
		this.borsaIslemSirasi = borsaIslemSirasi;
	}

	public String getKiymetNevi() {
		return this.kiymetNevi;
	}

	public void setKiymetNevi(String kiymetNevi) {
		this.kiymetNevi = kiymetNevi;
	}

	public Date getKurulKayitAlinmaTarihi() {
		return this.kurulKayitAlinmaTarihi;
	}

	public void setKurulKayitAlinmaTarihi(Date kurulKayitAlinmaTarihi) {
		this.kurulKayitAlinmaTarihi = kurulKayitAlinmaTarihi;
	}

	public BigDecimal getToplamIhracNominali() {
		return this.toplamIhracNominali;
	}

	public void setToplamIhracNominali(BigDecimal toplamIhracNominali) {
		this.toplamIhracNominali = toplamIhracNominali;
	}

	public BigDecimal getItfaKuru() {
		return this.itfaKuru;
	}

	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
	}

	public Date getErkenItfaOdemeTarihi() {
		return this.erkenItfaOdemeTarihi;
	}

	public void setErkenItfaOdemeTarihi(Date erkenItfaOdemeTarihi) {
		this.erkenItfaOdemeTarihi = erkenItfaOdemeTarihi;
	}

	public Date getErkenItfaTalepBas() {
		return this.erkenItfaTalepBas;
	}

	public void setErkenItfaTalepBas(Date erkenItfaTalepBas) {
		this.erkenItfaTalepBas = erkenItfaTalepBas;
	}

	public Date getErkenItfaTalepSon() {
		return this.erkenItfaTalepSon;
	}

	public void setErkenItfaTalepSon(Date erkenItfaTalepSon) {
		this.erkenItfaTalepSon = erkenItfaTalepSon;
	}

	public BigDecimal getErkenItfaOrani() {
		return this.erkenItfaOrani;
	}

	public void setErkenItfaOrani(BigDecimal erkenItfaOrani) {
		this.erkenItfaOrani = erkenItfaOrani;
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

	public String getFaizDagitimOrani() {
		return faizDagitimOrani;
	}

	public void setFaizDagitimOrani(String faizDagitimOrani) {
		this.faizDagitimOrani = faizDagitimOrani;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getKaynakKurulus() {
		return kaynakKurulus;
	}

	public void setKaynakKurulus(String kaynakKurulus) {
		this.kaynakKurulus = kaynakKurulus;
	}

	public String getKurucuKurulus() {
		return kurucuKurulus;
	}

	public void setKurucuKurulus(String kurucuKurulus) {
		this.kurucuKurulus = kurucuKurulus;
	}

	public String getYetkiliKurulus() {
		return yetkiliKurulus;
	}

	public void setYetkiliKurulus(String yetkiliKurulus) {
		this.yetkiliKurulus = yetkiliKurulus;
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
		if (!(other instanceof VDMKDesc))
			return false;
		VDMKDesc castOther = (VDMKDesc) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getFonUnvani() {
		return fonUnvani;
	}

	public void setFonUnvani(String fonUnvani) {
		this.fonUnvani = fonUnvani;
	}

	public String getGarantorFlag() {
		return garantorFlag;
	}

	public void setGarantorFlag(String garantorFlag) {
		this.garantorFlag = garantorFlag;
	}

	public String getGarantor() {
		return garantor;
	}

	public void setGarantor(String garantor) {
		this.garantor = garantor;
	}

	public String getIsFromKap() {
		return isFromKap;
	}

	public void setIsFromKap(String isFromKap) {
		this.isFromKap = isFromKap;
	}

	public String getSecEntryOid() {
		return secEntryOid;
	}

	public void setSecEntryOid(String secEntryOid) {
		this.secEntryOid = secEntryOid;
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


	/**
	 * @return the fonKullanicisi
	 */
	public String getFonKullanicisi() {
		return fonKullanicisi;
	}

	/**
	 * @param fonKullanicisi the fonKullanicisi to set
	 */
	public void setFonKullanicisi(String fonKullanicisi) {
		this.fonKullanicisi = fonKullanicisi;
	}

	
}