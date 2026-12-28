package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * ConformityQueryServiceResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class ConformityQueryServiceResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("accountBalanceInfoList")
	private List<AccountBalanceInfo> accountBalanceInfoList = null;
	
	public ConformityQueryServiceResponse responseHeader(ResponseHeader responseHeader) {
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

	public ConformityQueryServiceResponse response(ResponseType response) {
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

	public ConformityQueryServiceResponse accountBalanceInfoList(List<AccountBalanceInfo> accountBalanceInfoList) {
		this.accountBalanceInfoList = accountBalanceInfoList;
		return this;
	}
	
	
	/**
	 * Get accountBalanceInfoList
	 * 
	 * @return List<AccountBalanceInfo>
	 **/
	@JsonProperty("accountBalanceInfoList")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public List<AccountBalanceInfo> getAccountBalanceInfoList() {
		return accountBalanceInfoList;
	}

	public void setAccountBalanceInfoList(List<AccountBalanceInfo> accountBalanceInfoList) {
		this.accountBalanceInfoList = accountBalanceInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ConformityQueryServiceResponse conformityQueryServiceResponse = (ConformityQueryServiceResponse) o;
		return Objects.equals(this.responseHeader, conformityQueryServiceResponse.responseHeader) &&
		        Objects.equals(this.response, conformityQueryServiceResponse.response) &&
		        Objects.equals(this.accountBalanceInfoList, conformityQueryServiceResponse.accountBalanceInfoList);
	}
	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, accountBalanceInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ConformityQueryServiceResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    accountBalanceInfoList: ").append(toIndentedString(accountBalanceInfoList)).append("\n");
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
