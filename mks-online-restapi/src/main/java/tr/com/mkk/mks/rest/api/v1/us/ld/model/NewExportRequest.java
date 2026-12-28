package tr.com.mkk.mks.rest.api.v1.us.ld.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class NewExportRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("lwMemberCode")
	private String lwMemberCode = null;
	
	@JsonProperty("lwBranchCode")
	private String lwBranchCode = null;
	
	@JsonProperty("instCode")
	private String instCode = null;
	
	@JsonProperty("invsAccNo")
	private String invsAccNo = null;
	
	@JsonProperty("depositMernisTaxNo")
	private String depositMernisTaxNo = null;
	
	@JsonProperty("custodyType")
	private String custodyType = null;
	
	@JsonProperty("depositDate")
	private String depositDate = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("reason")
	private String reason = null;
	
	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("appFlag")
	private String appFlag = null;
	
	@JsonProperty("analyses")
	private List<Analyse> analyses = null;
		
	public NewExportRequest requestHeader(RequestHeader requestHeader) {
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
	
	public NewExportRequest lwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
		return this;
	}
	
	/**
	 * Get lwMemberCode
	 * 
	 * @return lwMemberCode
	 **/
	@JsonProperty("lwMemberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}
	
	
	public NewExportRequest lwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
		return this;
	}
	
	/**
	 * Get lwBranchCode
	 * 
	 * @return lwBranchCode
	 **/
	@JsonProperty("lwBranchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getLwBranchCode() {
		return lwBranchCode;
	}

	public void setLwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
	}
		
	public NewExportRequest instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}
	
	/**
	 * Get instCode
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	public String getInstCode() {
		return instCode;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}
	
	public NewExportRequest invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}
	
	/**
	 * Get invsAccNo
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getInvsAccNo() {
		return invsAccNo;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}
	
	public NewExportRequest depositMernisTaxNo(String depositMernisTaxNo) {
		this.depositMernisTaxNo = depositMernisTaxNo;
		return this;
	}
	
	/**
	 * Get depositMernisTaxNo
	 * 
	 * @return depositMernisTaxNo
	 **/
	@JsonProperty("depositMernisTaxNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{10,11}$")
	public String getDepositMernisTaxNo() {
		return depositMernisTaxNo;
	}

	public void setDepositMernisTaxNo(String depositMernisTaxNo) {
		this.depositMernisTaxNo = depositMernisTaxNo;
	}
	
	public NewExportRequest custodyType(String custodyType) {
		this.custodyType = custodyType;
		return this;
	}
	
	/**
	 * Get custodyType
	 * 
	 * @return custodyType
	 **/
	@JsonProperty("custodyType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^[A|K]{1}$")
	public String getCustodyType() {
		return custodyType;
	}

	public void setCustodyType(String custodyType) {
		this.custodyType = custodyType;
	}
	
	public NewExportRequest depositDate(String depositDate) {
		this.depositDate = depositDate;
		return this;
	}
	
	/**
	 * Get depositDate
	 * 
	 * @return depositDate
	 **/
	@JsonProperty("depositDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{8}$")
	public String getDepositDate() {
		return depositDate;
	}

	public void setDepositDate(String depositDate) {
		this.depositDate = depositDate;
	}
	
	public NewExportRequest isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public NewExportRequest reason(String reason) {
		this.reason = reason;
		return this;
	}
	
	/**
	 * Get reason
	 * 
	 * @return reason
	 **/
	@JsonProperty("reason")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="[1]")
	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	
	public NewExportRequest amount(String amount) {
		this.amount = amount;
		return this;
	}
	
	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="[0-9]{1,17}([.][0-9]{1,3})?")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	public NewExportRequest appFlag(String appFlag) {
		this.appFlag = appFlag;
		return this;
	}
	
	/**
	 * Get appFlag
	 * (Opsiyonel alan : Y gönderildiği durumda işlem GR statüsünde kalır.)
	 * @return appFlag
	 **/
	@JsonProperty("appFlag")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^[Y]{1}$")
	public String getAppFlag() {
		return appFlag;
	}

	public void setAppFlag(String appFlag) {
		this.appFlag = appFlag;
	}
		
	public NewExportRequest analyses (List<Analyse> analyses) {
		this.analyses = analyses;
		return this;
	}
	
	/**
	 * Get analyses
	 * 
	 * @return analyses
	 **/
	@JsonProperty("analyses")
	@Schema(description = "")
	public List<Analyse> getAnalyses() {
		return analyses;
	}

	public void setAnalyses(List<Analyse> analyses) {
		this.analyses = analyses;
	}
	
	
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		NewExportRequest newExportRequest = (NewExportRequest) o;
		return Objects.equals(this.requestHeader, newExportRequest.requestHeader)
						&& Objects.equals(this.lwMemberCode, newExportRequest.lwMemberCode)
						&& Objects.equals(this.lwBranchCode, newExportRequest.lwBranchCode)
						&& Objects.equals(this.instCode, newExportRequest.instCode)
						&& Objects.equals(this.invsAccNo, newExportRequest.invsAccNo)
						&& Objects.equals(this.depositMernisTaxNo, newExportRequest.depositMernisTaxNo)
						&& Objects.equals(this.custodyType, newExportRequest.custodyType)
						&& Objects.equals(this.depositDate, newExportRequest.depositDate)
						&& Objects.equals(this.isin, newExportRequest.isin)
						&& Objects.equals(this.reason, newExportRequest.reason)
						&& Objects.equals(this.amount, newExportRequest.amount)
						&& Objects.equals(this.appFlag, newExportRequest.appFlag)
						&& Objects.equals(this.analyses, newExportRequest.analyses);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, lwMemberCode, lwBranchCode, instCode, invsAccNo, depositMernisTaxNo,
				custodyType, depositDate, isin, reason, amount, appFlag, analyses);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NewExportRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
		sb.append("    lwBranchCode: ").append(toIndentedString(lwBranchCode)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
		sb.append("    depositMernisTaxNo: ").append(toIndentedString(depositMernisTaxNo)).append("\n");
		sb.append("    custodyType: ").append(toIndentedString(custodyType)).append("\n");
		sb.append("    depositDate: ").append(toIndentedString(depositDate)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    appFlag: ").append(toIndentedString(appFlag)).append("\n");
		sb.append("    analyses: ").append(toIndentedString(analyses)).append("\n");	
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
