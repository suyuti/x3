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
@Table(name = "DB_SCRIPT_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class DBScriptDef implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SCRIPT_CODE")
	private String scriptCode;

	@Column(name = "SCRIPT_DEFS")
	private String scriptDef;

	@Column(name = "RUN_TIME")
	private String runTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DBScriptDef() {
	}

	public DBScriptDef(String objid, String scriptCode, String scriptDef, String runTime, String recordStatus) {
		this.scriptCode = scriptCode;
		this.scriptDef = scriptDef;
		this.runTime = runTime;
		this.recordStatus = recordStatus;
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

	public String getRunTime() {
		return runTime;
	}

	public void setRunTime(String runTime) {
		this.runTime = runTime;
	}

	public String getScriptCode() {
		return scriptCode;
	}

	public void setScriptCode(String scriptCode) {
		this.scriptCode = scriptCode;
	}

	public String getScriptDef() {
		return scriptDef;
	}

	public void setScriptDef(String scriptDef) {
		this.scriptDef = scriptDef;
	}
}