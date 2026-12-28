package tr.com.mkk.ksp.emkt.orm;

import java.io.Serializable;
import java.sql.Clob;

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
@Table(name = "EMKT_DETAY")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTDetay implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "EMKT_GELEN_OID")
	private String emktGelenOid;

	@Column(name = "KIYMET_KODU")
	private String kiymetKodu;

	@Column(name = "GUNCELLEME_TURU")
	private String guncellemeTuru;

	@Column(name = "DURUM")
	private String durum;

	@Column(name = "SERVIS_PARAMETRE")
	private Clob servisParametre;

	@Column(name = "MESAJ_KODU")
	private String mesajKodu;

	/** full constructor */
	public EMKTDetay(String emktGelenOid, String kiymetKodu, String durum, Clob servisParametre) {
		this.emktGelenOid = emktGelenOid;
		this.kiymetKodu = kiymetKodu;
		this.durum = durum;
		this.servisParametre = servisParametre;
	}

	/** default constructor */
	public EMKTDetay() {
	}

	/** minimal constructor */
	public EMKTDetay(Clob servisParametre) {
		this.servisParametre = servisParametre;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEmktGelenOid() {
		return this.emktGelenOid;
	}

	public void setEmktGelenOid(String emktGelenOid) {
		this.emktGelenOid = emktGelenOid;
	}

	public String getKiymetKodu() {
		return this.kiymetKodu;
	}

	public void setKiymetKodu(String kiymetKodu) {
		this.kiymetKodu = kiymetKodu;
	}

	public String getDurum() {
		return this.durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}

	public Clob getServisParametre() {
		return this.servisParametre;
	}

	public String getGuncellemeTuru() {
		return guncellemeTuru;
	}

	public void setGuncellemeTuru(String guncellemeTuru) {
		this.guncellemeTuru = guncellemeTuru;
	}

	public void setServisParametre(Clob servisParametre) {
		this.servisParametre = servisParametre;
	}

	public String getMesajKodu() {
		return mesajKodu;
	}

	public void setMesajKodu(String mesajKodu) {
		this.mesajKodu = mesajKodu;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EMKTDetay))
			return false;
		EMKTDetay castOther = (EMKTDetay) other;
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
