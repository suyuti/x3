package tr.com.mkk.ksp.emkt.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EMKT_KIYMET_MESAJ_SORGU_SONUC")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTMessageQuery implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "GRUP_NUMARASI")
	private BigDecimal grupNumarasi;

	@Column(name = "SORGU_NUMARASI")
	private String sorguNumarasi;

	@Column(name = "ISLEM_TURU")
	private String islemTuru;

	@Column(name = "ISLEM_DURUMU")
	private String islemDurumu;

	@Column(name = "SATIS_TURU")
	private String satisTuru;

	@Column(name = "GONDEREN_SUBE")
	private String gonderenSube;

	@Column(name = "ALAN_KATILIMCI")
	private String alanKatilimci;

	@Column(name = "ALAN_SUBE")
	private String alanSube;

	@Column(name = "KIYMET_KODU")
	private String kiymetKodu;

	@Column(name = "MESAJ_OID")
	private String msgIdOid;

	@Column(name = "TARIH")
	private Date tarih;

	@Column(name = "MIKTAR")
	private BigDecimal miktar;

	@Column(name = "GERCEKLESMIS_MIKTAR")
	private BigDecimal gerceklesmisMiktar;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EMKTMessageQuery(BigDecimal grupNumarasi, String sorguNumarasi, String islemTuru, String islemDurumu, String satisTuru,
	        String gonderenSube, String alanKatilimci, String alanSube, String kiymetKodu, String msgIdOid, Date tarih, BigDecimal miktar,
	        BigDecimal gerceklesmisMiktar, String recordStatus) {
		this.grupNumarasi = grupNumarasi;
		this.sorguNumarasi = sorguNumarasi;
		this.islemTuru = islemTuru;
		this.islemDurumu = islemDurumu;
		this.satisTuru = satisTuru;
		this.gonderenSube = gonderenSube;
		this.alanKatilimci = alanKatilimci;
		this.alanSube = alanSube;
		this.kiymetKodu = kiymetKodu;
		this.msgIdOid = msgIdOid;
		this.tarih = tarih;
		this.miktar = miktar;
		this.gerceklesmisMiktar = gerceklesmisMiktar;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EMKTMessageQuery() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getGrupNumarasi() {
		return this.grupNumarasi;
	}

	public void setGrupNumarasi(BigDecimal grupNumarasi) {
		this.grupNumarasi = grupNumarasi;
	}

	public String getSorguNumarasi() {
		return this.sorguNumarasi;
	}

	public void setSorguNumarasi(String sorguNumarasi) {
		this.sorguNumarasi = sorguNumarasi;
	}

	public String getIslemTuru() {
		return this.islemTuru;
	}

	public void setIslemTuru(String islemTuru) {
		this.islemTuru = islemTuru;
	}

	public String getIslemDurumu() {
		return this.islemDurumu;
	}

	public void setIslemDurumu(String islemDurumu) {
		this.islemDurumu = islemDurumu;
	}

	public String getSatisTuru() {
		return this.satisTuru;
	}

	public void setSatisTuru(String satisTuru) {
		this.satisTuru = satisTuru;
	}

	public String getGonderenSube() {
		return this.gonderenSube;
	}

	public void setGonderenSube(String gonderenSube) {
		this.gonderenSube = gonderenSube;
	}

	public String getAlanKatilimci() {
		return this.alanKatilimci;
	}

	public void setAlanKatilimci(String alanKatilimci) {
		this.alanKatilimci = alanKatilimci;
	}

	public String getAlanSube() {
		return this.alanSube;
	}

	public void setAlanSube(String alanSube) {
		this.alanSube = alanSube;
	}

	public String getKiymetKodu() {
		return this.kiymetKodu;
	}

	public void setKiymetKodu(String kiymetKodu) {
		this.kiymetKodu = kiymetKodu;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getTarih() {
		return this.tarih;
	}

	public void setTarih(Date tarih) {
		this.tarih = tarih;
	}

	public BigDecimal getMiktar() {
		return this.miktar;
	}

	public void setMiktar(BigDecimal miktar) {
		this.miktar = miktar;
	}

	public BigDecimal getGerceklesmisMiktar() {
		return this.gerceklesmisMiktar;
	}

	public void setGerceklesmisMiktar(BigDecimal gerceklesmisMiktar) {
		this.gerceklesmisMiktar = gerceklesmisMiktar;
	}

	public String getRecordStatus() {
		return this.recordStatus;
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
		if (!(other instanceof EMKTMessageQuery))
			return false;
		EMKTMessageQuery castOther = (EMKTMessageQuery) other;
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
