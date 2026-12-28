package tr.com.mkk.mks.rest.api.v1.tvs.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class AccountListByMernisResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("accountList")
	private List<AccountInfo> accountList = null;

	public AccountListByMernisResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public AccountListByMernisResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	public AccountListByMernisResponse accountList(List<AccountInfo> accountList) {
		this.accountList = accountList;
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

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(description = "")
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * Get accountList
	 * 
	 * @return List<AccountInfo>
	 **/
	@JsonProperty("accountList")
	@Schema(description = "")
	public List<AccountInfo> getAccountList() {
		return accountList;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setAccountList(List<AccountInfo> accountList) {
		this.accountList = accountList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccountListByMernisResponse accountListByMernisResponse = (AccountListByMernisResponse) o;
		return Objects.equals(this.responseHeader, accountListByMernisResponse.responseHeader)
				&& Objects.equals(this.response, accountListByMernisResponse.response)
				&& Objects.equals(this.accountList, accountListByMernisResponse.accountList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, accountList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountListByMernisResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    accountList: ").append(toIndentedString(accountList)).append("\n");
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
