package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * UpdateAccountServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-27T05:09:53.215870636Z[GMT]")
public class UpdateAccountServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("updateAccountInfo")
	private UpdateAccountServiceRequestUpdateAccountInfo updateAccountInfo = null;

	public UpdateAccountServiceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public UpdateAccountServiceRequest updateAccountInfo(
					UpdateAccountServiceRequestUpdateAccountInfo updateAccountInfo) {
		this.updateAccountInfo = updateAccountInfo;
		return this;
	}

	/**
	 * Get updateAccountInfo
	 * 
	 * @return updateAccountInfo
	 **/
	@JsonProperty("updateAccountInfo")
	@Schema(description = "")
	@NotNull
	@Valid
	public UpdateAccountServiceRequestUpdateAccountInfo getUpdateAccountInfo() {
		return updateAccountInfo;
	}

	public void setUpdateAccountInfo(UpdateAccountServiceRequestUpdateAccountInfo updateAccountInfo) {
		this.updateAccountInfo = updateAccountInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateAccountServiceRequest updateAccountServiceRequest = (UpdateAccountServiceRequest) o;
		return Objects.equals(this.requestHeader, updateAccountServiceRequest.requestHeader)
						&& Objects.equals(this.updateAccountInfo, updateAccountServiceRequest.updateAccountInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, updateAccountInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateAccountServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    updateAccountInfo: ").append(toIndentedString(updateAccountInfo)).append("\n");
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
