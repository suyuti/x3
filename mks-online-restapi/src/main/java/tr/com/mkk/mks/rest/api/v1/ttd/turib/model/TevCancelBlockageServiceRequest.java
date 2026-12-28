package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * TevCancelBlockageServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-20T07:57:15.165966913Z[GMT]")
public class TevCancelBlockageServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("cancelBlockageInfo")
	private TevCancelBlockageInfo cancelBlockageInfo = null;

	public TevCancelBlockageServiceRequest requestHeader(RequestHeader requestHeader) {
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

	public TevCancelBlockageServiceRequest cancelBlockageInfo(TevCancelBlockageInfo cancelBlockageInfo) {
		this.cancelBlockageInfo = cancelBlockageInfo;
		return this;
	}

	/**
	 * Get cancelBlockageInfo
	 * 
	 * @return cancelBlockageInfo
	 **/
	@JsonProperty("cancelBlockageInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public TevCancelBlockageInfo getCancelBlockageInfo() {
		return cancelBlockageInfo;
	}

	public void setCancelBlockageInfo(TevCancelBlockageInfo cancelBlockageInfo) {
		this.cancelBlockageInfo = cancelBlockageInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TevCancelBlockageServiceRequest tevCancelBlockageServiceRequest = (TevCancelBlockageServiceRequest) o;
		return Objects.equals(this.requestHeader, tevCancelBlockageServiceRequest.requestHeader)
						&& Objects.equals(this.cancelBlockageInfo, tevCancelBlockageServiceRequest.cancelBlockageInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, cancelBlockageInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TevCancelBlockageServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    cancelBlockageInfo: ").append(toIndentedString(cancelBlockageInfo)).append("\n");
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
