package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class DefineProxyRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("proxyRegistryNumber")
	private String proxyRegistryNumber = null;

	@JsonProperty("proxyFirstName")
	private String proxyFirstName = null;

	@JsonProperty("proxyLastName")
	private String proxyLastName = null;

	@JsonProperty("proxyReasonAccountOpening")
	private String proxyReasonAccountOpening = null;

	@JsonProperty("proxyReasonTrade")
	private String proxyReasonTrade = null;

	@JsonProperty("proxyReasonOther")
	private String proxyReasonOther = null;

	@JsonProperty("proxyStartDate")
	private String proxyStartDate = null;

	@JsonProperty("proxyExpiryDate")
	private String proxyExpiryDate = null;

	@JsonProperty("proxyExplanation")
	private String proxyExplanation = null;

	public DefineProxyRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	public DefineProxyRequest memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	public DefineProxyRequest accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public DefineProxyRequest proxyRegistryNumber(String proxyRegistryNumber) {
		this.proxyRegistryNumber = proxyRegistryNumber;
		return this;
	}

	public DefineProxyRequest proxyFirstName(String proxyFirstName) {
		this.proxyFirstName = proxyFirstName;
		return this;
	}

	public DefineProxyRequest proxyLastName(String proxyLastName) {
		this.proxyLastName = proxyLastName;
		return this;
	}

	public DefineProxyRequest proxyReasonAccountOpening(String proxyReasonAccountOpening) {
		this.proxyReasonAccountOpening = proxyReasonAccountOpening;
		return this;
	}

	public DefineProxyRequest proxyReasonTrade(String proxyReasonTrade) {
		this.proxyReasonTrade = proxyReasonTrade;
		return this;
	}

	public DefineProxyRequest proxyReasonOther(String proxyReasonOther) {
		this.proxyReasonOther = proxyReasonOther;
		return this;
	}

	public DefineProxyRequest proxyStartDate(String proxyStartDate) {
		this.proxyStartDate = proxyStartDate;
		return this;
	}

	public DefineProxyRequest proxyExpiryDate(String proxyExpiryDate) {
		this.proxyExpiryDate = proxyExpiryDate;
		return this;
	}

	public DefineProxyRequest proxyExplanation(String proxyExplanation) {
		this.proxyExplanation = proxyExplanation;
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
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekil tanımlanmak istenen üye kodu")
	@Valid
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getMemberCode() {
		return memberCode;
	}

	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekil tanımlanmak istenen yatırımcı hesap numarası")
	@Valid
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * Get proxyRegistryNumber
	 * 
	 * @return proxyRegistryNumber
	 **/
	@JsonProperty("proxyRegistryNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekil olarak tanımlanmak istenen sicil numarası")
	@Valid
	@NotNull
	@Pattern(regexp = "[0-9]{8}")
	public String getProxyRegistryNumber() {
		return proxyRegistryNumber;
	}

	/**
	 * Get proxyFirstName
	 * 
	 * @return proxyFirstName
	 **/
	@JsonProperty("proxyFirstName")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekil olarak tanımlanmak istenen sicile ait ad bilgisi")
	@Valid
	@NotNull
	@Pattern(regexp = "^.{1,40}$")
	public String getProxyFirstName() {
		return proxyFirstName;
	}

	/**
	 * Get proxyLastName
	 * 
	 * @return proxyLastName
	 **/
	@JsonProperty("proxyLastName")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekil olarak tanımlanmak istenen sicile ait soyad bilgisi")
	@Valid
	@NotNull
	@Pattern(regexp = "^.{1,40}$")
	public String getProxyLastName() {
		return proxyLastName;
	}

	/**
	 * Get proxyReasonAccountOpening
	 * 
	 * @return proxyReasonAccountOpening
	 **/
	@JsonProperty("proxyReasonAccountOpening")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekalet konusu(Hesap açım)")
	@Valid
	@NotNull
	@Pattern(regexp = "^[YN]$")
	public String getProxyReasonAccountOpening() {
		return proxyReasonAccountOpening;
	}

	/**
	 * Get proxyReasonTrade
	 * 
	 * @return proxyReasonTrade
	 **/
	@JsonProperty("proxyReasonTrade")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekalet konusu(Alım - Satım)")
	@Valid
	@NotNull
	@Pattern(regexp = "^[YN]$")
	public String getProxyReasonTrade() {
		return proxyReasonTrade;
	}

	/**
	 * Get proxyReasonOther
	 * 
	 * @return proxyReasonOther
	 **/
	@JsonProperty("proxyReasonOther")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekalet konusu(Diğer)")
	@Valid
	@NotNull
	@Pattern(regexp = "^[YN]$")
	public String getProxyReasonOther() {
		return proxyReasonOther;
	}

	/**
	 * Get proxyStartDate
	 * 
	 * @return proxyStartDate
	 **/
	@JsonProperty("proxyStartDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekalet başlangıç tarihi")
	@Valid
	@NotNull
	@Pattern(regexp = "(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])")
	public String getProxyStartDate() {
		return proxyStartDate;
	}

	/**
	 * Get proxyExpiryDate
	 * 
	 * @return proxyExpiryDate
	 **/
	@JsonProperty("proxyExpiryDate")
	@Schema(description = "Vekalet bitiş tarihi")
	@Valid
	@Pattern(regexp = "(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])")
	public String getProxyExpiryDate() {
		return proxyExpiryDate;
	}

	/**
	 * Get proxyExplanation
	 * 
	 * @return proxyExplanation
	 **/
	@JsonProperty("proxyExplanation")
	@Schema(description = "Açıklama")
	@Valid
	@Pattern(regexp = "^.{1,100}$")
	public String getProxyExplanation() {
		return proxyExplanation;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setProxyRegistryNumber(String proxyRegistryNumber) {
		this.proxyRegistryNumber = proxyRegistryNumber;
	}

	public void setProxyFirstName(String proxyFirstName) {
		this.proxyFirstName = proxyFirstName;
	}

	public void setProxyLastName(String proxyLastName) {
		this.proxyLastName = proxyLastName;
	}

	public void setProxyReasonAccountOpening(String proxyReasonAccountOpening) {
		this.proxyReasonAccountOpening = proxyReasonAccountOpening;
	}

	public void setProxyReasonTrade(String proxyReasonTrade) {
		this.proxyReasonTrade = proxyReasonTrade;
	}

	public void setProxyReasonOther(String proxyReasonOther) {
		this.proxyReasonOther = proxyReasonOther;
	}

	public void setProxyStartDate(String proxyStartDate) {
		this.proxyStartDate = proxyStartDate;
	}

	public void setProxyExpiryDate(String proxyExpiryDate) {
		this.proxyExpiryDate = proxyExpiryDate;
	}

	public void setProxyExplanation(String proxyExplanation) {
		this.proxyExplanation = proxyExplanation;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		DefineProxyRequest defineProxyRequest = (DefineProxyRequest) o;
		return Objects.equals(this.requestHeader, defineProxyRequest.requestHeader)
				&& Objects.equals(this.memberCode, defineProxyRequest.memberCode)
				&& Objects.equals(this.accountNumber, defineProxyRequest.accountNumber)
				&& Objects.equals(this.proxyRegistryNumber, defineProxyRequest.proxyRegistryNumber)
				&& Objects.equals(this.proxyFirstName, defineProxyRequest.proxyFirstName)
				&& Objects.equals(this.proxyLastName, defineProxyRequest.proxyLastName)
				&& Objects.equals(this.proxyReasonAccountOpening, defineProxyRequest.proxyReasonAccountOpening)
				&& Objects.equals(this.proxyReasonTrade, defineProxyRequest.proxyReasonTrade)
				&& Objects.equals(this.proxyReasonOther, defineProxyRequest.proxyReasonOther)
				&& Objects.equals(this.proxyStartDate, defineProxyRequest.proxyStartDate)
				&& Objects.equals(this.proxyExpiryDate, defineProxyRequest.proxyExpiryDate)
				&& Objects.equals(this.proxyExplanation, defineProxyRequest.proxyExplanation);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, memberCode, accountNumber, proxyRegistryNumber, proxyFirstName,
				proxyLastName, proxyReasonAccountOpening, proxyReasonTrade, proxyReasonOther, proxyStartDate,
				proxyExpiryDate, proxyExplanation);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DefineProxyRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    proxyRegistryNumber: ").append(toIndentedString(proxyRegistryNumber)).append("\n");
		sb.append("    proxyFirstName: ").append(toIndentedString(proxyFirstName)).append("\n");
		sb.append("    proxyLastName: ").append(toIndentedString(proxyLastName)).append("\n");
		sb.append("    proxyReasonAccountOpening: ").append(toIndentedString(proxyReasonAccountOpening)).append("\n");
		sb.append("    proxyReasonTrade: ").append(toIndentedString(proxyReasonTrade)).append("\n");
		sb.append("    proxyReasonOther: ").append(toIndentedString(proxyReasonOther)).append("\n");
		sb.append("    proxyStartDate: ").append(toIndentedString(proxyStartDate)).append("\n");
		sb.append("    proxyExpiryDate: ").append(toIndentedString(proxyExpiryDate)).append("\n");
		sb.append("    proxyExplanation: ").append(toIndentedString(proxyExplanation)).append("\n");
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
