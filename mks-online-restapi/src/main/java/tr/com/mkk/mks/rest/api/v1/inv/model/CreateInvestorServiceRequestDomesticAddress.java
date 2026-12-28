/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */

package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * CreateInvestorServiceRequestDomesticAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestDomesticAddress {
	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("township")
	private String township = null;

	@JsonProperty("city")
	private String city = null;

	public CreateInvestorServiceRequestDomesticAddress postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * Yerli posta kodu
	 * 
	 * @return postalCode
	 **/
	@JsonProperty("postalCode")
	@Schema(description = "Yerli posta kodu ")
	@Size(min = 1, max = 5, message = "Yerli posta kodu 1 ile 5 karakter arasında olmalıdır.")
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public CreateInvestorServiceRequestDomesticAddress township(String township) {
		this.township = township;
		return this;
	}

	/**
	 * İlçe
	 * 
	 * @return township
	 **/
	@JsonProperty("township")
	@Schema(description = "İlçe")
	@Size(min = 1, max = 4, message = "İlçe 1 ile 4 karakter arasında olmalıdır.")

	public String getTownship() {
		return township;
	}

	public void setTownship(String township) {
		this.township = township;
	}

	public CreateInvestorServiceRequestDomesticAddress city(String city) {
		this.city = city;
		return this;
	}

	/**
	 * Şehir
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(description = "Şehir")
	@Size(max = 2, message = "Şehir 2 karakter arasında olmalıdır.")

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
		CreateInvestorServiceRequestDomesticAddress createInvestorServiceRequestDomesticAddress = (CreateInvestorServiceRequestDomesticAddress) o;
		return Objects.equals(this.postalCode, createInvestorServiceRequestDomesticAddress.postalCode)
						&& Objects.equals(this.township, createInvestorServiceRequestDomesticAddress.township)
						&& Objects.equals(this.city, createInvestorServiceRequestDomesticAddress.city);
	}

	@Override
	public int hashCode() {
		return Objects.hash(postalCode, township, city);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestDomesticAddress {\n");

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
