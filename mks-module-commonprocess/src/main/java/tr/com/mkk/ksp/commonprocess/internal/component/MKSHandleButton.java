package tr.com.mkk.ksp.commonprocess.internal.component;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSTextBoxContentType;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSTextBoxLetterCase;

public class MKSHandleButton extends MKSComponent {
	private int limit;
	private MKSTextBoxLetterCase letterCase;
	private MKSTextBoxContentType contentType;
	private boolean useTrimmed;
	private String popupName;
	private String popupInput;
	private String popupOutput;

	public MKSHandleButton(DynamicComponent panelComponent) {
		super(MKSComponentType.HandleButton,
				panelComponent.getParameterName(), 
				panelComponent.getComponentBounds(), 
				panelComponent.getTextFont(), 
				panelComponent.getDefaultValue(), 
				panelComponent.getIsVisible(), 
				panelComponent.getReadOnly(),
				getActions(panelComponent));
		
		this.limit      = panelComponent.getTextLimit();
		this.letterCase = MKSTextBoxLetterCase.getLetterCaseFromDBValue(panelComponent.getTextLetterCase());
		this.useTrimmed = panelComponent.getTextUseTrimmed();
		this.popupName  = panelComponent.getPopupName();
		
		String tempPopupInput = panelComponent.getPopupInput();
		if (StringUtils.isNotBlank(tempPopupInput))
			this.popupInput = tempPopupInput.replace("&", "~");

		String tempPopupOutput = panelComponent.getPopupOutput();
		if (StringUtils.isNotBlank(tempPopupOutput))
			this.popupOutput = tempPopupOutput.replace("&", "~");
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

	public int getLimit() {
		return limit;
	}

	public void setLimit(int limit) {
		this.limit = limit;
	}

	public MKSTextBoxLetterCase getLetterCase() {
		return letterCase;
	}

	public void setLetterCase(MKSTextBoxLetterCase letterCase) {
		this.letterCase = letterCase;
	}

	public boolean isUseTrimmed() {
		return useTrimmed;
	}

	public void setUseTrimmed(boolean useTrimmed) {
		this.useTrimmed = useTrimmed;
	}

	public MKSTextBoxContentType getContentType() {
		return contentType;
	}

	public void setContentType(MKSTextBoxContentType contentType) {
		this.contentType = contentType;
	}

	public String getPopupName() {
		return popupName;
	}

	public void setPopupName(String popupName) {
		this.popupName = popupName;
	}

	public String getPopupInput() {
		return popupInput;
	}

	public void setPopupInput(String popupInput) {
		this.popupInput = popupInput;
	}

	public String getPopupOutput() {
		return popupOutput;
	}

	public void setPopupOutput(String popupOutput) {
		this.popupOutput = popupOutput;
	}
}