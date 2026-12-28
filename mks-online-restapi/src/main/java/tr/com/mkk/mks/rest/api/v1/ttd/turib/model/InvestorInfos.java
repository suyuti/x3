package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class InvestorInfos {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("registryNumber")
	private String registryNumber = null;

	@JsonProperty("name")
	private String name = null;

	@JsonProperty("surname")
	private String surname = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("partnershipRatio")
	private BigDecimal partnershipRatio = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	@JsonProperty("taxIdentityNumber")
	private String taxIdentityNumber = null;

	@JsonProperty("nationality")
	private String nationality = null;

	@JsonProperty("idType")
	private String idType = null;

	@JsonProperty("address1")
	private String address1 = null;

	@JsonProperty("address2")
	private String address2 = null;

	@JsonProperty("address3")
	private String address3 = null;

	@JsonProperty("ward")
	private String ward = null;

	@JsonProperty("district")
	private String district = null;

	@JsonProperty("postalCode")
	private String postalCode = null;

	@JsonProperty("townshipCode")
	private String townshipCode = null;

	@JsonProperty("cityCode")
	private String cityCode = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("phoneNumber")
	private String phoneNumber = null;

	@JsonProperty("birthDate")
	private String birthDate = null;

	/**
	 * 
	 * @param memberCode
	 * @return
	 */
	public InvestorInfos memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * @return the memberCode
	 */
	@JsonProperty("memberCode")
	@Schema(description = "Aracı Kurum Kodu")
	public String getMemberCode() {
		return memberCode;
	}

	/**
	 * @param memberCode the memberCode to set
	 */
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	/**
	 * 
	 * @param accountNumber
	 * @return
	 */
	public InvestorInfos accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	/**
	 * @return the accountNumber
	 */
	@JsonProperty("accountNumber")
	@Schema(description = "Account Number No")
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * @param accountNumber the accountNumber to set
	 */
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	/**
	 * 
	 * @param registryNumber
	 * @return
	 */
	public InvestorInfos registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}

	/**
	 * @return the registryNumber
	 */
	@JsonProperty("registryNumber")
	@Schema(description = "Registry Number")
	public String getRegistryNumber() {
		return registryNumber;
	}

	/**
	 * @param registryNumber the registryNumber to set
	 */
	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	/**
	 * 
	 * @param name
	 * @return
	 */
	public InvestorInfos name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * @return the name
	 */
	@JsonProperty("name")
	@Schema(description = "Name")
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 
	 * @param surname
	 * @return
	 */
	public InvestorInfos surname(String surname) {
		this.surname = surname;
		return this;
	}

	/**
	 * @return the surname
	 */
	@JsonProperty("surname")
	@Schema(description = "Surname")
	public String getSurname() {
		return surname;
	}

	/**
	 * @param surname the surname to set
	 */
	public void setSurname(String surname) {
		this.surname = surname;
	}

	/**
	 * 
	 * @param title
	 * @return
	 */
	public InvestorInfos title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * @return the title
	 */
	@JsonProperty("title")
	@Schema(description = "Title")
	public String getTitle() {
		return title;
	}

	/**
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * 
	 * @param partnershipRatio
	 * @return
	 */
	public InvestorInfos partnershipRatio(BigDecimal partnershipRatio) {
		this.partnershipRatio = partnershipRatio;
		return this;
	}

	/**
	 * @return the partnershipRatio
	 */
	@JsonProperty("partnershipRatio")
	@Schema(description = "Partner Ship Ratio")
	@Valid
	public BigDecimal getPartnershipRatio() {
		return partnershipRatio;
	}

	/**
	 * @param partnershipRatio the partnershipRatio to set
	 */
	public void setPartnershipRatio(BigDecimal partnershipRatio) {
		this.partnershipRatio = partnershipRatio;
	}

	/**
	 * 
	 * @param identityNumber
	 * @return
	 */
	public InvestorInfos identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
		return this;
	}

	/**
	 * @return the identityNumber
	 */
	@JsonProperty("identityNumber")
	@Schema(description = "identity Number")
	public String getIdentityNumber() {
		return identityNumber;
	}

	/**
	 * @param identityNumber the identityNumber to set
	 */
	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	/**
	 * 
	 * @param taxIdentityNumber
	 * @return
	 */
	public InvestorInfos taxIdentityNumber(String taxIdentityNumber) {
		this.taxIdentityNumber = taxIdentityNumber;
		return this;
	}

	/**
	 * @return the taxIdentityNumber
	 */
	@JsonProperty("taxIdentityNumber")
	@Schema(description = "Tax Identity Number")
	public String getTaxIdentityNumber() {
		return taxIdentityNumber;
	}

	/**
	 * @param taxIdentityNumber the taxIdentityNumber to set
	 */
	public void setTaxIdentityNumber(String taxIdentityNumber) {
		this.taxIdentityNumber = taxIdentityNumber;
	}

	/**
	 * 
	 * @param nationality
	 * @return
	 */
	public InvestorInfos nationality(String nationality) {
		this.nationality = nationality;
		return this;
	}

	/**
	 * @return the nationality
	 */
	@JsonProperty("nationality")
	@Schema(description = "Nationality")
	public String getNationality() {
		return nationality;
	}

	/**
	 * @param nationality the nationality to set
	 */
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	/**
	 * 
	 * @param idType
	 * @return
	 */
	public InvestorInfos idType(String idType) {
		this.idType = idType;
		return this;
	}

	/**
	 * @return the idType
	 */
	@JsonProperty("idType")
	@Schema(description = "Id Type")
	public String getIdType() {
		return idType;
	}

	/**
	 * @param idType the idType to set
	 */
	public void setIdType(String idType) {
		this.idType = idType;
	}

	/**
	 * 
	 * @param address1
	 * @return
	 */
	public InvestorInfos address1(String address1) {
		this.address1 = address1;
		return this;
	}

	/**
	 * @return the address1
	 */
	@JsonProperty("address1")
	@Schema(description = "address1")
	public String getAddress1() {
		return address1;
	}

	/**
	 * @param address1 the address1 to set
	 */
	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	/**
	 * 
	 * @param address2
	 * @return
	 */
	public InvestorInfos address2(String address2) {
		this.address2 = address2;
		return this;
	}

	/**
	 * @return the address2
	 */
	@JsonProperty("address2")
	@Schema(description = "address2")
	public String getAddress2() {
		return address2;
	}

	/**
	 * @param address2 the address2 to set
	 */
	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	/**
	 * 
	 * @param address3
	 * @return
	 */
	public InvestorInfos address3(String address3) {
		this.address3 = address3;
		return this;
	}

	/**
	 * @return the address3
	 */
	@JsonProperty("address3")
	@Schema(description = "address3")
	public String getAddress3() {
		return address3;
	}

	/**
	 * @param address3 the address3 to set
	 */
	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	/**
	 * 
	 * @param ward
	 * @return
	 */
	public InvestorInfos ward(String ward) {
		this.ward = ward;
		return this;
	}

	/**
	 * @return the ward
	 */
	@JsonProperty("ward")
	@Schema(description = "ward")
	public String getWard() {
		return ward;
	}

	/**
	 * @param ward the ward to set
	 */
	public void setWard(String ward) {
		this.ward = ward;
	}

	/**
	 * 
	 * @param district
	 * @return
	 */
	public InvestorInfos district(String district) {
		this.district = district;
		return this;
	}

	/**
	 * @return the district
	 */
	@JsonProperty("district")
	@Schema(description = "district")
	public String getDistrict() {
		return district;
	}

	/**
	 * @param district the district to set
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	/**
	 * 
	 * @param postalCode
	 * @return
	 */
	public InvestorInfos postalCode(String postalCode) {
		this.postalCode = postalCode;
		return this;
	}

	/**
	 * @return the postalCode
	 */
	@JsonProperty("postalCode")
	@Schema(description = "postalCode")
	public String getPostalCode() {
		return postalCode;
	}

	/**
	 * @param postalCode the postalCode to set
	 */
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	/**
	 * 
	 * @param townshipCode
	 * @return
	 */
	public InvestorInfos townshipCode(String townshipCode) {
		this.townshipCode = townshipCode;
		return this;
	}

	/**
	 * @return the townshipCode
	 */
	@JsonProperty("townshipCode")
	@Schema(description = "townshipCode")
	public String getTownshipCode() {
		return townshipCode;
	}

	/**
	 * @param townshipCode the townshipCode to set
	 */
	public void setTownshipCode(String townshipCode) {
		this.townshipCode = townshipCode;
	}

	/**
	 * 
	 * @param cityCode
	 * @return
	 */
	public InvestorInfos cityCode(String cityCode) {
		this.cityCode = cityCode;
		return this;
	}

	/**
	 * @return the cityCode
	 */
	@JsonProperty("cityCode")
	@Schema(description = "City Code")
	public String getCityCode() {
		return cityCode;
	}

	/**
	 * @param cityCode the cityCode to set
	 */
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	/**
	 * 
	 * @param countryCode
	 * @return
	 */
	public InvestorInfos countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * 
	 * @return the countryCode
	 */
	@JsonProperty("countryCode")
	@Schema(description = "Country Code")
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * @param countryCode the countryCode to set
	 */
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	/**
	 * 
	 * @param phoneNumber
	 * @return
	 */
	public InvestorInfos phoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
		return this;
	}

	/**
	 * @return the phoneNumber
	 */
	@JsonProperty("phoneNumber")
	@Schema(description = "Phone Number")
	public String getPhoneNumber() {
		return phoneNumber;
	}

	/**
	 * @param phoneNumber the phoneNumber to set
	 */
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	/**
	 * 
	 * @param birthDate
	 * @return
	 */
	public InvestorInfos birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	/**
	 * @return the getBirthDate
	 */
	@JsonProperty("birthDate")
	@Schema(description = "Birth Date")
	public String getBirthDate() {
		return birthDate;
	}

	/**
	 * @param birthDate the birthDate to set
	 */
	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		InvestorInfos investorInfos = (InvestorInfos) o;
		return Objects.equals(this.memberCode, investorInfos.memberCode)
						&& Objects.equals(this.accountNumber, investorInfos.accountNumber)
						&& Objects.equals(this.registryNumber, investorInfos.registryNumber)
						&& Objects.equals(this.name, investorInfos.name)
						&& Objects.equals(this.surname, investorInfos.surname)
						&& Objects.equals(this.title, investorInfos.title)
						&& Objects.equals(this.partnershipRatio, investorInfos.partnershipRatio)
						&& Objects.equals(this.identityNumber, investorInfos.identityNumber)
						&& Objects.equals(this.taxIdentityNumber, investorInfos.taxIdentityNumber)
						&& Objects.equals(this.nationality, investorInfos.nationality)
						&& Objects.equals(this.idType, investorInfos.idType)
						&& Objects.equals(this.address1, investorInfos.address1)
						&& Objects.equals(this.address2, investorInfos.address2)
						&& Objects.equals(this.address3, investorInfos.address3)
						&& Objects.equals(this.ward, investorInfos.ward)
						&& Objects.equals(this.district, investorInfos.district)
						&& Objects.equals(this.postalCode, investorInfos.postalCode)
						&& Objects.equals(this.townshipCode, investorInfos.townshipCode)
						&& Objects.equals(this.cityCode, investorInfos.cityCode)
						&& Objects.equals(this.countryCode, investorInfos.countryCode)
						&& Objects.equals(this.phoneNumber, investorInfos.phoneNumber)
						&& Objects.equals(this.birthDate, investorInfos.birthDate);

	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, accountNumber, registryNumber, name, surname, title, partnershipRatio,
						identityNumber, taxIdentityNumber, nationality, idType, address1, address2, address3, ward,
						district, postalCode, townshipCode, cityCode, countryCode, phoneNumber, birthDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class InvestorInfos {\n");
		sb.append("    memberCode        : ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber     : ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    registryNumber    : ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    name              : ").append(toIndentedString(name)).append("\n");
		sb.append("    surname           : ").append(toIndentedString(surname)).append("\n");
		sb.append("    title             : ").append(toIndentedString(title)).append("\n");
		sb.append("    partnershipRatio  : ").append(toIndentedString(partnershipRatio)).append("\n");
		sb.append("    identityNumber    : ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    taxIdentityNumber : ").append(toIndentedString(taxIdentityNumber)).append("\n");
		sb.append("    nationality       : ").append(toIndentedString(nationality)).append("\n");
		sb.append("    idType            : ").append(toIndentedString(idType)).append("\n");
		sb.append("    address1          : ").append(toIndentedString(address1)).append("\n");
		sb.append("    address2          : ").append(toIndentedString(address2)).append("\n");
		sb.append("    address3          : ").append(toIndentedString(address3)).append("\n");
		sb.append("    ward              : ").append(toIndentedString(ward)).append("\n");
		sb.append("    district          : ").append(toIndentedString(district)).append("\n");
		sb.append("    postalCode        : ").append(toIndentedString(postalCode)).append("\n");
		sb.append("    townshipCode      : ").append(toIndentedString(townshipCode)).append("\n");
		sb.append("    cityCode          : ").append(toIndentedString(cityCode)).append("\n");
		sb.append("    countryCode       : ").append(toIndentedString(countryCode)).append("\n");
		sb.append("    phoneNumber       : ").append(toIndentedString(phoneNumber)).append("\n");
		sb.append("    birthDate         : ").append(toIndentedString(birthDate)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}

}
