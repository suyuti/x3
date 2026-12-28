package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class MessageStatusQueryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;
	
	@JsonProperty("messageQueryInfoList")
	private List<MessageQueryInfo> messageQueryInfoList = null;

	public MessageStatusQueryResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public MessageStatusQueryResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	public MessageStatusQueryResponse messageQueryInfoList(List<MessageQueryInfo> messageQueryInfoList) {
		this.messageQueryInfoList = messageQueryInfoList;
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
	 * Get messageQueryInfoList
	 * 
	 * @return messageQueryInfoList
	 **/
	@JsonProperty("messageQueryInfoList")
	@Schema(description = "")
	public List<MessageQueryInfo> getMessageQueryInfoList() {
		return messageQueryInfoList;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}
	
	public void setMessageQueryInfoList(List<MessageQueryInfo> messageQueryInfoList) {
		this.messageQueryInfoList = messageQueryInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MessageStatusQueryResponse messageStatusQueryResponse = (MessageStatusQueryResponse) o;
		return Objects.equals(this.responseHeader, messageStatusQueryResponse.responseHeader)
				&& Objects.equals(this.response, messageStatusQueryResponse.response)
				&& Objects.equals(this.messageQueryInfoList, messageStatusQueryResponse.messageQueryInfoList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MessageStatusQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    messageQueryInfoList: ").append(toIndentedString(messageQueryInfoList)).append("\n");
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
