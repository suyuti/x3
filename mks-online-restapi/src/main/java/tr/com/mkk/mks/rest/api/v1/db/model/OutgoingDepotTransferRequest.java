package tr.com.mkk.mks.rest.api.v1.db.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class OutgoingDepotTransferRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("memberCode")
	private String memberCode = null;
	
	@JsonProperty("senderAccNo")
	private String senderAccNo = null;
	
	@JsonProperty("receiverBankCode")
	private String receiverBankCode = null;
	
	@JsonProperty("receiverBankBranchCode")
	private String receiverBankBranchCode = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("depositoryCode")
	private String depositoryCode = null;
	
	@JsonProperty("purchasingDate")
	private String purchasingDate = null;
	
	@JsonProperty("receiverName")
	private String receiverName = null;
	
	@JsonProperty("purchasingCost")
	private String purchasingCost = null;
	
	@JsonProperty("receiverAccNo")
	private String receiverAccNo = null;
	
	@JsonProperty("explanation")
	private String explanation = null;
		
	public OutgoingDepotTransferRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public OutgoingDepotTransferRequest memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public OutgoingDepotTransferRequest senderAccNo(String senderAccNo) {
		this.senderAccNo = senderAccNo;
		return this;
	}
	
	public OutgoingDepotTransferRequest receiverBankCode(String receiverBankCode) {
		this.receiverBankCode = receiverBankCode;
		return this;
	}
	
	public OutgoingDepotTransferRequest receiverBankBranchCode(String receiverBankBranchCode) {
		this.receiverBankBranchCode = receiverBankBranchCode;
		return this;
	}
	
	public OutgoingDepotTransferRequest isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public OutgoingDepotTransferRequest amount(String amount) {
		this.amount = amount;
		return this;
	}
	
	public OutgoingDepotTransferRequest depositoryCode(String depositoryCode) {
		this.depositoryCode = depositoryCode;
		return this;
	}
	
	public OutgoingDepotTransferRequest purchasingDate(String purchasingDate) {
		this.purchasingDate = purchasingDate;
		return this;
	}
	
	public OutgoingDepotTransferRequest receiverName(String receiverName) {
		this.receiverName = receiverName;
		return this;
	}
	
	public OutgoingDepotTransferRequest purchasingCost(String purchasingCost) {
		this.purchasingCost = purchasingCost;
		return this;
	}
	
	public OutgoingDepotTransferRequest receiverAccNo(String receiverAccNo) {
		this.receiverAccNo = receiverAccNo;
		return this;
	}
	
	public OutgoingDepotTransferRequest explanation(String explanation) {
		this.explanation = explanation;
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
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * Get senderAccNo
	 * 
	 * @return senderAccNo
	 **/
	@JsonProperty("senderAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getSenderAccNo() {
		return senderAccNo;
	}
	
	/**
	 * Get receiverBankCode
	 * 
	 * @return receiverBankCode
	 **/
	@JsonProperty("receiverBankCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{4}$")
	public String getReceiverBankCode() {
		return receiverBankCode;
	}
	
	/**
	 * Get receiverBankBranchCode
	 * 
	 * @return receiverBankBranchCode
	 **/
	@JsonProperty("receiverBankBranchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{5}$")
	public String getReceiverBankBranchCode() {
		return receiverBankBranchCode;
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
	@Pattern(regexp="[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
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
	@Pattern(regexp="^[0-9]{1,18}$")
	public String getAmount() {
		return amount;
	}
	
	/**
	 * Get depositoryCode
	 * 
	 * @return depositoryCode
	 **/
	@JsonProperty("depositoryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{1,3}$")
	public String getDepositoryCode() {
		return depositoryCode;
	}
	
	/**
	 * Get purchasingDate
	 * 
	 * @return purchasingDate
	 **/
	@JsonProperty("purchasingDate")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[0-9]{8}$")
	public String getPurchasingDate() {
		return purchasingDate;
	}
	
	/**
	 * Get receiverName
	 * 
	 * @return receiverName
	 **/
	@JsonProperty("receiverName")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^.{1,39}$")
	public String getReceiverName() {
		return receiverName;
	}
	
	/**
	 * Get purchasingCost
	 * 
	 * @return purchasingCost
	 **/
	@JsonProperty("purchasingCost")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^([0-9]{1,15}([.][0-9]{1,2})?)?$")
	public String getPurchasingCost() {
		return purchasingCost;
	}
	
	/**
	 * Get receiverAccNo
	 * 
	 * @return receiverAccNo
	 **/
	@JsonProperty("receiverAccNo")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,26}$")
	public String getReceiverAccNo() {
		return receiverAccNo;
	}
	
	/**
	 * Get explanation
	 * 
	 * @return explanation
	 **/
	@JsonProperty("explanation")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^.{1,100}$")
	public String getExplanation() {
		return explanation;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}
	
	public void setSenderAccNo(String senderAccNo) {
		this.senderAccNo = senderAccNo;
	}
	
	public void setReceiverBankCode(String receiverBankCode) {
		this.receiverBankCode = receiverBankCode;
	}
	
	public void setReceiverBankBranchCode(String receiverBankBranchCode) {
		this.receiverBankBranchCode = receiverBankBranchCode;
	}
	
	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	public void setDepositoryCode(String depositoryCode) {
		this.depositoryCode = depositoryCode;
	}
	
	public void setPurchasingDate(String purchasingDate) {
		this.purchasingDate = purchasingDate;
	}
	
	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}
	
	public void setPurchasingCost(String purchasingCost) {
		this.purchasingCost = purchasingCost;
	}
	
	public void setReceiverAccNo(String receiverAccNo) {
		this.receiverAccNo = receiverAccNo;
	}
	
	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		OutgoingDepotTransferRequest outgoingDepotTransferRequest = (OutgoingDepotTransferRequest) o;
		return Objects.equals(this.requestHeader, outgoingDepotTransferRequest.requestHeader)
						&& Objects.equals(this.memberCode, outgoingDepotTransferRequest.memberCode)
						&& Objects.equals(this.senderAccNo, outgoingDepotTransferRequest.senderAccNo)
						&& Objects.equals(this.receiverBankCode, outgoingDepotTransferRequest.receiverBankCode)
						&& Objects.equals(this.receiverBankBranchCode, outgoingDepotTransferRequest.receiverBankBranchCode)
						&& Objects.equals(this.isin, outgoingDepotTransferRequest.isin)
						&& Objects.equals(this.amount, outgoingDepotTransferRequest.amount)
						&& Objects.equals(this.depositoryCode, outgoingDepotTransferRequest.depositoryCode)
						&& Objects.equals(this.purchasingDate, outgoingDepotTransferRequest.purchasingDate)
						&& Objects.equals(this.receiverName, outgoingDepotTransferRequest.receiverName)
						&& Objects.equals(this.purchasingCost, outgoingDepotTransferRequest.purchasingCost)
						&& Objects.equals(this.receiverAccNo, outgoingDepotTransferRequest.receiverAccNo) 
						&& Objects.equals(this.explanation, outgoingDepotTransferRequest.explanation);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, memberCode, senderAccNo, receiverBankCode, receiverBankBranchCode, isin,
				amount, depositoryCode, purchasingDate, receiverName, purchasingCost, receiverAccNo, explanation);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class OutgoingDepotTransferRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    senderAccNo: ").append(toIndentedString(senderAccNo)).append("\n");
		sb.append("    receiverBankCode: ").append(toIndentedString(receiverBankCode)).append("\n");
		sb.append("    receiverBankBranchCode: ").append(toIndentedString(receiverBankBranchCode)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    depositoryCode: ").append(toIndentedString(depositoryCode)).append("\n");
		sb.append("    purchasingDate: ").append(toIndentedString(purchasingDate)).append("\n");
		sb.append("    receiverName: ").append(toIndentedString(receiverName)).append("\n");
		sb.append("    purchasingCost: ").append(toIndentedString(purchasingCost)).append("\n");
		sb.append("    receiverAccNo: ").append(toIndentedString(receiverAccNo)).append("\n");
		sb.append("    explanation: ").append(toIndentedString(explanation)).append("\n");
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
