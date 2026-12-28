package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * NotifyAppOrRefOfCancellation
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-07T11:22:14.516148951Z[GMT]")
public class NotifyAppOrRefOfCancellation {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("notifyAppOrRefOfCancellationInfo")
	private NotifyAppOrRefOfCancellationInfo notifyAppOrRefOfCancellationInfo = null;

	public NotifyAppOrRefOfCancellation responseHeader(ResponseHeader responseHeader) {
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

	public NotifyAppOrRefOfCancellation notifyAppOrRefOfCancellation(NotifyAppOrRefOfCancellationInfo notifyAppOrRefOfCancellationInfo) {
		this.notifyAppOrRefOfCancellationInfo = notifyAppOrRefOfCancellationInfo;
		return this;
	}

	/**
	 * Get notifyAppOrRefOfCancellationInfo
	 * 
	 * @return notifyAppOrRefOfCancellationInfo
	 **/
	@JsonProperty("notifyAppOrRefOfCancellationInfo")
	@Schema(description = "")
	public NotifyAppOrRefOfCancellationInfo getNotifyAppOrRefOfCancellationInfo() {
		return notifyAppOrRefOfCancellationInfo;
	}

	public void setNotifyAppOrRefOfCancellationInfo(NotifyAppOrRefOfCancellationInfo notifyAppOrRefOfCancellationInfo) {
		this.notifyAppOrRefOfCancellationInfo = notifyAppOrRefOfCancellationInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyAppOrRefOfCancellation notifyAppOrRefOfCancellation = (NotifyAppOrRefOfCancellation) o;
		return Objects.equals(this.responseHeader, notifyAppOrRefOfCancellation.responseHeader) &&
		        Objects.equals(this.notifyAppOrRefOfCancellationInfo, notifyAppOrRefOfCancellation.notifyAppOrRefOfCancellationInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, notifyAppOrRefOfCancellationInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class notifyAppOrRefOfCancellation {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    notifyAppOrRefOfCancellationInfo: ").append(toIndentedString(notifyAppOrRefOfCancellationInfo)).append("\n");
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
