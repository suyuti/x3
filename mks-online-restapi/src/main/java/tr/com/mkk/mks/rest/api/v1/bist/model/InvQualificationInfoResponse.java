package tr.com.mkk.mks.rest.api.v1.bist.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * InvQualificationInfoResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-05T11:05:21.155069304Z[GMT]")
public class InvQualificationInfoResponse {
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("isQualified")
	private Boolean isQualified = null;

	public InvQualificationInfoResponse responseHeader(ResponseHeader responseHeader) {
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

	public InvQualificationInfoResponse response(ResponseType response) {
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

	public InvQualificationInfoResponse isQualified(Boolean isQualified) {
		this.isQualified = isQualified;
		return this;
	}

	/**
	 * true = nitelikli yatırımcı, false = niteliksiz yatırımcı
	 * 
	 * @return isQualified
	 **/
	@JsonProperty("isQualified")
	@Schema(description = "true = nitelikli yatırımcı, false = niteliksiz yatırımcı")
	@NotNull
	public Boolean isIsQualified() {
		return isQualified;
	}

	public void setIsQualified(Boolean isQualified) {
		this.isQualified = isQualified;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		InvQualificationInfoResponse invQualificationInfoResponse = (InvQualificationInfoResponse) o;
		return Objects.equals(this.responseHeader, invQualificationInfoResponse.responseHeader)
						&& Objects.equals(this.response, invQualificationInfoResponse.response)
						&& Objects.equals(this.isQualified, invQualificationInfoResponse.isQualified);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, isQualified);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvQualificationInfoResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    isQualified: ").append(toIndentedString(isQualified)).append("\n");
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
