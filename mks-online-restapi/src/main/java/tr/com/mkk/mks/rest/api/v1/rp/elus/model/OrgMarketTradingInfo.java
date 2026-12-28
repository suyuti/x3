package tr.com.mkk.mks.rest.api.v1.rp.elus.model;

import java.util.Objects;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class OrgMarketTradingInfo {

	@JsonProperty("exchDate")
	private String exchDate= null;

	@JsonProperty("memberCode")
	private String memberCode= null;

	@JsonProperty("accountNo")
	private String accountNo= null;

	@JsonProperty("isin")
	private String isin= null;

	@JsonProperty("addDefCode")
	private String addDefCode= null;

	@JsonProperty("startingAmountOfDay")
	private String startingAmountOfDay= null;

	@JsonProperty("remaining")
	private String remaining= null;

	@JsonProperty("dcFlag")
	private String dcFlag= null;

	@JsonProperty("exchDate")
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getExchDate() {
		return exchDate;
	}

	public void setExchDate(String exchDate) {
		this.exchDate = exchDate;
	}

	@JsonProperty("memberCode")
	@Schema(description = "")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	@Schema(description = "Hesap Numarası")
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	@Size(min = 1, max = 15)
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	@JsonProperty("isin")
	@Schema(description = "")
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	@JsonProperty("addDefCode")
	@Schema(description = "")
	@Pattern(regexp = "^[A-Z0-9]{0,9}$")
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	@JsonProperty("startingAmountOfDay")
	@Schema(description = "")
	public String getStartingAmountOfDay() {
		return startingAmountOfDay;
	}

	public void setStartingAmountOfDay(String startingAmountOfDay) {
		this.startingAmountOfDay = startingAmountOfDay;
	}

	@JsonProperty("remaining")
	@Schema(description = "")
	public String getRemaining() {
		return remaining;
	}

	public void setRemaining(String remaining) {
		this.remaining = remaining;
	}

	@JsonProperty("dcFlag")
	@Schema(description = "Debit or credit flag (D: Debit/Sale, C: Credit/Purchase).")
	public String getDcFlag() {
		return dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("OrgMarketTradingInfo [exchDate=");
		builder.append(toIndentedString(exchDate)).append("\n");
		builder.append(", memberCode=");
		builder.append(toIndentedString(memberCode)).append("\n");
		builder.append(", accountNo=");
		builder.append(toIndentedString(accountNo)).append("\n");
		builder.append(", isin=");
		builder.append(toIndentedString(isin)).append("\n");
		builder.append(", addDefCode=");
		builder.append(toIndentedString(addDefCode)).append("\n");
		builder.append(", startingAmountOfDay=");
		builder.append(toIndentedString(startingAmountOfDay)).append("\n");
		builder.append(", remaining=");
		builder.append(toIndentedString(remaining)).append("\n");
		builder.append(", dcFlag=");
		builder.append(toIndentedString(dcFlag)).append("\n");
		builder.append("]");
		return builder.toString();
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNo, addDefCode, dcFlag, exchDate, isin, memberCode, remaining, startingAmountOfDay);
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OrgMarketTradingInfo other = (OrgMarketTradingInfo) o;
		return Objects.equals(accountNo, other.accountNo) && Objects.equals(addDefCode, other.addDefCode)
						&& Objects.equals(dcFlag, other.dcFlag) && Objects.equals(exchDate, other.exchDate)
						&& Objects.equals(isin, other.isin) && Objects.equals(memberCode, other.memberCode)
						&& Objects.equals(remaining, other.remaining)
						&& Objects.equals(startingAmountOfDay, other.startingAmountOfDay);
	}

	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}

}
