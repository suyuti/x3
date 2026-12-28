package tr.com.mkk.ksp.common.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ComboBoxItem {

	@JsonProperty("key")
	private String key;

	@JsonProperty("value")
	private String value;
	
	public ComboBoxItem() {
		super();
	}

	public ComboBoxItem(String key, String value) {
		super();
		this.key = key;
		this.value = value;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

}