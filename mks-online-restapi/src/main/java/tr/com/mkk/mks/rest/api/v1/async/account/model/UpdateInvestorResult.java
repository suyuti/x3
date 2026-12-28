package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * UpdateInvestorResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-06T04:59:53.053077877Z[GMT]")
public class UpdateInvestorResult {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("registryNo")
	private String registryNo = null;

	@JsonProperty("statusCode")
	private String statusCode = null;

	@JsonProperty("description")
	private String description = null;

	public UpdateInvestorResult responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED,  description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public UpdateInvestorResult memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	@NotNull
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public UpdateInvestorResult registryNo(String registryNo) {
		this.registryNo = registryNo;
		return this;
	}

	/**
	 * Get registryNo
	 * 
	 * @return registryNo
	 **/
	@JsonProperty("registryNo")
	@Schema(description = "")
	@NotNull
	public String getRegistryNo() {
		return registryNo;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}

	public UpdateInvestorResult statusCode(String statusCode) {
		this.statusCode = statusCode;
		return this;
	}

	/**
	 * Get statusCode
	 * 
	 * @return statusCode
	 **/
	@JsonProperty("statusCode")
	@Schema(description = "")
	@NotNull
	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public UpdateInvestorResult description(String description) {
		this.description = description;
		return this;
	}

	/**
	 * Get description
	 * 
	 * @return description
	 **/
	@JsonProperty("description")
	@Schema(description = "")
	@NotNull
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateInvestorResult updateInvestorResult = (UpdateInvestorResult) o;
		return Objects.equals(this.responseHeader, updateInvestorResult.responseHeader)
						&& Objects.equals(this.memberCode, updateInvestorResult.memberCode)
						&& Objects.equals(this.registryNo, updateInvestorResult.registryNo)
						&& Objects.equals(this.statusCode, updateInvestorResult.statusCode)
						&& Objects.equals(this.description, updateInvestorResult.description);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, memberCode, registryNo, statusCode, description);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorResult {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    registryNo: ").append(toIndentedString(registryNo)).append("\n");
		sb.append("    statusCode: ").append(toIndentedString(statusCode)).append("\n");
		sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
