package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class UpdateCancelProxyRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("processType")
	private String processType = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("proxyRegistryNumber")
	private String proxyRegistryNumber = null;

	@JsonProperty("proxyStartDate")
	private String proxyStartDate = null;

	@JsonProperty("proxyExpiryDate")
	private String proxyExpiryDate = null;

	@JsonProperty("newProxyReasonAccountOpening")
	private String newProxyReasonAccountOpening = null;

	@JsonProperty("newProxyReasonTrade")
	private String newProxyReasonTrade = null;

	@JsonProperty("newProxyReasonOther")
	private String newProxyReasonOther = null;

	@JsonProperty("newProxyStartDate")
	private String newProxyStartDate = null;

	@JsonProperty("newProxyExpiryDate")
	private String newProxyExpiryDate = null;

	@JsonProperty("proxyExplanation")
	private String proxyExplanation = null;

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İşlem türü")
	@NotNull
	@Valid
	@Pattern(regexp = "^[UC]$")
	public String getProcessType() {
		return processType;
	}

	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Güncellenmek istenen kayda ait üye kodu")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getMemberCode() {
		return memberCode;
	}

	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Güncellenmek istenen kayda ait yatırımcı hesap numarası")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getAccountNumber() {
		return accountNumber;
	}

	@JsonProperty("proxyRegistryNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Güncellenmek istenen kayda ait sicil numarası")
	@NotNull
	@Valid
	@Pattern(regexp = "[0-9]{8}")
	public String getProxyRegistryNumber() {
		return proxyRegistryNumber;
	}

	@JsonProperty("proxyStartDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Vekalet başlangıç tarihi")
	@NotNull
	@Valid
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
	 * Get newProxyReasonAccountOpening
	 * 
	 * @return newProxyReasonAccountOpening
	 **/
	@JsonProperty("newProxyReasonAccountOpening")
	@Schema(description = "Güncellenecek Vekalet konusu(Hesap açım)")
	@Valid
	@Pattern(regexp = "^[YN]$")
	public String getNewProxyReasonAccountOpening() {
		return newProxyReasonAccountOpening;
	}

	/**
	 * Get newProxyReasonTrade
	 * 
	 * @return newProxyReasonTrade
	 **/
	@JsonProperty("newProxyReasonTrade")
	@Schema(description = "Güncellenecek Vekalet konusu(Alım - Satım)")
	@Valid
	@Pattern(regexp = "^[YN]$")
	public String getNewProxyReasonTrade() {
		return newProxyReasonTrade;
	}

	/**
	 * Get newProxyReasonOther
	 * 
	 * @return newProxyReasonOther
	 **/
	@JsonProperty("newProxyReasonOther")
	@Schema(description = "Güncellenecek Vekalet konusu(Diğer)")
	@Valid
	@Pattern(regexp = "^[YN]$")
	public String getNewProxyReasonOther() {
		return newProxyReasonOther;
	}

	/**
	 * Get newProxyStartDate
	 * 
	 * @return newProxyStartDate
	 **/
	@JsonProperty("newProxyStartDate")
	@Schema(description = "Güncellenecek Vekalet başlangıç tarihi")
	@Valid
	@Pattern(regexp = "(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])")
	public String getNewProxyStartDate() {
		return newProxyStartDate;
	}

	/**
	 * Get newProxyExpiryDate
	 * 
	 * @return newProxyExpiryDate
	 **/
	@JsonProperty("newProxyExpiryDate")
	@Schema(description = "Güncellenecek Vekalet bitiş tarihi")
	@Valid
	@Pattern(regexp = "^$|^(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])$")
	public String getNewProxyExpiryDate() {
		return newProxyExpiryDate;
	}

	/**
	 * Get proxyExplanation
	 * 
	 * @return proxyExplanation
	 **/
	@JsonProperty("proxyExplanation")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Açıklama")
	@Valid
	@NotNull
	@Pattern(regexp = "^.{1,100}$")
	public String getProxyExplanation() {
		return proxyExplanation;
	}
	
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	public void setProcessType(String processType) {
		this.processType = processType;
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
	
	public void setProxyStartDate(String proxyStartDate) {
		this.proxyStartDate = proxyStartDate;
	}

	public void setProxyExpiryDate(String proxyExpiryDate) {
		this.proxyExpiryDate = proxyExpiryDate;
	}

	public void setNewProxyReasonAccountOpening(String newProxyReasonAccountOpening) {
		this.newProxyReasonAccountOpening = newProxyReasonAccountOpening;
	}

	public void setNewProxyReasonTrade(String newProxyReasonTrade) {
		this.newProxyReasonTrade = newProxyReasonTrade;
	}

	public void setNewProxyReasonOther(String newProxyReasonOther) {
		this.newProxyReasonOther = newProxyReasonOther;
	}

	public void setNewProxyStartDate(String newProxyStartDate) {
		this.newProxyStartDate = newProxyStartDate;
	}

	public void setNewProxyExpiryDate(String newProxyExpiryDate) {
		this.newProxyExpiryDate = newProxyExpiryDate;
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

		UpdateCancelProxyRequest updateCancelProxyRequest = (UpdateCancelProxyRequest) o;
		return Objects.equals(this.requestHeader, updateCancelProxyRequest.requestHeader)
				&& Objects.equals(this.processType, updateCancelProxyRequest.processType)
				&& Objects.equals(this.memberCode, updateCancelProxyRequest.memberCode)
				&& Objects.equals(this.accountNumber, updateCancelProxyRequest.accountNumber)
				&& Objects.equals(this.proxyRegistryNumber, updateCancelProxyRequest.proxyRegistryNumber)
				&& Objects.equals(this.proxyStartDate, updateCancelProxyRequest.proxyStartDate)
				&& Objects.equals(this.proxyExpiryDate, updateCancelProxyRequest.proxyExpiryDate)
				&& Objects.equals(this.newProxyReasonAccountOpening,
						updateCancelProxyRequest.newProxyReasonAccountOpening)
				&& Objects.equals(this.newProxyReasonTrade, updateCancelProxyRequest.newProxyReasonTrade)
				&& Objects.equals(this.newProxyReasonOther, updateCancelProxyRequest.newProxyReasonOther)
				&& Objects.equals(this.newProxyStartDate, updateCancelProxyRequest.newProxyStartDate)
				&& Objects.equals(this.newProxyExpiryDate, updateCancelProxyRequest.newProxyExpiryDate)
				&& Objects.equals(this.proxyExplanation, updateCancelProxyRequest.proxyExplanation);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, processType, memberCode, accountNumber, proxyRegistryNumber, proxyStartDate,
				proxyExpiryDate, newProxyReasonAccountOpening, newProxyReasonTrade, newProxyReasonOther,
				newProxyStartDate, newProxyExpiryDate, proxyExplanation);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateCancelProxyRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    proxyRegistryNumber: ").append(toIndentedString(proxyRegistryNumber)).append("\n");
		sb.append("    proxyStartDate: ").append(toIndentedString(proxyStartDate)).append("\n");
		sb.append("    proxyExpiryDate: ").append(toIndentedString(proxyExpiryDate)).append("\n");
		sb.append("    newProxyReasonAccountOpening: ").append(toIndentedString(newProxyReasonAccountOpening))
				.append("\n");
		sb.append("    newProxyReasonTrade: ").append(toIndentedString(newProxyReasonTrade)).append("\n");
		sb.append("    newProxyReasonOther: ").append(toIndentedString(newProxyReasonOther)).append("\n");
		sb.append("    newProxyStartDate: ").append(toIndentedString(newProxyStartDate)).append("\n");
		sb.append("    newProxyExpiryDate: ").append(toIndentedString(newProxyExpiryDate)).append("\n");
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
