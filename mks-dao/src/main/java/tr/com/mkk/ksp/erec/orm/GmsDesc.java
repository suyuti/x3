package tr.com.mkk.ksp.erec.orm;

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
@Table(name = "GMS_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class GmsDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PROJE_OID")
	private String projeOid;

	@NotNull(message = "[GMS_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "BORSA_ISLEM_SIRASI")
	private String borsaIslemSirasi;

	@Column(name = "KIYMET_NEVI")
	private String kiymetNevi;

	@Column(name = "SATIS_VAADI_SURESI")
	private BigDecimal satisVaadiSuresi;

	@Column(name = "IFA_KURU")
	private BigDecimal ifaKuru;

	@Column(name = "KURUL_KARAR_TOPLANTI_TARIHI")
	private Date kurulKararToplantiTarihi;

	@Column(name = "TALI_EDIM_ODEME_TARIHI")
	private Date taliEdimOdemeTarihi;

	@Column(name = "TALI_EDIM_IFA_BASLANGIC_TARIHI")
	private Date taliEdimIfaBaslangicTarihi;

	@Column(name = "TALI_EDIM_IFA_BITIS_TARIHI")
	private Date taliEdimIfaBitisTarihi;

	@Column(name = "ASLI_EDIM_BASLANGIC_TARIHI")
	private Date asliEdimBaslangicTarihi;

	@Column(name = "ASLI_EDIM_BITIS_TARIHI")
	private Date asliEdimBitisTarihi;

	@Column(name = "ASLI_EDIM_VAZGECME_TARIHI")
	private Date asliEdimVazgecmeTarihi;

	@Column(name = "ASLI_EDIM_IFA_BASLANGIC_TARIHI")
	private Date asliEdimIfaBaslangicTarihi;

	@Column(name = "ASLI_EDIM_IFA_BITIS_TARIHI")
	private Date asliEdimIfaBitisTarihi;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "ACIKLAMA")
	private String aciklama;

	@Column(name = "ITFA_ODM_KATSAYI")
	private BigDecimal itfaOdmKatsayi;

	@Column(name = "SWIFT_REF_NO")
	private String swiftRefNo;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GmsDesc(String isinOid, String projeOid, String borsaIslemSirasi, String kiymetNevi, BigDecimal satisVaadiSuresi, BigDecimal ifaKuru,
	        Date kurulKararToplantiTarihi, Date taliEdimOdemeTarihi, Date taliEdimIfaBaslangicTarihi, Date taliEdimIfaBitisTarihi,
	        Date asliEdimBaslangicTarihi, Date asliEdimBitisTarihi, Date asliEdimVazgecmeTarihi, Date asliEdimIfaBaslangicTarihi, Date asliEdimIfaBitisTarihi, String opStat,
	        String opType, String entMsgIdOid, String appMsgIdOid, String recordStatus, String aciklama, BigDecimal itfaOdmKatsayi) {
		this.isinOid = isinOid;
		this.projeOid = projeOid;
		this.borsaIslemSirasi = borsaIslemSirasi;
		this.kiymetNevi = kiymetNevi;
		this.satisVaadiSuresi = satisVaadiSuresi;
		this.ifaKuru = ifaKuru;
		this.kurulKararToplantiTarihi = kurulKararToplantiTarihi;
		this.taliEdimOdemeTarihi = taliEdimOdemeTarihi;
		this.taliEdimIfaBaslangicTarihi = taliEdimIfaBaslangicTarihi;
		this.taliEdimIfaBitisTarihi = taliEdimIfaBitisTarihi;
		this.asliEdimBaslangicTarihi = asliEdimBaslangicTarihi;
		this.asliEdimBitisTarihi = asliEdimBitisTarihi;
		this.asliEdimVazgecmeTarihi = asliEdimVazgecmeTarihi;
		this.asliEdimIfaBaslangicTarihi = asliEdimIfaBaslangicTarihi;
		this.asliEdimIfaBitisTarihi = asliEdimIfaBitisTarihi;
		this.opStat = opStat;
		this.opType = opType;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
		this.aciklama = aciklama;
		this.itfaOdmKatsayi = itfaOdmKatsayi;
	}

	/** default constructor */
	public GmsDesc() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getProjeOid() {
		return projeOid;
	}

	public void setProjeOid(String projeOid) {
		this.projeOid = projeOid;
	}

	public String getBorsaIslemSirasi() {
		return borsaIslemSirasi;
	}

	public void setBorsaIslemSirasi(String borsaIslemSirasi) {
		this.borsaIslemSirasi = borsaIslemSirasi;
	}

	public String getKiymetNevi() {
		return kiymetNevi;
	}

	public void setKiymetNevi(String kiymetNevi) {
		this.kiymetNevi = kiymetNevi;
	}

	public BigDecimal getSatisVaadiSuresi() {
		return satisVaadiSuresi;
	}

	public void setSatisVaadiSuresi(BigDecimal satisVaadiSuresi) {
		this.satisVaadiSuresi = satisVaadiSuresi;
	}

	public BigDecimal getIfaKuru() {
		return ifaKuru;
	}

	public void setIfaKuru(BigDecimal ifaKuru) {
		this.ifaKuru = ifaKuru;
	}

	public Date getKurulKararToplantiTarihi() {
		return kurulKararToplantiTarihi;
	}

	public void setKurulKararToplantiTarihi(Date kurulKararToplantiTarihi) {
		this.kurulKararToplantiTarihi = kurulKararToplantiTarihi;
	}

	public Date getTaliEdimOdemeTarihi() {
		return taliEdimOdemeTarihi;
	}

	public void setTaliEdimOdemeTarihi(Date taliEdimOdemeTarihi) {
		this.taliEdimOdemeTarihi = taliEdimOdemeTarihi;
	}

	public Date getTaliEdimIfaBaslangicTarihi() {
		return taliEdimIfaBaslangicTarihi;
	}

	public void setTaliEdimIfaBaslangicTarihi(Date taliEdimIfaBaslangicTarihi) {
		this.taliEdimIfaBaslangicTarihi = taliEdimIfaBaslangicTarihi;
	}

	public Date getTaliEdimIfaBitisTarihi() {
		return taliEdimIfaBitisTarihi;
	}

	public void setTaliEdimIfaBitisTarihi(Date taliEdimIfaBitisTarihi) {
		this.taliEdimIfaBitisTarihi = taliEdimIfaBitisTarihi;
	}

	public Date getAsliEdimBaslangicTarihi() {
		return asliEdimBaslangicTarihi;
	}

	public void setAsliEdimBaslangicTarihi(Date asliEdimBaslangicTarihi) {
		this.asliEdimBaslangicTarihi = asliEdimBaslangicTarihi;
	}

	public Date getAsliEdimBitisTarihi() {
		return asliEdimBitisTarihi;
	}

	public void setAsliEdimBitisTarihi(Date asliEdimBitisTarihi) {
		this.asliEdimBitisTarihi = asliEdimBitisTarihi;
	}

	public Date getAsliEdimVazgecmeTarihi() {
		return asliEdimVazgecmeTarihi;
	}

	public void setAsliEdimVazgecmeTarihi(Date asliEdimVazgecmeTarihi) {
		this.asliEdimVazgecmeTarihi = asliEdimVazgecmeTarihi;
	}

	public Date getAsliEdimIfaBaslangicTarihi() {
		return asliEdimIfaBaslangicTarihi;
	}

	public void setAsliEdimIfaBaslangicTarihi(Date asliEdimIfaBaslangicTarihi) {
		this.asliEdimIfaBaslangicTarihi = asliEdimIfaBaslangicTarihi;
	}

	public Date getAsliEdimIfaBitisTarihi() {
		return asliEdimIfaBitisTarihi;
	}

	public void setAsliEdimIfaBitisTarihi(Date asliEdimIfaBitisTarihi) {
		this.asliEdimIfaBitisTarihi = asliEdimIfaBitisTarihi;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public BigDecimal getItfaOdmKatsayi() {
		return itfaOdmKatsayi;
	}

	public void setItfaOdmKatsayi(BigDecimal itfaOdmKatsayi) {
		this.itfaOdmKatsayi = itfaOdmKatsayi;
	}

	public String getSwiftRefNo() {
		return swiftRefNo;
	}

	public void setSwiftRefNo(String swiftRefNo) {
		this.swiftRefNo = swiftRefNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GmsDesc))
			return false;
		GmsDesc castOther = (GmsDesc) other;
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
