package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * NotifyFirstCancellation
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-07T11:22:14.516148951Z[GMT]")
public class NotifyFirstCancellation {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("notifyFirstCancellationInfo")
	private NotifyFirstCancellationInfo notifyFirstCancellationInfo = null;

	public NotifyFirstCancellation responseHeader(ResponseHeader responseHeader) {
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

	public NotifyFirstCancellation notifyFirstCancellation(NotifyFirstCancellationInfo notifyFirstCancellationInfo) {
		this.notifyFirstCancellationInfo = notifyFirstCancellationInfo;
		return this;
	}

	/**
	 * Get notifyFirstCancellationInfo
	 * 
	 * @return notifyFirstCancellationInfo
	 **/
	@JsonProperty("notifyFirstCancellationInfo")
	@Schema(description = "")
	public NotifyFirstCancellationInfo getNotifyFirstCancellationInfo() {
		return notifyFirstCancellationInfo;
	}

	public void setNotifyFirstCancellationInfo(NotifyFirstCancellationInfo notifyFirstCancellationInfo) {
		this.notifyFirstCancellationInfo = notifyFirstCancellationInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyFirstCancellation notifyFirstCancellation = (NotifyFirstCancellation) o;
		return Objects.equals(this.responseHeader, notifyFirstCancellation.responseHeader) &&
		        Objects.equals(this.notifyFirstCancellationInfo, notifyFirstCancellation.notifyFirstCancellationInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, notifyFirstCancellationInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyFirstCancellation {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    notifyFirstCancellationInfo: ").append(toIndentedString(notifyFirstCancellationInfo)).append("\n");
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
