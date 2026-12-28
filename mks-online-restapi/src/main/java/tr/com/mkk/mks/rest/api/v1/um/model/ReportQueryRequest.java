package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ReportQueryRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("reportQueryInfo")
	private ReportQueryInfo reportQueryInfo = null;

	public ReportQueryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public ReportQueryRequest reportQueryInfo(ReportQueryInfo reportQueryInfo) {
		this.reportQueryInfo = reportQueryInfo;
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
	 * Get reportQueryInfo
	 * 
	 * @return reportQueryInfo
	 **/
	@JsonProperty("reportQueryInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	public ReportQueryInfo getReportQueryInfo() {
		return reportQueryInfo;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setReportQueryInfo(ReportQueryInfo reportQueryInfo) {
		this.reportQueryInfo = reportQueryInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		ReportQueryRequest reportQueryRequest = (ReportQueryRequest) o;
		return Objects.equals(this.requestHeader, reportQueryRequest.requestHeader)
				&& Objects.equals(this.reportQueryInfo, reportQueryRequest.reportQueryInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, reportQueryInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ReportQueryRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    reportQueryInfo: ").append(toIndentedString(reportQueryInfo)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}

}
