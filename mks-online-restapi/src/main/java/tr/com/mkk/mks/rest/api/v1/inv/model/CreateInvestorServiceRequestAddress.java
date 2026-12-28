/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */

package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * CreateInvestorServiceRequestAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestAddress {
	@JsonProperty("addressType")
	private String addressType = null;

	@JsonProperty("cellTelephoneNumber")
	private String cellTelephoneNumber = null;

	@JsonProperty("emailAddress")
	private String emailAddress = null;

	@JsonProperty("district")
	private String district = null;

	@JsonProperty("ward")
	private String ward = null;

	@JsonProperty("address1")
	private String address1 = null;

	@JsonProperty("address2")
	private String address2 = null;

	@JsonProperty("address3")
	private String address3 = null;

	@JsonProperty("domesticAddress")
	private CreateInvestorServiceRequestDomesticAddress domesticAddress = null;

	@JsonProperty("foreignAddress")
	private CreateInvestorServiceRequestForeignAddress foreignAddress = null;

	public CreateInvestorServiceRequestAddress addressType(String addressType) {
		this.addressType = addressType;
		return this;
	}

	/**
	 * Adres tipini gösterir. A&#x3D;ADNKS, E&#x3D;Ev, I&#x3D;Is, D&#x3D;Diger
	 * 
	 * @return addressType
	 **/
	@JsonProperty("addressType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adres tipini gösterir. A=ADNKS, E=Ev, I=Is, D=Diger")
    @Pattern(regexp = "^[AEID]$", message = "must match ^[AEID]$ ")
	@NotNull(message = "may not be null")
 
	public String getAddressType() {
		return addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public CreateInvestorServiceRequestAddress cellTelephoneNumber(String cellTelephoneNumber) {
		this.cellTelephoneNumber = cellTelephoneNumber;
		return this;
	}

	/**
	 * Cep telefonu numarası
	 * 
	 * @return cellTelephoneNumber
	 **/
	@JsonProperty("cellTelephoneNumber")
	@Schema(description = "Cep telefonu numarası" )
	@Pattern(regexp = "^[0-9]{1,15}$", message = "must match ^[0-9]{1,15}$ ")
	public String getCellTelephoneNumber() {
		return cellTelephoneNumber;
	}

	public void setCellTelephoneNumber(String cellTelephoneNumber) {
		this.cellTelephoneNumber = cellTelephoneNumber;
	}

	public CreateInvestorServiceRequestAddress emailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
		return this;
	}

	/**
	 * E-posta adresi
	 * 
	 * @return emailAddress
	 **/
	@JsonProperty("emailAddress")
	@Schema(description = "E-posta adresi" )
 	@Size(max = 50, message = "E-posta adresi en fazla 50 karakter uzunluğunda olmalıdır.")
	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public CreateInvestorServiceRequestAddress district(String district) {
		this.district = district;
		return this;
	}

	/**
	 * Semt
	 * 
	 * @return district
	 **/
	@JsonProperty("district")
	@Schema(description = "Semt")
	@Size(min = 1, max = 20, message = "Semt adı 1 ile 20 karakter arasında olmalıdır.")
	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public CreateInvestorServiceRequestAddress ward(String ward) {
		this.ward = ward;
		return this;
	}

	/**
	 * Mahalle
	 * 
	 * @return ward
	 **/
	@JsonProperty("ward")
	@Schema(description = "Mahalle")
	@Size(min = 1, max = 50, message = "Mahalle adı 1 ile 20 karakter arasında olmalıdır.")
	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public CreateInvestorServiceRequestAddress address1(String address1) {
		this.address1 = address1;
		return this;
	}

	/**
	 * Birinci adres bölümü
	 * 
	 * @return address1
	 **/
	@JsonProperty("address1")
	@Schema(description = "Birinci adres bölümü ")
	@Size(min = 1, max = 100, message = "Birinci adres 1 ile 100 karakter arasında olmalıdır.")

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public CreateInvestorServiceRequestAddress address2(String address2) {
		this.address2 = address2;
		return this;
	}

	/**
	 * İkinci adres bölümü
	 * 
	 * @return address2
	 **/
	@JsonProperty("address2")
	@Schema(description = "İkinci adres bölümü ")
	@Size(min = 1, max = 100, message = "İkinci adres 1 ile 100 karakter arasında olmalıdır.")
	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public CreateInvestorServiceRequestAddress address3(String address3) {
		this.address3 = address3;
		return this;
	}

	/**
	 * Üçüncü adres bölümü
	 * 
	 * @return address3
	 **/
	@JsonProperty("address3")
	@Schema(description = "Üçüncü adres bölümü")
	@Size(min = 1, max = 100, message = "Üçüncü adres 1 ile 100 karakter arasında olmalıdır.")
	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public CreateInvestorServiceRequestAddress domesticAddress(
					CreateInvestorServiceRequestDomesticAddress domesticAddress) {
		this.domesticAddress = domesticAddress;
		return this;
	}

	/**
	 * Get domesticAddress
	 * 
	 * @return domesticAddress
	 **/
	@JsonProperty("domesticAddress")
	@Schema(description = "")
	@Valid
	public CreateInvestorServiceRequestDomesticAddress getDomesticAddress() {
		return domesticAddress;
	}

	public void setDomesticAddress(CreateInvestorServiceRequestDomesticAddress domesticAddress) {
		this.domesticAddress = domesticAddress;
	}

	public CreateInvestorServiceRequestAddress foreignAddress(
					CreateInvestorServiceRequestForeignAddress foreignAddress) {
		this.foreignAddress = foreignAddress;
		return this;
	}

	/**
	 * Get foreignAddress
	 * 
	 * @return foreignAddress
	 **/
	@JsonProperty("foreignAddress")
	@Schema(description = "")
	@Valid
	public CreateInvestorServiceRequestForeignAddress getForeignAddress() {
		return foreignAddress;
	}

	public void setForeignAddress(CreateInvestorServiceRequestForeignAddress foreignAddress) {
		this.foreignAddress = foreignAddress;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestAddress createInvestorServiceRequestAddress = (CreateInvestorServiceRequestAddress) o;
		return Objects.equals(this.addressType, createInvestorServiceRequestAddress.addressType)
						&& Objects.equals(this.cellTelephoneNumber,
										createInvestorServiceRequestAddress.cellTelephoneNumber)
						&& Objects.equals(this.emailAddress, createInvestorServiceRequestAddress.emailAddress)
						&& Objects.equals(this.district, createInvestorServiceRequestAddress.district)
						&& Objects.equals(this.ward, createInvestorServiceRequestAddress.ward)
						&& Objects.equals(this.address1, createInvestorServiceRequestAddress.address1)
						&& Objects.equals(this.address2, createInvestorServiceRequestAddress.address2)
						&& Objects.equals(this.address3, createInvestorServiceRequestAddress.address3)
						&& Objects.equals(this.domesticAddress, createInvestorServiceRequestAddress.domesticAddress)
						&& Objects.equals(this.foreignAddress, createInvestorServiceRequestAddress.foreignAddress);
	}

	@Override
	public int hashCode() {
		return Objects.hash(addressType, cellTelephoneNumber, emailAddress, district, ward, address1, address2,
						address3, domesticAddress, foreignAddress);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestAddress {\n");

		sb.append("    addressType: ").append(toIndentedString(addressType)).append("\n");
		sb.append("    cellTelephoneNumber: ").append(toIndentedString(cellTelephoneNumber)).append("\n");
		sb.append("    emailAddress: ").append(toIndentedString(emailAddress)).append("\n");
		sb.append("    district: ").append(toIndentedString(district)).append("\n");
		sb.append("    ward: ").append(toIndentedString(ward)).append("\n");
		sb.append("    address1: ").append(toIndentedString(address1)).append("\n");
		sb.append("    address2: ").append(toIndentedString(address2)).append("\n");
		sb.append("    address3: ").append(toIndentedString(address3)).append("\n");
		sb.append("    domesticAddress: ").append(toIndentedString(domesticAddress)).append("\n");
		sb.append("    foreignAddress: ").append(toIndentedString(foreignAddress)).append("\n");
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
