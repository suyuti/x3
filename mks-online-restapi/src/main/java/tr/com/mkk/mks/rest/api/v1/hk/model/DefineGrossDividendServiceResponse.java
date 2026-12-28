package tr.com.mkk.mks.rest.api.v1.hk.model;

import java.util.Objects;

import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class DefineGrossDividendServiceResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	public DefineGrossDividendServiceResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	public DefineGrossDividendServiceResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	public DefineGrossDividendServiceResponse referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "")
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
	 * Get referenceNo
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(description = "")
	@Pattern(regexp = "[0-9]{1,10}")
	public String getReferenceNo() {
		return referenceNo;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}
	
	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		DefineGrossDividendServiceResponse defineGrossDividendServiceResponse = (DefineGrossDividendServiceResponse) o;
		return Objects.equals(this.responseHeader, defineGrossDividendServiceResponse.responseHeader)
				&& Objects.equals(this.response, defineGrossDividendServiceResponse.response)
				&& Objects.equals(this.referenceNo, defineGrossDividendServiceResponse.referenceNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, referenceNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DefineGrossDividendServiceResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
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
