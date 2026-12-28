package tr.com.mkk.mks.rest.api.v1.async.other.model;

import java.math.BigDecimal;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class OthAsyncServiceResultResponse {

	@JsonProperty("responseCode")
	private String responseCode = null;

	@JsonProperty("responseDesc")
	private String responseDesc = null;

	@JsonProperty("referenceKey")
	private String referenceKey = null;

	@JsonProperty("processDate")
	private String processDate = null;

	@JsonProperty("memberId")
	private String memberId = null;

	@JsonProperty("serviceName")
	private String serviceName = null;

	@JsonProperty("orderId")
	private BigDecimal orderId = null;

	@JsonProperty("incomingDepotTransferType")
	private IncomingDepotTransferType incomingDepotTransferType = null;

	public OthAsyncServiceResultResponse responseCode(String responseCode) {
		this.responseCode = responseCode;
		return this;
	}
	
	public OthAsyncServiceResultResponse responseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
		return this;
	}
	
	public OthAsyncServiceResultResponse referenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
		return this;
	}
	
	public OthAsyncServiceResultResponse processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}
	
	public OthAsyncServiceResultResponse memberId(String memberId) {
		this.memberId = memberId;
		return this;
	}
	
	public OthAsyncServiceResultResponse orderId(BigDecimal orderId) {
		this.orderId = orderId;
		return this;
	}
	
	public OthAsyncServiceResultResponse incomingDepotTransferType(IncomingDepotTransferType incomingDepotTransferType) {
		this.incomingDepotTransferType = incomingDepotTransferType;
		return this;
	}

	/**
	 * Get responseCode
	 * 
	 * @return responseCode
	 **/
	@JsonProperty("responseCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[A-Z0-9]{3,5}")
	public String getResponseCode() {
		return responseCode;
	}

	/**
	 * Get responseDesc
	 * 
	 * @return responseDesc
	 **/
	@JsonProperty("responseDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "0-255")
	public String getResponseDesc() {
		return responseDesc;
	}

	/**
	 * Get referenceKey
	 * 
	 * @return referenceKey
	 **/
	@JsonProperty("referenceKey")
	@Schema(description = "0-100")
	public String getReferenceKey() {
		return referenceKey;
	}

	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(description = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getProcessDate() {
		return processDate;
	}

	/**
	 * Get memberId
	 * 
	 * @return memberId
	 **/
	@JsonProperty("memberId")
	@Schema(description = "[A-Z0-9]{3,8}")
	public String getMemberId() {
		return memberId;
	}

	/**
	 * Get serviceName
	 * 
	 * @return serviceName
	 **/
	@JsonProperty("serviceName")
	@Schema(description = "1-255")
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(description = "0-11")
	public BigDecimal getOrderId() {
		return orderId;
	}	

	/**
	 * Get incomingDepotTransferType
	 * 
	 * @return incomingDepotTransferType
	 **/
	@JsonProperty("incomingDepotTransferType")
	@Schema(description = "")
	public IncomingDepotTransferType getIncomingDepotTransferType() {
		return incomingDepotTransferType;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public void setResponseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
	}

	public void setReferenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public void setOrderId(BigDecimal orderId) {
		this.orderId = orderId;
	}

	public void setIncomingDepotTransferType(IncomingDepotTransferType incomingDepotTransferType) {
		this.incomingDepotTransferType = incomingDepotTransferType;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OthAsyncServiceResultResponse othAsyncServiceResultResponse = (OthAsyncServiceResultResponse) o;

		return Objects.equals(this.responseCode, othAsyncServiceResultResponse.responseCode)
				&& Objects.equals(this.responseDesc, othAsyncServiceResultResponse.responseDesc)
				&& Objects.equals(this.referenceKey, othAsyncServiceResultResponse.referenceKey)
				&& Objects.equals(this.processDate, othAsyncServiceResultResponse.processDate)
				&& Objects.equals(this.memberId, othAsyncServiceResultResponse.memberId)
				&& Objects.equals(this.serviceName, othAsyncServiceResultResponse.serviceName)
				&& Objects.equals(this.orderId, othAsyncServiceResultResponse.orderId) 
				&& Objects.equals(this.incomingDepotTransferType, othAsyncServiceResultResponse.incomingDepotTransferType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseCode, responseDesc, referenceKey, processDate, memberId, serviceName, orderId,
				incomingDepotTransferType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class OthAsyncServiceResultResponse {\n");

		sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
		sb.append("    responseDesc: ").append(toIndentedString(responseDesc)).append("\n");
		sb.append("    referenceKey: ").append(toIndentedString(referenceKey)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    memberId: ").append(toIndentedString(memberId)).append("\n");
		sb.append("    serviceName: ").append(toIndentedString(serviceName)).append("\n");
		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    incomingDepotTransferType: ").append(toIndentedString(incomingDepotTransferType)).append("\n");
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
