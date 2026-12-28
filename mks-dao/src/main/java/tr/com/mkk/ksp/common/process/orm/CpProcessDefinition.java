package tr.com.mkk.ksp.common.process.orm;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_PROCESS_DEFINITIONS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "CpProcessDefinition")
public class CpProcessDefinition implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PROCESS_NAME")
	@MksIndexedField
	private String processName;

	@Column(name = "PROCESS_DESC")
	private String processDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public CpProcessDefinition() {
	}

	public CpProcessDefinition(String objid) {
		this.objid = objid;
	}

	public CpProcessDefinition(String processName, String processDesc) {
		super();
		this.processName = processName;
		this.processDesc = processDesc;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public String getProcessDesc() {
		return processDesc;
	}

	public void setProcessDesc(String processDesc) {
		this.processDesc = processDesc;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}