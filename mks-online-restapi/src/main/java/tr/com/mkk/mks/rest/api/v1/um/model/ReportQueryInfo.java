package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class ReportQueryInfo {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("reportStartDate")
	private String reportStartDate = null;
	
	@JsonProperty("reportEndDate")
	private String reportEndDate = null;

	public ReportQueryInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public ReportQueryInfo accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public ReportQueryInfo reportStartDate(String reportStartDate) {
		this.reportStartDate = reportStartDate;
		return this;
	}

	public ReportQueryInfo reportEndDate(String reportEndDate) {
		this.reportEndDate = reportEndDate;
		return this;
	}
	
	/**
	 * 
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * 
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * 
	 * 
	 * @return reportStartDate
	 **/
	@JsonProperty("reportStartDate")
	@Schema(description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[0-9]{8}$")
	public String getReportStartDate() {
		return reportStartDate;
	}
	
	/**
	 * 
	 * 
	 * @return reportEndDate
	 **/
	@JsonProperty("reportEndDate")
	@Schema(description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[0-9]{8}$")
	public String getReportEndDate() {
		return reportEndDate;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}
	
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setReportStartDate(String reportStartDate) {
		this.reportStartDate = reportStartDate;
	}

	public void setReportEndDate(String reportEndDate) {
		this.reportEndDate = reportEndDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ReportQueryInfo reportQueryInfo = (ReportQueryInfo) o;
		return Objects.equals(this.memberCode, reportQueryInfo.memberCode)
				&& Objects.equals(this.accountNumber, reportQueryInfo.accountNumber)
				&& Objects.equals(this.reportStartDate, reportQueryInfo.reportStartDate)
				&& Objects.equals(this.reportEndDate, reportQueryInfo.reportEndDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, accountNumber, reportStartDate, reportEndDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ReportQueryInfo {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    reportStartDate: ").append(toIndentedString(reportStartDate)).append("\n");
		sb.append("    reportEndDate: ").append(toIndentedString(reportEndDate)).append("\n");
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
