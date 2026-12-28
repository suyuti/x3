package tr.com.mkk.mks.rest.api.v1.async.other.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class IncomingDepotTransferInfo {
	
	@JsonProperty("senderBankCode")
	private String senderBankCode = null;
	
	@JsonProperty("senderBankBranchCode")
	private String senderBankBranchCode = null;
	
	@JsonProperty("inquiryNumber")
	private String inquiryNumber = null;
	
	@JsonProperty("priority")
	private String priority = null;
	
	@JsonProperty("entranceTime")
	private String entranceTime = null;
	
	@JsonProperty("processTime")
	private String processTime = null;
		
	@JsonProperty("memberCode")
	private String memberCode = null;
	
	@JsonProperty("accountNumber")
	private String accountNumber = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("amount")
	private String amount = null;
	
	@JsonProperty("sourceDepositoryCode")
	private String sourceDepositoryCode = null;
	
	@JsonProperty("targetDepositoryCode")
	private String targetDepositoryCode = null;
	
	@JsonProperty("explanation")
	private String explanation = null;

	@JsonProperty("purchasingDate")
	private String purchasingDate = null;

	@JsonProperty("receiverName")
	private String receiverName = null;

	@JsonProperty("purchasingCost")
	private String purchasingCost = null;

	@JsonProperty("receiverAccNo")
	private String receiverAccNo = null;
	
	@JsonProperty("senders")
	private List<SenderInfo> senders = null;
	
	public IncomingDepotTransferInfo senderBankCode(String senderBankCode) {
		this.senderBankCode = senderBankCode;
		return this;
	}
	
	public IncomingDepotTransferInfo senderBankBranchCode(String senderBankBranchCode) {
		this.senderBankBranchCode = senderBankBranchCode;
		return this;
	}
	
	public IncomingDepotTransferInfo inquiryNumber(String inquiryNumber) {
		this.inquiryNumber = inquiryNumber;
		return this;
	}
	
	public IncomingDepotTransferInfo priority(String priority) {
		this.priority = priority;
		return this;
	}
	
	public IncomingDepotTransferInfo entranceTime(String entranceTime) {
		this.entranceTime = entranceTime;
		return this;
	}
	
	public IncomingDepotTransferInfo processTime(String processTime) {
		this.processTime = processTime;
		return this;
	}
	
	public IncomingDepotTransferInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public IncomingDepotTransferInfo accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}
	
	public IncomingDepotTransferInfo isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public IncomingDepotTransferInfo amount(String amount) {
		this.amount = amount;
		return this;
	}
	
	public IncomingDepotTransferInfo targetDepositoryCode(String targetDepositoryCode) {
		this.targetDepositoryCode = targetDepositoryCode;
		return this;
	}
	
	public IncomingDepotTransferInfo explanation(String explanation) {
		this.explanation = explanation;
		return this;
	}
	
	public IncomingDepotTransferInfo purchasingDate(String purchasingDate) {
		this.purchasingDate = purchasingDate;
		return this;
	}
	
	public IncomingDepotTransferInfo receiverName(String receiverName) {
		this.receiverName = receiverName;
		return this;
	}
	
	public IncomingDepotTransferInfo purchasingCost(String purchasingCost) {
		this.purchasingCost = purchasingCost;
		return this;
	}
	
	public IncomingDepotTransferInfo receiverAccNo(String receiverAccNo) {
		this.receiverAccNo = receiverAccNo;
		return this;
	}
	
	public IncomingDepotTransferInfo senders(List<SenderInfo> senders) {
		this.senders = senders;
		return this;
	}
	
	/**
	 * Get senderBankCode
	 * 
	 * @return senderBankCode
	 **/
	@JsonProperty("senderBankCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{4}")
	public String getSenderBankCode() {
		return senderBankCode;
	}
	
	/**
	 * Get senderBankBranchCode
	 * 
	 * @return senderBankBranchCode
	 **/
	@JsonProperty("senderBankBranchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{5}")
	public String getSenderBankBranchCode() {
		return senderBankBranchCode;
	}
	
	/**
	 * Get inquiryNumber
	 * 
	 * @return inquiryNumber
	 **/
	@JsonProperty("inquiryNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{7}")
	public String getInquiryNumber() {
		return inquiryNumber;
	}
	
	/**
	 * Get priority
	 * 
	 * @return priority
	 **/
	@JsonProperty("priority")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{1}")
	public String getPriority() {
		return priority;
	}
	
	/**
	 * Get entranceTime
	 * 
	 * @return entranceTime
	 **/
	@JsonProperty("entranceTime")
	@Schema(description = "(.){23}")
	public String getEntranceTime() {
		return entranceTime;
	}
	
	/**
	 * Get processTime
	 * 
	 * @return processTime
	 **/
	@JsonProperty("processTime")
	@Schema(description = "(.){23}")
	public String getProcessTime() {
		return processTime;
	}
	
	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[A-Z0-9]*{3,8}")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[A-Z0-9]*{1,15}")
	public String getAccountNumber() {
		return accountNumber;
	}
	
	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}
	
	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{1,18}")
	public String getAmount() {
		return amount;
	}
	
	/**
	 * Get sourceDepositoryCode
	 * 
	 * @return sourceDepositoryCode
	 **/
	@JsonProperty("sourceDepositoryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{1,3}")
	public String getSourceDepositoryCode() {
		return sourceDepositoryCode;
	}
	
	/**
	 * Get targetDepositoryCode
	 * 
	 * @return targetDepositoryCode
	 **/
	@JsonProperty("targetDepositoryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "[0-9]{1,3}")
	public String getTargetDepositoryCode() {
		return targetDepositoryCode;
	}
	
	/**
	 * Get explanation
	 * 
	 * @return explanation
	 **/
	@JsonProperty("explanation")
	@Schema(description = "((.){1,100})?")
	public String getExplanation() {
		return explanation;
	}
	
	/**
	 * Get purchasingDate
	 * 
	 * @return purchasingDate
	 **/
	@JsonProperty("purchasingDate")
	@Schema(description = "([0-9]{8})?")
	public String getPurchasingDate() {
		return purchasingDate;
	}
	
	/**
	 * Get receiverName
	 * 
	 * @return receiverName
	 **/
	@JsonProperty("receiverName")
	@Schema(description = "((.){1,39})?")
	public String getReceiverName() {
		return receiverName;
	}
	
	/**
	 * Get purchasingCost
	 * 
	 * @return purchasingCost
	 **/
	@JsonProperty("purchasingCost")
	@Schema(description = "([0-9]{1,15}([.][0-9]{1,2})?)?")
	public String getPurchasingCost() {
		return purchasingCost;
	}
	
	/**
	 * Get receiverAccNo
	 * 
	 * @return receiverAccNo
	 **/
	@JsonProperty("receiverAccNo")
	@Schema(description = "([A-Z0-9]{1,26})?")
	public String getReceiverAccNo() {
		return receiverAccNo;
	}
	
	/**
	 * Get senders
	 * 
	 * @return senders
	 **/
	@JsonProperty("senders")
	@Schema(description = "")
	public List<SenderInfo> getSenders() {
		return senders;
	}

	public void setSenderBankCode(String senderBankCode) {
		this.senderBankCode = senderBankCode;
	}

	public void setSenderBankBranchCode(String senderBankBranchCode) {
		this.senderBankBranchCode = senderBankBranchCode;
	}

	public void setInquiryNumber(String inquiryNumber) {
		this.inquiryNumber = inquiryNumber;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public void setEntranceTime(String entranceTime) {
		this.entranceTime = entranceTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public void setSourceDepositoryCode(String sourceDepositoryCode) {
		this.sourceDepositoryCode = sourceDepositoryCode;
	}

	public void setTargetDepositoryCode(String targetDepositoryCode) {
		this.targetDepositoryCode = targetDepositoryCode;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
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

	public void setSenders(List<SenderInfo> senders) {
		this.senders = senders;
	}
	

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		IncomingDepotTransferInfo incomingDepotTransferType = (IncomingDepotTransferInfo) o;
		return Objects.equals(this.senderBankCode, incomingDepotTransferType.senderBankCode)
				&& Objects.equals(this.senderBankBranchCode, incomingDepotTransferType.senderBankBranchCode)
				&& Objects.equals(this.inquiryNumber, incomingDepotTransferType.inquiryNumber)
				&& Objects.equals(this.priority, incomingDepotTransferType.priority)
				&& Objects.equals(this.entranceTime, incomingDepotTransferType.entranceTime)
				&& Objects.equals(this.processTime, incomingDepotTransferType.processTime)
				&& Objects.equals(this.memberCode, incomingDepotTransferType.memberCode)
				&& Objects.equals(this.accountNumber, incomingDepotTransferType.accountNumber)
				&& Objects.equals(this.isin, incomingDepotTransferType.isin)
				&& Objects.equals(this.amount, incomingDepotTransferType.amount)
				&& Objects.equals(this.sourceDepositoryCode, incomingDepotTransferType.sourceDepositoryCode)
				&& Objects.equals(this.targetDepositoryCode, incomingDepotTransferType.targetDepositoryCode)
				&& Objects.equals(this.explanation, incomingDepotTransferType.explanation)
				&& Objects.equals(this.purchasingDate, incomingDepotTransferType.purchasingDate)
				&& Objects.equals(this.receiverName, incomingDepotTransferType.receiverName)
				&& Objects.equals(this.purchasingCost, incomingDepotTransferType.purchasingCost)
				&& Objects.equals(this.receiverAccNo, incomingDepotTransferType.receiverAccNo)
				&& Objects.equals(this.senders, incomingDepotTransferType.senders);
	}

	@Override
	public int hashCode() {
		return Objects.hash(senderBankCode, senderBankBranchCode, inquiryNumber, priority, entranceTime, processTime,
				memberCode, accountNumber, isin, amount, sourceDepositoryCode, targetDepositoryCode, explanation,
				purchasingDate, receiverName, purchasingCost, receiverAccNo, senders);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IncomingDepotTransferInfo {\n");

		sb.append("    senderBankCode: ").append(toIndentedString(senderBankCode)).append("\n");
		sb.append("    senderBankBranchCode: ").append(toIndentedString(senderBankBranchCode)).append("\n");
		sb.append("    inquiryNumber: ").append(toIndentedString(inquiryNumber)).append("\n");
		sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
		sb.append("    entranceTime: ").append(toIndentedString(entranceTime)).append("\n");
		sb.append("    processTime: ").append(toIndentedString(processTime)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    sourceDepositoryCode: ").append(toIndentedString(sourceDepositoryCode)).append("\n");
		sb.append("    targetDepositoryCode: ").append(toIndentedString(targetDepositoryCode)).append("\n");
		sb.append("    explanation: ").append(toIndentedString(explanation)).append("\n");
		sb.append("    purchasingDate: ").append(toIndentedString(purchasingDate)).append("\n");
		sb.append("    receiverName: ").append(toIndentedString(receiverName)).append("\n");
		sb.append("    purchasingCost: ").append(toIndentedString(purchasingCost)).append("\n");
		sb.append("    receiverAccNo: ").append(toIndentedString(receiverAccNo)).append("\n");
		sb.append("    senders: ").append(toIndentedString(senders)).append("\n");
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
