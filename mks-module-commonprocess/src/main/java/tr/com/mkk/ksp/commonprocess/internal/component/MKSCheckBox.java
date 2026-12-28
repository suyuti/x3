package tr.com.mkk.ksp.commonprocess.internal.component;

import java.util.ArrayList;
import java.util.List;

import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSCheckBox extends MKSComponent {
	private String text;
	private String background;

	public MKSCheckBox(DynamicComponent panelComponent) {
		this(panelComponent.getParameterName(),
				panelComponent.getComponentBounds(),
				panelComponent.getLabelText(),
				panelComponent.getTextFont(),
				panelComponent.getDefaultValue(),
				panelComponent.getIsVisible(),
				panelComponent.getReadOnly(),
				getActions(panelComponent));
	}

	private static List<MKSComponentAction> getActions(DynamicComponent panelComponent) {

		List<MKSComponentAction> actionList = new ArrayList<>();
		if (panelComponent.getActions() != null) {
			String targetComponentName = "";

			for (DynamicCompAction componentAction : panelComponent.getActions()) {
				if (componentAction.getTargetComponent() != null)
					targetComponentName = componentAction.getTargetComponent().getParameterName();

				actionList.add(new MKSComponentAction(componentAction, targetComponentName));
			}
		}
		return actionList;
	}

	public MKSCheckBox(String id, String bounds, String text, String font, String defaultValue, boolean isVisible, boolean readOnly, List<MKSComponentAction> actionList) {
		super(MKSComponentType.CheckBox, id, bounds, font, defaultValue, isVisible, readOnly, actionList);
		this.background = "241,240,227";
		this.text = text;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getBackground() {
		return background;
	}

	public void setBackground(String background) {
		this.background = background;
	}

}