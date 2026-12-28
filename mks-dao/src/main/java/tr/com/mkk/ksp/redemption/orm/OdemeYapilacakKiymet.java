package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
@Table(name = "DIBS_ODEME_YAPILACAK_KIYMET")
@Where(clause = "RECORD_STATUS='A'")
public class OdemeYapilacakKiymet implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "REFERANS_NO")
	private String refNo;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** persistent field */
	@Column(name = "VADE_TARIHI")
	private Date vadeTarihi;

	/** persistent field */
	@Column(name = "MESAJ_TARIHI")
	private Date mesajTarihi;

	/** persistent field */
	@Column(name = "MESAJ_NO")
	private String mesajNo;

	/** nullable persistent field */
	@Column(name = "ISLEM_TURU")
	private String islemTuru;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "TCMB_RAPOR_FLAG")
	private String tcmbRaporFlag;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "odemeYapilacakKiymet", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<OdemeYapilacakKiymetMiktari> kiymetMiktarlari;

	@Column(name = "VARANT_SON_ISLEM_TARIHI")
	private Date varantSonIslemTarihi;

	/** full constructor */
	public OdemeYapilacakKiymet(String refNo, String isinMicOid, Date vadeTarihi, Date mesajTarihi, String mesajNo, String islemTuru, String opStat,
	        String tcmbRaporFlag, String recordStatus, Set kiymetMiktarlari) {
		this.refNo = refNo;
		this.isinMicOid = isinMicOid;
		this.vadeTarihi = vadeTarihi;
		this.mesajTarihi = mesajTarihi;
		this.mesajNo = mesajNo;
		this.islemTuru = islemTuru;
		this.opStat = opStat;
		this.tcmbRaporFlag = tcmbRaporFlag;
		this.recordStatus = recordStatus;
		this.kiymetMiktarlari = kiymetMiktarlari;
	}

	/** default constructor */
	public OdemeYapilacakKiymet() {
	}

	/** minimal constructor */
	public OdemeYapilacakKiymet(Date vadeTarihi, Date mesajTarihi, String mesajNo, Set kiymetMiktarlari) {
		this.vadeTarihi = vadeTarihi;
		this.mesajTarihi = mesajTarihi;
		this.mesajNo = mesajNo;
		this.kiymetMiktarlari = kiymetMiktarlari;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public Date getVadeTarihi() {
		return this.vadeTarihi;
	}

	public void setVadeTarihi(Date vadeTarihi) {
		this.vadeTarihi = vadeTarihi;
	}

	public Date getMesajTarihi() {
		return this.mesajTarihi;
	}

	public void setMesajTarihi(Date mesajTarihi) {
		this.mesajTarihi = mesajTarihi;
	}

	public String getMesajNo() {
		return this.mesajNo;
	}

	public void setMesajNo(String mesajNo) {
		this.mesajNo = mesajNo;
	}

	public String getIslemTuru() {
		return this.islemTuru;
	}

	public void setIslemTuru(String islemTuru) {
		this.islemTuru = islemTuru;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getTcmbRaporFlag() {
		return this.tcmbRaporFlag;
	}

	public void setTcmbRaporFlag(String tcmbRaporFlag) {
		this.tcmbRaporFlag = tcmbRaporFlag;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getKiymetMiktarlari() {
		return this.kiymetMiktarlari;
	}

	public void setKiymetMiktarlari(Set kiymetMiktarlari) {
		this.kiymetMiktarlari = kiymetMiktarlari;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OdemeYapilacakKiymet))
			return false;
		OdemeYapilacakKiymet castOther = (OdemeYapilacakKiymet) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Date getVarantSonIslemTarihi() {
		return varantSonIslemTarihi;
	}

	public void setVarantSonIslemTarihi(Date varantSonIslemTarihi) {
		this.varantSonIslemTarihi = varantSonIslemTarihi;
	}

}
