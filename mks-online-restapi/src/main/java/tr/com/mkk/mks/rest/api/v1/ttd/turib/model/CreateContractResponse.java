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
 * CreateContractResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-16T14:43:39.733008840Z[GMT]")
public class CreateContractResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("createContractResultList")
	private List<CreateContractResult> createContractResultList = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public CreateContractResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * 
	 * @param response
	 * @return
	 */
	public CreateContractResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * 
	 * @param createContractResultList
	 * @return
	 */
	public CreateContractResponse createContractResultList(List<CreateContractResult> createContractResultList) {
		this.createContractResultList = createContractResultList;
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
	 * Get createContractResultList
	 * 
	 * @return createContractResultList
	 **/
	@JsonProperty("createContractResultList")
	@Schema(description = "")
	public List<CreateContractResult> getCreateContractResultList() {
		return createContractResultList;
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
	 */
	public void setResponse(ResponseType response) {
		this.response = response;
	}

	/**
	 * 
	 * @param createContractResultList
	 */
	public void setCreateContractResultList(List<CreateContractResult> createContractResultList) {
		this.createContractResultList = createContractResultList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		CreateContractResponse createContractResponse = (CreateContractResponse) o;
		return Objects.equals(this.responseHeader, createContractResponse.responseHeader)
				&& Objects.equals(this.response, createContractResponse.response)
				&& Objects.equals(this.createContractResultList, createContractResponse.createContractResultList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, createContractResultList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class CreateContractResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    createContractResultList: ").append(toIndentedString(createContractResultList)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}
}
