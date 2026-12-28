package tr.com.mkk.ksp.common.base;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

public class MksServiceContent implements Serializable {

	private static final long serialVersionUID = 1L;

	private String serviceName;
	private String queueName;
	private String validatorMethod;
	private boolean isLogging;
	private boolean isRemoteAccess;
	private boolean isSanitize;
	private boolean isCacheable;
	private boolean isOnlineService;
	private boolean isUtilityService;
	private boolean isRestService;
	private String cacheParamKey;
	private String componentName;
	private String moduleName;
	private String className;
	private String methodName;
	private String msgType;
	private String msgFunction;
	private long cacheTTLInMinutes;
	private List<String> restServiceChannelList;

	public MksServiceContent() {

	}

	public void setServiceProperties(String className, String methodName, Component component, MksService mksService) {
		this.className = className;
		this.methodName = methodName;
		this.componentName = component.name().toString();
		this.moduleName = component.name().getModuleName();
		this.serviceName = !Objects.equals(mksService.serviceName(), MksServiceEnum.EMPTY) ? mksService.serviceName().name() : mksService.serviceNameStr() ;
		this.queueName = mksService.queueName();
		this.validatorMethod = mksService.validatorMethod();
		this.isLogging = mksService.isLogging();
		this.isSanitize = mksService.isSanitize();
		this.isCacheable = mksService.isCacheable();
		this.cacheParamKey = mksService.cacheParamKey();
		this.msgType = mksService.msgType();
		this.msgFunction = mksService.msgFunction();

		
		if (mksService.isCacheable())
			this.cacheTTLInMinutes = mksService.cacheTTLInMinutes();
	}

	public String getComponentName() {
		return componentName;
	}

	public void setComponentName(String componentName) {
		this.componentName = componentName;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(MksServiceEnum serviceName) {
		this.serviceName = serviceName.name();
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getValidatorMethod() {
		return validatorMethod;
	}

	public void setValidatorMethod(String validatorMethod) {
		this.validatorMethod = validatorMethod;
	}

	public boolean isLogging() {
		return isLogging;
	}

	public void setLogging(boolean isLogging) {
		this.isLogging = isLogging;
	}

	public boolean isRemoteAccess() {
		return isRemoteAccess;
	}

	public void setRemoteAccess(boolean isRemoteAccess) {
		this.isRemoteAccess = isRemoteAccess;
	}
	
	public boolean isSanitize() {
		return isSanitize;
	}

	public void setSanitize(boolean isSanitize) {
		this.isSanitize = isSanitize;
	}

	public boolean isCacheable() {
		return isCacheable;
	}

	public void setCacheable(boolean isCacheable) {
		this.isCacheable = isCacheable;
	}

	public String getCacheParamKey() {
		return cacheParamKey;
	}

	public void setCacheParamKey(String cacheParamKey) {
		this.cacheParamKey = cacheParamKey;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getMethodName() {
		return methodName;
	}

	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	public long getCacheTTLInMinutes() {
		return cacheTTLInMinutes;
	}

	public void setCacheTTLInMinutes(long cacheTTLInMinutes) {
		this.cacheTTLInMinutes = cacheTTLInMinutes;
	}

	public boolean isOnlineService() {
		return isOnlineService;
	}

	public void setOnlineService(boolean isOnlineService) {
		this.isOnlineService = isOnlineService;
	}

	public boolean isUtilityService() {
		return isUtilityService;
	}

	public void setUtilityService(boolean isUtilityService) {
		this.isUtilityService = isUtilityService;
	}

	public boolean isRestService() {
		return isRestService;
	}

	public void setRestService(boolean isRestService) {
		this.isRestService = isRestService;
	}
	
	public List<String> getRestServiceChannelList() {
		return restServiceChannelList;
	}

	public void setRestServiceChannelList(List<String> restServiceChannelList) {
		this.restServiceChannelList = restServiceChannelList;
	}

	public boolean hasRestServicePrivilege(String channelName) {
		return (isRestService && (restServiceChannelList != null && restServiceChannelList.contains(channelName)));
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	public void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}
}