package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * InvestorResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-06T11:22:14.516148951Z[GMT]")
public class InvestorResult {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("registryNo")
	private String registryNo = null;

	@JsonProperty("qualificationStat")
	private String qualificationStat = null;
	
	@JsonProperty("error")
	private Error error = null;

	public InvestorResult memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	public InvestorResult registryNo(String registryNo) {
		this.registryNo = registryNo;
		return this;
	}

	public InvestorResult qualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
		return this;
	}
	
	public InvestorResult error(Error error) {
		this.error = error;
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

	/**
	 * Get registryNo
	 * 
	 * @return registryNo
	 **/
	@JsonProperty("registryNo")
	@Schema(description = "")
	public String getRegistryNo() {
		return registryNo;
	}

	/**
	 * Get qualificationStat
	 * 
	 * @return qualificationStat
	 **/
	@JsonProperty("qualificationStat")
	@Schema(description = "")
	public String getQualificationStat() {
		return qualificationStat;
	}
	
	/**
	 * Get error
	 * 
	 * @return error
	 **/
	@JsonProperty("error")
	@Schema(description = "")
	public Error getError() {
		return error;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}

	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}
	
	public void setError(Error error) {
		this.error = error;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		InvestorResult investorResult = (InvestorResult) o;
		return Objects.equals(this.memberCode, investorResult.memberCode)
				&& Objects.equals(this.registryNo, investorResult.registryNo)
				&& Objects.equals(this.qualificationStat, investorResult.qualificationStat)
				&& Objects.equals(this.error, investorResult.error);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, registryNo, qualificationStat, error);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvestorResult {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    registryNo: ").append(toIndentedString(registryNo)).append("\n");
		sb.append("    qualificationStat: ").append(toIndentedString(qualificationStat)).append("\n");
		sb.append("    error: ").append(toIndentedString(error)).append("\n");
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
