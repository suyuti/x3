package tr.com.mkk.ksp.commonprocess.internal.component;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSComboBox extends MKSComponent {

	private String referenceDataName;
	private String background;
	private List<MKSComboBoxData> data;

	public MKSComboBox(DynamicComponent panelComponent) {
		this(
				panelComponent.getParameterName(),
				panelComponent.getComponentBounds(),
				panelComponent.getTextFont(),
				panelComponent.getComboBoxData(),
				panelComponent.getReferenceDataName(),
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

	public MKSComboBox(String id, String bounds, String font, String comboDataStr, String referenceDataName, String defaultValue, boolean isVisible, boolean readOnly,
			List<MKSComponentAction> actionList) {
		super(MKSComponentType.ComboBox, id, bounds, font, defaultValue, isVisible, readOnly, actionList);
		this.background = "255,255,255";
		this.referenceDataName = referenceDataName;
		setData(comboDataStr);
	}

	public String getReferenceDataName() {
		return referenceDataName;
	}

	public void setReferenceDataName(String referenceDataName) {
		this.referenceDataName = referenceDataName;
	}

	public List<MKSComboBoxData> getData() {
		return data;
	}

	public void setData(List<MKSComboBoxData> data) {
		this.data = data;
	}

	public void setData(String comboDataStr) {
		if (StringUtils.isNotEmpty(comboDataStr)) {
			data = new ArrayList<>();
			String[] rows = comboDataStr.split(KSPConstants.COMBO_BOX_DATA_ROW_SEPARATOR);
			String[] columns;
			for (String row : rows) {
				columns = row.split(KSPConstants.COMBO_BOX_DATA_COL_SEPARATOR);
				if (columns.length == 2)
					data.add(new MKSComboBoxData(columns[0], columns[1]));
			}
		}
	}

	public String getBackground() {
		return background;
	}

	public void setBackground(String background) {
		this.background = background;
	}

}