package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MERSIS_FIRMA_SERMAYE_BILGISI")
@Where(clause = "RECORD_STATUS='A'")
public class MersisFirmaSermayeBilgisi implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ORTAK_ADI")
	private String ortakAdi;

	@Column(name = "ORTAKLIK_TURU")
	private String ortakTuru;

	@Column(name = "KIMLIK_NO")
	private String kimlikNo;

	@Column(name = "VERGI_NO")
	private String vergiNo;

	@Column(name = "ORTAGIN_TOPLAM_SERMAYESI")
	private String ortaginToplamSermayesi;

	@Column(name = "NAMA_YAZILI_HISSE_SENEDI")
	private String namaYaziliHisseSenedi;

	@NotNull(message = "[MERSIS_FIRMA_SERMAYE_BILGISI] tablosundaki [MERSIS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MERSIS_OID")
	private String mersisOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOrtakAdi() {
		return ortakAdi;
	}

	public void setOrtakAdi(String ortakAdi) {
		this.ortakAdi = ortakAdi;
	}

	public String getKimlikNo() {
		return kimlikNo;
	}

	public void setKimlikNo(String kimlikNo) {
		this.kimlikNo = kimlikNo;
	}

	public String getOrtakTuru() {
		return ortakTuru;
	}

	public void setOrtakTuru(String ortakTuru) {
		this.ortakTuru = ortakTuru;
	}

	public String getVergiNo() {
		return vergiNo;
	}

	public void setVergiNo(String vergiNo) {
		this.vergiNo = vergiNo;
	}

	public String getOrtaginToplamSermayesi() {
		return ortaginToplamSermayesi;
	}

	public void setOrtaginToplamSermayesi(String ortaginToplamSermayesi) {
		this.ortaginToplamSermayesi = ortaginToplamSermayesi;
	}

	public String getNamaYaziliHisseSenedi() {
		return namaYaziliHisseSenedi;
	}

	public void setNamaYaziliHisseSenedi(String namaYaziliHisseSenedi) {
		this.namaYaziliHisseSenedi = namaYaziliHisseSenedi;
	}

	public String getMersisOid() {
		return mersisOid;
	}

	public void setMersisOid(String mersisOid) {
		this.mersisOid = mersisOid;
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
		if (!(other instanceof MersisFirmaSermayeBilgisi))
			return false;
		MersisFirmaSermayeBilgisi castOther = (MersisFirmaSermayeBilgisi) other;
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
