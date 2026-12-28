package tr.com.mkk.ksp.common.engine.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ENGINE_CRONS")
@Where(clause = "RECORD_STATUS='A'")
public class EngineCron implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[ENGINE_CRONS] tablosundaki [CRON_EXPRESSION] kolonu zorunlu bir alandır.")
	@Column(name = "CRON_EXPRESSION")
	private String cronExpression;

	@Column(name = "IS_DAILY")
	private String daily;

	@Column(name = "START_DATE")
	private Date startDate;

	@Column(name = "END_DATE")
	private Date endDate;

	@NotNull(message = "[ENGINE_CRONS] tablosundaki [MAX_QUERY_COUNT] kolonu zorunlu bir alandır.")
	@Column(name = "MAX_QUERY_COUNT")
	private BigDecimal maxQueryCount;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ENGINE_OID")
	private EngineDefinition engine;

	/** default constructor */
	public EngineCron() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objId) {
		this.objid = objId;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCronExpression() {
		return this.cronExpression;
	}

	public void setCronExpression(String cronExpression) {
		this.cronExpression = cronExpression;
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

	public BigDecimal getMaxQueryCount() {
		return maxQueryCount;
	}

	public void setMaxQueryCount(BigDecimal maxQueryCount) {
		this.maxQueryCount = maxQueryCount;
	}

	public EngineDefinition getEngine() {
		return engine;
	}

	public void setEngine(EngineDefinition engine) {
		this.engine = engine;
	}

	public String getDaily() {
		return daily;
	}

	public void setDaily(String daily) {
		this.daily = daily;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EngineCron))
			return false;
		EngineCron castOther = (EngineCron) other;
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