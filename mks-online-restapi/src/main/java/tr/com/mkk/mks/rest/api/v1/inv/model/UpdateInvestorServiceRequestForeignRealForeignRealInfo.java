
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestForeignRealForeignRealInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestForeignRealForeignRealInfo {
	
	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("name")
	private String name = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	@JsonProperty("birthPlace")
	private String birthPlace = null;

	@JsonProperty("identityNo")
	private String identityNo = null;

	@JsonProperty("fatherName")
	private String fatherName = null;

	@JsonProperty("motherName")
	private String motherName = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("gender")
	private String gender = null;

	public UpdateInvestorServiceRequestForeignRealForeignRealInfo taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo name(String name) {
		this.name = name;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo surname(String surname) {
		this.surname = surname;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo birthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo identityNo(String identityNo) {
		this.identityNo = identityNo;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo fatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo motherName(String motherName) {
		this.motherName = motherName;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo gender(String gender) {
		this.gender = gender;
		return this;
	}

	/**
	 * Yatırımcının Vergi Kimlik Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası")
	@Valid
	@Pattern(regexp = "[0-9]{10}")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}
	
	/**
	 * Yatırımcının Adı
	 * 
	 * @return name
	 **/
	@JsonProperty("name")
	@Schema(description = "Yatırımcının Adı")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getName() {
		return name;
	}
	
	/**
	 * Yatırımcının Soyadı
	 * 
	 * @return surname
	 **/
	@JsonProperty("surname")
	@Schema(description = "Yatırımcının Soyadı")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getSurname() {
		return surname;
	}
	
	/**
	 * Yatırımcının Doğum Tarihi(YYYYMMDD)
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(description = "Yatırımcının Doğum Tarihi(YYYYMMDD)")
	@Valid
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getBirthDate() {
		return birthDate;
	}
	
	/**
	 * Yatırımcının doğum yeri
	 * 
	 * @return birthPlace
	 **/
	@JsonProperty("birthPlace")
	@Schema(description = "Yatırımcının doğum yeri")
	@Valid
	@Pattern(regexp = "^.{1,30}$")
	public String getBirthPlace() {
		return birthPlace;
	}
	
	/**
	 * Yatırımcı Kimlik Belge Seri Numarası
	 * 
	 * @return identityNo
	 **/
	@JsonProperty("identityNo")
	@Schema(description = "Yatırımcı Kimlik Belge Seri Numarası")
	@Valid
	@Pattern(regexp = "^.{1,25}$")
	public String getIdentityNo() {
		return identityNo;
	}
	
	/**
	 * Yatırımcının Baba Adı
	 * 
	 * @return fatherName
	 **/
	@JsonProperty("fatherName")
	@Schema(description = "Yatırımcının Baba Adı")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getFatherName() {
		return fatherName;
	}

	/**
	 * Yatırımcının Anne Adı
	 * 
	 * @return motherName
	 **/
	@JsonProperty("motherName")
	@Schema(description = "Yatırımcının Anne Adı")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getMotherName() {
		return motherName;
	}

	/**
	 * Yatırımcının uyruğu (Ülke Kodu)
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Valid
	@Pattern(regexp = "^[A-Z]{2}$")
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * Yatırımcının cinsiyeti
	 * 
	 * @return gender
	 **/
	@JsonProperty("gender")
	@Schema(description = "Yatırımcının cinsiyeti")
	@Valid
	@Pattern(regexp = "^[FM]$")
	public String getGender() {
		return gender;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public void setIdentityNo(String identityNo) {
		this.identityNo = identityNo;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateInvestorServiceRequestForeignRealForeignRealInfo updateInvestorServiceRequestForeignRealForeignRealInfo = (UpdateInvestorServiceRequestForeignRealForeignRealInfo) o;
		return Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestForeignRealForeignRealInfo.taxIdentityNo)
						&& Objects.equals(this.name, updateInvestorServiceRequestForeignRealForeignRealInfo.name)
						&& Objects.equals(this.surname, updateInvestorServiceRequestForeignRealForeignRealInfo.surname)
						&& Objects.equals(this.birthDate,
										updateInvestorServiceRequestForeignRealForeignRealInfo.birthDate)
						&& Objects.equals(this.birthPlace,
										updateInvestorServiceRequestForeignRealForeignRealInfo.birthPlace)
						&& Objects.equals(this.identityNo,
										updateInvestorServiceRequestForeignRealForeignRealInfo.identityNo)
						&& Objects.equals(this.fatherName,
										updateInvestorServiceRequestForeignRealForeignRealInfo.fatherName)
						&& Objects.equals(this.motherName,
										updateInvestorServiceRequestForeignRealForeignRealInfo.motherName)
						&& Objects.equals(this.countryCode,
										updateInvestorServiceRequestForeignRealForeignRealInfo.countryCode)
						&& Objects.equals(this.gender, updateInvestorServiceRequestForeignRealForeignRealInfo.gender);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxIdentityNo, name, surname, birthDate, birthPlace, identityNo, fatherName, motherName,
						countryCode, gender);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestForeignRealForeignRealInfo {\n");

		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
		sb.append("    birthDate: ").append(toIndentedString(birthDate)).append("\n");
		sb.append("    birthPlace: ").append(toIndentedString(birthPlace)).append("\n");
		sb.append("    identityNo: ").append(toIndentedString(identityNo)).append("\n");
		sb.append("    fatherName: ").append(toIndentedString(fatherName)).append("\n");
		sb.append("    motherName: ").append(toIndentedString(motherName)).append("\n");
		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
		sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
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
