package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class Investor {
	
	@JsonProperty("identityNumber")
	private String identityNumber = null;
	
	@JsonProperty("invName")
	private String invName = null;

	/**
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(description = "")
	public String getIdentityNumber() {
		return identityNumber;
	}

	/**
	 * Get invName
	 * 
	 * @return invName
	 **/
	@JsonProperty("invName")
	@Schema(description = "")
	public String getInvName() {
		return invName;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public void setInvName(String invName) {
		this.invName = invName;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Investor investor = (Investor) o;
		return Objects.equals(this.identityNumber, investor.identityNumber)
				&& Objects.equals(this.invName, investor.invName);
	}

	@Override
	public int hashCode() {
		return Objects.hash(identityNumber, invName);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Investor {\n");

		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    invName: ").append(toIndentedString(invName)).append("\n");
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
