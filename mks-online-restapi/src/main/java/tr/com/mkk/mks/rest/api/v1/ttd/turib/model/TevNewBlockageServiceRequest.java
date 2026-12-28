package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * TevNewBlockageServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-20T11:27:13.509270345Z[GMT]")
public class TevNewBlockageServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("tevNewBlockageInfo")
	private TevNewBlockageInfo tevNewBlockageInfo = null;

	public TevNewBlockageServiceRequest requestHeader(RequestHeader requestHeader) {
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

	public TevNewBlockageServiceRequest tevNewBlockageInfo(TevNewBlockageInfo tevNewBlockageInfo) {
		this.tevNewBlockageInfo = tevNewBlockageInfo;
		return this;
	}

	/**
	 * Get tevNewBlockageInfo
	 * 
	 * @return tevNewBlockageInfo
	 **/
	@JsonProperty("tevNewBlockageInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public TevNewBlockageInfo getTevNewBlockageInfo() {
		return tevNewBlockageInfo;
	}

	public void setTevNewBlockageInfo(TevNewBlockageInfo tevNewBlockageInfo) {
		this.tevNewBlockageInfo = tevNewBlockageInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TevNewBlockageServiceRequest tevNewBlockageServiceRequest = (TevNewBlockageServiceRequest) o;
		return Objects.equals(this.requestHeader, tevNewBlockageServiceRequest.requestHeader)
						&& Objects.equals(this.tevNewBlockageInfo, tevNewBlockageServiceRequest.tevNewBlockageInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, tevNewBlockageInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TevNewBlockageServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    tevNewBlockageInfo: ").append(toIndentedString(tevNewBlockageInfo)).append("\n");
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
