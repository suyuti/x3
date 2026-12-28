package tr.com.mkk.ksp.common.model;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.GsonBuilder;

import io.swagger.v3.oas.annotations.media.Schema;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-05-09T09:40:48.082657240Z[GMT]")
public class ComboBoxInfo implements Serializable {

	private static final long serialVersionUID = -3028506356234834321L;

	@JsonProperty("comboBoxItems")
	@Schema(description = "Combo Box Item List")
	@Valid
	private List<ComboBoxItem> comboBoxItems;

	public ComboBoxInfo() {
	}

	public List<ComboBoxItem> getComboBoxItems() {
		return comboBoxItems;
	}

	public void setComboBoxItems(List<ComboBoxItem> comboBoxItems) {
		this.comboBoxItems = comboBoxItems;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		ComboBoxInfo temp = (ComboBoxInfo) o;
		return Objects.equals(this.comboBoxItems, temp.comboBoxItems);
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.comboBoxItems);
	}

	@Override
	public String toString() {
		return String.format("class %s:%n%s", this.getClass().getSimpleName(), new GsonBuilder().setPrettyPrinting().create().toJson(this));
	}

}