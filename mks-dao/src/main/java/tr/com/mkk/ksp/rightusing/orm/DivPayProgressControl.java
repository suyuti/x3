package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIV_PAYMENT_PROGRESS_CONTROL")
@Where(clause = "RECORD_STATUS='A'")
public class DivPayProgressControl implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SEC_RU_INFOS_OID")
	private String secRuInfosOid;

	@Column(name = "PROGRESS_FLAG")
	private String progressFlag;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getProgressFlag() {
		return progressFlag;
	}

	public void setProgressFlag(String progressFlag) {
		this.progressFlag = progressFlag;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecRuInfosOid() {
		return secRuInfosOid;
	}

	public void setSecRuInfosOid(String secRuInfosOid) {
		this.secRuInfosOid = secRuInfosOid;
	}

	public DivPayProgressControl(String objid, String recordStatus, String secRuInfosOid, String progressFlag) {
		this.objid = objid;
		this.recordStatus = recordStatus;
		this.secRuInfosOid = secRuInfosOid;
		this.progressFlag = progressFlag;
	}

	public DivPayProgressControl() {

	}

}
