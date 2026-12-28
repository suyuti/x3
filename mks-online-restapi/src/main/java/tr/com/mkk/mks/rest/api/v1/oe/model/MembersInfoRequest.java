package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class MembersInfoRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MembersInfoRequest other = (MembersInfoRequest) obj;
		return Objects.equals(requestHeader, other.requestHeader);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MembersInfoRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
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
