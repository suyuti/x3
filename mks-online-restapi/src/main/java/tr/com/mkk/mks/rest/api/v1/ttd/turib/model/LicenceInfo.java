package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class LicenceInfo {

	@JsonProperty("licenceStartDate")
	private String licenceStartDate = null;

	@JsonProperty("licenceEndDate")
	private String licenceEndDate = null;

	@JsonProperty("securityTypeCode")
	private String securityTypeCode = null;

	@JsonProperty("totalCapacity")
	private String totalCapacity = null;

	@JsonProperty("licenceNumber")
	private String licenceNumber = null;

	
	/**
	 * 
	 * @param licenceStartDate
	 * @return
	 */
	public LicenceInfo licenceStartDate(String licenceStartDate) {
		this.licenceStartDate = licenceStartDate;
		return this;
	}
	
	/**
	 * 
	 * @param licenceEndDate
	 * @return
	 */
	public LicenceInfo licenceEndDate(String licenceEndDate) {
		this.licenceEndDate = licenceEndDate;
		return this;
	}
	
	/**
	 * 
	 * @param securityTypeCode
	 * @return
	 */
	public LicenceInfo securityTypeCode(String securityTypeCode) {
		this.securityTypeCode = securityTypeCode;
		return this;
	}
	
	/**
	 * 
	 * @param totalCapacity
	 * @return
	 */
	public LicenceInfo totalCapacity(String totalCapacity) {
		this.totalCapacity = totalCapacity;
		return this;
	}

	/**
	 *
	 * @param licenceNumber
	 * @return
	 */
	public LicenceInfo licenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
		return this;
	}



	/**
	 * Get licenceStartDate
	 * 
	 * @return licenceStartDate
	 **/
	@JsonProperty("licenceStartDate")
	@Schema(description = "")
	public String getLicenceStartDate() {
		return licenceStartDate;
	}
	
	/**
	 * Get licenceEndDate
	 * 
	 * @return licenceEndDate
	 **/
	@JsonProperty("licenceEndDate")
	@Schema(description = "")
	public String getLicenceEndDate() {
		return licenceEndDate;
	}
	
	/**
	 * Get securityTypeCode
	 * 
	 * @return securityTypeCode
	 **/
	@JsonProperty("securityTypeCode")
	@Schema(description = "")
	public String getSecurityTypeCode() {
		return securityTypeCode;
	}
	
	/**
	 * Get totalCapacity
	 * 
	 * @return totalCapacity
	 **/
	@JsonProperty("totalCapacity")
	@Schema(description = "")
	public String getTotalCapacity() {
		return totalCapacity;
	}

	/**
	 * Get licenceNumber
	 *
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	@Schema(description = "")
	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setLicenceStartDate(String licenceStartDate) {
		this.licenceStartDate = licenceStartDate;
	}

	public void setLicenceEndDate(String licenceEndDate) {
		this.licenceEndDate = licenceEndDate;
	}

	public void setSecurityTypeCode(String securityTypeCode) {
		this.securityTypeCode = securityTypeCode;
	}

	public void setTotalCapacity(String totalCapacity) {this.totalCapacity = totalCapacity;}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}


	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		LicenceInfo licenceInfo = (LicenceInfo) o;

		return Objects.equals(this.licenceStartDate, licenceInfo.licenceStartDate)
						&& Objects.equals(this.licenceEndDate, licenceInfo.licenceEndDate)
						&& Objects.equals(this.securityTypeCode, licenceInfo.securityTypeCode)
						&& Objects.equals(this.totalCapacity, licenceInfo.totalCapacity)
						&& Objects.equals(this.licenceNumber, licenceInfo.licenceNumber);

	}

	@Override
	public int hashCode() {
		return Objects.hash(licenceStartDate, licenceEndDate, securityTypeCode, totalCapacity, licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LicenceInfo {\n");

		sb.append("    licenceStartDate: ").append(toIndentedString(licenceStartDate)).append("\n");
		sb.append("    licenceEndDate: ").append(toIndentedString(licenceEndDate)).append("\n");
		sb.append("    securityTypeCode: ").append(toIndentedString(securityTypeCode)).append("\n");
		sb.append("    totalCapacity: ").append(toIndentedString(totalCapacity)).append("\n");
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
