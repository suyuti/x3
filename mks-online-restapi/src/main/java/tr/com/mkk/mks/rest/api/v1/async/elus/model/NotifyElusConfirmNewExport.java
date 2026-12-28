package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * NotifyElusConfirmNewExport
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-07T11:22:14.516148951Z[GMT]")
public class NotifyElusConfirmNewExport {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("notifyElusConfirmNewExportInfo")
	private NotifyElusConfirmNewExportInfo notifyElusConfirmNewExportInfo = null;

	public NotifyElusConfirmNewExport responseHeader(ResponseHeader responseHeader) {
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

	public NotifyElusConfirmNewExport notifyElusConfirmNewExport(NotifyElusConfirmNewExportInfo notifyElusConfirmNewExportInfo) {
		this.notifyElusConfirmNewExportInfo = notifyElusConfirmNewExportInfo;
		return this;
	}

	/**
	 * Get notifyElusConfirmNewExportInfo
	 * 
	 * @return notifyElusConfirmNewExportInfo
	 **/
	@JsonProperty("notifyElusConfirmNewExportInfo")
	@Schema(description = "")
	public NotifyElusConfirmNewExportInfo getNotifyElusConfirmNewExportInfo() {
		return notifyElusConfirmNewExportInfo;
	}

	public void setNotifyElusConfirmNewExportInfo(NotifyElusConfirmNewExportInfo notifyElusConfirmNewExportInfo) {
		this.notifyElusConfirmNewExportInfo = notifyElusConfirmNewExportInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyElusConfirmNewExport notifyElusConfirmNewExport = (NotifyElusConfirmNewExport) o;
		return Objects.equals(this.responseHeader, notifyElusConfirmNewExport.responseHeader) &&
		        Objects.equals(this.notifyElusConfirmNewExportInfo, notifyElusConfirmNewExport.notifyElusConfirmNewExportInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, notifyElusConfirmNewExportInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyElusConfirmNewExport {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    notifyElusConfirmNewExportInfo: ").append(toIndentedString(notifyElusConfirmNewExportInfo)).append("\n");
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
