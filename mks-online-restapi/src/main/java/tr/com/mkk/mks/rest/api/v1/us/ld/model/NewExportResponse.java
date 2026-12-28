package tr.com.mkk.mks.rest.api.v1.us.ld.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class NewExportResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;
	
	@JsonProperty("elusReference")
	private String elusReference = null;
	

	public NewExportResponse responseHeader(ResponseHeader responseHeader) {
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

	public NewExportResponse response(ResponseType response) {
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
	

	
	public NewExportResponse elusReference(String elusReference) {
		this.elusReference = elusReference;
		return this;
	}
	
	/**
	 * 
	 * 
	 * @return elusReference
	 **/
	@JsonProperty("elusReference")
	@Schema(description = "")
	public String getElusReference() {
		return elusReference;
	}

	public void setElusReference(String elusReference) {
		this.elusReference = elusReference;
	}
	
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NewExportResponse newExportResponse = (NewExportResponse) o;
		return Objects.equals(this.responseHeader, newExportResponse.responseHeader)
						&& Objects.equals(this.response, newExportResponse.response) 
						&& Objects.equals(this.elusReference, newExportResponse.elusReference);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NewExportResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    elusReference: ").append(toIndentedString(elusReference)).append("\n");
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
