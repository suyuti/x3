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
 * PtpUnrealizedDebtReceivableInquiryResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-01-30T07:33:00.234929720Z[GMT]")
public class PtpUnrealizedDebtReceivableInquiryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("ptpUnrealizedDebtRecvInquiryList")
	private List<PtpUnrealizedDebtReceivableInquiryResultType> ptpUnrealizedDebtRecvInquiryList = null;

	public PtpUnrealizedDebtReceivableInquiryResponse responseHeader(ResponseHeader responseHeader) {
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

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public PtpUnrealizedDebtReceivableInquiryResponse response(ResponseType response) {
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

	public void setResponse(ResponseType response) {
		this.response = response;
	}



	/*
	 * ptp Unrealized Debt Receivable Inquiry Result List
	 * 
	 * @return ptpUnrealizedDebtRecvInquiryList
	 **/
	@JsonProperty("ptpUnrealizedDebtRecvInquiryList")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "ptp Unrealized Debt Receivable Inquiry Result List")
	@NotNull
	@Valid
	public List<PtpUnrealizedDebtReceivableInquiryResultType> getPtpUnrealizedDebtRecvInquiryList() {
		return ptpUnrealizedDebtRecvInquiryList;
	}

	public void setPtpUnrealizedDebtRecvInquiryList(
			List<PtpUnrealizedDebtReceivableInquiryResultType> ptpUnrealizedDebtRecvInquiryList) {
		this.ptpUnrealizedDebtRecvInquiryList = ptpUnrealizedDebtRecvInquiryList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		PtpUnrealizedDebtReceivableInquiryResponse ptpUnrealizedDebtReceivableInquiryResponse = (PtpUnrealizedDebtReceivableInquiryResponse) o;
		return Objects.equals(this.responseHeader, ptpUnrealizedDebtReceivableInquiryResponse.responseHeader)
				&& Objects.equals(this.response, ptpUnrealizedDebtReceivableInquiryResponse.response)
				&& Objects.equals(this.ptpUnrealizedDebtRecvInquiryList,
						ptpUnrealizedDebtReceivableInquiryResponse.ptpUnrealizedDebtRecvInquiryList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, ptpUnrealizedDebtRecvInquiryList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PtpUnrealizedDebtReceivableInquiryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    ptpUnrealizedDebtRecvInquiryList: ").append(toIndentedString(ptpUnrealizedDebtRecvInquiryList))
				.append("\n");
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
