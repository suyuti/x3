/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * MatchIdentitiesServiceRequestMatchDomesticAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchDomesticAddress {
	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("township")
	private String township = null;

	@JsonProperty("city")
	private String city = null;

	public MatchIdentitiesServiceRequestMatchDomesticAddress postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * Get postalCode
	 * 
	 * @return postalCode
	 **/
	@JsonProperty("postalCode")
	@Schema(description = "Yerli posta kodu")
	@Pattern(  regexp = "^.{1,5}$",  message = "Posta kodu 1 ile 5 karakter arasında olmalıdır." )
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public MatchIdentitiesServiceRequestMatchDomesticAddress township(String township) {
		this.township = township;
		return this;
	}

	/**
	 * Get township
	 * 
	 * @return township
	 **/
	@JsonProperty("township")
	@Schema(description = "İlçe")
	@Pattern( regexp = "^.{1,4}$", message = "İlçe 1 ile 4 karakter arasında olmalıdır." )
	public String getTownship() {
		return township;
	}

	public void setTownship(String township) {
		this.township = township;
	}

	public MatchIdentitiesServiceRequestMatchDomesticAddress city(String city) {
		this.city = city;
		return this;
	}

	/**
	 * Get city
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(description = "Şehir")
	@Pattern(  regexp = "^.{2}$",   message = "Şehir tam 2 karakter uzunluğunda olmalıdır." )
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
		MatchIdentitiesServiceRequestMatchDomesticAddress matchIdentitiesServiceRequestMatchDomesticAddress = (MatchIdentitiesServiceRequestMatchDomesticAddress) o;
		return Objects.equals(this.postalCode, matchIdentitiesServiceRequestMatchDomesticAddress.postalCode)
						&& Objects.equals(this.township, matchIdentitiesServiceRequestMatchDomesticAddress.township)
						&& Objects.equals(this.city, matchIdentitiesServiceRequestMatchDomesticAddress.city);
	}

	@Override
	public int hashCode() {
		return Objects.hash(postalCode, township, city);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchDomesticAddress {\n");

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
