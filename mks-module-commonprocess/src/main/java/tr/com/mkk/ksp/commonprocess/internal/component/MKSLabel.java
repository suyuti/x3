package tr.com.mkk.ksp.commonprocess.internal.component;

import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSLabel extends MKSComponent {
	private String text;
	private String font;

	public MKSLabel(String id, String bounds, String text, String font, String defaultValue) {
		super(MKSComponentType.Label, id, bounds, font, defaultValue, true, false);
		this.text = text;
		this.font = font;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getFont() {
		return font;
	}

	public void setFont(String font) {
		this.font = font;
	}
}