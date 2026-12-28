package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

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
 * InvestorInfosResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class InvestorInfosResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("investorInfosList")
	private List<InvestorInfos> investorInfosList = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public InvestorInfosResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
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
	 * 
	 * @param responseHeader
	 */
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	/**
	 * 
	 * @param response
	 * @return
	 */
	public InvestorInfosResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Response")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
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
	 * @param investorInfosList
	 * @return
	 */
	public InvestorInfosResponse investorInfosList(List<InvestorInfos> investorInfosList) {
		this.investorInfosList = investorInfosList;
		return this;
	}

	/**
	 * Get investorInfosList
	 * 
	 * @return investorInfosList
	 **/
	@JsonProperty("investorInfosList")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Investor Infos List")
	@Valid
	public List<InvestorInfos> getInvestorInfosList() {
		return investorInfosList;
	}

	/**
	 * 
	 * @param investorInfosList
	 */
	public void setInvestorInfosList(List<InvestorInfos> investorInfosList) {
		this.investorInfosList = investorInfosList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		InvestorInfosResponse investorInfosResponse = (InvestorInfosResponse) o;
		return 	   Objects.equals(this.responseHeader,investorInfosResponse.responseHeader)
		        && Objects.equals(this.response,investorInfosResponse.response)
		        && Objects.equals(this.investorInfosList, investorInfosResponse.investorInfosList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, investorInfosList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class InvestorInfosResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    investorInfosList: ").append(toIndentedString(investorInfosList)).append("\n");
		sb.append("}");
		
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";
		
		return o.toString().replace("\n", "\n    ");
	}

}
