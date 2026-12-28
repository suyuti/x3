package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSTextBoxContentType;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSTextBoxLetterCase;

public class MKSTextPane extends MKSComponent {
	private int limit;
	private MKSTextBoxLetterCase letterCase;
	private MKSTextBoxContentType contentType;
	private boolean useTrimmed;

	public MKSTextPane(DynamicComponent panelComponent) {
		this(panelComponent.getParameterName(), panelComponent.getComponentBounds(), panelComponent.getTextFont(), panelComponent.getTextLimit(),
				MKSTextBoxLetterCase.getLetterCaseFromDBValue(panelComponent.getTextLetterCase()), panelComponent.getTextUseTrimmed(), panelComponent.getDefaultValue(), panelComponent.getIsVisible(),
				panelComponent.getReadOnly(),
				MKSTextBoxContentType.getContentTypeFromDBValue(panelComponent.getContentType()));
	}

	public MKSTextPane(String id, String bounds, String font, int limit, MKSTextBoxLetterCase letterCase, boolean useTrimmed, String defaultValue, boolean isVisible, boolean readOnly,
			MKSTextBoxContentType contentType) {
		super(MKSComponentType.TextPane, id, bounds, font, defaultValue, isVisible, readOnly);
		this.limit = limit;
		this.letterCase = letterCase;
		this.useTrimmed = useTrimmed;
		this.contentType = contentType;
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

}