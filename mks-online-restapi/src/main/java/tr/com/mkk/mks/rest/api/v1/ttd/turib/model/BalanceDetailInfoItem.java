package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BalanceDetailInfoItem {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("isinDesc")
	private String isinDesc = null;

	@JsonProperty("secTypeCode")
	private String secTypeCode = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("subAccCode")
	private String subAccCode = null;

	@JsonProperty("subAccDesc")
	private String subAccDesc = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("balance")
	private String balance = null;

	@JsonProperty("registryNo")
	private String registryNo = null;

	@JsonProperty("mernis")
	private String mernis = null;
	
	@JsonProperty("taxNo")
	private String taxNo = null;
	
	@JsonProperty("ministryBranchCode")
	private String ministryBranchCode = null;
	
	@JsonProperty("licenceNumber")
	private String licenceNumber = null;

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	public String getMemberCode() {
		return memberCode;
	}

	/**
	 * Get memberTitle
	 * 
	 * @return memberTitle
	 **/
	@JsonProperty("memberTitle")
	public String getMemberTitle() {
		return memberTitle;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	public String getIsin() {
		return isin;
	}

	/**
	 * Get isinDesc
	 * 
	 * @return isinDesc
	 **/
	@JsonProperty("isinDesc")
	public String getIsinDesc() {
		return isinDesc;
	}

	/**
	 * Get secTypeCode
	 * 
	 * @return secTypeCode
	 **/
	@JsonProperty("secTypeCode")
	public String getSecTypeCode() {
		return secTypeCode;
	}

	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	public String getAccountNo() {
		return accountNo;
	}

	/**
	 * Get subAccCode
	 * 
	 * @return subAccCode
	 **/
	@JsonProperty("subAccCode")
	public String getSubAccCode() {
		return subAccCode;
	}

	/**
	 * Get subAccDesc
	 * 
	 * @return subAccDesc
	 **/
	@JsonProperty("subAccDesc")
	public String getSubAccDesc() {
		return subAccDesc;
	}

	/**
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * Get balance
	 * 
	 * @return balance
	 **/
	@JsonProperty("balance")
	public String getBalance() {
		return balance;
	}

	/**
	 * Get registryNo
	 * 
	 * @return registryNo
	 **/
	@JsonProperty("registryNo")
	public String getRegistryNo() {
		return registryNo;
	}

	/**
	 * Get mernis
	 * 
	 * @return mernis
	 **/
	@JsonProperty("mernis")
	public String getMernis() {
		return mernis;
	}
	
	/**
	 * Get taxNo
	 * 
	 * @return taxNo
	 **/
	@JsonProperty("taxNo")
	public String getTaxNo() {
		return taxNo;
	}
	
	/**
	 * Get ministryBranchCode
	 * 
	 * @return ministryBranchCode
	 **/
	@JsonProperty("ministryBranchCode")
	public String getMinistryBranchCode() {
		return ministryBranchCode;
	}
	
	/**
	 * Get licenceNumber
	 * 
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setMemberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public void setSubAccCode(String subAccCode) {
		this.subAccCode = subAccCode;
	}

	public void setSubAccDesc(String subAccDesc) {
		this.subAccDesc = subAccDesc;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}

	public void setMernis(String mernis) {
		this.mernis = mernis;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}
	
	public void setMinistryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
	}
	
	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		BalanceDetailInfoItem balanceDetailInfo = (BalanceDetailInfoItem) o;
		return Objects.equals(this.memberCode, balanceDetailInfo.memberCode)
				&& Objects.equals(this.memberTitle, balanceDetailInfo.memberTitle)
				&& Objects.equals(this.isin, balanceDetailInfo.isin)
				&& Objects.equals(this.isinDesc, balanceDetailInfo.isinDesc)
				&& Objects.equals(this.secTypeCode, balanceDetailInfo.secTypeCode)
				&& Objects.equals(this.accountNo, balanceDetailInfo.accountNo)
				&& Objects.equals(this.subAccCode, balanceDetailInfo.subAccCode)
				&& Objects.equals(this.subAccDesc, balanceDetailInfo.subAccDesc)
				&& Objects.equals(this.addDefCode, balanceDetailInfo.addDefCode)
				&& Objects.equals(this.balance, balanceDetailInfo.balance)
				&& Objects.equals(this.registryNo, balanceDetailInfo.registryNo)
				&& Objects.equals(this.mernis, balanceDetailInfo.mernis)
				&& Objects.equals(this.taxNo, balanceDetailInfo.taxNo)
				&& Objects.equals(this.ministryBranchCode, balanceDetailInfo.ministryBranchCode)
				&& Objects.equals(this.licenceNumber, balanceDetailInfo.licenceNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, memberTitle, isin, isinDesc, secTypeCode, accountNo, subAccCode, subAccDesc,
						addDefCode, balance, registryNo, mernis, taxNo, ministryBranchCode, licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BalanceDetailInfoItem {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    secTypeCode: ").append(toIndentedString(secTypeCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    subAccCode: ").append(toIndentedString(subAccCode)).append("\n");
		sb.append("    subAccDesc: ").append(toIndentedString(subAccDesc)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    balance: ").append(toIndentedString(balance)).append("\n");
		sb.append("    registryNo: ").append(toIndentedString(registryNo)).append("\n");
		sb.append("    mernis: ").append(toIndentedString(mernis)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    ministryBranchCode: ").append(toIndentedString(ministryBranchCode)).append("\n");
		sb.append("    licenceNumber: ").append(toIndentedString(licenceNumber)).append("\n");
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
