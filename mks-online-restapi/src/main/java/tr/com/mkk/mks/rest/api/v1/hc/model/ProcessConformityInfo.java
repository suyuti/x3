package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class ProcessConformityInfo {

	@JsonProperty("processType")
	private String processType = null;
	
	@JsonProperty("memberCode")
	private String memberCode = null;
	
	@JsonProperty("accountNo")
	private String accountNo = null;
	
	@JsonProperty("processDate")
	private String processDate = null;
	
	@JsonProperty("referenceNo")
	private String referenceNo = null;
	
	public ProcessConformityInfo processType(String processType) {
		this.processType = processType;
		return this;
	}
	
	public ProcessConformityInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public ProcessConformityInfo accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}
	
	public ProcessConformityInfo processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}
	
	public ProcessConformityInfo referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}
	
	/**
	 * Get processType
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^(Y|N)$")
	public String getProcessType() {
		return processType;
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
	
	public void setProcessType(String processType) {
		this.processType = processType;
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
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		ProcessConformityInfo processConformityInfo = (ProcessConformityInfo) o;
		return Objects.equals(this.processType, processConformityInfo.processType)
						&& Objects.equals(this.memberCode, processConformityInfo.memberCode)
						&& Objects.equals(this.accountNo, processConformityInfo.accountNo)
						&& Objects.equals(this.processDate, processConformityInfo.processDate)
						&& Objects.equals(this.referenceNo, processConformityInfo.referenceNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(processType, memberCode, accountNo, processDate, referenceNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProcessConformityInfo {\n");
		
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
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
