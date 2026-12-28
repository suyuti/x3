package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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
@Table(name = "MERSIS")
@Where(clause = "RECORD_STATUS='A'")
public class Mersis implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "UNVANI")
	private String unvani;

	@Column(name = "FIRMA_NEVI_GRUP")
	private String firmaNeviGrup;

	@Column(name = "MERSIS_NO")
	private String mersisNo;

	@Column(name = "ESKI_MERSIS_NO")
	private String eskiMersisNo;

	@Column(name = "SICIL_NO")
	private String sicilNo;

	@Column(name = "VERGI_NO")
	private String vergiNo;

	@Column(name = "DURUMU")
	private String durumu;

	@Column(name = "MERKEZ_MI_SUBE_MI")
	private String merkezMiSubeMi;

	@Column(name = "TESCIL_TARIHI")
	private String tescilTarihi;

	@Column(name = "KAPANIS_TARIHI")
	private String kapanisTarihi;

	@Column(name = "VERGI_DAIRESI")
	private String vergiDairesi;

	@Column(name = "VERGI_DAIRESI_KODU")
	private String vergiDairesiKodu;

	@Column(name = "TSM")
	private String tsm;

	@Column(name = "ADRES")
	private String adres;

	@Column(name = "ADRES_IL")
	private String adresIl;

	@Column(name = "ADRES_ILCE")
	private String adresIlce;

	@Column(name = "MERSIS_STAT")
	private String mersisStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getUnvani() {
		return unvani;
	}

	public void setUnvani(String unvani) {
		this.unvani = unvani;
	}

	public String getFirmaNeviGrup() {
		return firmaNeviGrup;
	}

	public void setFirmaNeviGrup(String firmaNeviGrup) {
		this.firmaNeviGrup = firmaNeviGrup;
	}

	public String getMersisNo() {
		return mersisNo;
	}

	public void setMersisNo(String mersisNo) {
		this.mersisNo = mersisNo;
	}

	public String getEskiMersisNo() {
		return eskiMersisNo;
	}

	public void setEskiMersisNo(String eskiMersisNo) {
		this.eskiMersisNo = eskiMersisNo;
	}

	public String getSicilNo() {
		return sicilNo;
	}

	public void setSicilNo(String sicilNo) {
		this.sicilNo = sicilNo;
	}

	public String getVergiNo() {
		return vergiNo;
	}

	public void setVergiNo(String vergiNo) {
		this.vergiNo = vergiNo;
	}

	public String getDurumu() {
		return durumu;
	}

	public void setDurumu(String durumu) {
		this.durumu = durumu;
	}

	public String getMerkezMiSubeMi() {
		return merkezMiSubeMi;
	}

	public void setMerkezMiSubeMi(String merkezMiSubeMi) {
		this.merkezMiSubeMi = merkezMiSubeMi;
	}

	public String getTescilTarihi() {
		return tescilTarihi;
	}

	public void setTescilTarihi(String tescilTarihi) {
		this.tescilTarihi = tescilTarihi;
	}

	public String getKapanisTarihi() {
		return kapanisTarihi;
	}

	public void setKapanisTarihi(String kapanisTarihi) {
		this.kapanisTarihi = kapanisTarihi;
	}

	public String getVergiDairesi() {
		return vergiDairesi;
	}

	public void setVergiDairesi(String vergiDairesi) {
		this.vergiDairesi = vergiDairesi;
	}

	public String getVergiDairesiKodu() {
		return vergiDairesiKodu;
	}

	public void setVergiDairesiKodu(String vergiDairesiKodu) {
		this.vergiDairesiKodu = vergiDairesiKodu;
	}

	public String getTsm() {
		return tsm;
	}

	public void setTsm(String tsm) {
		this.tsm = tsm;
	}

	public String getAdres() {
		return adres;
	}

	public void setAdres(String adres) {
		this.adres = adres;
	}

	public String getAdresIl() {
		return adresIl;
	}

	public void setAdresIl(String adresIl) {
		this.adresIl = adresIl;
	}

	public String getAdresIlce() {
		return adresIlce;
	}

	public void setAdresIlce(String adresIlce) {
		this.adresIlce = adresIlce;
	}

	public String getMersisStat() {
		return mersisStat;
	}

	public void setMersisStat(String mersisStat) {
		this.mersisStat = mersisStat;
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
		if (!(other instanceof Mersis))
			return false;
		Mersis castOther = (Mersis) other;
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
