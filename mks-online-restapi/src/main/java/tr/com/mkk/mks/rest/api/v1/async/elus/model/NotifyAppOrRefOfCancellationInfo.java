package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * NotifyAppOrRefOfCancellationInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-07-06T11:22:14.516148951Z[GMT]")
public class NotifyAppOrRefOfCancellationInfo {

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	@JsonProperty("deliveredCommAmount")
	private String deliveredCommAmount = null;

	@JsonProperty("processType")
	private String processType = null;

	public NotifyAppOrRefOfCancellationInfo referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	public NotifyAppOrRefOfCancellationInfo deliveredCommAmount(String deliveredCommAmount) {
		this.deliveredCommAmount = deliveredCommAmount;
		return this;
	}

	/**
	 * Get referenceNo
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(description = "")
	public String getReferenceNo() {
		return referenceNo;
	}

	/**
	 * Get deliveredCommAmount
	 * 
	 * @return deliveredCommAmount
	 **/
	@JsonProperty("deliveredCommAmount")
	@Schema(description = "")
	public String getDeliveredCommAmount() {
		return deliveredCommAmount;
	}

	/**
	 * Get processType
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(description = "")
	public String getProcessType() {
		return processType;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public void setDeliveredCommAmount(String deliveredCommAmount) {
		this.deliveredCommAmount = deliveredCommAmount;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyAppOrRefOfCancellationInfo notifyAppOrRefOfCancellationInfo = (NotifyAppOrRefOfCancellationInfo) o;
		return Objects.equals(this.referenceNo, notifyAppOrRefOfCancellationInfo.referenceNo)
				&& Objects.equals(this.deliveredCommAmount, notifyAppOrRefOfCancellationInfo.deliveredCommAmount)
				&& Objects.equals(this.processType, notifyAppOrRefOfCancellationInfo.processType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(referenceNo, deliveredCommAmount, processType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyAppOrRefOfCancellationInfo {\n");

		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
		sb.append("    deliveredCommAmount: ").append(toIndentedString(deliveredCommAmount)).append("\n");
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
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
