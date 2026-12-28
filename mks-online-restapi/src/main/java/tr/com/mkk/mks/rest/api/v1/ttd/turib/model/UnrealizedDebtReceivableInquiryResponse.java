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
 * PublicOfferingResultResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class UnrealizedDebtReceivableInquiryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("unrealizedDebtReceivableInquiryList")
	private List<UnrealizedDebtReceivableInquiry> unrealizedDebtReceivableInquiryList = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public UnrealizedDebtReceivableInquiryResponse responseHeader(ResponseHeader responseHeader) {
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
	public UnrealizedDebtReceivableInquiryResponse response(ResponseType response) {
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
	 * @param unrealizedDebtReceivableInquiryList
	 * @return
	 */
	public UnrealizedDebtReceivableInquiryResponse unrealizedDebtReceivableInquiryList(List<UnrealizedDebtReceivableInquiry> unrealizedDebtReceivableInquiryList) {
		this.unrealizedDebtReceivableInquiryList = unrealizedDebtReceivableInquiryList;
		return this;
	}

	/**
	 * Get orderResultList
	 * 
	 * @return orderResultList
	 **/
	@JsonProperty("unrealizedDebtReceivableInquiryList")
	@Schema(description = "Unrealized Debt Receivable Inquiry List")
	@Valid
	public List<UnrealizedDebtReceivableInquiry> getUnrealizedDebtReceivableInquiryList() {
		return unrealizedDebtReceivableInquiryList;
	}

	/**
	 * 
	 * @param unrealizedDebtReceivableInquiryList
	 */
	public void setUnrealizedDebtReceivableInquiryList(List<UnrealizedDebtReceivableInquiry> unrealizedDebtReceivableInquiryList) {
		this.unrealizedDebtReceivableInquiryList = unrealizedDebtReceivableInquiryList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		UnrealizedDebtReceivableInquiryResponse unrealizedDebtReceivableInquiryResponse = (UnrealizedDebtReceivableInquiryResponse) o;
		return 	   Objects.equals(this.responseHeader, 						unrealizedDebtReceivableInquiryResponse.responseHeader)
		        && Objects.equals(this.response, 							unrealizedDebtReceivableInquiryResponse.response)
		        && Objects.equals(this.unrealizedDebtReceivableInquiryList, unrealizedDebtReceivableInquiryResponse.unrealizedDebtReceivableInquiryList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, unrealizedDebtReceivableInquiryList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class PublicOfferingResultResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    unrealizedDebtReceivableInquiryList: ").append(toIndentedString(unrealizedDebtReceivableInquiryList)).append("\n");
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
