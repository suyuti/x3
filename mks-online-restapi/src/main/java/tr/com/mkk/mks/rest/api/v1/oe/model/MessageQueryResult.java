package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageQueryResult {

	@JsonProperty("serviceName")
	private String serviceName = null;

	@JsonProperty("messageRequest")
	private String messageRequest = null;
	
	@JsonProperty("messageResponse")
	private String messageResponse = null;

	@JsonProperty("apiType")
	private String apiType = null;

	@JsonProperty("dateTime")
	private String dateTime = null;

	/**
	 * 
	 * @param serviceName
	 * @return
	 */
	public MessageQueryResult serviceName(String serviceName) {
		this.serviceName = serviceName;
		return this;
	}

	/**
	 * 
	 * @param messageRequest
	 * @return
	 */
	public MessageQueryResult messageRequest(String messageRequest) {
		this.messageRequest = messageRequest;
		return this;
	}
	
	/**
	 * 
	 * @param messageResponse
	 * @return
	 */
	public MessageQueryResult messageResponse(String messageResponse) {
		this.messageResponse = messageResponse;
		return this;
	}

	/**
	 * 
	 * @param apiType
	 * @return
	 */
	public MessageQueryResult apiType(String apiType) {
		this.apiType = apiType;
		return this;
	}

	/**
	 * 
	 * @param serviceName
	 * @return
	 */
	public MessageQueryResult dateTime(String dateTime) {
		this.dateTime = dateTime;
		return this;
	}

	@JsonProperty("serviceName")
	public String getServiceName() {
		return serviceName;
	}

	@JsonProperty("messageRequest")
	public String getMessageRequest() {
		return messageRequest;
	}
	
	@JsonProperty("messageResponse")
	public String getMessageResponse() {
		return messageResponse;
	}

	@JsonProperty("apiType")
	public String getApiType() {
		return apiType;
	}

	@JsonProperty("dateTime")
	public String getDateTime() {
		return dateTime;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	public void setMessageRequest(String messageRequest) {
		this.messageRequest = messageRequest;
	}

	public void setMessageResponse(String messageResponse) {
		this.messageResponse = messageResponse;
	}

	public void setApiType(String apiType) {
		this.apiType = apiType;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MessageQueryResult messageQueryResult = (MessageQueryResult) o;
		return Objects.equals(this.serviceName, messageQueryResult.serviceName)
				&& Objects.equals(this.messageRequest, messageQueryResult.messageRequest)
				&& Objects.equals(this.messageResponse, messageQueryResult.messageResponse)
				&& Objects.equals(this.apiType, messageQueryResult.apiType)
				&& Objects.equals(this.dateTime, messageQueryResult.dateTime);
	}

	@Override
	public int hashCode() {
		return Objects.hash(serviceName, messageRequest, messageResponse, apiType, dateTime);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MessageQueryResult {\n");

		sb.append("    serviceName: ").append(toIndentedString(serviceName)).append("\n");
		sb.append("    messageRequest: ").append(toIndentedString(messageRequest)).append("\n");
		sb.append("    messageResponse: ").append(toIndentedString(messageResponse)).append("\n");
		sb.append("    apiType: ").append(toIndentedString(apiType)).append("\n");
		sb.append("    dateTime: ").append(toIndentedString(dateTime)).append("\n");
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
