/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */

package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * CreateInvestorServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("investor")
	private CreateInvestorServiceRequestInvestor investor = null;

	public CreateInvestorServiceRequest requestHeader(RequestHeader requestHeader) {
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
	@NotNull(message = "may not be null") 
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public CreateInvestorServiceRequest investor(CreateInvestorServiceRequestInvestor investor) {
		this.investor = investor;
		return this;
	}

	/**
	 * Get investor
	 * 
	 * @return investor
	 **/
	@JsonProperty("investor")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull(message = "may not be null") 
	@Valid
	public CreateInvestorServiceRequestInvestor getInvestor() {
		return investor;
	}

	public void setInvestor(CreateInvestorServiceRequestInvestor investor) {
		this.investor = investor;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequest createInvestorServiceRequest = (CreateInvestorServiceRequest) o;
		return Objects.equals(this.requestHeader, createInvestorServiceRequest.requestHeader)
						&& Objects.equals(this.investor, createInvestorServiceRequest.investor);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, investor);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    investor: ").append(toIndentedString(investor)).append("\n");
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
