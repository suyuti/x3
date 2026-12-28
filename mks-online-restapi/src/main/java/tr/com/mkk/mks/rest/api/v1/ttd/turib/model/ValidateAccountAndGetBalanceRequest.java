package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * ValidateAccountAndGetBalanceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-14T17:06:02.411923272Z[GMT]")
public class ValidateAccountAndGetBalanceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("valAccAndGetBalInfo")
	private ValAccAndGetBalInfo valAccAndGetBalInfo = null;

	public ValidateAccountAndGetBalanceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public ValidateAccountAndGetBalanceRequest valAccAndGetBalInfo(ValAccAndGetBalInfo valAccAndGetBalInfo) {
		this.valAccAndGetBalInfo = valAccAndGetBalInfo;
		return this;
	}

	/**
	 * Get valAccAndGetBalInfo
	 * 
	 * @return valAccAndGetBalInfo
	 **/
	@JsonProperty("valAccAndGetBalInfo")
	@Schema(description = "")
	@NotNull
	@Valid
	public ValAccAndGetBalInfo getValAccAndGetBalInfo() {
		return valAccAndGetBalInfo;
	}

	public void setValAccAndGetBalInfo(ValAccAndGetBalInfo valAccAndGetBalInfo) {
		this.valAccAndGetBalInfo = valAccAndGetBalInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ValidateAccountAndGetBalanceRequest validateAccountAndGetBalanceRequest = (ValidateAccountAndGetBalanceRequest) o;
		return Objects.equals(this.requestHeader, validateAccountAndGetBalanceRequest.requestHeader) && Objects
						.equals(this.valAccAndGetBalInfo, validateAccountAndGetBalanceRequest.valAccAndGetBalInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, valAccAndGetBalInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ValidateAccountAndGetBalanceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    valAccAndGetBalInfo: ").append(toIndentedString(valAccAndGetBalInfo)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
