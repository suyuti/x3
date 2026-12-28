package tr.com.mkk.ksp.common.engine.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ENGINE_DEFS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "EngineDefinitionCache", datasource = "QuartzDS")
public class EngineDefinition implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ENGINE_DEFS] tablosundaki [ENGINE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "ENGINE_NAME")
	@MksDisplayField(header = "Motor Adı")
	private String engineName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[ENGINE_DEFS] tablosundaki [ACTIVATION_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "ACTIVATION_STATUS")
	@MksDisplayField(header = "Aktiflik Durumu")
	private String activationStatus;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "SERVICE_NAME")
	@MksIndexedField
	@MksDisplayField(header = "Servis Adı")
	private String mksService;

	@Column(name = "CRITICAL_STATUS")
	private String criticalStatus;

	@Column(name = "TIME_RESTRICTIONS")
	private String timeRestriction;

	@Column(name = "EXECUTER_BEAN")
	private String executerBean;
	
	@Column(name = "APP_VERSION" , nullable = false)
	private String appVersion ;
	
	@OneToMany(mappedBy = "engine", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<EngineCron> engineCrons;

	/** full constructor */
	public EngineDefinition(String engineName, String recordStatus, String activationStatus, Date opDate, String mksService, String appVersion) {
		this.engineName = engineName;
		this.recordStatus = recordStatus;
		this.activationStatus = activationStatus;
		this.opDate = opDate;
		this.mksService = mksService;
		this.appVersion = appVersion;
	}

	/** default constructor */
	public EngineDefinition() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objId) {
		this.objid = objId;
	}

	public String getEngineName() {
		return this.engineName;
	}

	public void setEngineName(String engineName) {
		this.engineName = engineName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getActivationStatus() {
		return this.activationStatus;
	}

	public void setActivationStatus(String activationStatus) {
		this.activationStatus = activationStatus;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getMksService() {
		return this.mksService;
	}

	public void setMksService(String mksService) {
		this.mksService = mksService;
	}

	public String getCriticalStatus() {
		return criticalStatus;
	}

	public void setCriticalStatus(String criticalStatus) {
		this.criticalStatus = criticalStatus;
	}

	public String getTimeRestriction() {
		return timeRestriction;
	}

	public void setTimeRestriction(String timeRestriction) {
		this.timeRestriction = timeRestriction;
	}

	public Set<EngineCron> getEngineCrons() {
		return engineCrons;
	}

	public void setEngineCrons(Set<EngineCron> engineCrons) {
		this.engineCrons = engineCrons;
	}
	
	public String getExecuterBean() {
		return executerBean;
	}
	
	public void setExecuterBean(String executerBean) {
		this.executerBean = executerBean;
	}
	
	public String getAppVersion() {
		return appVersion;
	}

	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EngineDefinition))
			return false;
		EngineDefinition castOther = (EngineDefinition) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}
}