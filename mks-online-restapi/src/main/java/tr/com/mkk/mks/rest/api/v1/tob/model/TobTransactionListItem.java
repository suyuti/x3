package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;

public class TobTransactionListItem {

	private String memberCode;
	private String isinDesc;
	private String transactionMkkNo;
	private String instructionDesc;
	private String lastDepositDate;
	private String transactionDate;
	private String transactionTime;
	private String harvestPeriod;
	private String accountNo;
	private String transactionAmount;
	private String isin;
	private String direction;

	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public String getIsinDesc() {
		return isinDesc;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public String getTransactionMkkNo() {
		return transactionMkkNo;
	}

	public void setTransactionMkkNo(String transactionMkkNo) {
		this.transactionMkkNo = transactionMkkNo;
	}

	public String getInstructionDesc() {
		return instructionDesc;
	}

	public void setInstructionDesc(String instructionDesc) {
		this.instructionDesc = instructionDesc;
	}

	public String getLastDepositDate() {
		return lastDepositDate;
	}

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getTransactionTime() {
		return transactionTime;
	}

	public void setTransactionTime(String transactionTime) {
		this.transactionTime = transactionTime;
	}

	public String getHarvestPeriod() {
		return harvestPeriod;
	}

	public void setHarvestPeriod(String harvestPeriod) {
		this.harvestPeriod = harvestPeriod;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		TobTransactionListItem tobTransactionListItem = (TobTransactionListItem) o;
		return Objects.equals(this.memberCode, tobTransactionListItem.memberCode)
						&& Objects.equals(this.isinDesc, tobTransactionListItem.isinDesc)
						&& Objects.equals(this.transactionMkkNo, tobTransactionListItem.transactionMkkNo)
						&& Objects.equals(this.instructionDesc, tobTransactionListItem.instructionDesc)
						&& Objects.equals(this.lastDepositDate, tobTransactionListItem.lastDepositDate)
						&& Objects.equals(this.transactionDate, tobTransactionListItem.transactionDate)
						&& Objects.equals(this.transactionTime, tobTransactionListItem.transactionTime)
						&& Objects.equals(this.harvestPeriod, tobTransactionListItem.harvestPeriod)
						&& Objects.equals(this.accountNo, tobTransactionListItem.accountNo)
						&& Objects.equals(this.transactionAmount, tobTransactionListItem.transactionAmount)
						&& Objects.equals(this.isin, tobTransactionListItem.isin)
						&& Objects.equals(this.direction, tobTransactionListItem.direction);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, isinDesc, transactionMkkNo, instructionDesc, lastDepositDate, transactionDate,
						transactionTime, harvestPeriod, accountNo, transactionAmount, isin, direction);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TobTransactionListItem {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    transactionMkkNo: ").append(toIndentedString(transactionMkkNo)).append("\n");
		sb.append("    instructionDesc: ").append(toIndentedString(instructionDesc)).append("\n");
		sb.append("    lastDepositDate: ").append(toIndentedString(lastDepositDate)).append("\n");
		sb.append("    transactionDate: ").append(toIndentedString(transactionDate)).append("\n");
		sb.append("    transactionTime: ").append(toIndentedString(transactionTime)).append("\n");
		sb.append("    harvestPeriod: ").append(toIndentedString(harvestPeriod)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    transactionAmount: ").append(toIndentedString(transactionAmount)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    direction: ").append(toIndentedString(direction)).append("\n");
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
