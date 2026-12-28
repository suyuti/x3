package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * InvestorResultInfoServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-03-06T16:02:03.686662253Z[GMT]")
public class InvestorResultInfoServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("memberId")
	private String memberId = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	public InvestorResultInfoServiceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public InvestorResultInfoServiceRequest accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema( description = "Yatırımcı Hesap Numarası")
	@Pattern(regexp = "^[A-Z0-9]{1,15}$", message = "Hesap numarası yalnızca büyük harfler ve rakamlardan oluşmalı ve 1 ile 15 karakter uzunluğunda olmalıdır.")
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public InvestorResultInfoServiceRequest memberId(String memberId) {
		this.memberId = memberId;
		return this;
	}

	/**
	 * Get memberId
	 * 
	 * @return memberId
	 **/
	@JsonProperty("memberId")
	@Schema(  description = "Üye Kodu")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$", message = "Üye Kodu yalnızca büyük harfler ve rakamlardan oluşmalı ve 3 ile 8 karakter uzunluğunda olmalıdır.")
	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public InvestorResultInfoServiceRequest identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	/**
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema( description = "Yatırımcının TC/Yabancı Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{11}$", message = "Kimlik numarası yalnızca rakamlardan oluşmalı ve 11 karakter uzunluğunda olmalıdır.")

	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public InvestorResultInfoServiceRequest taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema( description = "Yatırımcının Vergi Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{10}$", message = "Vergi kimlik numarası yalnızca rakamlardan oluşmalı ve 10 karakter uzunluğunda olmalıdır.")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		InvestorResultInfoServiceRequest investorResultInfoServiceRequest = (InvestorResultInfoServiceRequest) o;
		return Objects.equals(this.requestHeader, investorResultInfoServiceRequest.requestHeader)
						&& Objects.equals(this.accountNumber, investorResultInfoServiceRequest.accountNumber)
						&& Objects.equals(this.memberId, investorResultInfoServiceRequest.memberId)
						&& Objects.equals(this.identityNumber, investorResultInfoServiceRequest.identityNumber)
						&& Objects.equals(this.taxIdentityNo, investorResultInfoServiceRequest.taxIdentityNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, accountNumber, memberId, identityNumber, taxIdentityNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvestorResultInfoServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    memberId: ").append(toIndentedString(memberId)).append("\n");
		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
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
