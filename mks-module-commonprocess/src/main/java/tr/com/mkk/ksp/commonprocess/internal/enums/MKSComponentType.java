package tr.com.mkk.ksp.commonprocess.internal.enums;

public enum MKSComponentType {
	Label("tr.com.mkk.aurora.ebml.bean.swing.JCSLabel", "LABEL_ADAPTER"),
	TextBox("tr.com.mkk.aurora.ebml.bean.swing.JCSTextField", "TEXT_ADAPTER"),
	ComboBox("tr.com.mkk.aurora.ebml.bean.swing.JCSComboBox", "COMBO_ADAPTER"),
	CheckBox("tr.com.mkk.aurora.ebml.bean.swing.JCSCheckBox", "CHECKBOX_ADAPTER"),
	DateBox("tr.com.mkk.aurora.ebml.bean.swing.JCSDateField", "DATE_ADAPTER"),
	CurrencyBox("tr.com.mkk.aurora.ebml.bean.swing.JCSCurrencyField", "CURRENCY_ADAPTER"),
	DynamicTable("tr.com.mkk.aurora.ebml.bean.swing.JCSDynamicTable", ""),
	TextPane("tr.com.mkk.aurora.ebml.bean.swing.JCSTextPane", ""),
	HandleButton("tr.com.mkk.aurora.ebml.bean.swing.JCSHandleButtonField", "POPUP_ADAPTER");

	private String className = null;
	private String adaptorName = null;

	private MKSComponentType(String className, String adaptorName) {
		this.className = className;
		this.adaptorName = adaptorName;
	}

	public String getClassName() {
		return className;
	}

	public String getAdaptorName() {
		return adaptorName;
	}
}