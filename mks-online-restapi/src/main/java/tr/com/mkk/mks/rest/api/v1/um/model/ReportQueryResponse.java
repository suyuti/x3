package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class ReportQueryResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("accBalance")
	private List<AccBalance> accBalance = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("reportStartDate")
	private String reportStartDate = null;

	@JsonProperty("reportEndDate")
	private String reportEndDate = null;

	public ReportQueryResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public ReportQueryResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	public ReportQueryResponse accBalance(List<AccBalance> accBalance) {
		this.accBalance = accBalance;
		return this;
	}

	public ReportQueryResponse memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	public ReportQueryResponse memberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
		return this;
	}

	public ReportQueryResponse accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public ReportQueryResponse reportStartDate(String reportStartDate) {
		this.reportStartDate = reportStartDate;
		return this;
	}

	public ReportQueryResponse reportEndDate(String reportEndDate) {
		this.reportEndDate = reportEndDate;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "")
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(description = "")
	public ResponseType getResponse() {
		return response;
	}

	/**
	 * Get accBalance
	 * 
	 * @return List<AccBalance>
	 **/
	@JsonProperty("accBalance")
	@Schema(description = "")
	public List<AccBalance> getAccBalance() {
		return accBalance;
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

	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(description = "")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * Get reportStartDate
	 * 
	 * @return reportStartDate
	 **/
	@JsonProperty("reportStartDate")
	@Schema(description = "")
	public String getReportStartDate() {
		return reportStartDate;
	}

	/**
	 * Get reportEndDate
	 * 
	 * @return reportEndDate
	 **/
	@JsonProperty("reportEndDate")
	@Schema(description = "")
	public String getReportEndDate() {
		return reportEndDate;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setAccBalance(List<AccBalance> accBalance) {
		this.accBalance = accBalance;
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
		ReportQueryResponse reportQueryResponse = (ReportQueryResponse) o;
		return Objects.equals(this.responseHeader, reportQueryResponse.responseHeader)
				&& Objects.equals(this.response, reportQueryResponse.response)
				&& Objects.equals(this.accBalance, reportQueryResponse.accBalance)
				&& Objects.equals(this.memberCode, reportQueryResponse.memberCode)
				&& Objects.equals(this.memberTitle, reportQueryResponse.memberTitle)
				&& Objects.equals(this.accountNumber, reportQueryResponse.accountNumber)
				&& Objects.equals(this.reportStartDate, reportQueryResponse.reportStartDate)
				&& Objects.equals(this.reportEndDate, reportQueryResponse.reportEndDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, accBalance, memberCode, memberTitle, accountNumber,
				reportStartDate, reportEndDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ReportQueryResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    accBalance: ").append(toIndentedString(accBalance)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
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
