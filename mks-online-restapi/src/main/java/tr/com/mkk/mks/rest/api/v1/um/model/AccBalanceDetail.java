package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class AccBalanceDetail {
	
	@JsonProperty("transactionDetails")
	private List<TransactionDetail> transactionDetails = null;

	@JsonProperty("prevDayBalance")
	private String prevDayBalance = null;
	
	@JsonProperty("isinDesc")
	private String isinDesc = null;
	
	@JsonProperty("secAddDefCode")
	private String secAddDefCode = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("exchCode")
	private String exchCode = null;
	
	@JsonProperty("groupCode")
	private String groupCode = null;

	/**
	 * Get transactionDetails
	 * 
	 * @return transactionDetails
	 **/
	@JsonProperty("transactionDetails")
	@Schema(description = "")
	public List<TransactionDetail> getTransactionDetails() {
		return transactionDetails;
	}

	/**
	 * Get prevDayBalance
	 * 
	 * @return prevDayBalance
	 **/
	@JsonProperty("prevDayBalance")
	@Schema(description = "")
	public String getPrevDayBalance() {
		return prevDayBalance;
	}

	/**
	 * Get isinDesc
	 * 
	 * @return isinDesc
	 **/
	@JsonProperty("isinDesc")
	@Schema(description = "")
	public String getIsinDesc() {
		return isinDesc;
	}

	/**
	 * Get secAddDefCode
	 * 
	 * @return secAddDefCode
	 **/
	@JsonProperty("secAddDefCode")
	@Schema(description = "")
	public String getSecAddDefCode() {
		return secAddDefCode;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "")
	public String getIsin() {
		return isin;
	}

	/**
	 * Get exchCode
	 * 
	 * @return exchCode
	 **/
	@JsonProperty("exchCode")
	@Schema(description = "")
	public String getExchCode() {
		return exchCode;
	}

	/**
	 * Get groupCode
	 * 
	 * @return groupCode
	 **/
	@JsonProperty("groupCode")
	@Schema(description = "")
	public String getGroupCode() {
		return groupCode;
	}

	public void setTransactionDetails(List<TransactionDetail> transactionDetails) {
		this.transactionDetails = transactionDetails;
	}

	public void setPrevDayBalance(String prevDayBalance) {
		this.prevDayBalance = prevDayBalance;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public void setSecAddDefCode(String secAddDefCode) {
		this.secAddDefCode = secAddDefCode;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setExchCode(String exchCode) {
		this.exchCode = exchCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccBalanceDetail accBalanceDetail = (AccBalanceDetail) o;
		return Objects.equals(this.transactionDetails, accBalanceDetail.transactionDetails)
				&& Objects.equals(this.prevDayBalance, accBalanceDetail.prevDayBalance)
				&& Objects.equals(this.isinDesc, accBalanceDetail.isinDesc)
				&& Objects.equals(this.secAddDefCode, accBalanceDetail.secAddDefCode)
				&& Objects.equals(this.isin, accBalanceDetail.isin)
				&& Objects.equals(this.exchCode, accBalanceDetail.exchCode)
				&& Objects.equals(this.groupCode, accBalanceDetail.groupCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(transactionDetails, prevDayBalance, isinDesc, secAddDefCode, isin, exchCode, groupCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccBalanceDetail {\n");

		sb.append("    transactionDetails: ").append(toIndentedString(transactionDetails)).append("\n");
		sb.append("    prevDayBalance: ").append(toIndentedString(prevDayBalance)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    secAddDefCode: ").append(toIndentedString(secAddDefCode)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    exchCode: ").append(toIndentedString(exchCode)).append("\n");
		sb.append("    groupCode: ").append(toIndentedString(groupCode)).append("\n");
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
