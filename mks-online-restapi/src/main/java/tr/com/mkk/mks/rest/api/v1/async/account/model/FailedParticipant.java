package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * FailedParticipant
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-11T11:22:14.516148951Z[GMT]")
public class FailedParticipant {

	@JsonProperty("customerId")
	private String customerId = null;
	
	@JsonProperty("mernisState")
	private String mernisState = null;
	
	@JsonProperty("taxNoState")
	private String taxNoState = null;
	
	@JsonProperty("reason")
	private String reason = null;
	
	public FailedParticipant customerId(String customerId) {
		this.customerId = customerId;
		return this;
	}
	
	public FailedParticipant mernisState(String mernisState) {
		this.mernisState = mernisState;
		return this;
	}
	
	public FailedParticipant taxNoState(String taxNoState) {
		this.taxNoState = taxNoState;
		return this;
	}
	
	public FailedParticipant reason(String reason) {
		this.reason = reason;
		return this;
	}
	
	/**
	 * Get customerId
	 * 
	 * @return customerId
	 **/
	@JsonProperty("customerId")
	@Schema(description = "")
	public String getCustomerId() {
		return customerId;
	}
	
	/**
	 * Get mernisState
	 * 
	 * @return mernisState
	 **/
	@JsonProperty("mernisState")
	@Schema(description = "")
	public String getMernisState() {
		return mernisState;
	}
	
	/**
	 * Get taxNoState
	 * 
	 * @return taxNoState
	 **/
	@JsonProperty("taxNoState")
	@Schema(description = "")
	public String getTaxNoState() {
		return taxNoState;
	}
	
	/**
	 * Get reason
	 * 
	 * @return reason
	 **/
	@JsonProperty("reason")
	@Schema(description = "")
	public String getReason() {
		return reason;
	}
	
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
	public void setMernisState(String mernisState) {
		this.mernisState = mernisState;
	}
	
	public void setTaxNoState(String taxNoState) {
		this.taxNoState = taxNoState;
	}
	
	public void setReason(String reason) {
		this.reason = reason;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		FailedParticipant failedParticipant = (FailedParticipant) o;
		return Objects.equals(this.customerId, failedParticipant.customerId)
				&& Objects.equals(this.mernisState, failedParticipant.mernisState)
				&& Objects.equals(this.taxNoState, failedParticipant.taxNoState)
				&& Objects.equals(this.reason, failedParticipant.reason);
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId, mernisState, taxNoState, reason);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class FailedParticipant {\n");

		sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
		sb.append("    mernisState: ").append(toIndentedString(mernisState)).append("\n");
		sb.append("    taxNoState: ").append(toIndentedString(taxNoState)).append("\n");
		sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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
