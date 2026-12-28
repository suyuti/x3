package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class AccBalance {

	@JsonProperty("accBalanceDetails")
	private List<AccBalanceDetail> accBalanceDetails = null;
	
	@JsonProperty("subAccNo")
	private String subAccNo = null;

	public AccBalance accBalanceDetails(List<AccBalanceDetail> accBalanceDetails) {
		this.accBalanceDetails = accBalanceDetails;
		return this;
	}
	
	public AccBalance subAccNo(String subAccNo) {
		this.subAccNo = subAccNo;
		return this;
	}

	/**
	 * Get accBalanceDetails
	 * 
	 * @return accBalanceDetails
	 **/
	@JsonProperty("accBalanceDetails")
	@Schema(description = "")
	public List<AccBalanceDetail> getAccBalanceDetails() {
		return accBalanceDetails;
	}
	
	/**
	 * Get subAccNo
	 * 
	 * @return subAccNo
	 **/
	@JsonProperty("subAccNo")
	@Schema(description = "")
	public String getSubAccNo() {
		return subAccNo;
	}

	public void setAccBalanceDetails(List<AccBalanceDetail> accBalanceDetails) {
		this.accBalanceDetails = accBalanceDetails;
	}
	
	public void setSubAccNo(String subAccNo) {
		this.subAccNo = subAccNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccBalance accBalance = (AccBalance) o;
		return Objects.equals(this.accBalanceDetails, accBalance.accBalanceDetails)
				&& Objects.equals(this.subAccNo, accBalance.subAccNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(accBalanceDetails, subAccNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccBalance {\n");

		sb.append("    accBalanceDetails: ").append(toIndentedString(accBalanceDetails)).append("\n");
		sb.append("    subAccNo: ").append(toIndentedString(subAccNo)).append("\n");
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
