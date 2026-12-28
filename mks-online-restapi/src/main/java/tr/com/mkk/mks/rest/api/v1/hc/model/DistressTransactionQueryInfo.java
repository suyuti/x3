package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

public class DistressTransactionQueryInfo {

	private String processType = null;
	private String registryNumber = null;
	private String name = null;
	private String surname = null;
	private String title = null;
	private String notifyAgency = null;
	private String fileNo = null;
	private String notificationDate = null;
	private String distressAmount = null;
	private String memberCode = null;
	private String accountNumber = null;
	private String subAccount = null;
	private String reason = null;
	private String mic = null;
	private String isin = null;
	private String addDefCode = null;
	private String transDate = null;
	private String realizedAmount = null;
	private String securityPrice = null;	
	private String priceDate = null;
	private String amountTL = null;	
	private String transactionReason = null;	
	private String distReason = null;
	
	public DistressTransactionQueryInfo processType(String processType) {
		this.processType = processType;
		return this;
	}
	
	public DistressTransactionQueryInfo registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}
	
	public DistressTransactionQueryInfo name(String name) {
		this.name = name;
		return this;
	}
	
	public DistressTransactionQueryInfo surname(String surname) {
		this.surname = surname;
		return this;
	}
	
	public DistressTransactionQueryInfo title(String title) {
		this.title = title;
		return this;
	}
	
	public DistressTransactionQueryInfo notifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
		return this;
	}
	
	public DistressTransactionQueryInfo fileNo(String fileNo) {
		this.fileNo = fileNo;
		return this;
	}
	
	public DistressTransactionQueryInfo notificationDate(String notificationDate) {
		this.notificationDate = notificationDate;
		return this;
	}
	
	public DistressTransactionQueryInfo distressAmount(String distressAmount) {
		this.distressAmount = distressAmount;
		return this;
	}
	
	public DistressTransactionQueryInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public DistressTransactionQueryInfo accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}
	
	public DistressTransactionQueryInfo subAccount(String subAccount) {
		this.subAccount = subAccount;
		return this;
	}
	
	public DistressTransactionQueryInfo reason(String reason) {
		this.reason = reason;
		return this;
	}
	
	public DistressTransactionQueryInfo mic(String mic) {
		this.mic = mic;
		return this;
	}
	
	public DistressTransactionQueryInfo isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public DistressTransactionQueryInfo addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}
	
	public DistressTransactionQueryInfo transDate(String transDate) {
		this.transDate = transDate;
		return this;
	}
	
	public DistressTransactionQueryInfo realizedAmount(String realizedAmount) {
		this.realizedAmount = realizedAmount;
		return this;
	}
	
	public DistressTransactionQueryInfo securityPrice(String securityPrice) {
		this.securityPrice = securityPrice;
		return this;
	}
	
	public DistressTransactionQueryInfo priceDate(String priceDate) {
		this.priceDate = priceDate;
		return this;
	}
	
	public DistressTransactionQueryInfo amountTL(String amountTL) {
		this.amountTL = amountTL;
		return this;
	}
	
	public DistressTransactionQueryInfo transactionReason(String transactionReason) {
		this.transactionReason = transactionReason;
		return this;
	}
	
	public DistressTransactionQueryInfo distReason(String distReason) {
		this.distReason = distReason;
		return this;
	}

	public String getProcessType() {
		return processType;
	}

	public String getRegistryNumber() {
		return registryNumber;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getTitle() {
		return title;
	}

	public String getNotifyAgency() {
		return notifyAgency;
	}

	public String getFileNo() {
		return fileNo;
	}

	public String getNotificationDate() {
		return notificationDate;
	}

	public String getDistressAmount() {
		return distressAmount;
	}

	public String getMemberCode() {
		return memberCode;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getSubAccount() {
		return subAccount;
	}

	public String getReason() {
		return reason;
	}

	public String getMic() {
		return mic;
	}

	public String getIsin() {
		return isin;
	}

	public String getAddDefCode() {
		return addDefCode;
	}

	public String getTransDate() {
		return transDate;
	}

	public String getRealizedAmount() {
		return realizedAmount;
	}

	public String getSecurityPrice() {
		return securityPrice;
	}

	public String getPriceDate() {
		return priceDate;
	}
	
	public String getAmountTL() {
		return amountTL;
	}
	
	public String getTransactionReason() {
		return transactionReason;
	}
	
	public String getDistReason() {
		return distReason;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}
	
	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setSurname(String surname) {
		this.surname = surname;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setNotifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
	}
	
	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}
	
	public void setNotificationDate(String notificationDate) {
		this.notificationDate = notificationDate;
	}
	
	public void setDistressAmount(String distressAmount) {
		this.distressAmount = distressAmount;
	}
	
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}
	
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public void setSubAccount(String subAccount) {
		this.subAccount = subAccount;
	}
	
	public void setReason(String reason) {
		this.reason = reason;
	}
	
	public void setMic(String mic) {
		this.mic = mic;
	}
	
	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}
	
	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}
	
	public void setRealizedAmount(String realizedAmount) {
		this.realizedAmount = realizedAmount;
	}
	
	public void setSecurityPrice(String securityPrice) {
		this.securityPrice = securityPrice;
	}
	
	public void setPriceDate(String priceDate) {
		this.priceDate = priceDate;
	}
	
	public void setAmountTL(String amountTL) {
		this.amountTL = amountTL;
	}
	
	public void setTransactionReason(String transactionReason) {
		this.transactionReason = transactionReason;
	}
	
	public void setDistReason(String distReason) {
		this.distReason = distReason;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		DistressTransactionQueryInfo distressTransactionQueryInfo = (DistressTransactionQueryInfo) o;
		return Objects.equals(this.processType, distressTransactionQueryInfo.processType)
				&& Objects.equals(this.registryNumber, distressTransactionQueryInfo.registryNumber)
				&& Objects.equals(this.name, distressTransactionQueryInfo.name)
				&& Objects.equals(this.surname, distressTransactionQueryInfo.surname)
				&& Objects.equals(this.title, distressTransactionQueryInfo.title)
				&& Objects.equals(this.notifyAgency, distressTransactionQueryInfo.notifyAgency)
				&& Objects.equals(this.fileNo, distressTransactionQueryInfo.fileNo)
				&& Objects.equals(this.notificationDate, distressTransactionQueryInfo.notificationDate)
				&& Objects.equals(this.distressAmount, distressTransactionQueryInfo.distressAmount)
				&& Objects.equals(this.memberCode, distressTransactionQueryInfo.memberCode)
				&& Objects.equals(this.accountNumber, distressTransactionQueryInfo.accountNumber)
				&& Objects.equals(this.subAccount, distressTransactionQueryInfo.subAccount)
				&& Objects.equals(this.reason, distressTransactionQueryInfo.reason)
				&& Objects.equals(this.mic, distressTransactionQueryInfo.mic)
				&& Objects.equals(this.isin, distressTransactionQueryInfo.isin)
				&& Objects.equals(this.addDefCode, distressTransactionQueryInfo.addDefCode)
				&& Objects.equals(this.transDate, distressTransactionQueryInfo.transDate)
				&& Objects.equals(this.realizedAmount, distressTransactionQueryInfo.realizedAmount)
				&& Objects.equals(this.securityPrice, distressTransactionQueryInfo.securityPrice)
				&& Objects.equals(this.priceDate, distressTransactionQueryInfo.priceDate)
				&& Objects.equals(this.amountTL, distressTransactionQueryInfo.amountTL)
				&& Objects.equals(this.transactionReason, distressTransactionQueryInfo.transactionReason)
				&& Objects.equals(this.distReason, distressTransactionQueryInfo.distReason);
	}

	@Override
	public int hashCode() {
		return Objects.hash(processType, registryNumber, name, surname, title, notifyAgency, fileNo, notificationDate,
				distressAmount, memberCode, accountNumber, subAccount, reason, mic, isin, addDefCode, transDate,
				realizedAmount, securityPrice, priceDate, amountTL, transactionReason, distReason);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DistressTransactionQueryInfo {\n");

		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    notifyAgency: ").append(toIndentedString(notifyAgency)).append("\n");
		sb.append("    fileNo: ").append(toIndentedString(fileNo)).append("\n");
		sb.append("    notificationDate: ").append(toIndentedString(notificationDate)).append("\n");
		sb.append("    distressAmount: ").append(toIndentedString(distressAmount)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    subAccount: ").append(toIndentedString(subAccount)).append("\n");
		sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
		sb.append("    mic: ").append(toIndentedString(mic)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    transDate: ").append(toIndentedString(transDate)).append("\n");
		sb.append("    realizedAmount: ").append(toIndentedString(realizedAmount)).append("\n");
		sb.append("    securityPrice: ").append(toIndentedString(securityPrice)).append("\n");
		sb.append("    priceDate: ").append(toIndentedString(priceDate)).append("\n");
		sb.append("    amountTL: ").append(toIndentedString(amountTL)).append("\n");
		sb.append("    transactionReason: ").append(toIndentedString(transactionReason)).append("\n");
		sb.append("    distReason: ").append(toIndentedString(distReason)).append("\n");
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
