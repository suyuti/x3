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
 * MatchIdentitiesServiceRequestMatchDomesticReal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchDomesticReal {
	@JsonProperty("name")
	private String name = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	public MatchIdentitiesServiceRequestMatchDomesticReal name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * Get name
	 * 
	 * @return name
	 **/
	@JsonProperty("name")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Adı")
	@Pattern(regexp = "^.{1,50}$", message = "Yatırımcının Adı 1 ile 50 karakter arasında olmalıdır.")
	@NotNull
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public MatchIdentitiesServiceRequestMatchDomesticReal surname(String surname) {
		this.surname = surname;
		return this;
	}

	/**
	 * Get surname
	 * 
	 * @return surname
	 **/
	@JsonProperty("surname")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Soyadı")
	@Pattern(regexp = "^.{1,50}$", message = "Yatırımcının Soyadı 1 ile 50 karakter arasında olmalıdır.")
	@NotNull
	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public MatchIdentitiesServiceRequestMatchDomesticReal identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	/**
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED,description = "Yatırımcının T.C. Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{11}$", message = "T.C. Kimlik Numarası 11 haneli rakamlardan oluşmalıdır." )
	@NotNull
	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public MatchIdentitiesServiceRequestMatchDomesticReal birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * Get birthDate
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(requiredMode = RequiredMode.REQUIRED,description = "Yatırımcının Doğum Tarihi (YYYYMMDD)")
	@Pattern( regexp = "^(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])$",  message = "Doğum Tarihi YYYYMMDD formatında ve geçerli bir tarih aralığında olmalıdır." )
	@NotNull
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
		MatchIdentitiesServiceRequestMatchDomesticReal matchIdentitiesServiceRequestMatchDomesticReal = (MatchIdentitiesServiceRequestMatchDomesticReal) o;
		return Objects.equals(this.name, matchIdentitiesServiceRequestMatchDomesticReal.name)
						&& Objects.equals(this.surname, matchIdentitiesServiceRequestMatchDomesticReal.surname)
						&& Objects.equals(this.identityNumber,
										matchIdentitiesServiceRequestMatchDomesticReal.identityNumber)
						&& Objects.equals(this.birthDate, matchIdentitiesServiceRequestMatchDomesticReal.birthDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, surname, identityNumber, birthDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchDomesticReal {\n");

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
