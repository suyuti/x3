/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.constraints.*;

/**
 * CreateInvestorServiceRequestForeignAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestForeignAddress {
	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("township")
	private String township = null;

	@JsonProperty("city")
	private String city = null;

	@JsonProperty("region")
	private String region = null;

	public CreateInvestorServiceRequestForeignAddress countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Ülke Kodu
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Ülke Kodu")
	@Pattern(regexp = "^[A-Z]{2}$", message = "must match ^[A-Z]{2}$")
	@NotNull(message = "may not be null")
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public CreateInvestorServiceRequestForeignAddress postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * Yabancı posta kodu
	 * 
	 * @return postalCode
	 **/
	@JsonProperty("postalCode")
	@Schema(description = "Yabancı posta kodu")
	@Size(min = 1, max = 10, message = "Posta kodu 1 ile 10 karakter arasında olmalıdır.")
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public CreateInvestorServiceRequestForeignAddress township(String township) {
		this.township = township;
		return this;
	}

	/**
	 * İlçe
	 * 
	 * @return township
	 **/
	@JsonProperty("township")
	@Schema(description = "İlçe ")
	@Size(min = 1, max = 20, message = "İlçe adı 1 ile 20 karakter arasında olmalıdır.")
	public String getTownship() {
		return township;
	}

	public void setTownship(String township) {
		this.township = township;
	}

	public CreateInvestorServiceRequestForeignAddress city(String city) {
		this.city = city;
		return this;
	}

	/**
	 * Yabancı İl
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yabancı İl ")
	@Size(min = 1, max = 50, message = "city  1 ile 50 karakter arasında olmalıdır.")
	@NotNull(message = "may not be null")
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public CreateInvestorServiceRequestForeignAddress region(String region) {
		this.region = region;
		return this;
	}

	/**
	 * Yabancı Bölge
	 * 
	 * @return region
	 **/
	@JsonProperty("region")
	@Schema(description = "Yabancı Bölge")
	@Size(min = 1, max = 50, message = "Yabancı Bölge  1 ile 50 karakter arasında olmalıdır.")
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
		CreateInvestorServiceRequestForeignAddress createInvestorServiceRequestForeignAddress = (CreateInvestorServiceRequestForeignAddress) o;
		return Objects.equals(this.countryCode, createInvestorServiceRequestForeignAddress.countryCode)
						&& Objects.equals(this.postalCode, createInvestorServiceRequestForeignAddress.postalCode)
						&& Objects.equals(this.township, createInvestorServiceRequestForeignAddress.township)
						&& Objects.equals(this.city, createInvestorServiceRequestForeignAddress.city)
						&& Objects.equals(this.region, createInvestorServiceRequestForeignAddress.region);
	}

	@Override
	public int hashCode() {
		return Objects.hash(countryCode, postalCode, township, city, region);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestForeignAddress {\n");

		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
		sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
		sb.append("    township: ").append(toIndentedString(township)).append("\n");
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
