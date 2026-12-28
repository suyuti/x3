package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.aurora.utility.mks.enums.DynamicComponentActionType;
import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;

public class MKSComponentAction {
	private String remoteServiceName;
	private String remoteServiceInputParamName;
	private String remoteServiceOutputParamName;
	private String targetComponentName;

	private String beanMethod;
	private String beanMethodValue;
	private boolean workingOnLoad;

	private DynamicComponentActionType actionType;
	private MKSComponentRule copmRule;

	public MKSComponentAction(DynamicCompAction componentAction, String targetComponentName) {
		this(
				DynamicComponentActionType.valueOf(componentAction.getActionType()),
				componentAction.getRemoteService() != null ? componentAction.getRemoteService().getServiceName() : "",
				componentAction.getRemoteService() != null ? componentAction.getRemoteService().getServiceInputParameterName() : "",
				componentAction.getRemoteService() != null ? componentAction.getRemoteService().getServiceOutputParameterName() : "",
				targetComponentName, componentAction.getBeanMethod(), componentAction.getBeanMethodValue(), componentAction.getIsWorkingOnLoad(),
				componentAction.getCompRule() != null ? new MKSComponentRule(componentAction.getCompRule()) : null);
	}

	public MKSComponentAction(DynamicComponentActionType actionType, String remoteServiceName, String remoteServiceInputParamName, String remoteServiceOutputParamName, String targetComponentName,
			String beanMethod,
			String beanMethodValue, boolean workingOnLoad, MKSComponentRule copmRule) {
		this.actionType = actionType;
		this.remoteServiceName = remoteServiceName;
		this.remoteServiceInputParamName = remoteServiceInputParamName;
		this.remoteServiceOutputParamName = remoteServiceOutputParamName;
		this.targetComponentName = targetComponentName;
		this.beanMethod = beanMethod;
		this.beanMethodValue = beanMethodValue;
		this.workingOnLoad = workingOnLoad;
		this.copmRule = copmRule;
	}

	public String getRemoteServiceName() {
		return remoteServiceName;
	}

	public void setRemoteServiceName(String remoteServiceName) {
		this.remoteServiceName = remoteServiceName;
	}

	public String getRemoteServiceInputParamName() {
		return remoteServiceInputParamName;
	}

	public void setRemoteServiceInputParamName(String remoteServiceInputParamName) {
		this.remoteServiceInputParamName = remoteServiceInputParamName;
	}

	public String getRemoteServiceOutputParamName() {
		return remoteServiceOutputParamName;
	}

	public void setRemoteServiceOutputParamName(String remoteServiceOutputParamName) {
		this.remoteServiceOutputParamName = remoteServiceOutputParamName;
	}

	public String getTargetComponentName() {
		return targetComponentName;
	}

	public void setTargetComponentName(String targetComponentName) {
		this.targetComponentName = targetComponentName;
	}

	public DynamicComponentActionType getActionType() {
		return actionType;
	}

	public void setActionType(DynamicComponentActionType actionType) {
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

	public boolean isWorkingOnLoad() {
		return workingOnLoad;
	}

	public void setWorkingOnLoad(boolean workingOnLoad) {
		this.workingOnLoad = workingOnLoad;
	}

	public MKSComponentRule getCopmRule() {
		return copmRule;
	}

	public void setCopmRule(MKSComponentRule copmRule) {
		this.copmRule = copmRule;
	}

}
