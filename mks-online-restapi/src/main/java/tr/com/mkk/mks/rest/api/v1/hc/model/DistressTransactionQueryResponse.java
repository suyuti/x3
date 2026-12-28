package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class DistressTransactionQueryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;
	
	@JsonProperty("response")
	private ResponseType response = null;
	
	@JsonProperty("distressTransactionQueryInfoList")
	private List<DistressTransactionQueryInfo> distressTransactionQueryInfoList = null;

	public DistressTransactionQueryResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	public DistressTransactionQueryResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	public DistressTransactionQueryResponse distressTransactionQueryInfoList(List<DistressTransactionQueryInfo> distressTransactionQueryInfoList) {
		this.distressTransactionQueryInfoList = distressTransactionQueryInfoList;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}
	
	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema( description = "")
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * Get distressTransactionQueryInfoList
	 * 
	 * @return distressTransactionQueryInfoList
	 **/
	@JsonProperty("distressTransactionQueryInfoList")
	@Schema( description = "")
	public List<DistressTransactionQueryInfo> getDistressTransactionQueryInfoList() {
		return distressTransactionQueryInfoList;
	}
	
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}
	
	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setDistressTransactionQueryInfoList(List<DistressTransactionQueryInfo> distressTransactionQueryInfoList) {
		this.distressTransactionQueryInfoList = distressTransactionQueryInfoList;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		DistressTransactionQueryResponse distressTransactionQueryResponse = (DistressTransactionQueryResponse) o;
		return Objects.equals(this.responseHeader, distressTransactionQueryResponse.responseHeader)
				&& Objects.equals(this.response, distressTransactionQueryResponse.response)
				&& Objects.equals(this.distressTransactionQueryInfoList, distressTransactionQueryResponse.distressTransactionQueryInfoList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, distressTransactionQueryInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DistressTransactionQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    distressTransactionQueryInfoList: ").append(toIndentedString(distressTransactionQueryInfoList)).append("\n");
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
