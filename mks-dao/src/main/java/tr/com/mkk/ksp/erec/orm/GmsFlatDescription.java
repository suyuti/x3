package tr.com.mkk.ksp.erec.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_FLAT_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class GmsFlatDescription implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [BLOK] kolonu zorunlu bir alandır.")
	@Column(name = "BLOK")
	private String blok;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [KAT_NO] kolonu zorunlu bir alandır.")
	@Column(name = "KAT_NO")
	private String katNo;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [DAIRE_NO] kolonu zorunlu bir alandır.")
	@Column(name = "DAIRE_NO")
	private String daireNo;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [BRUT_METRE] kolonu zorunlu bir alandır.")
	@Column(name = "BRUT_METRE")
	private BigDecimal brutMetre;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [NET_METRE] kolonu zorunlu bir alandır.")
	@Column(name = "NET_METRE")
	private BigDecimal netMetre;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[GMS_FLAT_DESC] tablosundaki [SERTIFIKA_ADEDI] kolonu zorunlu bir alandır.")
	@Column(name = "SERTIFIKA_ADEDI")
	private BigDecimal sertifikaAdedi;

	@Column(name = "REZERVE_DURUMU")
	private String rezerveDurumu;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROJE_OID")
	private GmsProjectDescription projectInfo;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBlok() {
		return blok;
	}

	public void setBlok(String blok) {
		this.blok = blok;
	}

	public String getKatNo() {
		return katNo;
	}

	public void setKatNo(String katNo) {
		this.katNo = katNo;
	}

	public String getDaireNo() {
		return daireNo;
	}

	public void setDaireNo(String daireNo) {
		this.daireNo = daireNo;
	}

	public BigDecimal getBrutMetre() {
		return brutMetre;
	}

	public void setBrutMetre(BigDecimal brutMetre) {
		this.brutMetre = brutMetre;
	}

	public BigDecimal getNetMetre() {
		return netMetre;
	}

	public void setNetMetre(BigDecimal netMetre) {
		this.netMetre = netMetre;
	}

	public BigDecimal getSertifikaAdedi() {
		return sertifikaAdedi;
	}

	public void setSertifikaAdedi(BigDecimal sertifikaAdedi) {
		this.sertifikaAdedi = sertifikaAdedi;
	}

	public String getRezerveDurumu() {
		return rezerveDurumu;
	}

	public void setRezerveDurumu(String rezerveDurumu) {
		this.rezerveDurumu = rezerveDurumu;
	}

	public GmsProjectDescription getProjectInfo() {
		return projectInfo;
	}

	public void setProjectInfo(GmsProjectDescription projectInfo) {
		this.projectInfo = projectInfo;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}
}