package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class SecurityTransferServiceStatusResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;
	
	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("secTransStatusList")
	private List<SecurityTransferServiceStatusResponseInfo> secTransStatusList;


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
	
	public SecurityTransferServiceStatusResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(requiredMode=RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public List<SecurityTransferServiceStatusResponseInfo> getSecTransStatusList() {
		return secTransStatusList;
	}

	public void setSecTransStatusList(List<SecurityTransferServiceStatusResponseInfo> secTransStatusList) {
		this.secTransStatusList = secTransStatusList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceStatusResponse securityTransferServiceStatusResponse = (SecurityTransferServiceStatusResponse) o;
		return Objects.equals(this.responseHeader, securityTransferServiceStatusResponse.responseHeader) && Objects
						.equals(this.secTransStatusList, securityTransferServiceStatusResponse.secTransStatusList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, secTransStatusList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    secTransStatusList: ").append(toIndentedString(secTransStatusList)).append("\n");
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
