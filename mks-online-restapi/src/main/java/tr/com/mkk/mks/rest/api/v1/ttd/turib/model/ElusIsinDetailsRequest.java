package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ElusIsinDetailsRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("creationDate")
	private String creationDate = null;

	@JsonProperty("ldMbrId")
	private String ldMbrId = null;

	@JsonProperty("secTypeCode")
	private String secTypeCode = null;

	@JsonProperty("onlyHasBalance")
	private String onlyHasBalance;

	@JsonProperty("licenceNumber")
	private String licenceNumber;

	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	/**
	 * (YYYYMMDD)
	 * 
	 * @return creationDate
	 **/
	@JsonProperty("creationDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Transfer Tarihi (YYYYMMDD)")
	@Pattern(regexp = "^\\d{4}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])$")
	@Valid
	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	/**
	 * LD Üye Kodu (Lisanlı Depo Kodu)
	 * 
	 * @return ldMbrId
	 **/
	@JsonProperty("ldMbrId")
	@Schema(description = "LD Üye Kodu (Lisanlı Depo Kodu)")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	@Valid
	public String getLdMbrId() {
		return ldMbrId;
	}

	public void setLdMbrId(String ldMbrId) {
		this.ldMbrId = ldMbrId;
	}

	@JsonProperty("secTypeCode")
	@Pattern(regexp = "^[A-Z0-9]{3}$")
	@Valid
	public String getSecTypeCode() {
		return secTypeCode;
	}

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	@JsonProperty("onlyHasBalance")
	@Pattern(regexp = "^[Y]$")
	@Valid
	public String getOnlyHasBalance() {
		return onlyHasBalance;
	}

	public void setOnlyHasBalance(String onlyHasBalance) {
		this.onlyHasBalance = onlyHasBalance;
	}

	/**
	 * Get licenceNumber
	 *
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	@Schema(description = "")
	@Pattern(regexp = "^.{1,50}$")
	@Valid
	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusIsinDetailsRequest elusIsinDetailsRequest = (ElusIsinDetailsRequest) o;
		return Objects.equals(this.requestHeader, elusIsinDetailsRequest.requestHeader)
						&& Objects.equals(this.creationDate, elusIsinDetailsRequest.creationDate)
						&& Objects.equals(this.ldMbrId, elusIsinDetailsRequest.ldMbrId)
						&& Objects.equals(this.secTypeCode, elusIsinDetailsRequest.secTypeCode)
						&& Objects.equals(this.onlyHasBalance, elusIsinDetailsRequest.onlyHasBalance)
						&& Objects.equals(this.licenceNumber, elusIsinDetailsRequest.licenceNumber);

	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, creationDate, ldMbrId, secTypeCode, onlyHasBalance,licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusIsinDetailsRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    creationDate: ").append(toIndentedString(creationDate)).append("\n");
		sb.append("    ldMbrId: ").append(toIndentedString(ldMbrId)).append("\n");
		sb.append("    secTypeCode: ").append(toIndentedString(secTypeCode)).append("\n");
		sb.append("    onlyHasBalance: ").append(toIndentedString(onlyHasBalance)).append("\n");
		sb.append("    licenceNumber: ").append(toIndentedString(licenceNumber)).append("\n");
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
