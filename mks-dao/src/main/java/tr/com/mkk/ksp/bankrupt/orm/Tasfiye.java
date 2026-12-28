package tr.com.mkk.ksp.bankrupt.orm;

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

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "TASFIYE")
@Where(clause = "RECORD_STATUS='A'")
public class Tasfiye implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REF_NO")
	private BigDecimal refNo;

	@Column(name = "REG_NO_OID")
	private String regNoOid;

	@Column(name = "KARAR_TARIHI")
	private Date kararTarihi;

	@Column(name = "KARAR_NUMARASI")
	private String kararNumarasi;

	@Column(name = "BILDIREN_KURUM")
	private String bildirenKurum;

	@Column(name = "ACIKLAMA")
	private String aciklama;

	@Column(name = "ISLEM_TIPI")
	private String islemTipi;

	@Column(name = "TASFIYE_TIPI")
	private String tasfiyeTipi;

	@Column(name = "ISLEM_TARIHI")
	private Date islemTarihi;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@Column(name = "KAYIT_DURUMU")
	private String kayitDurumu;

	@Column(name = "GUNCELLENEN_KAYIT_OID")
	private String guncellenenKayitOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Tasfiye(BigDecimal refNo, String regNoOid, Date kararTarihi, String kararNumarasi, String bildirenKurum, String aciklama, String islemTipi,
	        String tasfiyeTipi, Date islemTarihi, String mbrUserCodeOid, String kayitDurumu, String guncellenenKayitOid) {
		this.refNo = refNo;
		this.regNoOid = regNoOid;
		this.kararTarihi = kararTarihi;
		this.kararNumarasi = kararNumarasi;
		this.bildirenKurum = bildirenKurum;
		this.aciklama = aciklama;
		this.islemTipi = islemTipi;
		this.tasfiyeTipi = tasfiyeTipi;
		this.islemTarihi = islemTarihi;
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.kayitDurumu = kayitDurumu;
		this.guncellenenKayitOid = guncellenenKayitOid;
	}

	/** default constructor */
	public Tasfiye() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public Date getKararTarihi() {
		return this.kararTarihi;
	}

	public void setKararTarihi(Date kararTarihi) {
		this.kararTarihi = kararTarihi;
	}

	public String getKararNumarasi() {
		return this.kararNumarasi;
	}

	public void setKararNumarasi(String kararNumarasi) {
		this.kararNumarasi = kararNumarasi;
	}

	public String getBildirenKurum() {
		return this.bildirenKurum;
	}

	public void setBildirenKurum(String bildirenKurum) {
		this.bildirenKurum = bildirenKurum;
	}

	public String getAciklama() {
		return this.aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public String getIslemTipi() {
		return this.islemTipi;
	}

	public void setIslemTipi(String islemTipi) {
		this.islemTipi = islemTipi;
	}

	public String getTasfiyeTipi() {
		return this.tasfiyeTipi;
	}

	public void setTasfiyeTipi(String tasfiyeTipi) {
		this.tasfiyeTipi = tasfiyeTipi;
	}

	public Date getIslemTarihi() {
		return this.islemTarihi;
	}

	public void setIslemTarihi(Date islemTarihi) {
		this.islemTarihi = islemTarihi;
	}

	public String getMbrUserCodeOid() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String getKayitDurumu() {
		return this.kayitDurumu;
	}

	public void setKayitDurumu(String kayitDurumu) {
		this.kayitDurumu = kayitDurumu;
	}

	public String getGuncellenenKayitOid() {
		return this.guncellenenKayitOid;
	}

	public void setGuncellenenKayitOid(String guncellenenKayitOid) {
		this.guncellenenKayitOid = guncellenenKayitOid;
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
		if (!(other instanceof Tasfiye))
			return false;
		Tasfiye castOther = (Tasfiye) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	// To apply Prototype Pattern clone method has been overridden.
	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}

}
