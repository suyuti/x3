/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestMatchForeignAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchForeignAddress {
	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("city")
	private String city = null;

	@JsonProperty("region")
	private String region = null;

	public MatchIdentitiesServiceRequestMatchForeignAddress countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Get countryCode
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Ülke Kodu")
	@Pattern( regexp = "^[A-Z]{2}$",  message = "Ülke Kodu yalnızca 2 büyük harfli ISO kodu olmalıdır ." )
	@NotNull
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignAddress postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * Get postalCode
	 * 
	 * @return postalCode
	 **/
	@JsonProperty("postalCode")
	@Schema(description = "Yabancı posta kodu")
	@Pattern(  regexp = "^.{1,10}$",  message = "Yabancı posta kodu 1 ile 10 karakter arasında olmalıdır." )
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignAddress city(String city) {
		this.city = city;
		return this;
	}

	/**
	 * Get city
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yabancı İl")
	@Pattern( regexp = "^.{1,50}$",  message = "Yabancı İl 1 ile 50 karakter arasında olmalıdır." )
	@NotNull
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public MatchIdentitiesServiceRequestMatchForeignAddress region(String region) {
		this.region = region;
		return this;
	}

	/**
	 * Get region
	 * 
	 * @return region
	 **/
	@JsonProperty("region")
	@Schema(description = "Yabancı Bölge")
	@Pattern( regexp = "^.{1,50}$", message = "Yabancı Bölge 1 ile 50 karakter arasında olmalıdır." )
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
		MatchIdentitiesServiceRequestMatchForeignAddress matchIdentitiesServiceRequestMatchForeignAddress = (MatchIdentitiesServiceRequestMatchForeignAddress) o;
		return Objects.equals(this.countryCode, matchIdentitiesServiceRequestMatchForeignAddress.countryCode)
						&& Objects.equals(this.postalCode, matchIdentitiesServiceRequestMatchForeignAddress.postalCode)
						&& Objects.equals(this.city, matchIdentitiesServiceRequestMatchForeignAddress.city)
						&& Objects.equals(this.region, matchIdentitiesServiceRequestMatchForeignAddress.region);
	}

	@Override
	public int hashCode() {
		return Objects.hash(countryCode, postalCode, city, region);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchForeignAddress {\n");

		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
		sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
		sb.append("    city: ").append(toIndentedString(city)).append("\n");
		sb.append("    region: ").append(toIndentedString(region)).append("\n");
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
