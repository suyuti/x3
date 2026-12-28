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

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_PROJECT_FLAT_LOG")
@Where(clause = "RECORD_STATUS='A'")
public class GmsProjectFlatLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BLOK")
	private String blok;

	@Column(name = "KAT_NO")
	private String katNo;

	@Column(name = "DAIRE_NO")
	private String daireNo;

	@Column(name = "BRUT_METRE")
	private BigDecimal brutMetre;

	@Column(name = "NET_METRE")
	private BigDecimal netMetre;

	@Column(name = "SERTIFIKA_ADEDI")
	private BigDecimal sertifikaAdedi;

	@Column(name = "PROJE_KODU")
	private String projectId;

	@Column(name = "PROJE_ADI")
	private String projectName;

	@Column(name = "BASLANGIC_TARIHI")
	private Date startDate;

	@Column(name = "BITIS_TARIHI")
	private Date endDate;

	@Column(name = "YUKLENICI_FIRMA")
	private String contractorFirm;

	@Column(name = "KAP_URL")
	private String kapUrl;

	@Column(name = "KAP_BILDIRIM_URL")
	private String kapNotification;

	@NotNull(message = "[GMS_PROJECT_FLAT_LOG] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msdIdOid;

	@NotNull(message = "[GMS_PROJECT_FLAT_LOG] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@NotNull(message = "[GMS_PROJECT_FLAT_LOG] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[GMS_PROJECT_FLAT_LOG] tablosundaki [GMS_FLAT_PROJECT_OID] kolonu zorunlu bir alandır.")
	@Column(name = "GMS_FLAT_PROJECT_OID")
	private String flatProjectOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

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

	public String getProjectId() {
		return projectId;
	}

	public void setProjectId(String projectId) {

		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {

		this.projectName = projectName;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {

		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {

		this.endDate = endDate;
	}

	public String getContractorFirm() {
		return contractorFirm;
	}

	public void setContractorFirm(String contractorFirm) {

		this.contractorFirm = contractorFirm;
	}

	public String getKapUrl() {
		return kapUrl;
	}

	public void setKapUrl(String kapUrl) {

		this.kapUrl = kapUrl;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {

		this.recordStatus = recordStatus;
	}

	public String getMsdIdOid() {
		return msdIdOid;
	}

	public void setMsdIdOid(String msdIdOid) {

		this.msdIdOid = msdIdOid;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {

		this.opDate = opDate;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {

		this.opType = opType;
	}

	public String getFlatProjectOid() {
		return flatProjectOid;
	}

	public void setFlatProjectOid(String flatProjectOid) {

		this.flatProjectOid = flatProjectOid;
	}

	public String getKapNotification() {
		return kapNotification;
	}

	public void setKapNotification(String kapNotification) {
		this.kapNotification = kapNotification;
	}
}