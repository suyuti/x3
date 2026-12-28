package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSDateBox extends MKSComponent {

	public MKSDateBox(DynamicComponent panelComponent) {
		this(panelComponent.getParameterName(), panelComponent.getComponentBounds(), panelComponent.getTextFont(), panelComponent.getDefaultValue(), panelComponent.getIsVisible(),
				panelComponent.getReadOnly());
	}

	public MKSDateBox(String id, String bounds, String font, String defaultValue, boolean isVisible, boolean readOnly) {
		super(MKSComponentType.DateBox, id, bounds, font, defaultValue, isVisible, readOnly);
	}
}