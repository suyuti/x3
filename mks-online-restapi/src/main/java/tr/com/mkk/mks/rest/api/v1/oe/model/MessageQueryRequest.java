package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class MessageQueryRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("entryKey")
	private String entryKey = null;
	
	@JsonProperty("msgSenderRef")
	private String msgSenderRef = null;

	public MessageQueryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	public MessageQueryRequest entryKey(String entryKey) {
		this.entryKey = entryKey;
		return this;
	}
	
	public MessageQueryRequest msgSenderRef(String msgSenderRef) {
		this.msgSenderRef = msgSenderRef;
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
	 * Get entryKey
	 * 
	 * @return entryKey
	 **/
	@JsonProperty("entryKey")
	@Schema(description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^.{1,32}$")
	public String getEntryKey() {
		return entryKey;
	}
	
	/**
	 * Get msgSenderRef
	 * 
	 * @return msgSenderRef
	 **/
	@JsonProperty("msgSenderRef")
	@Schema(description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^.{1,255}$")
	public String getMsgSenderRef() {
		return msgSenderRef;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setEntryKey(String entryKey) {
		this.entryKey = entryKey;
	}
	
	public void setMsgSenderRef(String msgSenderRef) {
		this.msgSenderRef = msgSenderRef;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MessageQueryRequest messageQueryRequest = (MessageQueryRequest) o;
		return Objects.equals(this.requestHeader, messageQueryRequest.requestHeader)
				&& Objects.equals(this.entryKey, messageQueryRequest.entryKey)
				&& Objects.equals(this.msgSenderRef, messageQueryRequest.msgSenderRef);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, entryKey, msgSenderRef);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MessageQueryRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    entryKey: ").append(toIndentedString(entryKey)).append("\n");
		sb.append("    msgSenderRef: ").append(toIndentedString(msgSenderRef)).append("\n");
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
