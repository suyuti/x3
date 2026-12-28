package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class AccountBalanceInfo {

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;
	
	
	@JsonProperty("balance")
	private BigDecimal balance = null;

	public AccountBalanceInfo accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}
	
	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(description = "")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 1, max = 15) 
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public AccountBalanceInfo isin(String isin) {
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
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public AccountBalanceInfo addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}
	
	/**
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(description = "")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(max = 9) 	
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public AccountBalanceInfo balance(BigDecimal balance) {
		this.balance = balance;
		return this;
	}
	
	/**
	 * Get balance
	 * 
	 * @return balance
	 **/
	@JsonProperty("balance")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccountBalanceInfo accountBalanceInfo  = (AccountBalanceInfo) o;
		return Objects.equals(this.accountNo, accountBalanceInfo.accountNo) &&
		        Objects.equals(this.isin, accountBalanceInfo.isin) &&
		        Objects.equals(this.addDefCode, accountBalanceInfo.addDefCode) &&
		        Objects.equals(this.balance, accountBalanceInfo.balance);
		        
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(accountNo, isin, addDefCode,balance);
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountBalanceInfo {\n");

		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    balance: ").append(toIndentedString(balance)).append("\n");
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
