package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class AccountInfo {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;
	
	@JsonProperty("accStat")
	private String accStat = null;
	
	@JsonProperty("isPartnerAccount")
	private String isPartnerAccount = null;
	
	@JsonProperty("partnerPct")
	private String partnerPct = null;
	
	@JsonProperty("accOpeningDate")
	private String accOpeningDate = null;
	
	@JsonProperty("accClosingDate")
	private String accClosingDate = null;
	
	@JsonProperty("registryNumber")
	private String registryNumber = null;
	
	@JsonProperty("taxNo")
	private String taxNo = null;

	public AccountInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	public AccountInfo memberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
		return this;
	}

	public AccountInfo accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}
	
	public AccountInfo accStat(String accStat) {
		this.accStat = accStat;
		return this;
	}
	
	public AccountInfo isPartnerAccount(String isPartnerAccount) {
		this.isPartnerAccount = isPartnerAccount;
		return this;
	}
	
	public AccountInfo partnerPct(String partnerPct) {
		this.partnerPct = partnerPct;
		return this;
	}
	
	public AccountInfo accOpeningDate(String accOpeningDate) {
		this.accOpeningDate = accOpeningDate;
		return this;
	}
	
	public AccountInfo accClosingDate(String accClosingDate) {
		this.accClosingDate = accClosingDate;
		return this;
	}
	
	public AccountInfo registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}
	
	public AccountInfo taxNo(String taxNo) {
		this.taxNo = taxNo;
		return this;
	}

	/**
	 * 
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	public String getMemberCode() {
		return memberCode;
	}

	/**
	 * 
	 * 
	 * @return memberTitle
	 **/
	@JsonProperty("memberTitle")
	@Schema(description = "")
	public String getMemberTitle() {
		return memberTitle;
	}

	/**
	 * 
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(description = "")
	public String getAccountNumber() {
		return accountNumber;
	}
	
	/**
	 * 
	 * 
	 * @return accStat
	 **/
	@JsonProperty("accStat")
	@Schema(description = "")
	public String getAccStat() {
		return accStat;
	}
	
	/**
	 * 
	 * 
	 * @return isPartnerAccount
	 **/
	@JsonProperty("isPartnerAccount")
	@Schema(description = "")
	public String getIsPartnerAccount() {
		return isPartnerAccount;
	}
	
	/**
	 * 
	 * 
	 * @return partnerPct
	 **/
	@JsonProperty("partnerPct")
	@Schema(description = "")
	public String getPartnerPct() {
		return partnerPct;
	}
	
	/**
	 * 
	 * 
	 * @return accOpeningDate
	 **/
	@JsonProperty("accOpeningDate")
	@Schema(description = "")
	public String getAccOpeningDate() {
		return accOpeningDate;
	}
	
	/**
	 * 
	 * 
	 * @return accClosingDate
	 **/
	@JsonProperty("accClosingDate")
	@Schema(description = "")
	public String getAccClosingDate() {
		return accClosingDate;
	}
	
	/**
	 * 
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(description = "")
	public String getRegistryNumber() {
		return registryNumber;
	}
	
	/**
	 * 
	 * 
	 * @return taxNo
	 **/
	@JsonProperty("taxNo")
	@Schema(description = "")
	public String getTaxNo() {
		return taxNo;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setMemberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setAccStat(String accStat) {
		this.accStat = accStat;
	}
	
	public void setIsPartnerAccount(String isPartnerAccount) {
		this.isPartnerAccount = isPartnerAccount;
	}
	
	public void setPartnerPct(String partnerPct) {
		this.partnerPct = partnerPct;
	}
	
	public void setAccOpeningDate(String accOpeningDate) {
		this.accOpeningDate = accOpeningDate;
	}
	
	public void setAccClosingDate(String accClosingDate) {
		this.accClosingDate = accClosingDate;
	}
	
	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}
	
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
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
		return Objects.equals(this.memberCode, accountInfo.memberCode)
				&& Objects.equals(this.memberTitle, accountInfo.memberTitle)
				&& Objects.equals(this.accountNumber, accountInfo.accountNumber)
				&& Objects.equals(this.accStat, accountInfo.accStat)
				&& Objects.equals(this.isPartnerAccount, accountInfo.isPartnerAccount)
				&& Objects.equals(this.partnerPct, accountInfo.partnerPct)
				&& Objects.equals(this.accOpeningDate, accountInfo.accOpeningDate)
				&& Objects.equals(this.accClosingDate, accountInfo.accClosingDate)
				&& Objects.equals(this.registryNumber, accountInfo.registryNumber)
				&& Objects.equals(this.taxNo, accountInfo.taxNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, memberTitle, accountNumber, accStat, isPartnerAccount, partnerPct,
				accOpeningDate, accClosingDate, registryNumber, taxNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountInfo {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    accStat: ").append(toIndentedString(accStat)).append("\n");
		sb.append("    isPartnerAccount: ").append(toIndentedString(isPartnerAccount)).append("\n");
		sb.append("    partnerPct: ").append(toIndentedString(partnerPct)).append("\n");
		sb.append("    accOpeningDate: ").append(toIndentedString(accOpeningDate)).append("\n");
		sb.append("    accClosingDate: ").append(toIndentedString(accClosingDate)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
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
