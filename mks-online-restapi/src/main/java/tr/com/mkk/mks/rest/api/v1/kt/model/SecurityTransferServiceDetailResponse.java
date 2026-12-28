package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class SecurityTransferServiceDetailResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("secTransDetails")
	private SecurityTransferServiceDetailResponseInfo secTransDetails = null;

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

	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public SecurityTransferServiceDetailResponseInfo getSecTransDetails() {
		return secTransDetails;
	}

	public void setSecTransDetails(SecurityTransferServiceDetailResponseInfo secTransDetails) {
		this.secTransDetails = secTransDetails;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceDetailResponse securityTransferServiceDetailResponse = (SecurityTransferServiceDetailResponse) o;
		return Objects.equals(this.responseHeader, securityTransferServiceDetailResponse.responseHeader)
						&& Objects.equals(this.response, securityTransferServiceDetailResponse.response)
						&& Objects.equals(this.secTransDetails,
										securityTransferServiceDetailResponse.secTransDetails);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, secTransDetails);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusDetailResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    secTransDetails: ").append(toIndentedString(secTransDetails)).append("\n");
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
