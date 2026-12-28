package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;

public class ElusIsinDetailsChangesRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("changeDate")
	private String changeDate = null;
	
	@JsonProperty("licenceNumber")
	private String licenceNumber = null;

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

	/**
	 * ISIN
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "ISIN")
	@Pattern(regexp = "^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * Değişim tarihi (YYYYMMDD formatında)
	 * 
	 * @return changeDate
	 **/
	@JsonProperty("changeDate")
	@Schema(description = "Değişim tarihi (YYYYMMDD formatında)")
	@NotNull
	@Pattern(regexp = "^(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])$")
	public String getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(String changeDate) {
		this.changeDate = changeDate;
	}
	
	/**
	 * Lisans numarası
	 * 
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	@Schema(description = "Lisans numarası")
	@Pattern(regexp = "^.{1,50}$")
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
		ElusIsinDetailsChangesRequest elusIsinDetailsChangesRequest = (ElusIsinDetailsChangesRequest) o;
		return Objects.equals(this.requestHeader, elusIsinDetailsChangesRequest.requestHeader)
						&& Objects.equals(this.isin, elusIsinDetailsChangesRequest.isin)
						&& Objects.equals(this.changeDate, elusIsinDetailsChangesRequest.changeDate) 
						&& Objects.equals(this.licenceNumber, elusIsinDetailsChangesRequest.licenceNumber);

	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, isin, changeDate, licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusIsinDetailsChangesRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    changeDate: ").append(toIndentedString(changeDate)).append("\n");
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
