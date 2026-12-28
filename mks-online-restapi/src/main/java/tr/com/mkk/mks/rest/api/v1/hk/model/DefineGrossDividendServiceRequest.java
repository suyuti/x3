package tr.com.mkk.mks.rest.api.v1.hk.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * DefineGrossDividendServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T10:03:20.934574498Z[GMT]")
public class DefineGrossDividendServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("invsAccNo")
	private String invsAccNo = null;

	@JsonProperty("hasRepresentative")
	private String hasRepresentative = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("representativeTitle")
	private String representativeTitle = null;

	@JsonProperty("residentCountryCode")
	private String residentCountryCode = null;

	@JsonProperty("address")
	private String address = null;

	public DefineGrossDividendServiceRequest requestHeader(RequestHeader requestHeader) {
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

	public DefineGrossDividendServiceRequest instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}

	/**
	 * Brüt Temettü talebi tanımlanacak Üye Kodu
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Brüt Temettü talebi tanımlanacak Üye Kodu")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	@Valid
	public String getInstCode() {
		return instCode;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public DefineGrossDividendServiceRequest invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}

	/**
	 * Brüt Temettü talebi tanımlanacak Hesap Numarası
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Brüt Temettü talebi tanımlanacak Hesap Numarası")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	@Valid
	public String getInvsAccNo() {
		return invsAccNo;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}

	public DefineGrossDividendServiceRequest hasRepresentative(String hasRepresentative) {
		this.hasRepresentative = hasRepresentative;
		return this;
	}

	/**
	 * Türkiye&#x27;de Daimi Temsilcisi Var?
	 * 
	 * @return hasRepresentative
	 **/
	@JsonProperty("hasRepresentative")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Türkiye'de Daimi Temsilcisi Var?")
	@NotNull
	@Pattern(regexp = "^[YN]$")
	@Valid
	public String getHasRepresentative() {
		return hasRepresentative;
	}

	public void setHasRepresentative(String hasRepresentative) {
		this.hasRepresentative = hasRepresentative;
	}

	public DefineGrossDividendServiceRequest taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Vergi Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vergi Numarası ")
	@NotNull
	@Pattern(regexp = "^[0-9]{10}$")
	@Valid
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public DefineGrossDividendServiceRequest taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Vergi Dairesi
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Vergi Dairesi ")
	@Pattern(regexp = "^.{1,50}$")
	@Valid
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public DefineGrossDividendServiceRequest title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Ünvan
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "Ünvan")
	@Pattern(regexp = "^.{1,100}$")
	@Valid
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public DefineGrossDividendServiceRequest representativeTitle(String representativeTitle) {
		this.representativeTitle = representativeTitle;
		return this;
	}

	/**
	 * Temsilci Ünvanı
	 * 
	 * @return representativeTitle
	 **/
	@JsonProperty("representativeTitle")
	@Schema(description = "Temsilci Ünvanı")
	@Pattern(regexp = "^.{1,100}$")
	@Valid
	public String getRepresentativeTitle() {
		return representativeTitle;
	}

	public void setRepresentativeTitle(String representativeTitle) {
		this.representativeTitle = representativeTitle;
	}

	public DefineGrossDividendServiceRequest residentCountryCode(String residentCountryCode) {
		this.residentCountryCode = residentCountryCode;
		return this;
	}

	/**
	 * Mukim Olunan Ülke Kodu
	 * 
	 * @return residentCountryCode
	 **/
	@JsonProperty("residentCountryCode")
	@Schema(description = "Mukim Olunan Ülke Kodu ")
	@Pattern(regexp = "[A-Z]{2}")
	@Valid
	public String getResidentCountryCode() {
		return residentCountryCode;
	}

	public void setResidentCountryCode(String residentCountryCode) {
		this.residentCountryCode = residentCountryCode;
	}

	public DefineGrossDividendServiceRequest address(String address) {
		this.address = address;
		return this;
	}

	/**
	 * Adres
	 * 
	 * @return address
	 **/
	@JsonProperty("address")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adres")
	@NotNull
	@Pattern(regexp = "^.{10,250}$")
	@Valid
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		DefineGrossDividendServiceRequest defineGrossDividendServiceRequest = (DefineGrossDividendServiceRequest) o;
		return Objects.equals(this.requestHeader, defineGrossDividendServiceRequest.requestHeader)
						&& Objects.equals(this.instCode, defineGrossDividendServiceRequest.instCode)
						&& Objects.equals(this.invsAccNo, defineGrossDividendServiceRequest.invsAccNo)
						&& Objects.equals(this.hasRepresentative, defineGrossDividendServiceRequest.hasRepresentative)
						&& Objects.equals(this.taxIdentityNo, defineGrossDividendServiceRequest.taxIdentityNo)
						&& Objects.equals(this.taxDepartment, defineGrossDividendServiceRequest.taxDepartment)
						&& Objects.equals(this.title, defineGrossDividendServiceRequest.title)
						&& Objects.equals(this.representativeTitle,
										defineGrossDividendServiceRequest.representativeTitle)
						&& Objects.equals(this.residentCountryCode,
										defineGrossDividendServiceRequest.residentCountryCode)
						&& Objects.equals(this.address, defineGrossDividendServiceRequest.address);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, instCode, invsAccNo, hasRepresentative, taxIdentityNo, taxDepartment, title,
						representativeTitle, residentCountryCode, address);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DefineGrossDividendServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
		sb.append("    hasRepresentative: ").append(toIndentedString(hasRepresentative)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    representativeTitle: ").append(toIndentedString(representativeTitle)).append("\n");
		sb.append("    residentCountryCode: ").append(toIndentedString(residentCountryCode)).append("\n");
		sb.append("    address: ").append(toIndentedString(address)).append("\n");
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
