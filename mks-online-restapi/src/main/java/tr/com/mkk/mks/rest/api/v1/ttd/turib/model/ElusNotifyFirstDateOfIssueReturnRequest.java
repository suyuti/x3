package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ElusNotifyFirstDateOfIssueReturnRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("notifyFirstDateOfIssueInfo")
	private NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo = null;
	
	public ElusNotifyFirstDateOfIssueReturnRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public ElusNotifyFirstDateOfIssueReturnRequest notifyFirstDateOfIssueInfo(NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo) {
		this.notifyFirstDateOfIssueInfo = notifyFirstDateOfIssueInfo;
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
	 * Get notifyFirstDateOfIssueInfo
	 * 
	 * @return notifyFirstDateOfIssueInfo
	 **/
	@JsonProperty("notifyFirstDateOfIssueInfo")
	@Schema(description = "")
	public NotifyFirstDateOfIssueInfo getNotifyFirstDateOfIssueInfo() {
		return notifyFirstDateOfIssueInfo;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setNotifyFirstDateOfIssueInfo(NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo) {
		this.notifyFirstDateOfIssueInfo = notifyFirstDateOfIssueInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusNotifyFirstDateOfIssueReturnRequest elusNotifyFirstDateOfIssueReturnRequest = (ElusNotifyFirstDateOfIssueReturnRequest) o;
		return Objects.equals(this.requestHeader, elusNotifyFirstDateOfIssueReturnRequest.requestHeader)
				&& Objects.equals(this.notifyFirstDateOfIssueInfo,
						elusNotifyFirstDateOfIssueReturnRequest.notifyFirstDateOfIssueInfo);

	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, notifyFirstDateOfIssueInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusNotifyFirstDateOfIssueReturnRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    notifyFirstDateOfIssueInfo: ").append(toIndentedString(notifyFirstDateOfIssueInfo)).append("\n");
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
