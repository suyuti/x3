package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ValidateAccountRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("invsAccNo")
	private String invsAccNo = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;
	
	public ValidateAccountRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	public ValidateAccountRequest instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}

	public ValidateAccountRequest invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}

	public ValidateAccountRequest identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	public ValidateAccountRequest taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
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
	 * Üye Kodu
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(example = "LD123", requiredMode = RequiredMode.REQUIRED, description = "Üye Kodu")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	@Size(min = 3, max = 8)
	@Valid
	public String getInstCode() {
		return instCode;
	}
	
	/**
	 * LD Şube Kodu
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Hesap Numarası")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	@Size(min = 3, max = 15)
	@Valid
	public String getInvsAccNo() {
		return invsAccNo;
	}
	
	/**
	 * T.C. Kimlik No
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(description = "T.C. Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{11}$")
	@Valid
	public String getIdentityNumber() {
		return identityNumber;
	}
	
	/**
	 * Vergi Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Vergi Numarası")
	@Pattern(regexp = "^[0-9]{10}$")
	@Valid
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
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
		ValidateAccountRequest validateAccountRequest = (ValidateAccountRequest) o;

		return Objects.equals(this.requestHeader, validateAccountRequest.requestHeader)
						&& Objects.equals(this.instCode, validateAccountRequest.instCode)
						&& Objects.equals(this.invsAccNo, validateAccountRequest.invsAccNo)
						&& Objects.equals(this.identityNumber, validateAccountRequest.identityNumber)
						&& Objects.equals(this.taxIdentityNo, validateAccountRequest.taxIdentityNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, instCode, invsAccNo, identityNumber, taxIdentityNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ValidateAccountRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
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
	
	@AssertTrue(message = "TC Kimlik Numarası veya Vergi numarası girilmelidir.")
	@Schema(hidden = true)
	public boolean isIdentityOrTaxProvided() {
		return identityNumber != null || taxIdentityNo != null;
	}

}
