package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;

@MksCacheable(cacheName = "AgentTypeCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_AGENT_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class AgentType implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksDisplayField(header = "Agent Type")
	@NotNull(message = "[MBR_USER_AGENT_TYPES] tablosundaki [AGENT_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "AGENT_TYPE")
	private String agentType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getAgentType() {
		return agentType;
	}

	public void setAgentType(String agentType) {
		this.agentType = agentType;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objId) {
		this.objid = objId;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
