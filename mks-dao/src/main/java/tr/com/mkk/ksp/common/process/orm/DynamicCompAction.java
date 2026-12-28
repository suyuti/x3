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
@Table(name = "AURORA_DYNAMIC_COMP_ACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class DynamicCompAction implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ACTION_TYPE")
	private String actionType;

	@Column(name = "BEAN_METHOD")
	private String beanMethod;

	@Column(name = "BEAN_METHOD_VALUE")
	private String beanMethodValue;

	@Column(name = "IS_WORKING_ON_LOAD")
	private Boolean isWorkingOnLoad;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMP_RULE_OID")
	private DynamicCompRule compRule;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REMOTE_SERVICE_OID")
	private DynamicRemoteService remoteService;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMPONENT_OBJID")
	private DynamicComponent sourceComponent;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TARGET_COMPONENT_ID")
	private DynamicComponent targetComponent;

	public String getObjid() {
		return objid;
	}

	public DynamicCompAction() {
		super();
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public DynamicComponent getSourceComponent() {
		return sourceComponent;
	}

	public void setSourceComponent(DynamicComponent sourceComponent) {
		this.sourceComponent = sourceComponent;
	}

	public String getActionType() {
		return actionType;
	}

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public String getBeanMethod() {
		return beanMethod;
	}

	public void setBeanMethod(String beanMethod) {
		this.beanMethod = beanMethod;
	}

	public String getBeanMethodValue() {
		return beanMethodValue;
	}

	public void setBeanMethodValue(String beanMethodValue) {
		this.beanMethodValue = beanMethodValue;
	}

	public Boolean getIsWorkingOnLoad() {
		return isWorkingOnLoad == null ? Boolean.FALSE : isWorkingOnLoad;
	}

	public void setIsWorkingOnLoad(Boolean isWorkingOnLoad) {
		this.isWorkingOnLoad = isWorkingOnLoad;
	}

	public DynamicCompRule getCompRule() {
		return compRule;
	}

	public void setCompRule(DynamicCompRule compRule) {
		this.compRule = compRule;
	}

	public DynamicRemoteService getRemoteService() {
		return remoteService;
	}

	public void setRemoteService(DynamicRemoteService remoteService) {
		this.remoteService = remoteService;
	}

	public DynamicComponent getTargetComponent() {
		return targetComponent;
	}

	public void setTargetComponent(DynamicComponent targetComponent) {
		this.targetComponent = targetComponent;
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
		if (!(other instanceof DynamicCompAction))
			return false;

		DynamicCompAction castOther = (DynamicCompAction) other;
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