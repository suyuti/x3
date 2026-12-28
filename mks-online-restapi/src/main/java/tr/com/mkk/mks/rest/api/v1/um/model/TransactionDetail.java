package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class TransactionDetail {
	
	@JsonProperty("investors")
	private List<Investor> investors = null;
	
	@JsonProperty("amount")
	private String amount = null;
	
	@JsonProperty("transTime")
	private String transTime = null;
	
	@JsonProperty("transAccNo")
	private String transAccNo = null;
	
	@JsonProperty("transDate")
	private String transDate = null;
	
	@JsonProperty("transMbrCode")
	private String transMbrCode = null;
	
	@JsonProperty("endingBalance")
	private String endingBalance = null;
	
	@JsonProperty("sendRcvFlag")
	private String sendRcvFlag = null;
	
	@JsonProperty("price")
	private String price = null;

	/**
	 * Get investors
	 * 
	 * @return investors
	 **/
	@JsonProperty("investors")
	@Schema(description = "")
	public List<Investor> getInvestors() {
		return investors;
	}

	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(description = "")
	public String getAmount() {
		return amount;
	}

	/**
	 * Get transTime
	 * 
	 * @return transTime
	 **/
	@JsonProperty("transTime")
	@Schema(description = "")
	public String getTransTime() {
		return transTime;
	}

	/**
	 * Get transAccNo
	 * 
	 * @return transAccNo
	 **/
	@JsonProperty("transAccNo")
	@Schema(description = "")
	public String getTransAccNo() {
		return transAccNo;
	}

	/**
	 * Get transDate
	 * 
	 * @return transDate
	 **/
	@JsonProperty("transDate")
	@Schema(description = "")
	public String getTransDate() {
		return transDate;
	}

	/**
	 * Get transMbrCode
	 * 
	 * @return transMbrCode
	 **/
	@JsonProperty("transMbrCode")
	@Schema(description = "")
	public String getTransMbrCode() {
		return transMbrCode;
	}

	/**
	 * Get endingBalance
	 * 
	 * @return endingBalance
	 **/
	@JsonProperty("endingBalance")
	@Schema(description = "")
	public String getEndingBalance() {
		return endingBalance;
	}

	/**
	 * Get sendRcvFlag
	 * 
	 * @return sendRcvFlag
	 **/
	@JsonProperty("sendRcvFlag")
	@Schema(description = "")
	public String getSendRcvFlag() {
		return sendRcvFlag;
	}

	public void setInvestors(List<Investor> investors) {
		this.investors = investors;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public void setTransTime(String transTime) {
		this.transTime = transTime;
	}

	public void setTransAccNo(String transAccNo) {
		this.transAccNo = transAccNo;
	}

	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	public void setTransMbrCode(String transMbrCode) {
		this.transMbrCode = transMbrCode;
	}

	public void setEndingBalance(String endingBalance) {
		this.endingBalance = endingBalance;
	}

	public void setSendRcvFlag(String sendRcvFlag) {
		this.sendRcvFlag = sendRcvFlag;
	}
	
	@JsonProperty("price")
	@Schema(description = "")
	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionDetail transactionDetail = (TransactionDetail) o;
		return Objects.equals(this.investors, transactionDetail.investors)
				&& Objects.equals(this.amount, transactionDetail.amount)
				&& Objects.equals(this.transTime, transactionDetail.transTime)
				&& Objects.equals(this.transAccNo, transactionDetail.transAccNo)
				&& Objects.equals(this.transDate, transactionDetail.transDate)
				&& Objects.equals(this.transMbrCode, transactionDetail.transMbrCode)
				&& Objects.equals(this.endingBalance, transactionDetail.endingBalance)
				&& Objects.equals(this.sendRcvFlag, transactionDetail.sendRcvFlag)
		        && Objects.equals(this.price, transactionDetail.price);
	}

	@Override
	public int hashCode() {
		return Objects.hash(investors, amount, transTime, transAccNo, transDate, transMbrCode, endingBalance,
				sendRcvFlag,price);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionDetail {\n");

		sb.append("    investors: ").append(toIndentedString(investors)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    transTime: ").append(toIndentedString(transTime)).append("\n");
		sb.append("    transAccNo: ").append(toIndentedString(transAccNo)).append("\n");
		sb.append("    transDate: ").append(toIndentedString(transDate)).append("\n");
		sb.append("    transMbrCode: ").append(toIndentedString(transMbrCode)).append("\n");
		sb.append("    endingBalance: ").append(toIndentedString(endingBalance)).append("\n");
		sb.append("    sendRcvFlag: ").append(toIndentedString(sendRcvFlag)).append("\n");
		sb.append("    price: ").append(toIndentedString(price)).append("\n");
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
