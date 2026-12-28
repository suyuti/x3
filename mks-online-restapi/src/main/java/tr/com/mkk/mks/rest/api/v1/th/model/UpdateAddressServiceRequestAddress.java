package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * UpdateAddressServiceRequestAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-26T23:12:05.295867766Z[GMT]")
public class UpdateAddressServiceRequestAddress   {
	
  @JsonProperty("addressType")
  private String addressType = null;

  @JsonProperty("cellTelephoneNumber")
  private String cellTelephoneNumber = null;

  @JsonProperty("emailAddress")
  private String emailAddress = null;

  @JsonProperty("district")
  private String district = null;

  @JsonProperty("ward")
  private String ward = null;

  @JsonProperty("address1")
  private String address1 = null;

  @JsonProperty("address2")
  private String address2 = null;

  @JsonProperty("address3")
  private String address3 = null;

  @JsonProperty("domesticAddress")
  private UpdateAddressServiceRequestAddressDomesticAddress domesticAddress = null;

  @JsonProperty("foreignAddress")
  private UpdateAddressServiceRequestAddressForeignAddress foreignAddress = null;

  public UpdateAddressServiceRequestAddress addressType(String addressType) {
    this.addressType = addressType;
    return this;
  }

  /**
   * Get addressType
   * @return addressType
   **/
  @JsonProperty("addressType")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
  @Pattern(regexp = "^[AEID]$")
  @Valid
  public String getAddressType() {
    return addressType;
  }

  public void setAddressType(String addressType) {
    this.addressType = addressType;
  }

  public UpdateAddressServiceRequestAddress cellTelephoneNumber(String cellTelephoneNumber) {
    this.cellTelephoneNumber = cellTelephoneNumber;
    return this;
  }

  /**
   * Get cellTelephoneNumber
   * @return cellTelephoneNumber
   **/
  @JsonProperty("cellTelephoneNumber")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "[0-9]{1,15}")
  public String getCellTelephoneNumber() {
    return cellTelephoneNumber;
  }

  public void setCellTelephoneNumber(String cellTelephoneNumber) {
    this.cellTelephoneNumber = cellTelephoneNumber;
  }

  public UpdateAddressServiceRequestAddress emailAddress(String emailAddress) {
    this.emailAddress = emailAddress;
    return this;
  }

  /**
   * Get emailAddress
   * @return emailAddress
   **/
  @JsonProperty("emailAddress")
  @Schema(description = "")
  @Valid
  @Size(max = 50)
  public String getEmailAddress() {
    return emailAddress;
  }

  public void setEmailAddress(String emailAddress) {
    this.emailAddress = emailAddress;
  }

  public UpdateAddressServiceRequestAddress district(String district) {
    this.district = district;
    return this;
  }

  /**
   * Get district
   * @return district
   **/
  @JsonProperty("district")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,20}$")
  public String getDistrict() {
    return district;
  }

  public void setDistrict(String district) {
    this.district = district;
  }

  public UpdateAddressServiceRequestAddress ward(String ward) {
    this.ward = ward;
    return this;
  }

  /**
   * Get ward
   * @return ward
   **/
  @JsonProperty("ward")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,50}$")
  public String getWard() {
    return ward;
  }

  public void setWard(String ward) {
    this.ward = ward;
  }

  public UpdateAddressServiceRequestAddress address1(String address1) {
    this.address1 = address1;
    return this;
  }

  /**
   * Get address1
   * @return address1
   **/
  @JsonProperty("address1")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,100}$")
  public String getAddress1() {
    return address1;
  }

  public void setAddress1(String address1) {
    this.address1 = address1;
  }

  public UpdateAddressServiceRequestAddress address2(String address2) {
    this.address2 = address2;
    return this;
  }

  /**
   * Get address2
   * @return address2
   **/
  @JsonProperty("address2")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,100}$")
  public String getAddress2() {
    return address2;
  }

  public void setAddress2(String address2) {
    this.address2 = address2;
  }

  public UpdateAddressServiceRequestAddress address3(String address3) {
    this.address3 = address3;
    return this;
  }

  /**
   * Get address3
   * @return address3
   **/
  @JsonProperty("address3")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,100}$")
  public String getAddress3() {
    return address3;
  }

  public void setAddress3(String address3) {
    this.address3 = address3;
  }

  public UpdateAddressServiceRequestAddress domesticAddress(UpdateAddressServiceRequestAddressDomesticAddress domesticAddress) {
    this.domesticAddress = domesticAddress;
    return this;
  }

  /**
   * Get domesticAddress
   * @return domesticAddress
   **/
  @JsonProperty("domesticAddress")
  @Schema(description = "")
  @Valid
  public UpdateAddressServiceRequestAddressDomesticAddress getDomesticAddress() {
    return domesticAddress;
  }

  public void setDomesticAddress(UpdateAddressServiceRequestAddressDomesticAddress domesticAddress) {
    this.domesticAddress = domesticAddress;
  }

  public UpdateAddressServiceRequestAddress foreignAddress(UpdateAddressServiceRequestAddressForeignAddress foreignAddress) {
    this.foreignAddress = foreignAddress;
    return this;
  }

  /**
   * Get foreignAddress
   * @return foreignAddress
   **/
  @JsonProperty("foreignAddress")
  @Schema(description = "")
  @Valid
  public UpdateAddressServiceRequestAddressForeignAddress getForeignAddress() {
    return foreignAddress;
  }

  public void setForeignAddress(UpdateAddressServiceRequestAddressForeignAddress foreignAddress) {
    this.foreignAddress = foreignAddress;
  }


  @Override
  public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    UpdateAddressServiceRequestAddress updateAddressServiceRequestAddress = (UpdateAddressServiceRequestAddress) o;
    return Objects.equals(this.addressType, updateAddressServiceRequestAddress.addressType) &&
        Objects.equals(this.cellTelephoneNumber, updateAddressServiceRequestAddress.cellTelephoneNumber) &&
        Objects.equals(this.emailAddress, updateAddressServiceRequestAddress.emailAddress) &&
        Objects.equals(this.district, updateAddressServiceRequestAddress.district) &&
        Objects.equals(this.ward, updateAddressServiceRequestAddress.ward) &&
        Objects.equals(this.address1, updateAddressServiceRequestAddress.address1) &&
        Objects.equals(this.address2, updateAddressServiceRequestAddress.address2) &&
        Objects.equals(this.address3, updateAddressServiceRequestAddress.address3) &&
        Objects.equals(this.domesticAddress, updateAddressServiceRequestAddress.domesticAddress) &&
        Objects.equals(this.foreignAddress, updateAddressServiceRequestAddress.foreignAddress);
  }

	@Override
	public int hashCode() {
		return Objects.hash(addressType, cellTelephoneNumber, emailAddress, district, ward, address1, address2,
				address3, domesticAddress, foreignAddress);
	}


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateAddressServiceRequestAddress {\n");
    
    sb.append("    addressType: ").append(toIndentedString(addressType)).append("\n");
    sb.append("    cellTelephoneNumber: ").append(toIndentedString(cellTelephoneNumber)).append("\n");
    sb.append("    emailAddress: ").append(toIndentedString(emailAddress)).append("\n");
    sb.append("    district: ").append(toIndentedString(district)).append("\n");
    sb.append("    ward: ").append(toIndentedString(ward)).append("\n");
    sb.append("    address1: ").append(toIndentedString(address1)).append("\n");
    sb.append("    address2: ").append(toIndentedString(address2)).append("\n");
    sb.append("    address3: ").append(toIndentedString(address3)).append("\n");
    sb.append("    domesticAddress: ").append(toIndentedString(domesticAddress)).append("\n");
    sb.append("    foreignAddress: ").append(toIndentedString(foreignAddress)).append("\n");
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
