package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSCurrencyBox extends MKSComponent {
	private String decimalSeparator;
	private String pattern;

	public MKSCurrencyBox(DynamicComponent panelComponent) {
		this(
				panelComponent.getParameterName(),
				panelComponent.getComponentBounds(),
				panelComponent.getTextFont(),
				panelComponent.getDecimalSeparator(),
				panelComponent.getTextPattern(),
				panelComponent.getDefaultValue(),
				panelComponent.getIsVisible(),
				panelComponent.getReadOnly());
	}

	public MKSCurrencyBox(String id, String bounds, String font, String decimalSeparator, String pattern, String defaultValue, boolean isVisible, boolean readOnly) {
		super(MKSComponentType.CurrencyBox, id, bounds, font, defaultValue, isVisible, readOnly);
		this.decimalSeparator = decimalSeparator;
		this.pattern = pattern;
	}

	public String getDecimalSeparator() {
		return decimalSeparator;
	}

	public void setDecimalSeparator(String decimalSeparator) {
		this.decimalSeparator = decimalSeparator;
	}

	public String getPattern() {
		return pattern;
	}

	public void setPattern(String pattern) {
		this.pattern = pattern;
	}
}