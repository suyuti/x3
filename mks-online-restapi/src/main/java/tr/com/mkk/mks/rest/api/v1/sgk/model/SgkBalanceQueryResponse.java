package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

import java.util.ArrayList;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;

public class SgkBalanceQueryResponse {

	private ResponseHeader responseHeader = null;
	private ResponseType response = null;
	private List<SgkInvestorBalanceDetail> investorBalanceList = new ArrayList<>();

	public SgkBalanceQueryResponse responseHeader(ResponseHeader responseHeader) {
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

	public SgkBalanceQueryResponse response(ResponseType response) {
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

	public SgkBalanceQueryResponse addSgkInvestorBalanceDetail(SgkInvestorBalanceDetail investorBalanceList) {
		this.investorBalanceList.add(investorBalanceList);
		return this;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		SgkBalanceQueryResponse sgkBalanceQueryResponse = (SgkBalanceQueryResponse) o;
		return Objects.equals(this.responseHeader, sgkBalanceQueryResponse.responseHeader)
						&& Objects.equals(this.response, sgkBalanceQueryResponse.response)
						&& Objects.equals(this.investorBalanceList, sgkBalanceQueryResponse.investorBalanceList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, investorBalanceList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SgkBalanceQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    investorBalanceList: ").append(toIndentedString(investorBalanceList)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	public List<SgkInvestorBalanceDetail> getInvestorBalanceList() {
		return investorBalanceList;
	}

	public void setInvestorBalanceList(List<SgkInvestorBalanceDetail> investorBalanceList) {
		this.investorBalanceList = investorBalanceList;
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
