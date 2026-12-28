package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * ElusAsyncServiceResultResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-03-05T15:31:15.708826994Z[GMT]")
public class ElusAsyncServiceResultResponse {
	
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

	@JsonProperty("notifyEcIsinDetails")
	private NotifyEcIsinDetails notifyEcIsinDetails = null;

	@JsonProperty("notifyAppOrRefOfCancellation")
	private NotifyAppOrRefOfCancellation notifyAppOrRefOfCancellation = null;

	@JsonProperty("notifyFirstCancellation")
	private NotifyFirstCancellation notifyFirstCancellation = null;

	@JsonProperty("notifyElusConfirmNewExport")
	private NotifyElusConfirmNewExport notifyElusConfirmNewExport = null;

	public ElusAsyncServiceResultResponse responseCode(String responseCode) {
		this.responseCode = responseCode;
		return this;
	}

	/**
	 * Get responseCode
	 * 
	 * @return responseCode
	 **/
	@JsonProperty("responseCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 5)
	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public ElusAsyncServiceResultResponse responseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
		return this;
	}

	/**
	 * Get responseDesc
	 * 
	 * @return responseDesc
	 **/
	@JsonProperty("responseDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Size(max = 255)
	public String getResponseDesc() {
		return responseDesc;
	}

	public void setResponseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
	}

	public ElusAsyncServiceResultResponse referenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
		return this;
	}

	/**
	 * Get referenceKey
	 * 
	 * @return referenceKey
	 **/
	@JsonProperty("referenceKey")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Size(max = 100)
	public String getReferenceKey() {
		return referenceKey;
	}

	public void setReferenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
	}

	public ElusAsyncServiceResultResponse processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}

	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public ElusAsyncServiceResultResponse memberId(String memberId) {
		this.memberId = memberId;
		return this;
	}

	/**
	 * Get memberId
	 * 
	 * @return memberId
	 **/
	@JsonProperty("memberId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public ElusAsyncServiceResultResponse serviceName(String serviceName) {
		this.serviceName = serviceName;
		return this;
	}

	/**
	 * Get serviceName
	 * 
	 * @return serviceName
	 **/
	@JsonProperty("serviceName")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public ElusAsyncServiceResultResponse orderId(BigDecimal orderId) {
		this.orderId = orderId;
		return this;
	}

	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public BigDecimal getOrderId() {
		return orderId;
	}

	public void setOrderId(BigDecimal orderId) {
		this.orderId = orderId;
	}

	public ElusAsyncServiceResultResponse notifyEcIsinDetails(NotifyEcIsinDetails notifyEcIsinDetails) {
		this.notifyEcIsinDetails = notifyEcIsinDetails;
		return this;
	}

	/**
	 * Get notifyEcIsinDetails
	 * 
	 * @return notifyEcIsinDetails
	 **/
	@JsonProperty("notifyEcIsinDetails")
	@Schema(description = "")
	public NotifyEcIsinDetails getNotifyEcIsinDetails() {
		return notifyEcIsinDetails;
	}

	public void setNotifyEcIsinDetails(NotifyEcIsinDetails notifyEcIsinDetails) {
		this.notifyEcIsinDetails = notifyEcIsinDetails;
	}

	public ElusAsyncServiceResultResponse notifyAppOrRefOfCancellation(
			NotifyAppOrRefOfCancellation notifyAppOrRefOfCancellation) {
		this.notifyAppOrRefOfCancellation = notifyAppOrRefOfCancellation;
		return this;
	}

	/**
	 * Get notifyAppOrRefOfCancellation
	 * 
	 * @return notifyAppOrRefOfCancellation
	 **/
	@JsonProperty("notifyAppOrRefOfCancellation")
	@Schema(description = "")
	public NotifyAppOrRefOfCancellation getNotifyAppOrRefOfCancellation() {
		return notifyAppOrRefOfCancellation;
	}

	public void setNotifyAppOrRefOfCancellation(NotifyAppOrRefOfCancellation notifyAppOrRefOfCancellation) {
		this.notifyAppOrRefOfCancellation = notifyAppOrRefOfCancellation;
	}

	public ElusAsyncServiceResultResponse notifyFirstCancellation(NotifyFirstCancellation notifyFirstCancellation) {
		this.notifyFirstCancellation = notifyFirstCancellation;
		return this;
	}

	/**
	 * Get notifyFirstCancellation
	 * 
	 * @return notifyFirstCancellation
	 **/
	@JsonProperty("notifyFirstCancellation")
	@Schema(description = "")
	public NotifyFirstCancellation getNotifyFirstCancellation() {
		return notifyFirstCancellation;
	}

	public void setNotifyFirstCancellation(NotifyFirstCancellation notifyFirstCancellation) {
		this.notifyFirstCancellation = notifyFirstCancellation;
	}

	public ElusAsyncServiceResultResponse notifyElusConfirmNewExport(
			NotifyElusConfirmNewExport notifyElusConfirmNewExport) {
		this.notifyElusConfirmNewExport = notifyElusConfirmNewExport;
		return this;
	}

	/**
	 * Get notifyElusConfirmNewExport
	 * 
	 * @return notifyElusConfirmNewExport
	 **/
	@JsonProperty("notifyElusConfirmNewExport")
	@Schema(description = "")
	public NotifyElusConfirmNewExport getNotifyElusConfirmNewExport() {
		return notifyElusConfirmNewExport;
	}

	public void setNotifyElusConfirmNewExport(NotifyElusConfirmNewExport notifyElusConfirmNewExport) {
		this.notifyElusConfirmNewExport = notifyElusConfirmNewExport;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ElusAsyncServiceResultResponse asyncServiceResultResponse = (ElusAsyncServiceResultResponse) o;
		return Objects.equals(this.responseCode, asyncServiceResultResponse.responseCode)
				&& Objects.equals(this.responseDesc, asyncServiceResultResponse.responseDesc)
				&& Objects.equals(this.referenceKey, asyncServiceResultResponse.referenceKey)
				&& Objects.equals(this.processDate, asyncServiceResultResponse.processDate)
				&& Objects.equals(this.memberId, asyncServiceResultResponse.memberId)
				&& Objects.equals(this.serviceName, asyncServiceResultResponse.serviceName)
				&& Objects.equals(this.orderId, asyncServiceResultResponse.orderId)
				&& Objects.equals(this.notifyEcIsinDetails, asyncServiceResultResponse.notifyEcIsinDetails)
				&& Objects.equals(this.notifyAppOrRefOfCancellation, asyncServiceResultResponse.notifyAppOrRefOfCancellation)
				&& Objects.equals(this.notifyFirstCancellation, asyncServiceResultResponse.notifyFirstCancellation)
				&& Objects.equals(this.notifyElusConfirmNewExport, asyncServiceResultResponse.notifyElusConfirmNewExport);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseCode, responseDesc, referenceKey, processDate, memberId, serviceName, orderId,
				notifyEcIsinDetails, notifyAppOrRefOfCancellation, notifyFirstCancellation, notifyElusConfirmNewExport);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusAsyncServiceResultResponse {\n");

		sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
		sb.append("    responseDesc: ").append(toIndentedString(responseDesc)).append("\n");
		sb.append("    referenceKey: ").append(toIndentedString(referenceKey)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    memberId: ").append(toIndentedString(memberId)).append("\n");
		sb.append("    serviceName: ").append(toIndentedString(serviceName)).append("\n");
		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    notifyEcIsinDetails: ").append(toIndentedString(notifyEcIsinDetails)).append("\n");
		sb.append("    notifyAppOrRefOfCancellation: ").append(toIndentedString(notifyAppOrRefOfCancellation)).append("\n");
		sb.append("    notifyFirstCancellation: ").append(toIndentedString(notifyFirstCancellation)).append("\n");
		sb.append("    notifyElusConfirmNewExport: ").append(toIndentedString(notifyElusConfirmNewExport)).append("\n");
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
