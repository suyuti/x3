package tr.com.mkk.mks.rest.api.v1.bist.group.model;

import java.util.Objects;

import javax.validation.Valid;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class CodeQueryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("queryInfo")
	private QueryInfo queryInfo = null;

	public CodeQueryResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public CodeQueryResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	public CodeQueryResponse queryInfo(QueryInfo queryInfo) {
		this.queryInfo = queryInfo;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "")
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(description = "")
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * 
	 * 
	 * @return queryInfo
	 **/
	@JsonProperty("queryInfo")
	public QueryInfo getQueryInfo() {
		return queryInfo;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setQueryInfo(QueryInfo queryInfo) {
		this.queryInfo = queryInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CodeQueryResponse codeQueryResponse = (CodeQueryResponse) o;
		return Objects.equals(this.responseHeader, codeQueryResponse.responseHeader)
				&& Objects.equals(this.response, codeQueryResponse.response)
				&& Objects.equals(this.queryInfo, codeQueryResponse.queryInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, queryInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CodeQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    queryInfo: ").append(toIndentedString(queryInfo)).append("\n");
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
