package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

import java.util.ArrayList;
import java.util.List;

/**
 * InvestorResultInfoServiceResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-03-06T16:02:03.686662253Z[GMT]")
public class InvestorResultInfoServiceResponse {
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("investorInfoServiceResultList")
	private List<InvestorInfoServiceResult> investorInfoServiceResultList = null;

	public InvestorResultInfoServiceResponse responseHeader(ResponseHeader responseHeader) {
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

	public InvestorResultInfoServiceResponse response(ResponseType response) {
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

	public InvestorResultInfoServiceResponse investorInfoServiceResultList(
					List<InvestorInfoServiceResult> investorInfoServiceResultList) {
		this.investorInfoServiceResultList = investorInfoServiceResultList;
		return this;
	}

	public InvestorResultInfoServiceResponse addInvestorInfoServiceResultListItem(
					InvestorInfoServiceResult investorInfoServiceResultListItem) {
		if (this.investorInfoServiceResultList == null) {
			this.investorInfoServiceResultList = new ArrayList<InvestorInfoServiceResult>();
		}
		this.investorInfoServiceResultList.add(investorInfoServiceResultListItem);
		return this;
	}

	/**
	 * Get investorInfoServiceResultList
	 * 
	 * @return investorInfoServiceResultList
	 **/
	@JsonProperty("investorInfoServiceResultList")
	@Schema(description = "")
	@NotNull
	@Valid
	public List<InvestorInfoServiceResult> getInvestorInfoServiceResultList() {
		return investorInfoServiceResultList;
	}

	public void setInvestorInfoServiceResultList(List<InvestorInfoServiceResult> investorInfoServiceResultList) {
		this.investorInfoServiceResultList = investorInfoServiceResultList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		InvestorResultInfoServiceResponse investorResultInfoServiceResponse = (InvestorResultInfoServiceResponse) o;
		return Objects.equals(this.responseHeader, investorResultInfoServiceResponse.responseHeader)
						&& Objects.equals(this.response, investorResultInfoServiceResponse.response)
						&& Objects.equals(this.investorInfoServiceResultList,
										investorResultInfoServiceResponse.investorInfoServiceResultList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, investorInfoServiceResultList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvestorResultInfoServiceResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    investorInfoServiceResultList: ").append(toIndentedString(investorInfoServiceResultList))
						.append("\n");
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
