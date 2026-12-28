package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class SecurityTransferServiceStatusRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("securityTransferServiceStatus")
	private SecurityTransferServiceStatusRequestInfo securityTransferServiceStatus = null;

	@JsonProperty("securityTransferServiceStatus")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public SecurityTransferServiceStatusRequestInfo getSecurityTransferServiceStatus() {
		return securityTransferServiceStatus;
	}

	public void setSecurityTransferServiceStatus(
					SecurityTransferServiceStatusRequestInfo securityTransferServiceStatus) {
		this.securityTransferServiceStatus = securityTransferServiceStatus;
	}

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

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceStatusRequest securityTransferServiceStatusRequest = (SecurityTransferServiceStatusRequest) o;
		return Objects.equals(this.requestHeader, securityTransferServiceStatusRequest.requestHeader)
						&& Objects.equals(this.securityTransferServiceStatus,
										securityTransferServiceStatusRequest.securityTransferServiceStatus);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, securityTransferServiceStatus);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    securityTransferServiceStatus: ").append(toIndentedString(securityTransferServiceStatus))
						.append("\n");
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
