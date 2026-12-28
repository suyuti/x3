package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * NewEcCancellationServiceResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-07-11T16:10:19.586889393Z[GMT]")
public class NewEcCancellationServiceResponse {
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	public NewEcCancellationServiceResponse responseHeader(ResponseHeader responseHeader) {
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

	public NewEcCancellationServiceResponse response(ResponseType response) {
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

	public NewEcCancellationServiceResponse referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	/**
	 * Get referenceNo
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(description = "İletilen ELÜS iptal talebi başarılı olduğunda; işleme özel oluşan unique bir değerdir.")
	@Pattern(regexp = "^[0-9]{1,10}$", message = "İşlem ID'si yalnızca rakamlardan oluşmalı ve en fazla 10 basamaklı olmalıdır.")
	public String getReferenceNo() {
		return referenceNo;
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
		NewEcCancellationServiceResponse newEcCancellationServiceResponse = (NewEcCancellationServiceResponse) o;
		return Objects.equals(this.responseHeader, newEcCancellationServiceResponse.responseHeader)
						&& Objects.equals(this.response, newEcCancellationServiceResponse.response)
						&& Objects.equals(this.referenceNo, newEcCancellationServiceResponse.referenceNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, referenceNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NewEcCancellationServiceResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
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
