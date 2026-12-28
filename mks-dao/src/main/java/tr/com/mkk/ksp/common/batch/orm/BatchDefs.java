package tr.com.mkk.ksp.common.batch.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@MksCacheable(cacheName = "BatchDefsCache", datasource = "QuartzDS")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "BATCH_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class BatchDefs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksDisplayField(header = "Periyodik İşlem Adı")
	@NotNull(message = "[BATCH_DEFS] tablosundaki [BATCH_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "BATCH_NAME")
	private String batchName;

	@MksDisplayField(header = "Cron")
	@Column(name = "CRON_EXPRESSION")
	private String cronExpression;

	@MksDisplayField(header = "Aktiflik Durumu")
	@Column(name = "ACTIVATION_STATUS")
	private String activationStatus;

	@Column(name = "LAST_EXECUTION_TIME")
	private String lastExecutionTime;

	@Column(name = "TIME_PERIOD")
	private String timePeriod;

	@MksIndexedField
	@MksDisplayField(header = "Servis Adı")
	@Column(name = "SERVICE_NAME")
	private String mksService;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "BATCH_RANK")
	private String batchRank;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "IS_SHIFTED")
	private Boolean isShifted;

	@Column(name = "XMARKET_CODE_OID")
	private String xMarketCodeOid;
	
	@Column(name = "CRITICAL_STATUS")
	private String criticalStatus;
	
	@Column(name = "APP_VERSION" , nullable = false)
	private String appVersion ;

	/** full constructor */
	public BatchDefs(String batchName, String recordStatus, String cronExpression, String batchRank, String appVersion) {
		this.batchName = batchName;
		this.recordStatus = recordStatus;
		this.cronExpression = cronExpression;
		this.batchRank = batchRank;
		this.appVersion = appVersion;
	}

	/** default constructor */
	public BatchDefs() {
	}

	public String getCronExpression() {
		return cronExpression;
	}

	public void setCronExpression(String cronExpression) {
		this.cronExpression = cronExpression;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBatchName() {
		return this.batchName;
	}

	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getLastExecutionTime() {
		return lastExecutionTime;
	}

	public void setLastExecutionTime(String lastExecutionTime) {
		this.lastExecutionTime = lastExecutionTime;
	}

	public String getTimePeriod() {
		return timePeriod;
	}

	public void setTimePeriod(String timePeriod) {
		this.timePeriod = timePeriod;
	}

	public String getMksService() {
		return mksService;
	}

	public void setMksService(String mksService) {
		this.mksService = mksService;
	}

	public String getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(String activationStatus) {
		this.activationStatus = activationStatus;
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getBatchRank() {
		return batchRank;
	}

	public void setBatchRank(String batchRank) {
		this.batchRank = batchRank;
	}

	public Boolean getIsShifted() {
		return isShifted != null ? isShifted : false;
	}

	public void setIsShifted(Boolean isShifted) {
		this.isShifted = isShifted;
	}

	public String getxMarketCodeOid() {
		return xMarketCodeOid;
	}

	public void setxMarketCodeOid(String xMarketCodeOid) {
		this.xMarketCodeOid = xMarketCodeOid;
	}

	public String getCriticalStatus() {
		return criticalStatus;
	}

	public void setCriticalStatus(String criticalStatus) {
		this.criticalStatus = criticalStatus;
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
		if (!(other instanceof BatchDefs))
			return false;
		BatchDefs castOther = (BatchDefs) other;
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