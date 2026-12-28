package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * @author fcephe
 * ExportCancelInfoResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-11-19T17:16:23.577672333Z[GMT]")
public class ExportCancelInfoResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;
	
	@JsonProperty("exportCancelInfoResponseInfos")
	private ExportCancelInfoResponseInfos exportCancelInfoResponseInfos = null;
	
	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public ExportCancelInfoResponse responseHeader(ResponseHeader responseHeader) {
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
	 * @return
	 */
	public ExportCancelInfoResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * 
	 * @param response
	 */
	public void setResponse(ResponseType response) {
		this.response = response;
	}
	
	/**
	 * Get getExportCancelInfoResponseInfos
	 * 
	 * @return ExportCancelInfoResponseInfos
	 **/
	@JsonProperty("exportCancelInfoResponseInfos")
	@Schema(description = "")
	public ExportCancelInfoResponseInfos getExportCancelInfoResponseInfos() {
		return exportCancelInfoResponseInfos;
	}

	/**
	 * 
	 * @param exportCancelInfoResponseInfos
	 */
	public void setExportCancelInfoResponseInfos(ExportCancelInfoResponseInfos exportCancelInfoResponseInfos) {
		this.exportCancelInfoResponseInfos = exportCancelInfoResponseInfos;
	}

	/**
	 * 
	 * @param exportCancelInfoResponseInfos
	 * @return ExportCancelInfoResponse
	 */
	public ExportCancelInfoResponse exportCancelInfoResponseInfos(ExportCancelInfoResponseInfos exportCancelInfoResponseInfos) {
		this.exportCancelInfoResponseInfos = exportCancelInfoResponseInfos;
		return this;
	}

	/**
	 * @return int
	 */
	@Override
	public int hashCode() {
		return Objects.hash(exportCancelInfoResponseInfos, response, responseHeader);
	}

	/**
	 * @return Boolean
	 */
	@Override
	public boolean equals(Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		ExportCancelInfoResponse exportCancelInfoResponse = (ExportCancelInfoResponse) obj;
		return Objects.equals(this.responseHeader, exportCancelInfoResponse.responseHeader)
						&& Objects.equals(this.response, exportCancelInfoResponse.response)
						&& Objects.equals(this.exportCancelInfoResponseInfos, exportCancelInfoResponse.exportCancelInfoResponseInfos);
	}

	/**
	 * @return String
	 */
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExportCancelInfoResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    exportCancelInfoResponseInfos: ").append(toIndentedString(exportCancelInfoResponseInfos)).append("\n");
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
