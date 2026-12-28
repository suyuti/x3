package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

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
@Table(name = "AURORA_DYNAMIC_COMP_RULES")
@Where(clause = "RECORD_STATUS='A'")
public class DynamicCompRule implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RULE_NAME")
	private String ruleName;

	@Column(name = "SOURCE_VALUE")
	private String sourceValue;

	@Column(name = "OPERATOR")
	private String operator;

	@Column(name = "TARGET_VALUE")
	private String targetValue;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SOURCE_REMOTE_SERVICE_OID")
	private DynamicRemoteService sourceRemoteService;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TARGET_REMOTE_SERVICE_OID")
	private DynamicRemoteService targetRemoteService;

	public DynamicCompRule() {
		super();
	}

	public DynamicCompRule(String objid) {
		super();
		this.objid = objid;
	}

	public DynamicCompRule(String ruleName, String sourceValue, String operator, String targetValue, DynamicRemoteService sourceRemoteService, DynamicRemoteService targetRemoteService) {
		super();
		this.ruleName = ruleName;
		this.sourceValue = sourceValue;
		this.operator = operator;
		this.targetValue = targetValue;
		this.sourceRemoteService = sourceRemoteService;
		this.targetRemoteService = targetRemoteService;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuleName() {
		return ruleName;
	}

	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

	public String getSourceValue() {
		return sourceValue;
	}

	public void setSourceValue(String sourceValue) {
		this.sourceValue = sourceValue;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getTargetValue() {
		return targetValue;
	}

	public void setTargetValue(String targetValue) {
		this.targetValue = targetValue;
	}

	public DynamicRemoteService getSourceRemoteService() {
		return sourceRemoteService;
	}

	public void setSourceRemoteService(DynamicRemoteService sourceRemoteService) {
		this.sourceRemoteService = sourceRemoteService;
	}

	public DynamicRemoteService getTargetRemoteService() {
		return targetRemoteService;
	}

	public void setTargetRemoteService(DynamicRemoteService targetRemoteService) {
		this.targetRemoteService = targetRemoteService;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DynamicCompRule))
			return false;

		DynamicCompRule castOther = (DynamicCompRule) other;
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