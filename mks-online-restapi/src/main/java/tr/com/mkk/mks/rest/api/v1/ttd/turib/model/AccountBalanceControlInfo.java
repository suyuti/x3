package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.math.BigDecimal;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * AccountBalanceControlInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-14T17:06:02.411923272Z[GMT]")
public class AccountBalanceControlInfo {
	@JsonProperty("balance")
	private BigDecimal balance = null;

	public AccountBalanceControlInfo balance(BigDecimal balance) {
		this.balance = balance;
		return this;
	}

	/**
	 * Get balance
	 * 
	 * @return balance
	 **/
	@JsonProperty("balance")
	@Schema( description = "")
	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		AccountBalanceControlInfo accountBalanceControlInfo = (AccountBalanceControlInfo) o;
		return Objects.equals(this.balance, accountBalanceControlInfo.balance);
	}

	@Override
	public int hashCode() {
		return Objects.hash(balance);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountBalanceControlInfo {\n");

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
