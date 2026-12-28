package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.process.orm.DynamicCompRule;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicRemoteService;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKSComponentRule {

	private String targetValue;
	private String targetRemoteServiceName;
	private String targetRemoteServiceInputParamName;
	private String targetRemoteServiceOutputParamName;
	private String sourceValue;
	private String sourceRemoteServiceName;
	private String sourceRemoteServiceInputParamName;
	private String sourceRemoteServiceOutputParamName;
	private String operator;

	public MKSComponentRule(DynamicCompRule componentActionRule) {
		this(
				getComponentNameValue(componentActionRule.getTargetValue()),
				getComponentNameValue(componentActionRule.getSourceValue()),
				componentActionRule.getTargetRemoteService(),
				componentActionRule.getSourceRemoteService(),
				componentActionRule.getOperator());
	}

	public MKSComponentRule(String targetValue, String sourceValue, DynamicRemoteService targetRemoteService, DynamicRemoteService sourceRemoteService, String operator) {
		super();
		this.targetValue = targetValue;
		this.sourceValue = sourceValue;
		this.operator = operator;

		if (targetRemoteService != null) {
			this.targetRemoteServiceName = targetRemoteService.getServiceName();
			this.targetRemoteServiceInputParamName = targetRemoteService.getServiceInputParameterName();
			this.targetRemoteServiceOutputParamName = targetRemoteService.getServiceOutputParameterName();
		}

		if (sourceRemoteService != null) {
			this.sourceRemoteServiceName = sourceRemoteService.getServiceName();
			this.sourceRemoteServiceInputParamName = sourceRemoteService.getServiceInputParameterName();
			this.sourceRemoteServiceOutputParamName = sourceRemoteService.getServiceOutputParameterName();
		}
	}

	public MKSComponentRule(String targetValue, String targetRemoteServiceName, String targetRemoteServiceInputParamName, String targetRemoteServiceOutputParamName,
			String sourceValue, String sourceRemoteServiceName, String sourceRemoteServiceInputParamName, String sourceRemoteServiceOutputParamName, String operator) {
		super();
		this.targetValue = targetValue;
		this.targetRemoteServiceName = targetRemoteServiceName;
		this.targetRemoteServiceInputParamName = targetRemoteServiceInputParamName;
		this.targetRemoteServiceOutputParamName = targetRemoteServiceOutputParamName;
		this.sourceValue = sourceValue;
		this.sourceRemoteServiceName = sourceRemoteServiceName;
		this.sourceRemoteServiceInputParamName = sourceRemoteServiceInputParamName;
		this.sourceRemoteServiceOutputParamName = sourceRemoteServiceOutputParamName;
		this.operator = operator;
	}

	public String getTargetRemoteServiceName() {
		return targetRemoteServiceName;
	}

	public void setTargetRemoteServiceName(String targetRemoteServiceName) {
		this.targetRemoteServiceName = targetRemoteServiceName;
	}

	public String getTargetRemoteServiceInputParamName() {
		return targetRemoteServiceInputParamName;
	}

	public void setTargetRemoteServiceInputParamName(String targetRemoteServiceInputParamName) {
		this.targetRemoteServiceInputParamName = targetRemoteServiceInputParamName;
	}

	public String getTargetRemoteServiceOutputParamName() {
		return targetRemoteServiceOutputParamName;
	}

	public void setTargetRemoteServiceOutputParamName(String targetRemoteServiceOutputParamName) {
		this.targetRemoteServiceOutputParamName = targetRemoteServiceOutputParamName;
	}

	public String getSourceRemoteServiceName() {
		return sourceRemoteServiceName;
	}

	public void setSourceRemoteServiceName(String sourceRemoteServiceName) {
		this.sourceRemoteServiceName = sourceRemoteServiceName;
	}

	public String getSourceRemoteServiceInputParamName() {
		return sourceRemoteServiceInputParamName;
	}

	public void setSourceRemoteServiceInputParamName(String sourceRemoteServiceInputParamName) {
		this.sourceRemoteServiceInputParamName = sourceRemoteServiceInputParamName;
	}

	public String getSourceRemoteServiceOutputParamName() {
		return sourceRemoteServiceOutputParamName;
	}

	public void setSourceRemoteServiceOutputParamName(String sourceRemoteServiceOutputParamName) {
		this.sourceRemoteServiceOutputParamName = sourceRemoteServiceOutputParamName;
	}

	public String getTargetValue() {
		return targetValue;
	}

	public void setTargetValue(String targetValue) {
		this.targetValue = targetValue;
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

	private static String getComponentNameValue(String value) {
		try {
			if (value.startsWith("COMP") && (value.indexOf(":") > 0)) {
				String compObjid = value.substring(value.indexOf(":") + 1);
				DynamicComponent component = (DynamicComponent) HibernateUtil.getSession().get(DynamicComponent.class, compObjid);
				if (component != null)
					return "COMP:" + component.getParameterName();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}

		return value;
	}
}
