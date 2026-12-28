 
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * UpdateAddressServiceRequestAddressForeignAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-26T23:12:05.295867766Z[GMT]")
public class UpdateAddressServiceRequestAddressForeignAddress   {
	
  @JsonProperty("countryCode")
  private String countryCode = null;

  @JsonProperty("postalCode")
  private String postalCode = null;

  @JsonProperty("city")
  private String city = null;

  @JsonProperty("region")
  private String region = null;

  public UpdateAddressServiceRequestAddressForeignAddress countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Get countryCode
   * @return countryCode
   **/
  @JsonProperty("countryCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
  @Valid
  @Pattern(regexp = "[A-Z]{2}")
  public String getCountryCode() {
    return countryCode;
  }

  public void setCountryCode(String countryCode) {
    this.countryCode = countryCode;
  }

  public UpdateAddressServiceRequestAddressForeignAddress postalCode(String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
   **/
  @JsonProperty("postalCode")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,10}$")
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(String postalCode) {
    this.postalCode = postalCode;
  }

  public UpdateAddressServiceRequestAddressForeignAddress city(String city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   **/
  @JsonProperty("city")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
  @Valid
  @Pattern(regexp = "^.{1,50}$")
  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public UpdateAddressServiceRequestAddressForeignAddress region(String region) {
    this.region = region;
    return this;
  }

  /**
   * Get region
   * @return region
   **/
  @JsonProperty("region")
  @Schema(description = "")
  @Valid
  @Pattern(regexp = "^.{1,50}$")
  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }


  @Override
  public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    UpdateAddressServiceRequestAddressForeignAddress updateAddressServiceRequestAddressForeignAddress = (UpdateAddressServiceRequestAddressForeignAddress) o;
    return Objects.equals(this.countryCode, updateAddressServiceRequestAddressForeignAddress.countryCode) &&
        Objects.equals(this.postalCode, updateAddressServiceRequestAddressForeignAddress.postalCode) &&
        Objects.equals(this.city, updateAddressServiceRequestAddressForeignAddress.city) &&
        Objects.equals(this.region, updateAddressServiceRequestAddressForeignAddress.region);
  }

  @Override
  public int hashCode() {
    return Objects.hash(countryCode, postalCode, city, region);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateAddressServiceRequestAddressForeignAddress {\n");
    
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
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
