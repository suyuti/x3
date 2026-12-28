package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class ValidateAccountResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("investorList")
	private List<ValidateAccountInfo> investorList = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public ValidateAccountResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * 
	 * @param response
	 * @return
	 */
	public ValidateAccountResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * 
	 * @param investorList
	 * @return
	 */
	public ValidateAccountResponse investorList(List<ValidateAccountInfo> investorList) {
		this.investorList = investorList;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "MKK Standard Response Header")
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
	@Schema(description = "MKK Standard Response")
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * Get investorList
	 * 
	 * @return investorList
	 **/
	@JsonProperty("investorList")
	@Schema(description = "")
	@Valid
	public List<ValidateAccountInfo> getInvestorList() {
		return investorList;
	}

	/**
	 * 
	 * @param responseHeader
	 */
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	/**
	 * 
	 * @param response
	 */
	public void setResponse(ResponseType response) {
		this.response = response;
	}

	/**
	 * 
	 * @param investorList
	 */
	public void setInvestorList(List<ValidateAccountInfo> investorList) {
		this.investorList = investorList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		ValidateAccountResponse validateAccountResponse = (ValidateAccountResponse) o;
		return Objects.equals(this.responseHeader, validateAccountResponse.responseHeader)
				&& Objects.equals(this.response, validateAccountResponse.response)
				&& Objects.equals(this.investorList, validateAccountResponse.investorList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, investorList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class ValidateAccountResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    investorList: ").append(toIndentedString(investorList)).append("\n");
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
