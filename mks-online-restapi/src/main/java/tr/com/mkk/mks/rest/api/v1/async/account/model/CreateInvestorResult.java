package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * CreateInvestorResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-07T11:22:14.516148951Z[GMT]")
public class CreateInvestorResult {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("investorResult")
	private InvestorResult investorResult = null;

	public CreateInvestorResult responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	public CreateInvestorResult investorResult(InvestorResult investorResult) {
		this.investorResult = investorResult;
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
	 * Get InvestorResult
	 * 
	 * @return InvestorResult
	 **/
	@JsonProperty("investorResult")
	@Schema(description = "")
	public InvestorResult getInvestorResult() {
		return investorResult;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setInvestorResult(InvestorResult investorResult) {
		this.investorResult = investorResult;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorResult createInvestorResult = (CreateInvestorResult) o;
		return Objects.equals(this.responseHeader, createInvestorResult.responseHeader) &&
		        Objects.equals(this.investorResult, createInvestorResult.investorResult);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, investorResult);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorResult {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    investorResult: ").append(toIndentedString(investorResult)).append("\n");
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
