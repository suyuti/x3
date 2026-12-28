package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class DistressProcessRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("processType")
	private String processType = null;

	@JsonProperty("levyDistressFileNo")
	private String levyDistressFileNo = null;

	@JsonProperty("levyDistressNotifyAgency")
	private String levyDistressNotifyAgency = null;

	@JsonProperty("fileNo")
	private String fileNo = null;

	@JsonProperty("notifyAgency")
	private String notifyAgency = null;

	@JsonProperty("totalDebts")
	private String totalDebts = null;

	@JsonProperty("order")
	private String order = null;

	@JsonProperty("levyDistressCause")
	private String levyDistressCause = null;
	
	@JsonProperty("distInvsRegNo")
	private String distInvsRegNo = null;
	
	@JsonProperty("explanation")
	private String explanation = null;

	@JsonProperty("distressRecs")
	private List<Distress> distressRecs = null;
		
	public DistressProcessRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	public DistressProcessRequest processType(String processType) {
		this.processType = processType;
		return this;
	}

	public DistressProcessRequest levyDistressFileNo(String levyDistressFileNo) {
		this.levyDistressFileNo = levyDistressFileNo;
		return this;
	}

	public DistressProcessRequest levyDistressNotifyAgency(String levyDistressNotifyAgency) {
		this.levyDistressNotifyAgency = levyDistressNotifyAgency;
		return this;
	}

	public DistressProcessRequest fileNo(String fileNo) {
		this.fileNo = fileNo;
		return this;
	}

	public DistressProcessRequest notifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
		return this;
	}

	public DistressProcessRequest totalDebts(String totalDebts) {
		this.totalDebts = totalDebts;
		return this;
	}

	public DistressProcessRequest order(String order) {
		this.order = order;
		return this;
	}

	public DistressProcessRequest levyDistressCause(String levyDistressCause) {
		this.levyDistressCause = levyDistressCause;
		return this;
	}
	
	public DistressProcessRequest distInvsRegNo(String distInvsRegNo) {
		this.distInvsRegNo = distInvsRegNo;
		return this;
	}

	public DistressProcessRequest explanation(String explanation) {
		this.explanation = explanation;
		return this;
	}

	public DistressProcessRequest distressRecs(List<Distress> distressRecs) {
		this.distressRecs = distressRecs;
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
	 * Get processType
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^(1|2)$")
	public String getProcessType() {
		return processType;
	}

	/**
	 * Get levyDistressFileNo
	 * 
	 * @return levyDistressFileNo
	 **/
	@JsonProperty("levyDistressFileNo")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^(.){1,50}$")
	public String getLevyDistressFileNo() {
		return levyDistressFileNo;
	}

	/**
	 * Get levyDistressNotifyAgency
	 * 
	 * @return levyDistressNotifyAgency
	 **/
	@JsonProperty("levyDistressNotifyAgency")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^(.){1,100}$")
	public String getLevyDistressNotifyAgency() {
		return levyDistressNotifyAgency;
	}

	/**
	 * Get fileNo
	 * 
	 * @return fileNo
	 **/
	@JsonProperty("fileNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="(.){1,50}$")
	public String getFileNo() {
		return fileNo;
	}

	/**
	 * Get notifyAgency
	 * 
	 * @return notifyAgency
	 **/
	@JsonProperty("notifyAgency")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "((.){1,100})?")
	public String getNotifyAgency() {
		return notifyAgency;
	}

	/**
	 * Get totalDebts
	 * 
	 * @return totalDebts
	 **/
	@JsonProperty("totalDebts")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^(0|[1-9]\\d{0,16})(\\.\\d{1,2})?$")
	public String getTotalDebts() {
		return totalDebts;
	}

	/**
	 * Get order
	 * 
	 * @return order
	 **/
	@JsonProperty("order")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^(A|C|P|H)$")
	public String getOrder() {
		return order;
	}

	/**
	 * Get levyDistressCause
	 * 
	 * @return levyDistressCause
	 **/
	@JsonProperty("levyDistressCause")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^(A|C|P)$")
	public String getLevyDistressCause() {
		return levyDistressCause;
	}
	
	/**
	 * Get distInvsRegNo
	 * 
	 * @return distInvsRegNo
	 **/
	@JsonProperty("distInvsRegNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[0-9]{8}$")
	public String getDistInvsRegNo() {
		return distInvsRegNo;
	}

	/**
	 * Get explanation
	 * 
	 * @return explanation
	 **/
	@JsonProperty("explanation")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "((.){1,100})?")
	public String getExplanation() {
		return explanation;
	}

	/**
	 * Get distressRecs
	 * 
	 * @return distressRecs
	 **/
	@JsonProperty("distressRecs")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	public List<Distress> getDistressRecs() {
		return distressRecs;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public void setLevyDistressFileNo(String levyDistressFileNo) {
		this.levyDistressFileNo = levyDistressFileNo;
	}

	public void setLevyDistressNotifyAgency(String levyDistressNotifyAgency) {
		this.levyDistressNotifyAgency = levyDistressNotifyAgency;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public void setNotifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
	}

	public void setTotalDebts(String totalDebts) {
		this.totalDebts = totalDebts;
	}

	public void setOrder(String order) {
		this.order = order;
	}

	public void setLevyDistressCause(String levyDistressCause) {
		this.levyDistressCause = levyDistressCause;
	}
	
	public void setDistInvsRegNo(String distInvsRegNo) {
		this.distInvsRegNo = distInvsRegNo;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public void setDistressRecs(List<Distress> distressRecs) {
		this.distressRecs = distressRecs;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		DistressProcessRequest distressProcessRequest = (DistressProcessRequest) o;
		return Objects.equals(this.requestHeader, distressProcessRequest.requestHeader)
				&& Objects.equals(this.processType, distressProcessRequest.processType)
				&& Objects.equals(this.levyDistressFileNo, distressProcessRequest.levyDistressFileNo)
				&& Objects.equals(this.levyDistressNotifyAgency, distressProcessRequest.levyDistressNotifyAgency)
				&& Objects.equals(this.fileNo, distressProcessRequest.fileNo)
				&& Objects.equals(this.notifyAgency, distressProcessRequest.notifyAgency)
				&& Objects.equals(this.totalDebts, distressProcessRequest.totalDebts)
				&& Objects.equals(this.order, distressProcessRequest.order)
				&& Objects.equals(this.levyDistressCause, distressProcessRequest.levyDistressCause)
				&& Objects.equals(this.distInvsRegNo, distressProcessRequest.distInvsRegNo)
				&& Objects.equals(this.explanation, distressProcessRequest.explanation)
				&& Objects.equals(this.distressRecs, distressProcessRequest.distressRecs);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, processType, levyDistressFileNo, levyDistressNotifyAgency, fileNo,
				notifyAgency, totalDebts, order, levyDistressCause, distInvsRegNo, explanation, distressRecs);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DistressProcessRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    levyDistressFileNo: ").append(toIndentedString(levyDistressFileNo)).append("\n");
		sb.append("    levyDistressNotifyAgency: ").append(toIndentedString(levyDistressNotifyAgency)).append("\n");
		sb.append("    fileNo: ").append(toIndentedString(fileNo)).append("\n");
		sb.append("    notifyAgency: ").append(toIndentedString(notifyAgency)).append("\n");
		sb.append("    totalDebts: ").append(toIndentedString(totalDebts)).append("\n");
		sb.append("    order: ").append(toIndentedString(order)).append("\n");
		sb.append("    levyDistressCause: ").append(toIndentedString(levyDistressCause)).append("\n");
		sb.append("    distInvsRegNo: ").append(toIndentedString(distInvsRegNo)).append("\n");
		sb.append("    explanation: ").append(toIndentedString(explanation)).append("\n");
		sb.append("    distressRecs: ").append(toIndentedString(distressRecs)).append("\n");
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
