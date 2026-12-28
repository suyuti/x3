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
@Table(name = "MERSIS_FIRMA_ORTAK_BILGISI")
@Where(clause = "RECORD_STATUS='A'")
public class MersisFirmaOrtakBilgisi implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ADI_SOYADI")
	private String adSoyad;

	@Column(name = "ORTAKLIK_TIPI")
	private String ortaklikTipi;

	@Column(name = "PASAPORT_NO")
	private String pasaportNo;

	@Column(name = "TCKN_MERSIS_NO")
	private String tcknMersisNo;

	@Column(name = "VERGI_NUMARASI")
	private String vergiNo;

	@Column(name = "UYRUGU")
	private String uyrugu;

	@Column(name = "BASLANGIC_TARIHI")
	private String baslangicTarihi;

	@Column(name = "BITIS_TARIHI")
	private String bitisTarihi;

	@NotNull(message = "[MERSIS_FIRMA_ORTAK_BILGISI] tablosundaki [MERSIS_OID] kolonu zorunlu bir alandır.")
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

	public String getAdSoyad() {
		return adSoyad;
	}

	public void setAdSoyad(String adSoyad) {
		this.adSoyad = adSoyad;
	}

	public String getOrtaklikTipi() {
		return ortaklikTipi;
	}

	public void setOrtaklikTipi(String ortaklikTipi) {
		this.ortaklikTipi = ortaklikTipi;
	}

	public String getPasaportNo() {
		return pasaportNo;
	}

	public void setPasaportNo(String pasaportNo) {
		this.pasaportNo = pasaportNo;
	}

	public String getTcknMersisNo() {
		return tcknMersisNo;
	}

	public void setTcknMersisNo(String tcknMersisNo) {
		this.tcknMersisNo = tcknMersisNo;
	}

	public String getvergiNo() {
		return vergiNo;
	}

	public void setvergiNo(String vergiNo) {
		this.vergiNo = vergiNo;
	}

	public String getUyrugu() {
		return uyrugu;
	}

	public void setUyrugu(String uyrugu) {
		this.uyrugu = uyrugu;
	}

	public String getBaslangicTarihi() {
		return baslangicTarihi;
	}

	public void setBaslangicTarihi(String baslangicTarihi) {
		this.baslangicTarihi = baslangicTarihi;
	}

	public String getBitisTarihi() {
		return bitisTarihi;
	}

	public void setBitisTarihi(String bitisTarihi) {
		this.bitisTarihi = bitisTarihi;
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
		if (!(other instanceof MersisFirmaOrtakBilgisi))
			return false;
		MersisFirmaOrtakBilgisi castOther = (MersisFirmaOrtakBilgisi) other;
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
