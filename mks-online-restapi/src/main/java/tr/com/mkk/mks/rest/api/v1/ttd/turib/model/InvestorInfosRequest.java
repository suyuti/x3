package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-15T07:40:52.838255867Z[GMT]")
public class InvestorInfosRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;
	
	@JsonProperty("derivativeTvp")
	private String derivativeTvp = null;

	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public InvestorInfosRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	/**
	 * 
	 * @param memberCode
	 * @return
	 */
	public InvestorInfosRequest memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	/**
	 * 
	 * @param accountNumber
	 * @return
	 */
	public InvestorInfosRequest accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}
	
	/**
	 * 
	 * @param derivativeTvp
	 * @return
	 */
	public InvestorInfosRequest derivativeTvp(String derivativeTvp) {
		this.derivativeTvp = derivativeTvp;
		return this;
	}

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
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
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Member Code", example = "TCZ")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*", message = "memberCode validation failed !!")
	@Size(min = 3, max = 8)
	public String getMemberCode() {
		return memberCode;
	}
	
	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * Get derivativeTvp
	 * 
	 * @return derivativeTvp
	 **/
	@JsonProperty("derivativeTvp")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[Y]{1}$")
	public String getDerivativeTvp() {
		return derivativeTvp;
	}

	/**
	 * 
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	/**
	 * 
	 * @param memberCode
	 */
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	/**
	 * 
	 * @param accountNumber
	 */
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		
	}
	
	/**
	 * 
	 * @param derivativeTvp
	 */
	public void setDerivativeTvp(String derivativeTvp) {
		this.derivativeTvp = derivativeTvp;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		InvestorInfosRequest investorInfosRequest = (InvestorInfosRequest) o;
		return Objects.equals(this.requestHeader, investorInfosRequest.requestHeader)
				&& Objects.equals(this.memberCode,investorInfosRequest.memberCode)
				&& Objects.equals(this.accountNumber,  investorInfosRequest.accountNumber)
				&& Objects.equals(this.derivativeTvp,  investorInfosRequest.derivativeTvp);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, memberCode, accountNumber, derivativeTvp);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class InvestorInfosRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    derivativeTvp: ").append(toIndentedString(derivativeTvp)).append("\n");
		sb.append("}");
		
		return sb.toString();
	}
	
	private String toIndentedString(java.lang.Object o) {
		if (o == null) 
			return "null";
		
		return o.toString().replace("\n", "\n    ");
	}
}
