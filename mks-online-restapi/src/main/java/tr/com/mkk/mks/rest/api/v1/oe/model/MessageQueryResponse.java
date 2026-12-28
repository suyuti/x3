package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class MessageQueryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("messageQueryResult")
	private MessageQueryResult messageQueryResult = null;

	@JsonProperty("response")
	private ResponseType response = null;

	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public MessageQueryResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * 
	 * @param MessageQueryResult
	 * @return
	 */
	public MessageQueryResponse messageQueryResult(MessageQueryResult messageQueryResult) {
		this.messageQueryResult = messageQueryResult;
		return this;
	}

	/**
	 * 
	 * @param response
	 * @return
	 */
	public MessageQueryResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	@JsonProperty("responseHeader")
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	@JsonProperty("messageQueryResult")
	public MessageQueryResult getMessageQueryResult() {
		return messageQueryResult;
	}

	@JsonProperty("response")
	public ResponseType getResponse() {
		return response;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setMessageQueryResult(MessageQueryResult messageQueryResult) {
		this.messageQueryResult = messageQueryResult;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MessageQueryResponse messageQueryResponse = (MessageQueryResponse) o;
		return Objects.equals(this.responseHeader, messageQueryResponse.responseHeader)
				&& Objects.equals(this.messageQueryResult, messageQueryResponse.messageQueryResult)
				&& Objects.equals(this.response, messageQueryResponse.response);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, messageQueryResult, response);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MessageQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    messageQueryResult: ").append(toIndentedString(messageQueryResult)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");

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
