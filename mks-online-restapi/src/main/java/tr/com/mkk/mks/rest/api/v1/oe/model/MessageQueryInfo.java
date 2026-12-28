package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class MessageQueryInfo {
	
	@JsonProperty("entryKey")
	private String entryKey = null;

	@JsonProperty("dateTime")
	private String dateTime = null;

	@JsonProperty("serviceName")
	private String serviceName = null;

	@JsonProperty("state")
	private String state = null;

	@JsonProperty("timeDuration")
	private String timeDuration = null;

	@JsonProperty("apiType")
	private String apiType = null;

	@JsonProperty("returnCode")
	private String returnCode = null;

	@JsonProperty("returnDesc")
	private String returnDesc = null;
	
	public MessageQueryInfo entryKey(String entryKey) {
		this.entryKey = entryKey;
		return this;
	}

	public MessageQueryInfo dateTime(String dateTime) {
		this.dateTime = dateTime;
		return this;
	}

	public MessageQueryInfo serviceName(String serviceName) {
		this.serviceName = serviceName;
		return this;
	}

	public MessageQueryInfo state(String state) {
		this.state = state;
		return this;
	}

	public MessageQueryInfo timeDuration(String timeDuration) {
		this.timeDuration = timeDuration;
		return this;
	}

	public MessageQueryInfo apiType(String apiType) {
		this.apiType = apiType;
		return this;
	}

	public MessageQueryInfo returnCode(String returnCode) {
		this.returnCode = returnCode;
		return this;
	}

	public MessageQueryInfo returnDesc(String returnDesc) {
		this.returnDesc = returnDesc;
		return this;
	}
	
	/**
	 * Get entryKey
	 * 
	 * @return entryKey
	 **/
	@JsonProperty("entryKey")
	@Schema(description = "")
	public String getEntryKey() {
		return entryKey;
	}

	/**
	 * Get dateTime
	 * 
	 * @return dateTime
	 **/
	@JsonProperty("dateTime")
	@Schema(description = "")
	public String getDateTime() {
		return dateTime;
	}

	/**
	 * Get serviceName
	 * 
	 * @return serviceName
	 **/
	@JsonProperty("serviceName")
	@Schema(description = "")
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * Get state
	 * 
	 * @return state
	 **/
	@JsonProperty("state")
	@Schema(description = "")
	public String getState() {
		return state;
	}

	/**
	 * Get timeDuration
	 * 
	 * @return timeDuration
	 **/
	@JsonProperty("timeDuration")
	@Schema(description = "")
	public String getTimeDuration() {
		return timeDuration;
	}

	/**
	 * Get apiType
	 * 
	 * @return apiType
	 **/
	@JsonProperty("apiType")
	@Schema(description = "")
	public String getApiType() {
		return apiType;
	}

	/**
	 * Get returnCode
	 * 
	 * @return returnCode
	 **/
	@JsonProperty("returnCode")
	@Schema(description = "")
	public String getReturnCode() {
		return returnCode;
	}

	/**
	 * Get returnDesc
	 * 
	 * @return returnDesc
	 **/
	@JsonProperty("returnDesc")
	@Schema(description = "")
	public String getReturnDesc() {
		return returnDesc;
	}
	
	public void setEntryKey(String entryKey) {
		this.entryKey = entryKey;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setTimeDuration(String timeDuration) {
		this.timeDuration = timeDuration;
	}

	public void setApiType(String apiType) {
		this.apiType = apiType;
	}

	public void setReturnCode(String returnCode) {
		this.returnCode = returnCode;
	}

	public void setReturnDesc(String returnDesc) {
		this.returnDesc = returnDesc;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MessageQueryInfo messageQueryInfo = (MessageQueryInfo) o;
		return Objects.equals(this.entryKey, messageQueryInfo.entryKey)
				&& Objects.equals(this.dateTime, messageQueryInfo.dateTime)
				&& Objects.equals(this.serviceName, messageQueryInfo.serviceName)
				&& Objects.equals(this.state, messageQueryInfo.state)
				&& Objects.equals(this.timeDuration, messageQueryInfo.timeDuration)
				&& Objects.equals(this.apiType, messageQueryInfo.apiType)
				&& Objects.equals(this.returnCode, messageQueryInfo.returnCode)
				&& Objects.equals(this.returnDesc, messageQueryInfo.returnDesc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(entryKey, dateTime, serviceName, state, timeDuration, apiType, returnCode, returnDesc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MessageQueryInfo {\n");

		sb.append("    entryKey: ").append(toIndentedString(entryKey)).append("\n");
		sb.append("    dateTime: ").append(toIndentedString(dateTime)).append("\n");
		sb.append("    serviceName: ").append(toIndentedString(serviceName)).append("\n");
		sb.append("    state: ").append(toIndentedString(state)).append("\n");
		sb.append("    timeDuration: ").append(toIndentedString(timeDuration)).append("\n");
		sb.append("    apiType: ").append(toIndentedString(apiType)).append("\n");
		sb.append("    returnCode: ").append(toIndentedString(returnCode)).append("\n");
		sb.append("    returnDesc: ").append(toIndentedString(returnDesc)).append("\n");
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
