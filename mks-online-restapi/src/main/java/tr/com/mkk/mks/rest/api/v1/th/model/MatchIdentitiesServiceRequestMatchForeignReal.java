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
 * MatchIdentitiesServiceRequestMatchForeignReal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchForeignReal {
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

	public MatchIdentitiesServiceRequestMatchForeignReal name(String name) {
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
	@Pattern(  regexp = "^.{1,50}$", message = "Yatırımcının Adı 1 ile 50 karakter arasında olmalıdır." )
	@NotNull
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal surname(String surname) {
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
	@Pattern( regexp = "^.{1,50}$",  message = "Yatırımcının Soyadı 1 ile 50 karakter arasında olmalıdır." )
	@NotNull
	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal fatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}

	/**
	 * Get fatherName
	 * 
	 * @return fatherName
	 **/
	@JsonProperty("fatherName")
	@Schema(description = "Yatırımcının Baba Adı.")
	@Pattern(  regexp = "^.{1,50}$", message = "Baba Adı 1 ile 50 karakter arasında olmalıdır." )
	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal motherName(String motherName) {
		this.motherName = motherName;
		return this;
	}

	/**
	 * Get motherName
	 * 
	 * @return motherName
	 **/
	@JsonProperty("motherName")
	@Schema(description = "Yatırımcının Anne Adı.")
	@Pattern(  regexp = "^.{1,50}$", message = "Anne Adı 1 ile 50 karakter arasında olmalıdır." )
	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Get countryCode
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(description = "Yatırımcının uyruğu (Ülke Kodu).")
	@Pattern(  regexp = "^[A-Z]{2}$",  message = "Uyruğu 2 büyük harfli ISO ülke kodu olmalıdır (ör. TR, US)." )
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal birthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
		return this;
	}

	/**
	 * Get birthPlace
	 * 
	 * @return birthPlace
	 **/
	@JsonProperty("birthPlace")
	@Schema(description = "Yatırımcının doğum yeri.")
	@Pattern( regexp = "^.{1,30}$",  message = "Doğum Yeri 1 ile 30 karakter arasında olmalıdır." )
	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * Get birthDate
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema( description = "Yatırımcının Doğum Tarihi(YYYYMMDD)")
	@Pattern( regexp = "^(19[0-9]{2}|2[0-9]{3})(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])$", message = "Doğum Tarihi YYYYMMDD formatında ve geçerli bir tarih biçiminde olmalıdır." )
	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal gender(String gender) {
		this.gender = gender;
		return this;
	}

	/**
	 * Get gender
	 * 
	 * @return gender
	 **/
	@JsonProperty("gender")
	@Schema(description = "Yatırımcının cinsiyeti. M-Erkek F-Kadın")
	@Pattern( regexp = "^[MF]$",  message = "Cinsiyet yalnızca M (Erkek) veya F (Kadın) olabilir." )
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal foreignIdentityNo(String foreignIdentityNo) {
		this.foreignIdentityNo = foreignIdentityNo;
		return this;
	}

	/**
	 * Get foreignIdentityNo
	 * 
	 * @return foreignIdentityNo
	 **/
	@JsonProperty("foreignIdentityNo")
	@Schema(description = "Yatırımcının Yabancı Kimlik Numarası.")
	@Pattern( regexp = "^[0-9]{11}$",  message = "Yabancı Kimlik Numarası 11 haneli rakamlardan oluşmalıdır." )
	public String getForeignIdentityNo() {
		return foreignIdentityNo;
	}

	public void setForeignIdentityNo(String foreignIdentityNo) {
		this.foreignIdentityNo = foreignIdentityNo;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası")
	@Pattern( regexp = "^[0-9]{10}$",  message = "Vergi Kimlik Numarası 10 haneli rakamlardan oluşmalıdır." )
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal identityNo(String identityNo) {
		this.identityNo = identityNo;
		return this;
	}

	/**
	 * Get identityNo
	 * 
	 * @return identityNo
	 **/
	@JsonProperty("identityNo")
	@Schema(description = "Yatırımcı Kimlik Belge Seri Numarası.")
	@Pattern( regexp = "^.{1,25}$", message = "Kimlik Belge Seri Numarası 1 ile 25 karakter arasında olmalıdır." )
	public String getIdentityNo() {
		return identityNo;
	}

	public void setIdentityNo(String identityNo) {
		this.identityNo = identityNo;
	}

	public MatchIdentitiesServiceRequestMatchForeignReal blueCard(String blueCard) {
		this.blueCard = blueCard;
		return this;
	}

	/**
	 * Get blueCard
	 * 
	 * @return blueCard
	 **/
	@JsonProperty("blueCard")
	@Schema(description = "Mavi Kart Bilgisi")
	@Pattern( regexp = "^[YN]$", message = "Mavi Kart Bilgisi yalnızca Y (Evet) veya N (Hayır) olabilir." )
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
		MatchIdentitiesServiceRequestMatchForeignReal matchIdentitiesServiceRequestMatchForeignReal = (MatchIdentitiesServiceRequestMatchForeignReal) o;
		return Objects.equals(this.name, matchIdentitiesServiceRequestMatchForeignReal.name)
						&& Objects.equals(this.surname, matchIdentitiesServiceRequestMatchForeignReal.surname)
						&& Objects.equals(this.fatherName, matchIdentitiesServiceRequestMatchForeignReal.fatherName)
						&& Objects.equals(this.motherName, matchIdentitiesServiceRequestMatchForeignReal.motherName)
						&& Objects.equals(this.countryCode, matchIdentitiesServiceRequestMatchForeignReal.countryCode)
						&& Objects.equals(this.birthPlace, matchIdentitiesServiceRequestMatchForeignReal.birthPlace)
						&& Objects.equals(this.birthDate, matchIdentitiesServiceRequestMatchForeignReal.birthDate)
						&& Objects.equals(this.gender, matchIdentitiesServiceRequestMatchForeignReal.gender)
						&& Objects.equals(this.foreignIdentityNo,
										matchIdentitiesServiceRequestMatchForeignReal.foreignIdentityNo)
						&& Objects.equals(this.taxIdentityNo,
										matchIdentitiesServiceRequestMatchForeignReal.taxIdentityNo)
						&& Objects.equals(this.identityNo, matchIdentitiesServiceRequestMatchForeignReal.identityNo)
						&& Objects.equals(this.blueCard, matchIdentitiesServiceRequestMatchForeignReal.blueCard);
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, surname, fatherName, motherName, countryCode, birthPlace, birthDate, gender,
						foreignIdentityNo, taxIdentityNo, identityNo, blueCard);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchForeignReal {\n");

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
