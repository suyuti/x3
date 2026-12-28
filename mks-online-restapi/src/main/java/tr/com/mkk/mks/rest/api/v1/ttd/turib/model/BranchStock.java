package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class BranchStock {

	@JsonProperty("custodyType")
	private String custodyType = null;

	@JsonProperty("stock")
	private String stock = null;

	/**
	 * Get custodyType
	 * 
	 * @return custodyType
	 **/
	@JsonProperty("custodyType")
	@Schema(description = "")
	public String getCustodyType() {
		return custodyType;
	}

	/**
	 * Get stock
	 * 
	 * @return stock
	 **/
	@JsonProperty("stock")
	@Schema(description = "")
	public String getStock() {
		return stock;
	}

	public void setCustodyType(String custodyType) {
		this.custodyType = custodyType;
	}

	public void setStock(String stock) {
		this.stock = stock;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		BranchStock branchStock = (BranchStock) o;
		return Objects.equals(this.custodyType, branchStock.custodyType)
				&& Objects.equals(this.stock, branchStock.stock);

	}

	@Override
	public int hashCode() {
		return Objects.hash(custodyType, stock);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BranchStock {\n");
		sb.append("    custodyType: ").append(toIndentedString(custodyType)).append("\n");
		sb.append("    stock: ").append(toIndentedString(stock)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
