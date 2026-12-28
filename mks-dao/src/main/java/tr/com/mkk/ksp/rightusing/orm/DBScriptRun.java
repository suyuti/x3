package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DB_SCRIPT_RUNS")
@Where(clause = "RECORD_STATUS='A'")
public class DBScriptRun implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "DB_SCRIPT_DEF_OID")
	private String dbScriptDefOid;

	@Column(name = "RUN_DATE")
	@Convert(converter = DateStringConverter.class)
	private String runDate;

	@Column(name = "RUN_START_TIME")
	private String runStartTime;

	@Column(name = "RUN_END_TIME")
	private String runEndTime;

	@Column(name = "RUN_STAT")
	private String runStat;

	@Column(name = "ERROR_DESC")
	private String errorDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DBScriptRun() {
	}

	public DBScriptRun(String dbScriptDefOid, String runDate, String runStartTime, String runEndTime, String runStat, String errorDesc,
	        String recordStatus) {
		this.dbScriptDefOid = dbScriptDefOid;
		this.runDate = runDate;
		this.runStartTime = runStartTime;
		this.runEndTime = runEndTime;
		this.runStat = runStat;
		this.errorDesc = errorDesc;
		this.recordStatus = recordStatus;
	}

	public String getDbScriptDefOid() {
		return dbScriptDefOid;
	}

	public void setDbScriptDefOid(String dbScriptDefOid) {
		this.dbScriptDefOid = dbScriptDefOid;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRunDate() {
		return runDate;
	}

	public void setRunDate(String runDate) {
		this.runDate = runDate;
	}

	public String getRunEndTime() {
		return runEndTime;
	}

	public void setRunEndTime(String runEndTime) {
		this.runEndTime = runEndTime;
	}

	public String getRunStartTime() {
		return runStartTime;
	}

	public void setRunStartTime(String runStartTime) {
		this.runStartTime = runStartTime;
	}

	public String getRunStat() {
		return runStat;
	}

	public void setRunStat(String runStat) {
		this.runStat = runStat;
	}

}