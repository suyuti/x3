
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * InvestorInfoServiceResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-03-06T16:02:03.686662253Z[GMT]")
public class InvestorInfoServiceResult {
	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("fatherName")
	private String fatherName = null;

	@JsonProperty("name")
	private String name = null;

	@JsonProperty("mernis")
	private String mernis = null;

	@JsonProperty("nation")
	private String nation = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("idType")
	private String idType = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("qualificationStat")
	private String qualificationStat = null;

	@JsonProperty("registryNumber")
	private String registryNumber = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	public InvestorInfoServiceResult taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Get taxDepartment
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi")
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public InvestorInfoServiceResult fatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}

	/**
	 * Get fatherName
	 * 
	 * @return fatherName
	 **/
	@JsonProperty("fatherName")
	@Schema(description = "Yatırımcının Baba Adı")
	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public InvestorInfoServiceResult name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * Get name
	 * 
	 * @return name
	 **/
	@JsonProperty("name")
	@Schema(description = "Yatırımcının Adı")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public InvestorInfoServiceResult mernis(String mernis) {
		this.mernis = mernis;
		return this;
	}

	/**
	 * Get mernis
	 * 
	 * @return mernis
	 **/
	@JsonProperty("mernis")
	@Schema(description = "Yatırımcının T.C. Kimlik Numarası")
	public String getMernis() {
		return mernis;
	}

	public void setMernis(String mernis) {
		this.mernis = mernis;
	}

	public InvestorInfoServiceResult nation(String nation) {
		this.nation = nation;
		return this;
	}

	/**
	 * Get nation
	 * 
	 * @return nation
	 **/
	@JsonProperty("nation")
	@Schema(description = "Uyruk bilgisi D: Yerli R: Yabancı ")
	public String getNation() {
		return nation;
	}

	public void setNation(String nation) {
		this.nation = nation;
	}

	public InvestorInfoServiceResult surname(String surname) {
		this.surname = surname;
		return this;
	}

	/**
	 * Get surname
	 * 
	 * @return surname
	 **/
	@JsonProperty("surname")
	@Schema(description = "Yatırımcının Soyadı")
	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public InvestorInfoServiceResult idType(String idType) {
		this.idType = idType;
		return this;
	}

	/**
	 * Get idType
	 * 
	 * @return idType
	 **/
	@JsonProperty("idType")
	@Schema(description = "Kimlik Tipi O: Diğer F: Fon L: Tüzel R: Gerçek T: Yatırım Ortaklığı")
	public String getIdType() {
		return idType;
	}

	public void setIdType(String idType) {
		this.idType = idType;
	}

	public InvestorInfoServiceResult title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Get title
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "Yatırımcının ünvanı veya işletme adı")
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public InvestorInfoServiceResult qualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
		return this;
	}

	/**
	 * Get qualificationStat
	 * 
	 * @return qualificationStat
	 **/
	@JsonProperty("qualificationStat")
	@Schema(description = "Yatırımcının Niteliklilik Durumu Y: Nitelikli N: Nitelikli Değil")
	public String getQualificationStat() {
		return qualificationStat;
	}

	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}

	public InvestorInfoServiceResult registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}

	/**
	 * Get registryNumber
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(description = "Sicil Numarası")
	public String getRegistryNumber() {
		return registryNumber;
	}

	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	public InvestorInfoServiceResult taxIdentityNo(String taxIdentityNo) {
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
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public InvestorInfoServiceResult birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * Get birthDate
	 * 
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(description = "Yatırımcının Doğum Tarihi(YYYYMMDD)")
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
		InvestorInfoServiceResult investorInfoServiceResult = (InvestorInfoServiceResult) o;
		return Objects.equals(this.taxDepartment, investorInfoServiceResult.taxDepartment)
						&& Objects.equals(this.fatherName, investorInfoServiceResult.fatherName)
						&& Objects.equals(this.name, investorInfoServiceResult.name)
						&& Objects.equals(this.mernis, investorInfoServiceResult.mernis)
						&& Objects.equals(this.nation, investorInfoServiceResult.nation)
						&& Objects.equals(this.surname, investorInfoServiceResult.surname)
						&& Objects.equals(this.idType, investorInfoServiceResult.idType)
						&& Objects.equals(this.title, investorInfoServiceResult.title)
						&& Objects.equals(this.qualificationStat, investorInfoServiceResult.qualificationStat)
						&& Objects.equals(this.registryNumber, investorInfoServiceResult.registryNumber)
						&& Objects.equals(this.taxIdentityNo, investorInfoServiceResult.taxIdentityNo)
						&& Objects.equals(this.birthDate, investorInfoServiceResult.birthDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxDepartment, fatherName, name, mernis, nation, surname, idType, title, qualificationStat, registryNumber, taxIdentityNo, birthDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvestorInfoServiceResult {\n");

		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    fatherName: ").append(toIndentedString(fatherName)).append("\n");
		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("    mernis: ").append(toIndentedString(mernis)).append("\n");
		sb.append("    nation: ").append(toIndentedString(nation)).append("\n");
		sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
		sb.append("    idType: ").append(toIndentedString(idType)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    qualificationStat: ").append(toIndentedString(qualificationStat)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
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
