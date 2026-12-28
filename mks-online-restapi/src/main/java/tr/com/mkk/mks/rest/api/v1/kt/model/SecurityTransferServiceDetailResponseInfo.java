package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.math.BigDecimal;
import java.util.Objects;

public class SecurityTransferServiceDetailResponseInfo {

	private String processType;
	private String processDate;
	private String valueDate;
	private String sendMemberCode;
	private String sendAccNo;
	private String sendSubAccNo;
	private String sendInvRefNo;
	private String sendMemberDesc;
	private String sendInvsDesc;
	private String rcvMemberCode;
	private String rcvAccNo;
	private String rcvSubAccNo;
	private String rcvInvsName;
	private String rcvInvsSurname;
	private String rcvInvsTitle;
	private String rcvInvsRegNo;
	private String mic;
	private String isin;
	private String secAddDefCode;
	private BigDecimal amount;
	private BigDecimal actualAmount;
	private String reasonCode;
	private String earliestExecutionTime;
	private String expiryDate;
	private String lastExecutionTime;
	private Integer priority;
	private String refuseReason;
	private String purchasingDate;
	private BigDecimal purchasingCost;
	private String sendInvsTaxNo;
	private BigDecimal taxRate;
	private String partialTrans;

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getValueDate() {
		return valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	public String getSendMemberCode() {
		return sendMemberCode;
	}

	public void setSendMemberCode(String sendMemberCode) {
		this.sendMemberCode = sendMemberCode;
	}

	public String getSendAccNo() {
		return sendAccNo;
	}

	public void setSendAccNo(String sendAccNo) {
		this.sendAccNo = sendAccNo;
	}

	public String getSendSubAccNo() {
		return sendSubAccNo;
	}

	public void setSendSubAccNo(String sendSubAccNo) {
		this.sendSubAccNo = sendSubAccNo;
	}

	public String getSendInvRefNo() {
		return sendInvRefNo;
	}

	public void setSendInvRefNo(String sendInvRefNo) {
		this.sendInvRefNo = sendInvRefNo;
	}

	public String getSendMemberDesc() {
		return sendMemberDesc;
	}

	public void setSendMemberDesc(String sendMemberDesc) {
		this.sendMemberDesc = sendMemberDesc;
	}

	public String getSendInvsDesc() {
		return sendInvsDesc;
	}

	public void setSendInvsDesc(String sendInvsDesc) {
		this.sendInvsDesc = sendInvsDesc;
	}

	public String getRcvMemberCode() {
		return rcvMemberCode;
	}

	public void setRcvMemberCode(String rcvMemberCode) {
		this.rcvMemberCode = rcvMemberCode;
	}

	public String getRcvAccNo() {
		return rcvAccNo;
	}

	public void setRcvAccNo(String rcvAccNo) {
		this.rcvAccNo = rcvAccNo;
	}

	public String getRcvSubAccNo() {
		return rcvSubAccNo;
	}

	public void setRcvSubAccNo(String rcvSubAccNo) {
		this.rcvSubAccNo = rcvSubAccNo;
	}

	public String getRcvInvsName() {
		return rcvInvsName;
	}

	public void setRcvInvsName(String rcvInvsName) {
		this.rcvInvsName = rcvInvsName;
	}

	public String getRcvInvsSurname() {
		return rcvInvsSurname;
	}

	public void setRcvInvsSurname(String rcvInvsSurname) {
		this.rcvInvsSurname = rcvInvsSurname;
	}

	public String getRcvInvsTitle() {
		return rcvInvsTitle;
	}

	public void setRcvInvsTitle(String rcvInvsTitlle) {
		this.rcvInvsTitle = rcvInvsTitlle;
	}

	public String getRcvInvsRegNo() {
		return rcvInvsRegNo;
	}

	public void setRcvInvsRegNo(String rcvInvsRegNo) {
		this.rcvInvsRegNo = rcvInvsRegNo;
	}

	public String getMic() {
		return mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getSecAddDefCode() {
		return secAddDefCode;
	}

	public void setSecAddDefCode(String secAddDefCode) {
		this.secAddDefCode = secAddDefCode;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getReasonCode() {
		return reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}

	public String getEarliestExecutionTime() {
		return earliestExecutionTime;
	}

	public void setEarliestExecutionTime(String earliestExecutionTime) {
		this.earliestExecutionTime = earliestExecutionTime;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getLastExecutionTime() {
		return lastExecutionTime;
	}

	public void setLastExecutionTime(String lastExecutionTime) {
		this.lastExecutionTime = lastExecutionTime;
	}

	
	public Integer getPriority() {
		return priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public String getPurchasingDate() {
		return purchasingDate;
	}

	public void setPurchasingDate(String purchasingDate) {
		this.purchasingDate = purchasingDate;
	}

	public BigDecimal getPurchasingCost() {
		return purchasingCost;
	}

	public void setPurchasingCost(BigDecimal purchasingCost) {
		this.purchasingCost = purchasingCost;
	}

	public BigDecimal getTaxRate() {
		return taxRate;
	}

	public void setTaxRate(BigDecimal taxRate) {
		this.taxRate = taxRate;
	}

	public String getPartialTrans() {
		return partialTrans;
	}

	public void setPartialTrans(String partialTrans) {
		this.partialTrans = partialTrans;
	}

	public String getRefuseReason() {
		return refuseReason;
	}

	public void setRefuseReason(String refuseReason) {
		this.refuseReason = refuseReason;
	}

	public BigDecimal getActualAmount() {
		return actualAmount;
	}

	public void setActualAmount(BigDecimal actualAmount) {
		this.actualAmount = actualAmount;
	}

	public String getSendInvsTaxNo() {
		return sendInvsTaxNo;
	}

	public void setSendInvsTaxNo(String sendInvsTaxNo) {
		this.sendInvsTaxNo = sendInvsTaxNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceDetailResponseInfo securityTransferServiceStatusDetailResponseInfo = (SecurityTransferServiceDetailResponseInfo) o;
		return Objects.equals(this.processType, securityTransferServiceStatusDetailResponseInfo.processType)
						&& Objects.equals(this.processDate, securityTransferServiceStatusDetailResponseInfo.processDate)
						&& Objects.equals(this.valueDate, securityTransferServiceStatusDetailResponseInfo.valueDate)
						&& Objects.equals(this.sendMemberCode,
										securityTransferServiceStatusDetailResponseInfo.sendMemberCode)
						&& Objects.equals(this.sendAccNo, securityTransferServiceStatusDetailResponseInfo.sendAccNo)
						&& Objects.equals(this.sendSubAccNo,
										securityTransferServiceStatusDetailResponseInfo.sendSubAccNo)
						&& Objects.equals(this.sendInvRefNo,
										securityTransferServiceStatusDetailResponseInfo.sendInvRefNo)
						&& Objects.equals(this.sendMemberDesc,
										securityTransferServiceStatusDetailResponseInfo.sendMemberDesc)
						&& Objects.equals(this.sendInvsDesc,
										securityTransferServiceStatusDetailResponseInfo.sendInvsDesc)
						&& Objects.equals(this.rcvMemberCode,
										securityTransferServiceStatusDetailResponseInfo.rcvMemberCode)
						&& Objects.equals(this.rcvAccNo, securityTransferServiceStatusDetailResponseInfo.rcvAccNo)
						&& Objects.equals(this.rcvSubAccNo, securityTransferServiceStatusDetailResponseInfo.rcvSubAccNo)
						&& Objects.equals(this.rcvInvsName, securityTransferServiceStatusDetailResponseInfo.rcvInvsName)
						&& Objects.equals(this.rcvInvsSurname,
										securityTransferServiceStatusDetailResponseInfo.rcvInvsSurname)
						&& Objects.equals(this.rcvInvsTitle,
										securityTransferServiceStatusDetailResponseInfo.rcvInvsTitle)
						&& Objects.equals(this.rcvInvsRegNo,
										securityTransferServiceStatusDetailResponseInfo.rcvInvsRegNo)
						&& Objects.equals(this.mic, securityTransferServiceStatusDetailResponseInfo.mic)
						&& Objects.equals(this.isin, securityTransferServiceStatusDetailResponseInfo.isin)
						&& Objects.equals(this.secAddDefCode,
										securityTransferServiceStatusDetailResponseInfo.secAddDefCode)
						&& Objects.equals(this.amount, securityTransferServiceStatusDetailResponseInfo.amount)
						&& Objects.equals(this.actualAmount,
										securityTransferServiceStatusDetailResponseInfo.actualAmount)
						&& Objects.equals(this.reasonCode, securityTransferServiceStatusDetailResponseInfo.reasonCode)
						&& Objects.equals(this.earliestExecutionTime,
										securityTransferServiceStatusDetailResponseInfo.earliestExecutionTime)
						&& Objects.equals(this.expiryDate, securityTransferServiceStatusDetailResponseInfo.expiryDate)
						&& Objects.equals(this.lastExecutionTime,
										securityTransferServiceStatusDetailResponseInfo.lastExecutionTime)
						&& Objects.equals(this.priority, securityTransferServiceStatusDetailResponseInfo.priority)
						&& Objects.equals(this.refuseReason,
										securityTransferServiceStatusDetailResponseInfo.refuseReason)
						&& Objects.equals(this.purchasingDate,
										securityTransferServiceStatusDetailResponseInfo.purchasingDate)
						&& Objects.equals(this.purchasingCost,
										securityTransferServiceStatusDetailResponseInfo.purchasingCost)
						&& Objects.equals(this.sendInvsTaxNo,
										securityTransferServiceStatusDetailResponseInfo.sendInvsTaxNo)
						&& Objects.equals(this.taxRate, securityTransferServiceStatusDetailResponseInfo.taxRate)
						&& Objects.equals(this.partialTrans,
										securityTransferServiceStatusDetailResponseInfo.partialTrans);
	}

	@Override
	public int hashCode() {
		return Objects.hash(processType, processDate, valueDate, sendMemberCode, sendAccNo, sendSubAccNo, sendInvRefNo,
						sendMemberDesc, sendInvsDesc, rcvMemberCode, rcvAccNo, rcvSubAccNo, rcvInvsName,
						rcvInvsSurname, rcvInvsTitle, rcvInvsRegNo, mic, isin, secAddDefCode, amount, actualAmount,
						reasonCode, earliestExecutionTime, expiryDate, lastExecutionTime, priority, refuseReason,
						purchasingDate, purchasingCost, sendInvsTaxNo, taxRate, partialTrans);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusDetailResponseInfo {\n");

		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    valueDate: ").append(toIndentedString(valueDate)).append("\n");
		sb.append("    sendMemberCode: ").append(toIndentedString(sendMemberCode)).append("\n");
		sb.append("    sendAccNo: ").append(toIndentedString(sendAccNo)).append("\n");
		sb.append("    sendSubAccNo: ").append(toIndentedString(sendSubAccNo)).append("\n");
		sb.append("    sendInvRefNo: ").append(toIndentedString(sendInvRefNo)).append("\n");
		sb.append("    sendMemberDesc: ").append(toIndentedString(sendMemberDesc)).append("\n");
		sb.append("    sendInvsDesc: ").append(toIndentedString(sendInvsDesc)).append("\n");
		sb.append("    rcvMemberCode: ").append(toIndentedString(rcvMemberCode)).append("\n");
		sb.append("    rcvAccNo: ").append(toIndentedString(rcvAccNo)).append("\n");
		sb.append("    rcvSubAccNo: ").append(toIndentedString(rcvSubAccNo)).append("\n");
		sb.append("    rcvInvsName: ").append(toIndentedString(rcvInvsName)).append("\n");
		sb.append("    rcvInvsSurname: ").append(toIndentedString(rcvInvsSurname)).append("\n");
		sb.append("    rcvInvsTitle: ").append(toIndentedString(rcvInvsTitle)).append("\n");
		sb.append("    rcvInvsRegNo: ").append(toIndentedString(rcvInvsRegNo)).append("\n");
		sb.append("    mic: ").append(toIndentedString(mic)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    secAddDefCode: ").append(toIndentedString(secAddDefCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    actualAmount: ").append(toIndentedString(actualAmount)).append("\n");
		sb.append("    reasonCode: ").append(toIndentedString(reasonCode)).append("\n");
		sb.append("    earliestExecutionTime: ").append(toIndentedString(earliestExecutionTime)).append("\n");
		sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
		sb.append("    lastExecutionTime: ").append(toIndentedString(lastExecutionTime)).append("\n");
		sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
		sb.append("    refuseReason: ").append(toIndentedString(refuseReason)).append("\n");
		sb.append("    purchasingDate: ").append(toIndentedString(purchasingDate)).append("\n");
		sb.append("    purchasingCost: ").append(toIndentedString(purchasingCost)).append("\n");
		sb.append("    sendInvsTaxNo: ").append(toIndentedString(sendInvsTaxNo)).append("\n");
		sb.append("    taxRate: ").append(toIndentedString(taxRate)).append("\n");
		sb.append("    partialTrans: ").append(toIndentedString(partialTrans)).append("\n");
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
