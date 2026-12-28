package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class SgkInvestorBalanceDetail {
	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("secClassCode")
	private String secClassCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("investorNameTitle")
	private String investorNameTitle = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("notifyAgency")
	private String notifyAgency = null;

	@JsonProperty("secClassDesc")
	private String secClassDesc = null;

	@JsonProperty("portfolioValue")
	private String portfolioValue = null;

	public SgkInvestorBalanceDetail memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public SgkInvestorBalanceDetail secClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
		return this;
	}

	/**
	 * Get secClassCode
	 * 
	 * @return secClassCode
	 **/
	@JsonProperty("secClassCode")
	@Schema(description = "")
	public String getSecClassCode() {
		return secClassCode;
	}

	public void setSecClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
	}

	public SgkInvestorBalanceDetail memberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
		return this;
	}

	/**
	 * Get memberTitle
	 * 
	 * @return memberTitle
	 **/
	@JsonProperty("memberTitle")
	@Schema(description = "")
	public String getMemberTitle() {
		return memberTitle;
	}

	public void setMemberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
	}

	public SgkInvestorBalanceDetail identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	/**
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(description = "")
	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public SgkInvestorBalanceDetail investorNameTitle(String investorNameTitle) {
		this.investorNameTitle = investorNameTitle;
		return this;
	}

	/**
	 * Get investorNameTitle
	 * 
	 * @return investorNameTitle
	 **/
	@JsonProperty("investorNameTitle")
	@Schema(description = "")
	public String getInvestorNameTitle() {
		return investorNameTitle;
	}

	public void setInvestorNameTitle(String investorNameTitle) {
		this.investorNameTitle = investorNameTitle;
	}

	public SgkInvestorBalanceDetail accountNo(String accountNo) {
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
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public SgkInvestorBalanceDetail taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public SgkInvestorBalanceDetail notifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
		return this;
	}

	/**
	 * Get notifyAgency
	 * 
	 * @return notifyAgency
	 **/
	@JsonProperty("notifyAgency")
	@Schema(description = "")
	public String getNotifyAgency() {
		return notifyAgency;
	}

	public void setNotifyAgency(String notifyAgency) {
		this.notifyAgency = notifyAgency;
	}

	public SgkInvestorBalanceDetail secClassDesc(String secClassDesc) {
		this.secClassDesc = secClassDesc;
		return this;
	}

	/**
	 * Get secClassDesc
	 * 
	 * @return secClassDesc
	 **/
	@JsonProperty("secClassDesc")
	@Schema(description = "")
	public String getSecClassDesc() {
		return secClassDesc;
	}

	public void setSecClassDesc(String secClassDesc) {
		this.secClassDesc = secClassDesc;
	}

	public SgkInvestorBalanceDetail portfolioValue(String portfolioValue) {
		this.portfolioValue = portfolioValue;
		return this;
	}

	/**
	 * Get portfolioValue
	 * 
	 * @return portfolioValue
	 **/
	@JsonProperty("portfolioValue")
	@Schema(description = "")
	public String getPortfolioValue() {
		return portfolioValue;
	}

	public void setPortfolioValue(String portfolioValue) {
		this.portfolioValue = portfolioValue;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		SgkInvestorBalanceDetail investorBalanceDetail = (SgkInvestorBalanceDetail) o;
		return Objects.equals(this.memberCode, investorBalanceDetail.memberCode)
						&& Objects.equals(this.secClassCode, investorBalanceDetail.secClassCode)
						&& Objects.equals(this.memberTitle, investorBalanceDetail.memberTitle)
						&& Objects.equals(this.identityNumber, investorBalanceDetail.identityNumber)
						&& Objects.equals(this.investorNameTitle, investorBalanceDetail.investorNameTitle)
						&& Objects.equals(this.accountNo, investorBalanceDetail.accountNo)
						&& Objects.equals(this.taxIdentityNo, investorBalanceDetail.taxIdentityNo)
						&& Objects.equals(this.notifyAgency, investorBalanceDetail.notifyAgency)
						&& Objects.equals(this.secClassDesc, investorBalanceDetail.secClassDesc)
						&& Objects.equals(this.portfolioValue, investorBalanceDetail.portfolioValue);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, secClassCode, memberTitle, identityNumber, investorNameTitle, accountNo,
						taxIdentityNo, notifyAgency, secClassDesc, portfolioValue);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SgkInvestorBalanceDetail {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    secClassCode: ").append(toIndentedString(secClassCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    investorNameTitle: ").append(toIndentedString(investorNameTitle)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    notifyAgency: ").append(toIndentedString(notifyAgency)).append("\n");
		sb.append("    secClassDesc: ").append(toIndentedString(secClassDesc)).append("\n");
		sb.append("    portfolioValue: ").append(toIndentedString(portfolioValue)).append("\n");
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
