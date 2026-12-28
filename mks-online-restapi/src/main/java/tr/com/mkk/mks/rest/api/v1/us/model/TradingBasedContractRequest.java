package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * TradingBasedContractRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-16T14:09:35.401644405Z[GMT]")
public class TradingBasedContractRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("exchStartDate")
	private String exchStartDate = null;

	@JsonProperty("exchEndDate")
	private String exchEndDate = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("transactionType")
	private String transactionType = null;

	public TradingBasedContractRequest requestHeader(RequestHeader requestHeader) {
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

	public TradingBasedContractRequest exchStartDate(String exchStartDate) {
		this.exchStartDate = exchStartDate;
		return this;
	}

	/**
	 * Start date of the exchange in YYYYMMDD format.
	 * 
	 * @return exchStartDate
	 **/
	@JsonProperty("exchStartDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Start date of the exchange in YYYYMMDD format.")
	@NotNull
	@Pattern(regexp ="(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])") 
	public String getExchStartDate() {
		return exchStartDate;
	}

	public void setExchStartDate(String exchStartDate) {
		this.exchStartDate = exchStartDate;
	}

	public TradingBasedContractRequest exchEndDate(String exchEndDate) {
		this.exchEndDate = exchEndDate;
		return this;
	}

	/**
	 * End date of the exchange in YYYYMMDD format.
	 * 
	 * @return exchEndDate
	 **/
	@JsonProperty("exchEndDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "End date of the exchange in YYYYMMDD format.")
	@NotNull
	@Pattern(regexp ="(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])") 
	public String getExchEndDate() {
		return exchEndDate;
	}

	public void setExchEndDate(String exchEndDate) {
		this.exchEndDate = exchEndDate;
	}


	public TradingBasedContractRequest accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}

	/**
	 * Account number.
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(description = "Account number.")
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public TradingBasedContractRequest isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * Security code.
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "Security code.")
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * Transaction type (B for Buy, S for Sell).
	 * 
	 * @return transactionType
	 **/
	@JsonProperty("transactionType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Transaction type (B for Buy, S for Sell).")
	@NotNull
	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	@Override
	public boolean equals(java.lang.Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		TradingBasedContractRequest tradingBasedContractRequest = (TradingBasedContractRequest) obj;
		return Objects.equals(this.requestHeader, tradingBasedContractRequest.requestHeader)
						&& Objects.equals(this.exchStartDate, tradingBasedContractRequest.exchStartDate)
						&& Objects.equals(this.exchEndDate, tradingBasedContractRequest.exchEndDate)
						&& Objects.equals(this.accountNo, tradingBasedContractRequest.accountNo)
						&& Objects.equals(this.isin, tradingBasedContractRequest.isin)
						&& Objects.equals(this.transactionType, tradingBasedContractRequest.transactionType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, exchStartDate, exchEndDate, accountNo, isin,
						transactionType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TradingBasedContractRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    exchStartDate: ").append(toIndentedString(exchStartDate)).append("\n");
		sb.append("    exchEndDate: ").append(toIndentedString(exchEndDate)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    transactionType: ").append(toIndentedString(transactionType)).append("\n");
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
