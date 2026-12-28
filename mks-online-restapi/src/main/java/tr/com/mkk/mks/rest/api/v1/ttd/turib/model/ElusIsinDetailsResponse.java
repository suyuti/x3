package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class ElusIsinDetailsResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("isinDetailInfoList")
	private List<IsinDetailInfoItem> isinDetailInfoList = new ArrayList<>();

	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public List<IsinDetailInfoItem> getIsinDetailInfoList() {
		return isinDetailInfoList;
	}

	public void setIsinDetailInfoList(List<IsinDetailInfoItem> isinDetailInfoList) {
		this.isinDetailInfoList = isinDetailInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusIsinDetailsResponse elusIsinDetailsResponse = (ElusIsinDetailsResponse) o;
		return Objects.equals(this.responseHeader, elusIsinDetailsResponse.responseHeader)
						&& Objects.equals(this.isinDetailInfoList, elusIsinDetailsResponse.isinDetailInfoList);

	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, isinDetailInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusIsinDetailsResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    isinDetailInfoList: ").append(toIndentedString(isinDetailInfoList)).append("\n");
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
