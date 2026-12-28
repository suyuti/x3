package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

public class ExportCancelInfoResponseInfos {

	private String cancelDate = null;
	private String ldMemberCode = null;
	private String branchCode = null;
	private String isin = null;
	private String type = null;
	private String reason = null;
	private String addDefCode = null;
	private String secTypeCodeDesc = null;
	private String secClassCodeDesc = null;
	private String invMemberCode = null;
	private String accountNo = null;
	private String identityOrTaxNo = null;
	private String firstLastName = null;
	private String title = null;
	private String opStat = null;
	private String starterMemberCode = null;
	private String amount = null;
	private String amountDetail = null;
	private String depositDayCount = null;

	public ExportCancelInfoResponseInfos() {
		super();
	}

	/**
	 * 
	 * @return String
	 */
	public String getCancelDate() {
		return cancelDate;
	}

	/**
	 * 
	 * @return String
	 */
	public String getLdMemberCode() {
		return ldMemberCode;
	}

	/**
	 * 
	 * @return String
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * @return String
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * 
	 * @return String
	 */
	public String getType() {
		return type;
	}

	/**
	 * 
	 * @return String
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * 
	 * @return String
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * 
	 * @return String
	 */
	public String getSecTypeCodeDesc() {
		return secTypeCodeDesc;
	}

	/**
	 * 
	 * @return String
	 */
	public String getSecClassCodeDesc() {
		return secClassCodeDesc;
	}

	/**
	 * 
	 * @return String
	 */
	public String getInvMemberCode() {
		return invMemberCode;
	}

	/**
	 * 
	 * @return String
	 */
	public String getAccountNo() {
		return accountNo;
	}
	
	/**
	 * 
	 * @return String
	 */
	public String getIdentityOrTaxNo() {
		return identityOrTaxNo;
	}

	/**
	 * 
	 * @return String
	 */
	public String getFirstLastName() {
		return firstLastName;
	}

	/**
	 * 
	 * @return String
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * 
	 * @return String
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * 
	 * @return String
	 */
	public String getStarterMemberCode() {
		return starterMemberCode;
	}

	/**
	 * 
	 * @return String
	 */
	public String getAmount() {
		return amount;
	}

	/**
	 * 
	 * @return String
	 */
	public String getAmountDetail() {
		return amountDetail;
	}

	/**
	 * 
	 * @return String
	 */
	public String getDepositDayCount() {
		return depositDayCount;
	}

	/**
	 * 
	 * 
	 * @param cancelDate
	 */
	public void setCancelDate(String cancelDate) {
		this.cancelDate = cancelDate;
	}

	/**
	 * 
	 * @param ldMemberCode
	 */
	public void setLdMemberCode(String ldMemberCode) {
		this.ldMemberCode = ldMemberCode;
	}

	/**
	 * 
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 
	 * @param isin
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * 
	 * @param type
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * 
	 * @param reason
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}

	/**
	 * 
	 * @param addDefCode
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * 
	 * @param secTypeCodeDesc
	 */
	public void setSecTypeCodeDesc(String secTypeCodeDesc) {
		this.secTypeCodeDesc = secTypeCodeDesc;
	}

	/**
	 * 
	 * @param secClassCodeDesc
	 */
	public void setSecClassCodeDesc(String secClassCodeDesc) {
		this.secClassCodeDesc = secClassCodeDesc;
	}

	/**
	 * 
	 * @param invMemberCode
	 */
	public void setInvMemberCode(String invMemberCode) {
		this.invMemberCode = invMemberCode;
	}

	/**
	 * 
	 * @param accountNo
	 */
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	/**
	 * 
	 * @param identityOrTaxNo
	 */
	public void setIdentityOrTaxNo(String identityOrTaxNo) {
		this.identityOrTaxNo = identityOrTaxNo;
	}

	/**
	 * 
	 * @param firstLastName
	 */
	public void setFirstLastName(String firstLastName) {
		this.firstLastName = firstLastName;
	}

	/**
	 * 
	 * @param title
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * 
	 * @param opStat
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * 
	 * @param starterMemberCode
	 */
	public void setStarterMemberCode(String starterMemberCode) {
		this.starterMemberCode = starterMemberCode;
	}

	/**
	 * 
	 * @param amount
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}

	/**
	 * 
	 * @param amountDetail
	 */
	public void setAmountDetail(String amountDetail) {
		this.amountDetail = amountDetail;
	}

	/**
	 * 
	 * @param depositDayCount
	 */
	public void setDepositDayCount(String depositDayCount) {
		this.depositDayCount = depositDayCount;
	}

	/**
	 * @return int
	 */
	@Override
	public int hashCode() {
		return Objects.hash(accountNo, addDefCode, amount, amountDetail, branchCode, cancelDate, depositDayCount,
				firstLastName, identityOrTaxNo, invMemberCode, isin, ldMemberCode, opStat, reason, secClassCodeDesc,
				secTypeCodeDesc, starterMemberCode, title, type);
	}

	/**
	 * @return boolean
	 */
	@Override
	public boolean equals(Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		ExportCancelInfoResponseInfos exportCancelInfoResponseInfos = (ExportCancelInfoResponseInfos) obj;
		return Objects.equals(this.cancelDate, exportCancelInfoResponseInfos.cancelDate)
						&& Objects.equals(this.ldMemberCode, exportCancelInfoResponseInfos.ldMemberCode)
						&& Objects.equals(this.branchCode, exportCancelInfoResponseInfos.branchCode)
						&& Objects.equals(this.isin, exportCancelInfoResponseInfos.isin)
						&& Objects.equals(this.type, exportCancelInfoResponseInfos.type)
						&& Objects.equals(this.reason, exportCancelInfoResponseInfos.reason)
						&& Objects.equals(this.addDefCode, exportCancelInfoResponseInfos.addDefCode)
						&& Objects.equals(this.secTypeCodeDesc, exportCancelInfoResponseInfos.secTypeCodeDesc)
						&& Objects.equals(this.secClassCodeDesc, exportCancelInfoResponseInfos.secClassCodeDesc)
						&& Objects.equals(this.invMemberCode, exportCancelInfoResponseInfos.invMemberCode)
						&& Objects.equals(this.accountNo, exportCancelInfoResponseInfos.accountNo)
						&& Objects.equals(this.identityOrTaxNo, exportCancelInfoResponseInfos.identityOrTaxNo)
						&& Objects.equals(this.firstLastName, exportCancelInfoResponseInfos.firstLastName)
						&& Objects.equals(this.title, exportCancelInfoResponseInfos.title)
						&& Objects.equals(this.opStat, exportCancelInfoResponseInfos.opStat)
						&& Objects.equals(this.starterMemberCode, exportCancelInfoResponseInfos.starterMemberCode)
						&& Objects.equals(this.amount, exportCancelInfoResponseInfos.amount)
						&& Objects.equals(this.amountDetail, exportCancelInfoResponseInfos.amountDetail)
						&& Objects.equals(this.depositDayCount, exportCancelInfoResponseInfos.depositDayCount);
	}

	/**
	 * @return string
	 */
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExportCancelInfoResponseInfos {\n");

		sb.append("    cancelDate: ").append(toIndentedString(cancelDate)).append("\n");
		sb.append("    ldMemberCode: ").append(toIndentedString(ldMemberCode)).append("\n");
		sb.append("    branchCode: ").append(toIndentedString(branchCode)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    type: ").append(toIndentedString(type)).append("\n");
		sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    secTypeCodeDesc: ").append(toIndentedString(secTypeCodeDesc)).append("\n");
		sb.append("    secClassCodeDesc: ").append(toIndentedString(secClassCodeDesc)).append("\n");
		sb.append("    invMemberCode: ").append(toIndentedString(invMemberCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    identityOrTaxNo: ").append(toIndentedString(identityOrTaxNo)).append("\n");
		sb.append("    firstLastName: ").append(toIndentedString(firstLastName)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    opStat: ").append(toIndentedString(opStat)).append("\n");
		sb.append("    starterMemberCode: ").append(toIndentedString(starterMemberCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    amountDetail: ").append(toIndentedString(amountDetail)).append("\n");
		sb.append("    depositDayCount: ").append(toIndentedString(depositDayCount)).append("\n");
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
