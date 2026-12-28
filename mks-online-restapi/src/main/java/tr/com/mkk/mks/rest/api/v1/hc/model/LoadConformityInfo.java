package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

public class LoadConformityInfo {

	private String memberCode = null;
	private String accountNo = null;
	private String processDate = null;
	private String levyDistressCause = null;
	private String totalDebts = null;

	public LoadConformityInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	public LoadConformityInfo accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}

	public LoadConformityInfo processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}

	public LoadConformityInfo levyDistressCause(String levyDistressCause) {
		this.levyDistressCause = levyDistressCause;
		return this;
	}

	public LoadConformityInfo totalDebts(String totalDebts) {
		this.totalDebts = totalDebts;
		return this;
	}

	public String getMemberCode() {
		return memberCode;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public String getProcessDate() {
		return processDate;
	}

	public String getLevyDistressCause() {
		return levyDistressCause;
	}

	public String getTotalDebts() {
		return totalDebts;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public void setLevyDistressCause(String levyDistressCause) {
		this.levyDistressCause = levyDistressCause;
	}

	public void setTotalDebts(String totalDebts) {
		this.totalDebts = totalDebts;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		LoadConformityInfo loadConformityInfo = (LoadConformityInfo) o;
		return Objects.equals(this.memberCode, loadConformityInfo.memberCode)
				&& Objects.equals(this.accountNo, loadConformityInfo.accountNo)
				&& Objects.equals(this.processDate, loadConformityInfo.processDate)
				&& Objects.equals(this.levyDistressCause, loadConformityInfo.levyDistressCause)
				&& Objects.equals(this.totalDebts, loadConformityInfo.totalDebts);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, accountNo, processDate, levyDistressCause, totalDebts);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LoadConformityInfo {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    levyDistressCause: ").append(toIndentedString(levyDistressCause)).append("\n");
		sb.append("    totalDebts: ").append(toIndentedString(totalDebts)).append("\n");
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
