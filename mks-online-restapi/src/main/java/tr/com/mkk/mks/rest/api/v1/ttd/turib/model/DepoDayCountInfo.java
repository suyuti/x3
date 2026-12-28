package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class DepoDayCountInfo {

	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("depoDayCount")
	private String depoDayCount = null;

	/**
	 * 
	 * @param amount
	 * @return
	 */
	public DepoDayCountInfo amount(String amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * 
	 * @param depoDayCount
	 * @return
	 */
	public DepoDayCountInfo depoDayCount(String depoDayCount) {
		this.depoDayCount = depoDayCount;
		return this;
	}

	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(description = "")
	public String getAmount() {
		return amount;
	}

	/**
	 * Get depoDayCount
	 * 
	 * @return depoDayCount
	 **/
	@JsonProperty("depoDayCount")
	@Schema(description = "")
	public String getDepoDayCount() {
		return depoDayCount;
	}

	/**
	 * 
	 * @param amount
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}

	/**
	 * 
	 * @param depoDayCount
	 */
	public void setDepoDayCount(String depoDayCount) {
		this.depoDayCount = depoDayCount;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		DepoDayCountInfo depoDayCountInfo = (DepoDayCountInfo) o;
		return Objects.equals(this.amount, depoDayCountInfo.amount)
				&& Objects.equals(this.depoDayCount, depoDayCountInfo.depoDayCount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(amount, depoDayCount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class DepoDayCountInfo {\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    depoDayCount: ").append(toIndentedString(depoDayCount)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}
}
