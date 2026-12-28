package tr.com.mkk.ksp.common.engine.orm;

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
@Table(name = "ENGINE_RUNS")
@Where(clause = "RECORD_STATUS='A'")
public class EngineRun implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ENGINE_RUNS] tablosundaki [ENGINE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENGINE_OID")
	private String engineObjId;

	@Column(name = "INSTANCE")
	private String instance;

	@NotNull(message = "[ENGINE_RUNS] tablosundaki [ENGINE_START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENGINE_START_DATE")
	private Date engineStartDate;

	@Column(name = "ENGINE_END_DATE")
	private Date engineEndDate;

	@Column(name = "ACTIVATION_STATUS")
	private String activationStatus;

	@Column(name = "TOTAL_COUNT")
	private int totalCount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getEngineObjId() {
		return engineObjId;
	}

	public void setEngineObjId(String engineObjId) {
		this.engineObjId = engineObjId;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objId) {
		this.objid = objId;
	}

	public Date getEngineEndDate() {
		return engineEndDate;
	}

	public void setEngineEndDate(Date engineEndDate) {
		this.engineEndDate = engineEndDate;
	}

	public Date getEngineStartDate() {
		return engineStartDate;
	}

	public void setEngineStartDate(Date engineStartDate) {
		this.engineStartDate = engineStartDate;
	}

	public String getInstance() {
		return instance;
	}

	public void setInstance(String instance) {
		this.instance = instance;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(String activationStatus) {
		this.activationStatus = activationStatus;
	}

}
