package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateAddressServiceRequestAddressDomesticAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-26T23:12:05.295867766Z[GMT]")
public class UpdateAddressServiceRequestAddressDomesticAddress {
	
	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("township")
	private String township = null;

	@JsonProperty("city")
	private String city = null;

	public UpdateAddressServiceRequestAddressDomesticAddress postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * Get postalCode
	 * 
	 * @return postalCode
	 **/
	@JsonProperty("postalCode")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^.{1,5}$")
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public UpdateAddressServiceRequestAddressDomesticAddress township(String township) {
		this.township = township;
		return this;
	}

	/**
	 * Get township
	 * 
	 * @return township
	 **/
	@JsonProperty("township")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^.{1,4}$")
	public String getTownship() {
		return township;
	}

	public void setTownship(String township) {
		this.township = township;
	}

	public UpdateAddressServiceRequestAddressDomesticAddress city(String city) {
		this.city = city;
		return this;
	}

	/**
	 * Get city
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(description = "")
	@Valid
	@Pattern(regexp = "^.{2}$")
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateAddressServiceRequestAddressDomesticAddress updateAddressServiceRequestAddressDomesticAddress = (UpdateAddressServiceRequestAddressDomesticAddress) o;
		return Objects.equals(this.postalCode, updateAddressServiceRequestAddressDomesticAddress.postalCode)
						&& Objects.equals(this.township, updateAddressServiceRequestAddressDomesticAddress.township)
						&& Objects.equals(this.city, updateAddressServiceRequestAddressDomesticAddress.city);
	}

	@Override
	public int hashCode() {
		return Objects.hash(postalCode, township, city);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateAddressServiceRequestAddressDomesticAddress {\n");

		sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
		sb.append("    township: ").append(toIndentedString(township)).append("\n");
		sb.append("    city: ").append(toIndentedString(city)).append("\n");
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
