package tr.com.mkk.mks.rest.api.v1.ha.model;


import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-25T09:23:15.104232495Z[GMT]")
public class PublicOfferingResultRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("messageId")
	private String messageId = null;
		
	@JsonProperty("mbrCode")
	private String mbrCode = null;//mbrCode

	public PublicOfferingResultRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	/**
	 * Get messageId
	 * 
	 * @return messageId
	 **/
	@JsonProperty("messageId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[0-9]{1,22}")
	public String getMessageId() {
		return messageId;
	}

	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}
	
	
	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("mbrCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 8)
	public String getMbrCode() {
		return mbrCode;
	}

	public void setMbrCode(String mbrCode) {
		this.mbrCode = mbrCode;
		
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		PublicOfferingResultRequest publicOfferingResultRequest = (PublicOfferingResultRequest) o;
		return Objects.equals(this.requestHeader, publicOfferingResultRequest.requestHeader) &&
		        Objects.equals(this.messageId, publicOfferingResultRequest.messageId) &&
		        Objects.equals(this.mbrCode, publicOfferingResultRequest.mbrCode);
	}
	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, messageId, mbrCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PublicOfferingResultRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    messageId: ").append(toIndentedString(messageId)).append("\n");
		sb.append("    mbrCode: ").append(toIndentedString(mbrCode)).append("\n");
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
