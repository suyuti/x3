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
 * CreateInvestorServiceRequestDomesticReal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestDomesticReal {
	@JsonProperty("name")
	private String name = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	public CreateInvestorServiceRequestDomesticReal name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * Yatırımcının Adı
	 * 
	 * @return name
	 **/
	@JsonProperty("name")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Adı")
	@Size(min = 1, max = 50, message = "Yatırımcının adı 1 ile 50 karakter arasında olmalıdır.")
	@NotNull(message = "may not be null") 
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public CreateInvestorServiceRequestDomesticReal surname(String surname) {
		this.surname = surname;
		return this;
	}

	/**
	 * Yatırımcının Soyadı
	 * 
	 * @return surname
	 **/
	@JsonProperty("surname")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Soyadı")
	@Size(min = 1, max = 50, message = "Yatırımcının soyadı 1 ile 50 karakter arasında olmalıdır.")
	@NotNull(message = "may not be null") 
	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public CreateInvestorServiceRequestDomesticReal identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	/**
	 * Yatırımcının TC Kimlik Numarası
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(description = "Yatırımcının TC Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{11}$", message = "must match ^[0-9]{11}$ ")
	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public CreateInvestorServiceRequestDomesticReal birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * Yatırımcının Doğum Tarihi (YYYYMMDD)
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(description = "Yatırımcının Doğum Tarihi (YYYYMMDD)")
	@Pattern(regexp = "^(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])$", message = "must match ^(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])$ ")
	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestDomesticReal createInvestorServiceRequestDomesticReal = (CreateInvestorServiceRequestDomesticReal) o;
		return Objects.equals(this.name, createInvestorServiceRequestDomesticReal.name)
						&& Objects.equals(this.surname, createInvestorServiceRequestDomesticReal.surname)
						&& Objects.equals(this.identityNumber, createInvestorServiceRequestDomesticReal.identityNumber)
						&& Objects.equals(this.birthDate, createInvestorServiceRequestDomesticReal.birthDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, surname, identityNumber, birthDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestDomesticReal {\n");

		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    birthDate: ").append(toIndentedString(birthDate)).append("\n");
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
