package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportInfo {

	@JsonProperty("mernis")
	private String mernis = null;

	@JsonProperty("taxNo")
	private String taxNo = null;

	@JsonProperty("elusExportReference")
	private String elusExportReference = null;

	@JsonProperty("nameSurnameTitle")
	private String nameSurnameTitle = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("isinDesc")
	private String isinDesc = null;

	@JsonProperty("secType")
	private String secType = null;

	@JsonProperty("harvestPeriod")
	private String harvestPeriod = null;

	@JsonProperty("lastDepositDate")
	private String lastDepositDate = null;

	@JsonProperty("exportAmount")
	private String exportAmount = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("accountJointType")
	private String accountJointType = null;

	@JsonProperty("exportDate")
	private String exportDate = null;

	public String getMernis() {
		return mernis;
	}

	public void setMernis(String mernis) {
		this.mernis = mernis;
	}

	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getElusExportReference() {
		return elusExportReference;
	}

	public void setElusExportReference(String elusExportReference) {
		this.elusExportReference = elusExportReference;
	}

	public String getNameSurnameTitle() {
		return nameSurnameTitle;
	}

	public void setNameSurnameTitle(String nameSurnameTitle) {
		this.nameSurnameTitle = nameSurnameTitle;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getIsinDesc() {
		return isinDesc;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public String getSecType() {
		return secType;
	}

	public void setSecType(String secType) {
		this.secType = secType;
	}

	public String getHarvestPeriod() {
		return harvestPeriod;
	}

	public void setHarvestPeriod(String harvestPeriod) {
		this.harvestPeriod = harvestPeriod;
	}

	public String getLastDepositDate() {
		return lastDepositDate;
	}

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public String getExportAmount() {
		return exportAmount;
	}

	public void setExportAmount(String exportAmount) {
		this.exportAmount = exportAmount;
	}

	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public String getMemberTitle() {
		return memberTitle;
	}

	public void setMemberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getAccountJointType() {
		return accountJointType;
	}

	public void setAccountJointType(String accountJointType) {
		this.accountJointType = accountJointType;
	}

	public String getExportDate() {
		return exportDate;
	}

	public void setExportDate(String exportDate) {
		this.exportDate = exportDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		ExportInfo exportInfo = (ExportInfo) o;
		return Objects.equals(this.mernis, exportInfo.mernis) && Objects.equals(this.taxNo, exportInfo.taxNo)
						&& Objects.equals(this.elusExportReference, exportInfo.elusExportReference)
						&& Objects.equals(this.nameSurnameTitle, exportInfo.nameSurnameTitle)
						&& Objects.equals(this.isin, exportInfo.isin)
						&& Objects.equals(this.isinDesc, exportInfo.isinDesc)
						&& Objects.equals(this.secType, exportInfo.secType)
						&& Objects.equals(this.harvestPeriod, exportInfo.harvestPeriod)
						&& Objects.equals(this.lastDepositDate, exportInfo.lastDepositDate)
						&& Objects.equals(this.exportAmount, exportInfo.exportAmount)
						&& Objects.equals(this.memberCode, exportInfo.memberCode)
						&& Objects.equals(this.memberTitle, exportInfo.memberTitle)
						&& Objects.equals(this.accountNo, exportInfo.accountNo)
						&& Objects.equals(this.accountJointType, exportInfo.accountJointType)
						&& Objects.equals(this.exportDate, exportInfo.exportDate);

	}

	@Override
	public int hashCode() {
		return Objects.hash(mernis, taxNo, elusExportReference, nameSurnameTitle, isin, isinDesc, secType, harvestPeriod,
						lastDepositDate, exportAmount, memberCode, memberTitle, accountNo, accountJointType,
						exportDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExportInfo {\n");
		sb.append("    mernis: ").append(toIndentedString(mernis)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    elusExportReference: ").append(toIndentedString(elusExportReference)).append("\n");
		sb.append("    nameSurnameTitle: ").append(toIndentedString(nameSurnameTitle)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    secType: ").append(toIndentedString(secType)).append("\n");
		sb.append("    harvestPeriod: ").append(toIndentedString(harvestPeriod)).append("\n");
		sb.append("    exportAmount: ").append(toIndentedString(exportAmount)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    accountJointType: ").append(toIndentedString(accountJointType)).append("\n");
		sb.append("    exportDate: ").append(toIndentedString(exportDate)).append("\n");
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
