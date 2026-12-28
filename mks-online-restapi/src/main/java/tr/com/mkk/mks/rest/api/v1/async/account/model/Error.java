package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Error
 */
public class Error {
	
	@JsonProperty("mernisState")
	private String mernisState = null;

	@JsonProperty("taxNoState")
	private String taxNoState = null;

	@JsonProperty("reason")
	private String reason = null;

	public Error mernisState(String mernisState) {
		this.mernisState = mernisState;
		return this;
	}

	public Error taxNoState(String taxNoState) {
		this.taxNoState = taxNoState;
		return this;
	}

	public Error reason(String reason) {
		this.reason = reason;
		return this;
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
		Error error = (Error) o;
		return Objects.equals(this.mernisState, error.mernisState)
				&& Objects.equals(this.taxNoState, error.taxNoState)
				&& Objects.equals(this.reason, error.reason);
	}

	@Override
	public int hashCode() {
		return Objects.hash(mernisState, taxNoState, reason);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Error {\n");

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
