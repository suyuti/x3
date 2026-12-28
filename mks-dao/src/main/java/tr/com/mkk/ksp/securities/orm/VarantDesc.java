package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "VARANT_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class VarantDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "HALKA_ARZ_TARIHI")
	private Date halkaArzTarihi;

	@Column(name = "IHRAC_NOMINAL")
	private BigDecimal ihracNominal;

	@Column(name = "KULLANIM_FIYATI")
	private BigDecimal kullanimFiyati;

	@Column(name = "BARIYER")
	private BigDecimal bariyer;

	@Column(name = "UST_LIMIT")
	private BigDecimal ustLimit;

	@Column(name = "DAYANAK_VARLIK")
	private String dayanakVarlik;

	@Column(name = "YATARC_KIYM_DEG_ORANI")
	private BigDecimal yatArcKiymDegOrani;

	@Column(name = "ITFA_YONT_CESIT")
	private String itfaYontemCesidi;

	@Column(name = "KURUL_KAYGEC_SURESI")
	private Date kurulKytGecSuresi;

	@Column(name = "DEG_FIYAT_MATRIS")
	private String degFiyatMatrisi;

	@Column(name = "ITFA_VADE_TARIHI")
	private Date itfaVadeTarihi;

	@NotNull(message = "[VARANT_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[VARANT_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SON_ISLEM_TARIHI")
	private Date sonIslemTarihi;

	@Column(name = "NAKAVT_TARIHI")
	private Date nakavtTarihi;

	@Column(name = "VARANT_TIPI")
	private BigDecimal varantTipi;

	@Column(name = "PIYASA_YAPICI")
	private String piyasaYapici;

	@Column(name = "ORAN_FLAG")
	private BigDecimal oranFlag;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_OID")
	private Isin isin;

	public VarantDesc() {
	}

	public VarantDesc(Isin isin, Date halkaArzTarihi, BigDecimal ihracNominal, BigDecimal kullanimFiyati, String dayanakVarlik,
	        BigDecimal yatArcKiymDegOrani, String itfaYontemCesidi, Date kurulKytGecSuresi, String degFiyatMatrisi, Date itfaVadeTarihi,
	        String entMsgIdOid, String appMsgIdOid, String opType, String opStat, String recordStatus,
	        Date sonIslemTarihi, BigDecimal varantTipi, String piyasaYapici, BigDecimal oranFlag) {
		super();
		this.isin = isin;
		this.halkaArzTarihi = halkaArzTarihi;
		this.ihracNominal = ihracNominal;
		this.kullanimFiyati = kullanimFiyati;
		this.dayanakVarlik = dayanakVarlik;
		this.yatArcKiymDegOrani = yatArcKiymDegOrani;
		this.itfaYontemCesidi = itfaYontemCesidi;
		this.kurulKytGecSuresi = kurulKytGecSuresi;
		this.degFiyatMatrisi = degFiyatMatrisi;
		this.itfaVadeTarihi = itfaVadeTarihi;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.opType = opType;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.setSonIslemTarihi(sonIslemTarihi);
		this.setVarantTipi(varantTipi);
		this.setPiyasaYapici(piyasaYapici);
		this.oranFlag = oranFlag;
	}

	public Date getItfaVadeTarihi() {
		return itfaVadeTarihi;
	}

	public void setItfaVadeTarihi(Date itfaVadeTarihi) {
		this.itfaVadeTarihi = itfaVadeTarihi;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getDayanakVarlik() {
		return dayanakVarlik;
	}

	public void setDayanakVarlik(String dayanakVarlik) {
		this.dayanakVarlik = dayanakVarlik;
	}

	public String getDegFiyatMatrisi() {
		return degFiyatMatrisi;
	}

	public void setDegFiyatMatrisi(String degFiyatMatrisi) {
		this.degFiyatMatrisi = degFiyatMatrisi;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public Date getHalkaArzTarihi() {
		return halkaArzTarihi;
	}

	public void setHalkaArzTarihi(Date halkaArzTarihi) {
		this.halkaArzTarihi = halkaArzTarihi;
	}

	public BigDecimal getIhracNominal() {
		return ihracNominal;
	}

	public void setIhracNominal(BigDecimal ihracNominal) {
		this.ihracNominal = ihracNominal;
	}

	public Isin getIsin() {
		return isin;
	}

	public void setIsin(Isin isin) {
		this.isin = isin;
	}

	public String getItfaYontemCesidi() {
		return itfaYontemCesidi;
	}

	public void setItfaYontemCesidi(String itfaYontemCesidi) {
		this.itfaYontemCesidi = itfaYontemCesidi;
	}

	public BigDecimal getKullanimFiyati() {
		return kullanimFiyati;
	}

	public void setKullanimFiyati(BigDecimal kullanimFiyati) {
		this.kullanimFiyati = kullanimFiyati;
	}

	public BigDecimal getBariyer() {
		return bariyer;
	}

	public void setBariyer(BigDecimal bariyer) {
		this.bariyer = bariyer;
	}

	public BigDecimal getUstLimit() {
		return ustLimit;
	}

	public void setUstLimit(BigDecimal ustLimit) {
		this.ustLimit = ustLimit;
	}

	public Date getKurulKytGecSuresi() {
		return kurulKytGecSuresi;
	}

	public void setKurulKytGecSuresi(Date kurulKytGecSuresi) {
		this.kurulKytGecSuresi = kurulKytGecSuresi;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getYatArcKiymDegOrani() {
		return yatArcKiymDegOrani;
	}

	public void setYatArcKiymDegOrani(BigDecimal yatArcKiymDegOrani) {
		this.yatArcKiymDegOrani = yatArcKiymDegOrani;
	}

	public void setSonIslemTarihi(Date sonIslemTarihi) {
		this.sonIslemTarihi = sonIslemTarihi;
	}

	public Date getSonIslemTarihi() {
		return sonIslemTarihi;
	}

	public void setNakavtTarihi(Date nakavtTarihi) {
		this.nakavtTarihi = nakavtTarihi;
	}

	public Date getNakavtTarihi() {
		return nakavtTarihi;
	}

	public void setVarantTipi(BigDecimal varantTipi) {
		this.varantTipi = varantTipi;
	}

	public BigDecimal getVarantTipi() {
		return varantTipi;
	}

	public void setPiyasaYapici(String piyasaYapici) {
		this.piyasaYapici = piyasaYapici;
	}

	public String getPiyasaYapici() {
		return piyasaYapici;
	}

	public void setOranFlag(BigDecimal oranFlag) {
		this.oranFlag = oranFlag;
	}

	public BigDecimal getOranFlag() {
		return oranFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof VarantDesc))
			return false;
		VarantDesc castOther = (VarantDesc) other;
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