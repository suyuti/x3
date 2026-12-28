package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * NotifyEcIsinDetails
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-07T11:22:14.516148951Z[GMT]")
public class NotifyEcIsinDetails {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("notifyEcIsinDetailsInfo")
	private NotifyEcIsinDetailsInfo notifyEcIsinDetailsInfo = null;

	public NotifyEcIsinDetails responseHeader(ResponseHeader responseHeader) {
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

	public NotifyEcIsinDetails notifyEcIsinDetails(NotifyEcIsinDetailsInfo notifyEcIsinDetailsInfo) {
		this.notifyEcIsinDetailsInfo = notifyEcIsinDetailsInfo;
		return this;
	}

	/**
	 * Get notifyEcIsinDetailsInfo
	 * 
	 * @return notifyEcIsinDetailsInfo
	 **/
	@JsonProperty("notifyEcIsinDetailsInfo")
	@Schema(description = "")
	public NotifyEcIsinDetailsInfo getNotifyEcIsinDetailsInfo() {
		return notifyEcIsinDetailsInfo;
	}

	public void setNotifyEcIsinDetailsInfo(NotifyEcIsinDetailsInfo notifyEcIsinDetailsInfo) {
		this.notifyEcIsinDetailsInfo = notifyEcIsinDetailsInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyEcIsinDetails notifyEcIsinDetails = (NotifyEcIsinDetails) o;
		return Objects.equals(this.responseHeader, notifyEcIsinDetails.responseHeader) &&
		        Objects.equals(this.notifyEcIsinDetailsInfo, notifyEcIsinDetails.notifyEcIsinDetailsInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, notifyEcIsinDetailsInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyEcIsinDetails {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    notifyEcIsinDetailsInfo: ").append(toIndentedString(notifyEcIsinDetailsInfo)).append("\n");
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
