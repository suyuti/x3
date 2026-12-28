package tr.com.mkk.ksp.erec.orm;

import java.io.Serializable;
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
@Table(name = "GMS_PROJECT_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class GmsProjectDescription implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GMS_PROJECT_DESC] tablosundaki [PROJE_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "PROJE_KODU")
	private String projectId;

	@NotNull(message = "[GMS_PROJECT_DESC] tablosundaki [PROJE_ADI] kolonu zorunlu bir alandır.")
	@Column(name = "PROJE_ADI")
	private String projectName;

	@NotNull(message = "[GMS_PROJECT_DESC] tablosundaki [BASLANGIC_TARIHI] kolonu zorunlu bir alandır.")
	@Column(name = "BASLANGIC_TARIHI")
	private Date startDate;

	@NotNull(message = "[GMS_PROJECT_DESC] tablosundaki [BITIS_TARIHI] kolonu zorunlu bir alandır.")
	@Column(name = "BITIS_TARIHI")
	private Date endDate;

	@NotNull(message = "[GMS_PROJECT_DESC] tablosundaki [YUKLENICI_FIRMA] kolonu zorunlu bir alandır.")
	@Column(name = "YUKLENICI_FIRMA")
	private String contractorFirm;

	@Column(name = "KAP_URL")
	private String kapUrl;

	@Column(name = "KAP_BILDIRIM_URL")
	private String kapNotification;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {

		this.objid = objid;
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

	public String getKapNotification() {
		return kapNotification;
	}

	public void setKapNotification(String kapNotification) {
		this.kapNotification = kapNotification;
	}
}