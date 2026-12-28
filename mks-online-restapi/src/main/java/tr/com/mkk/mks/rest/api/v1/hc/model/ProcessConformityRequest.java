package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ProcessConformityRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("processConformityInfo")
	private List<ProcessConformityInfo> processConformityInfo = null;
		
	public ProcessConformityRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public ProcessConformityRequest processConformityInfo(List<ProcessConformityInfo> processConformityInfo) {
		this.processConformityInfo = processConformityInfo;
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
	
	/**
	 * Get processConformityInfo
	 * 
	 * @return processConformityInfo
	 **/
	@JsonProperty("processConformityInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public List<ProcessConformityInfo> getProcessConformityInfo() {
		return processConformityInfo;
	}
	
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	public void setProcessConformityInfo(List<ProcessConformityInfo> processConformityInfo) {
		this.processConformityInfo = processConformityInfo;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		ProcessConformityRequest processConformityRequest = (ProcessConformityRequest) o;
		return Objects.equals(this.requestHeader, processConformityRequest.requestHeader)
						&& Objects.equals(this.processConformityInfo, processConformityRequest.processConformityInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, processConformityInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProcessConformityRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    processConformityInfo: ").append(toIndentedString(processConformityInfo)).append("\n");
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
