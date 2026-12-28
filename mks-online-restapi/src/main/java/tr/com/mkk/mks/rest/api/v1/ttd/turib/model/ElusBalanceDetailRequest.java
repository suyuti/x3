package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;

public class ElusBalanceDetailRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("subAccountCode")
	private String subAccountCode = null;
	
	@JsonProperty("licenceNumber")
	private String licenceNumber = null;

	/**
	 * ISIN
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "ISIN")
	@Pattern(regexp = "^[A-Z0-9]{12}$")
	@NotNull
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * Ek Tanım
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(description = "Ek Tanım")
	@Pattern(regexp = "^[a-zA-Z0-9]{1,9}$")
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * Alt Hesap
	 * 
	 * @return subAccountCode
	 **/
	@JsonProperty("subAccountCode")
	@Schema(description = "Alt Hesap")
	@Pattern(regexp = "^[A-Z]{4}$")
	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}
	
	/**
	 * Lisans Numarası
	 * 
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	@Schema(description = "Lisans Numarası")
	@Pattern(regexp = "^.{1,50}$")
	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	/**
	 * 
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusBalanceDetailRequest elusBalanceDetailRequest = (ElusBalanceDetailRequest) o;
		return Objects.equals(this.requestHeader, elusBalanceDetailRequest.requestHeader)
						&& Objects.equals(this.isin, elusBalanceDetailRequest.isin)
						&& Objects.equals(this.addDefCode, elusBalanceDetailRequest.addDefCode)
						&& Objects.equals(this.subAccountCode, elusBalanceDetailRequest.subAccountCode)
						&& Objects.equals(this.licenceNumber, elusBalanceDetailRequest.licenceNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, isin, addDefCode, subAccountCode, licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusBalanceDetailRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    subAccountCode: ").append(toIndentedString(subAccountCode)).append("\n");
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
