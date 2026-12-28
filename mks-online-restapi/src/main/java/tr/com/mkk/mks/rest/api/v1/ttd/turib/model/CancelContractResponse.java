package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

public class CancelContractResponse {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("responseCode")
	private String responseCode = null;

	@JsonProperty("responseDesc")
	private String responseDesc = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public CancelContractResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * 
	 * @param responseCode
	 * @return
	 */
	public CancelContractResponse responseCode(String responseCode) {
		this.responseCode = responseCode;
		return this;
	}
	
	/**
	 * 
	 * @param responseDesc
	 * @return
	 */
	public CancelContractResponse responseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Response Header")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	/**
	 * Get responseCode
	 * 
	 * @return responseCode
	 **/
	@JsonProperty("responseCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getResponseCode() {
		return responseCode;
	}
	
	/**
	 * Get responseDesc
	 * 
	 * @return responseDesc
	 **/
	@JsonProperty("responseDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getResponseDesc() {
		return responseDesc;
	}

	/**
	 * 
	 * @param responseHeader
	 */
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	
	public void setResponseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		CancelContractResponse cancelContractResponse = (CancelContractResponse) o;
		return Objects.equals(this.responseHeader, cancelContractResponse.responseHeader)
				&& Objects.equals(this.responseCode, cancelContractResponse.responseCode) 
				&& Objects.equals(this.responseDesc, cancelContractResponse.responseDesc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, responseCode, responseDesc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class CancelContractResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
		sb.append("    responseDesc: ").append(toIndentedString(responseDesc)).append("\n");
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
