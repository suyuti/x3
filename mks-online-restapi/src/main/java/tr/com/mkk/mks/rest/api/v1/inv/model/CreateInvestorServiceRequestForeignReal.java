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
 * CreateInvestorServiceRequestForeignReal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestForeignReal {
	@JsonProperty("name")
	private String name = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("fatherName")
	private String fatherName = null;

	@JsonProperty("motherName")
	private String motherName = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("birthPlace")
	private String birthPlace = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	@JsonProperty("gender")
	private String gender = null;

	@JsonProperty("foreignIdentityNo")
	private String foreignIdentityNo = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("identityNo")
	private String identityNo = null;

	@JsonProperty("blueCard")
	private String blueCard = null;

	public CreateInvestorServiceRequestForeignReal name(String name) {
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

	public CreateInvestorServiceRequestForeignReal surname(String surname) {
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

	public CreateInvestorServiceRequestForeignReal fatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}

	/**
	 * Yatırımcının Baba Adı
	 * 
	 * @return fatherName
	 **/
	@JsonProperty("fatherName")
	@Schema(description = "Yatırımcının Baba Adı ")
	@Size(min = 1, max = 50, message = "Baba Adı 1 ile 50 karakter arasında olmalıdır.")
	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public CreateInvestorServiceRequestForeignReal motherName(String motherName) {
		this.motherName = motherName;
		return this;
	}

	/**
	 * Yatırımcının Anne Adı
	 * 
	 * @return motherName
	 **/
	@JsonProperty("motherName")
	@Schema(description = "Yatırımcının Anne Adı")
	@Size(min = 1, max = 50, message = "Anne Adı 1 ile 50 karakter arasında olmalıdır.")
	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public CreateInvestorServiceRequestForeignReal countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Yatırımcının uyruğu (Ülke Kodu)
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Pattern(regexp = "^[A-Z]{2}$", message = "must match ^[A-Z]{2}$")
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public CreateInvestorServiceRequestForeignReal birthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
		return this;
	}

	/**
	 * Yatırımcının doğum yeri
	 * 
	 * @return birthPlace
	 **/
	@JsonProperty("birthPlace")
	@Schema(description = "Yatırımcının doğum yeri ")
	@Size(min = 1, max = 30, message = "Doğum Yeri 1 ile 30 karakter arasında olmalıdır.")
	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public CreateInvestorServiceRequestForeignReal birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * Yatırımcının Doğum Tarihi(YYYYMMDD)
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(description = "Yatırımcının Doğum Tarihi(YYYYMMDD)" )
	@Pattern(regexp = "^(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])$", message = "must match ^(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])$ ")
	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public CreateInvestorServiceRequestForeignReal gender(String gender) {
		this.gender = gender;
		return this;
	}

	/**
	 * Yatırımcının cinsiyeti
	 * 
	 * @return gender
	 **/
	@JsonProperty("gender")
	@Schema(description = "Yatırımcının cinsiyeti" )
	@Pattern(regexp = "^[FM]$", message = "must match ^[FM]$ ")
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public CreateInvestorServiceRequestForeignReal foreignIdentityNo(String foreignIdentityNo) {
		this.foreignIdentityNo = foreignIdentityNo;
		return this;
	}

	/**
	 * Yatırımcının Yabancı Kimlik Numarası
	 * 
	 * @return foreignIdentityNo
	 **/
	@JsonProperty("foreignIdentityNo")
	@Schema(description = "Yatırımcının Yabancı Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{11}$", message = "must match ^[0-9]{11}$ ")
	public String getForeignIdentityNo() {
		return foreignIdentityNo;
	}

	public void setForeignIdentityNo(String foreignIdentityNo) {
		this.foreignIdentityNo = foreignIdentityNo;
	}

	public CreateInvestorServiceRequestForeignReal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Yatırımcının Vergi Kimlik Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{10}$", message = "must match ^[0-9]{10}$")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public CreateInvestorServiceRequestForeignReal identityNo(String identityNo) {
		this.identityNo = identityNo;
		return this;
	}

	/**
	 * Yatırımcı Kimlik Belge Seri Numarası
	 * 
	 * @return identityNo
	 **/
	@JsonProperty("identityNo")
	@Schema(description = "Yatırımcı Kimlik Belge Seri Numarası")
	@Size(min = 1, max = 25, message = "Kimlik Belge Seri Numarası 1 ile 25 karakter arasında olmalıdır.")
	public String getIdentityNo() {
		return identityNo;
	}

	public void setIdentityNo(String identityNo) {
		this.identityNo = identityNo;
	}

	public CreateInvestorServiceRequestForeignReal blueCard(String blueCard) {
		this.blueCard = blueCard;
		return this;
	}

	/**
	 * Mavi Kart Bilgisi
	 * 
	 * @return blueCard
	 **/
	@JsonProperty("blueCard")
	@Schema(description = "Mavi Kart Bilgisi" )
	@Pattern(regexp = "^[YN]$", message = "must match ^[YN]$ ")
	public String getBlueCard() {
		return blueCard;
	}

	public void setBlueCard(String blueCard) {
		this.blueCard = blueCard;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestForeignReal createInvestorServiceRequestForeignReal = (CreateInvestorServiceRequestForeignReal) o;
		return Objects.equals(this.name, createInvestorServiceRequestForeignReal.name)
						&& Objects.equals(this.surname, createInvestorServiceRequestForeignReal.surname)
						&& Objects.equals(this.fatherName, createInvestorServiceRequestForeignReal.fatherName)
						&& Objects.equals(this.motherName, createInvestorServiceRequestForeignReal.motherName)
						&& Objects.equals(this.countryCode, createInvestorServiceRequestForeignReal.countryCode)
						&& Objects.equals(this.birthPlace, createInvestorServiceRequestForeignReal.birthPlace)
						&& Objects.equals(this.birthDate, createInvestorServiceRequestForeignReal.birthDate)
						&& Objects.equals(this.gender, createInvestorServiceRequestForeignReal.gender)
						&& Objects.equals(this.foreignIdentityNo,
										createInvestorServiceRequestForeignReal.foreignIdentityNo)
						&& Objects.equals(this.taxIdentityNo, createInvestorServiceRequestForeignReal.taxIdentityNo)
						&& Objects.equals(this.identityNo, createInvestorServiceRequestForeignReal.identityNo)
						&& Objects.equals(this.blueCard, createInvestorServiceRequestForeignReal.blueCard);
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, surname, fatherName, motherName, countryCode, birthPlace, birthDate, gender,
						foreignIdentityNo, taxIdentityNo, identityNo, blueCard);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestForeignReal {\n");

		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
		sb.append("    fatherName: ").append(toIndentedString(fatherName)).append("\n");
		sb.append("    motherName: ").append(toIndentedString(motherName)).append("\n");
		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
		sb.append("    birthPlace: ").append(toIndentedString(birthPlace)).append("\n");
		sb.append("    birthDate: ").append(toIndentedString(birthDate)).append("\n");
		sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
		sb.append("    foreignIdentityNo: ").append(toIndentedString(foreignIdentityNo)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    identityNo: ").append(toIndentedString(identityNo)).append("\n");
		sb.append("    blueCard: ").append(toIndentedString(blueCard)).append("\n");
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
