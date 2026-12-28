package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * ValidateAccountAndGetBalanceResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-14T17:06:02.411923272Z[GMT]")
public class ValidateAccountAndGetBalanceResponse {
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("accountBalanceControlInfo")
	private AccountBalanceControlInfo accountBalanceControlInfo = null;

	public ValidateAccountAndGetBalanceResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public ValidateAccountAndGetBalanceResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public ValidateAccountAndGetBalanceResponse accountBalanceControlInfo(
					AccountBalanceControlInfo accountBalanceControlInfo) {
		this.accountBalanceControlInfo = accountBalanceControlInfo;
		return this;
	}

	/**
	 * Get accountBalanceControlInfo
	 * 
	 * @return accountBalanceControlInfo
	 **/
	@JsonProperty("accountBalanceControlInfo")
	@Schema(description = "")
	@NotNull
	@Valid
	public AccountBalanceControlInfo getAccountBalanceControlInfo() {
		return accountBalanceControlInfo;
	}

	public void setAccountBalanceControlInfo(AccountBalanceControlInfo accountBalanceControlInfo) {
		this.accountBalanceControlInfo = accountBalanceControlInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ValidateAccountAndGetBalanceResponse validateAccountAndGetBalanceResponse = (ValidateAccountAndGetBalanceResponse) o;
		return Objects.equals(this.responseHeader, validateAccountAndGetBalanceResponse.responseHeader)
						&& Objects.equals(this.response, validateAccountAndGetBalanceResponse.response)
						&& Objects.equals(this.accountBalanceControlInfo,
										validateAccountAndGetBalanceResponse.accountBalanceControlInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, accountBalanceControlInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ValidateAccountAndGetBalanceResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    accountBalanceControlInfo: ").append(toIndentedString(accountBalanceControlInfo)).append("\n");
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
