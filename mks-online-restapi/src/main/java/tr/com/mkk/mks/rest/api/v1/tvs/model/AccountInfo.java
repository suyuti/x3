package tr.com.mkk.mks.rest.api.v1.tvs.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

public class AccountInfo {

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("mbrId")
	private String mbrId = null;

	public AccountInfo accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public AccountInfo mbrId(String mbrId) {
		this.mbrId = mbrId;
		return this;
	}

	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(description = "accountNumber")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * Get mbrId
	 * 
	 * @return mbrId
	 **/
	@JsonProperty("mbrId")
	@Schema(description = "mbrId")
	public String getMbrId() {
		return mbrId;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccountInfo accountInfo = (AccountInfo) o;
		return Objects.equals(this.accountNumber, accountInfo.accountNumber)
				&& Objects.equals(this.mbrId, accountInfo.mbrId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNumber, mbrId);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountInfo {\n");

		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    mbrId: ").append(toIndentedString(mbrId)).append("\n");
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
