package tr.com.mkk.ksp.common.engine.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "ENGINE_DEFS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class EngineDefinitionLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "UPDATED_ROW_OID")
	private String updatedRowOid;

	@Column(name = "UPDATED_FIELD")
	private String updateField;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "LOG_DATE")
	private Date logDate;

	public EngineDefinitionLog() {
	}

	public EngineDefinitionLog(String objid) {
		this.objid = objid;
	}

	public EngineDefinitionLog(String objid, String updatedRowOid, String updateField, String oldValue, String newValue, String msgIdOid, Date logDate) {
		super();
		this.objid = objid;
		this.updatedRowOid = updatedRowOid;
		this.updateField = updateField;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.msgIdOid = msgIdOid;
		this.logDate = logDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getUpdatedRowOid() {
		return updatedRowOid;
	}

	public void setUpdatedRowOid(String updatedRowOid) {
		this.updatedRowOid = updatedRowOid;
	}

	public String getUpdateField() {
		return updateField;
	}

	public void setUpdateField(String updateField) {
		this.updateField = updateField;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getLogDate() {
		return logDate;
	}

	public void setLogDate(Date logDate) {
		this.logDate = logDate;
	}

}
