package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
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
@Table(name = "CP_STEP_ACTION_DEFINITIONS")
@Where(clause = "RECORD_STATUS='A'")
public class CpStepActionDefinition implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ACTION_NAME")
	private String actionName;

	@Column(name = "PROCESS_SERVICE_NAME")
	private String processServiceName;

	@Column(name = "ACTION_MSG_TYPE")
	private String actionMsgType;

	@Column(name = "ACTION_MSG_FUNCTION")
	private String actionMsgFunction;

	@Column(name = "IS_ASYNC")
	private Boolean isAsync;

	@Column(name = "IS_NEW_TX")
	private Boolean isNewTx;

	@Column(name = "IS_NOTIF_ENABLE")
	private Boolean isNotifEnable;

	@Column(name = "IS_BREAK_ON_ERROR")
	private Boolean isBreakOnError;

	@Column(name = "VALIDATION_SERVICE_NAME")
	private String validationServiceName;

	@Column(name = "AUTH_MEMBER_PARAM_KEY")
	private String authMemberParamKey;

	@Column(name = "STEP_ACTION_DEF_OID_FOR_MSG")
	private String stepActionDefOidForMsg;

	@Column(name = "QUEUE_NAME")
	private String queueName;

	@Column(name = "IS_AUTO_APPROVAL")
	private Boolean isAutoApproval;

	@Column(name = "MAPPING_TYPE")
	private String mappingType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "NOTIF_SERVICE_NAME")
	private String notifServiceName;

	@Column(name = "NOTIF_MSG_FUNCTION")
	private String notifMsgFunction;

	@Column(name = "CACHED_ENTITY")
	private String cachedEntity;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_DEF_OID")
	private CpStepDefinition stepDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEXT_STEP_DEF_OID")
	private CpStepDefinition nextStepDefinition;

	@OneToMany(mappedBy = "stepActionDefinition", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<CpServiceParamMapping> serviceParamMappingList;

	public CpStepActionDefinition() {
	}

	public CpStepActionDefinition(String objid) {
		this.objid = objid;
	}

	public CpStepActionDefinition(CpStepDefinition stepDefinition, CpStepDefinition nextStepDefinition, String actionName, String processServiceName, String actionMsgType, String actionMsgFunction,
	        Boolean isAsync, Boolean isNewTx, Boolean isNotifEnable, Boolean isBreakOnError, Boolean isAutoApproval, String validationServiceName, String authMemberParamKey,
	        String stepDefOidForMsgIdOid, String queueName, String mappingType, Set<CpServiceParamMapping> serviceParamMappingList, String notifServiceName, String notifMsgFunction) {
		super();
		this.stepDefinition = stepDefinition;
		this.nextStepDefinition = nextStepDefinition;
		this.actionName = actionName;
		this.processServiceName = processServiceName;
		this.actionMsgType = actionMsgType;
		this.actionMsgFunction = actionMsgFunction;
		this.isAsync = isAsync;
		this.isNewTx = isNewTx;
		this.isNotifEnable = isNotifEnable;
		this.isBreakOnError = isBreakOnError;
		this.isAutoApproval = isAutoApproval;
		this.validationServiceName = validationServiceName;
		this.authMemberParamKey = authMemberParamKey;
		this.stepActionDefOidForMsg = stepDefOidForMsgIdOid;
		this.queueName = queueName;
		this.mappingType = mappingType;
		this.serviceParamMappingList = serviceParamMappingList;
		this.notifServiceName = notifServiceName;
		this.notifMsgFunction = notifMsgFunction;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpStepDefinition getStepDefinition() {
		return stepDefinition;
	}

	public void setStepDefinition(CpStepDefinition stepDefinition) {
		this.stepDefinition = stepDefinition;
	}

	public CpStepDefinition getNextStepDefinition() {
		return nextStepDefinition;
	}

	public void setNextStepDefinition(CpStepDefinition nextStepDefinition) {
		this.nextStepDefinition = nextStepDefinition;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

	public String getProcessServiceName() {
		return processServiceName;
	}

	public void setProcessServiceName(String processServiceName) {
		this.processServiceName = processServiceName;
	}

	public String getNotifServiceName() {
		return notifServiceName;
	}

	public void setNotifServiceName(String notifServiceName) {
		this.notifServiceName = notifServiceName;
	}

	public String getActionMsgType() {
		return actionMsgType;
	}

	public void setActionMsgType(String actionMsgType) {
		this.actionMsgType = actionMsgType;
	}

	public String getActionMsgFunction() {
		return actionMsgFunction;
	}

	public void setActionMsgFunction(String actionMsgFunction) {
		this.actionMsgFunction = actionMsgFunction;
	}

	public String getNotifMsgFunction() {
		return notifMsgFunction;
	}

	public void setNotifMsgFunction(String notifMsgFunction) {
		this.notifMsgFunction = notifMsgFunction;
	}

	public Boolean getIsAsync() {
		return isAsync == null ? Boolean.FALSE : isAsync;
	}

	public void setIsAsync(Boolean isAsync) {
		this.isAsync = isAsync;
	}

	public Boolean getIsNewTx() {
		return isNewTx == null ? Boolean.FALSE : isNewTx;
	}

	public void setIsNewTx(Boolean isNewTx) {
		this.isNewTx = isNewTx;
	}

	public Boolean getIsNotifEnable() {
		return isNotifEnable == null ? Boolean.FALSE : isNotifEnable;
	}

	public void setIsNotifEnable(Boolean isNotifEnable) {
		this.isNotifEnable = isNotifEnable;
	}

	public Boolean getIsBreakOnError() {
		return isBreakOnError == null ? Boolean.FALSE : isBreakOnError;
	}

	public void setIsBreakOnError(Boolean isBreakOnError) {
		this.isBreakOnError = isBreakOnError;
	}

	public Boolean getIsAutoApproval() {
		return isAutoApproval == null ? Boolean.FALSE : isAutoApproval;
	}

	public void setIsAutoApproval(Boolean isAutoApproval) {
		this.isAutoApproval = isAutoApproval;
	}

	public String getValidationServiceName() {
		return validationServiceName;
	}

	public void setValidationServiceName(String validationServiceName) {
		this.validationServiceName = validationServiceName;
	}

	public String getAuthMemberParamKey() {
		return authMemberParamKey;
	}

	public void setAuthMemberParamKey(String authMemberParamKey) {
		this.authMemberParamKey = authMemberParamKey;
	}

	public String getStepActionDefOidForMsg() {
		return stepActionDefOidForMsg;
	}

	public void setStepActionDefOidForMsg(String stepActionDefOidForMsg) {
		this.stepActionDefOidForMsg = stepActionDefOidForMsg;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMappingType() {
		return mappingType;
	}

	public void setMappingType(String mappingType) {
		this.mappingType = mappingType;
	}

	public Set<CpServiceParamMapping> getServiceParamMappingList() {
		return serviceParamMappingList;
	}

	public void setServiceParamMappingList(Set<CpServiceParamMapping> serviceParamMappingList) {
		this.serviceParamMappingList = serviceParamMappingList;
	}

	public String getCachedEntity() {
		return cachedEntity;
	}

	public void setCachedEntity(String cachedEntityName) {
		this.cachedEntity = cachedEntityName;
	}

	public boolean isRefreshCacheMandatory() {
		return StringUtils.isNotBlank(getCachedEntity());
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CpStepActionDefinition))
			return false;

		CpStepActionDefinition castOther = (CpStepActionDefinition) other;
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