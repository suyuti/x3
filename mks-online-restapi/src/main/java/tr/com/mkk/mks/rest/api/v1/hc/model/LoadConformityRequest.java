package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class LoadConformityRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("memberCode")
	private String memberCode = null;
	
	@JsonProperty("accountNo")
	private String accountNo = null;
	
	@JsonProperty("processDate")
	private String processDate = null;
	
	@JsonProperty("referenceNo")
	private String referenceNo = null;
	
	@JsonProperty("opStat")
	private String opStat = null;
		
	public LoadConformityRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public LoadConformityRequest memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public LoadConformityRequest accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}
	
	public LoadConformityRequest processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}
	
	public LoadConformityRequest referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}
	
	public LoadConformityRequest opStat(String opStat) {
		this.opStat = opStat;
		return this;
	}
	
	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}
	
	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getAccountNo() {
		return accountNo;
	}
	
	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{8}$")
	public String getProcessDate() {
		return processDate;
	}
	
	/**
	 * Get referenceNo
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getReferenceNo() {
		return referenceNo;
	}
	
	/**
	 * Get opStat
	 * 
	 * @return opStat
	 **/
	@JsonProperty("opStat")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^(MT|MR|MG|OG|OR|HC)$")
	public String getOpStat() {
		return opStat;
	}
	
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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
	
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}
	
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		LoadConformityRequest loadConformityRequest = (LoadConformityRequest) o;
		return Objects.equals(this.requestHeader, loadConformityRequest.requestHeader)
						&& Objects.equals(this.memberCode, loadConformityRequest.memberCode)
						&& Objects.equals(this.accountNo, loadConformityRequest.accountNo)
						&& Objects.equals(this.processDate, loadConformityRequest.processDate)
						&& Objects.equals(this.referenceNo, loadConformityRequest.referenceNo)
						&& Objects.equals(this.opStat, loadConformityRequest.opStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, memberCode, accountNo, processDate, referenceNo, opStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LoadConformityRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
		sb.append("    opStat: ").append(toIndentedString(opStat)).append("\n");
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
