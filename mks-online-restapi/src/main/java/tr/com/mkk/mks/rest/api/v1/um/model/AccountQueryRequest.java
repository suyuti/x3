package tr.com.mkk.mks.rest.api.v1.um.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class AccountQueryRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;
	
	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	public AccountQueryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public AccountQueryRequest identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}
	
	public AccountQueryRequest taxIdentityNo(String taxIdentityNo) {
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
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^[0-9]{10,11}$")
	public String getIdentityNumber() {
		return identityNumber;
	}
	
	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^[0-9]{10}$")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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

		AccountQueryRequest accountQueryRequest = (AccountQueryRequest) o;
		return Objects.equals(this.requestHeader, accountQueryRequest.requestHeader)
				&& Objects.equals(this.identityNumber, accountQueryRequest.identityNumber)
				&& Objects.equals(this.taxIdentityNo, accountQueryRequest.taxIdentityNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, identityNumber, taxIdentityNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountQueryRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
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
	
	@AssertTrue(message = "TC Kimlik Numarası ve Vergi numarası aynı anda gönderilemez veya her ikisi boş bırakılamaz.")
	@Schema(hidden = true)
	public boolean isTaxOrIdentityProvided() {
	    // Biri null ise diğeri null olmamalı mantığı
	    return (identityNumber == null) != (taxIdentityNo == null);
	}

}
