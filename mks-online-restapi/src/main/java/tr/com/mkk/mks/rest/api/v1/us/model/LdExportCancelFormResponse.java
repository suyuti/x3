package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class LdExportCancelFormResponse {

	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;
	
	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public LdExportCancelFormResponse responseHeader(ResponseHeader responseHeader) {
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
	public LdExportCancelFormResponse response(ResponseType response) {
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

	/**
	 * 
	 * @param response
	 */
	public void setResponse(ResponseType response) {
		this.response = response;
	}

	/**
	 * @return int
	 */
	@Override
	public int hashCode() {
		return Objects.hash(response, responseHeader);
	}

	/**
	 * @return Boolean
	 */
	@Override
	public boolean equals(Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		LdExportCancelFormResponse ldExportCancelFormResponse = (LdExportCancelFormResponse) obj;
		return Objects.equals(this.responseHeader, ldExportCancelFormResponse.responseHeader)
						&& Objects.equals(this.response, ldExportCancelFormResponse.response);					
	}

	/**
	 * @return String
	 */
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LdExportCancelFormResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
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
