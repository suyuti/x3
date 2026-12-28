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
@Table(name = "CP_STEP_DEFINITIONS")
@Where(clause = "RECORD_STATUS='A'")
public class CpStepDefinition implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "STEP_DESCRIPTION")
	private String stepDescription;

	@Column(name = "LIST_MSG_TYPE")
	private String listMsgType;

	@Column(name = "LIST_MSG_FUNCTION")
	private String listMsgFunction;

	@Column(name = "TERMINATION_PERIOD")
	private Integer terminationPeriod;

	@Column(name = "IS_FINAL_STEP")
	private Boolean isFinalStep;

	@Column(name = "AUTH_MEMBER_PARAM_KEY")
	private String authMemberParamKey;

	@Column(name = "LIST_SERVICE_NAME")
	private String listServiceName;

	@Column(name = "IS_DATA_UPDATABLE")
	private Boolean isDataUpdatable;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PAGE_CONFIG_OID")
	private DynamicPageConfig pageConfig;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STATE_DEF_OID")
	private CpStateDefinition stateDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROCESS_DEF_OID")
	private CpProcessDefinition processDefinition;

	public CpStepDefinition() {
	}

	public CpStepDefinition(String objid) {
		this.objid = objid;
	}

	public CpStepDefinition(DynamicPageConfig pageConfig, CpStateDefinition stateDefinition, CpProcessDefinition processDefinition, String stepDescription, String listMsgType, String listMsgFunction,
	        Integer terminationPeriod, Boolean isFinalStep, String authMemberParamKey, String listServiceName) {
		super();
		this.pageConfig = pageConfig;
		this.stateDefinition = stateDefinition;
		this.processDefinition = processDefinition;
		this.stepDescription = stepDescription;
		this.listMsgType = listMsgType;
		this.listMsgFunction = listMsgFunction;
		this.terminationPeriod = terminationPeriod;
		this.isFinalStep = isFinalStep;
		this.authMemberParamKey = authMemberParamKey;
		this.listServiceName = listServiceName;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public DynamicPageConfig getPageConfig() {
		return pageConfig;
	}

	public void setPageConfig(DynamicPageConfig pageConfig) {
		this.pageConfig = pageConfig;
	}

	public CpStateDefinition getStateDefinition() {
		return stateDefinition;
	}

	public void setStateDefinition(CpStateDefinition stateDefinition) {
		this.stateDefinition = stateDefinition;
	}

	public CpProcessDefinition getProcessDefinition() {
		return processDefinition;
	}

	public void setProcessDefinition(CpProcessDefinition processDefinition) {
		this.processDefinition = processDefinition;
	}

	public String getStepDescription() {
		return stepDescription;
	}

	public void setStepDescription(String stepDescription) {
		this.stepDescription = stepDescription;
	}

	public String getListMsgType() {
		return listMsgType;
	}

	public void setListMsgType(String listMsgType) {
		this.listMsgType = listMsgType;
	}

	public String getListMsgFunction() {
		return listMsgFunction;
	}

	public void setListMsgFunction(String listMsgFunction) {
		this.listMsgFunction = listMsgFunction;
	}

	public String getAuthMemberParamKey() {
		return authMemberParamKey;
	}

	public void setAuthMemberParamKey(String authMemberParamKey) {
		this.authMemberParamKey = authMemberParamKey;
	}

	public Integer getTerminationPeriod() {
		return terminationPeriod == null ? Integer.valueOf(0) : terminationPeriod;
	}

	public void setTerminationPeriod(Integer terminationPeriod) {
		this.terminationPeriod = terminationPeriod;
	}

	public Boolean getIsFinalStep() {
		return isFinalStep == null ? Boolean.FALSE : isFinalStep;
	}

	public void setIsFinalStep(Boolean isFinalStep) {
		this.isFinalStep = isFinalStep;
	}

	public String getListServiceName() {
		return listServiceName;
	}

	public void setListServiceName(String listServiceName) {
		this.listServiceName = listServiceName;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Boolean getIsDataUpdatable() {
		return isDataUpdatable == null ? Boolean.FALSE : isDataUpdatable;
	}

	public void setIsDataUpdatable(Boolean isDataUpdatable) {
		this.isDataUpdatable = isDataUpdatable;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CpStepDefinition))
			return false;

		CpStepDefinition castOther = (CpStepDefinition) other;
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