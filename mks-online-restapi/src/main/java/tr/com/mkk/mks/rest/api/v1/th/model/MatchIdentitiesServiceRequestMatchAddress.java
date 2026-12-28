/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestMatchAddress
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchAddress {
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
	private MatchIdentitiesServiceRequestMatchDomesticAddress domesticAddress = null;

	@JsonProperty("foreignAddress")
	private MatchIdentitiesServiceRequestMatchForeignAddress foreignAddress = null;

	public MatchIdentitiesServiceRequestMatchAddress addressType(String addressType) {
		this.addressType = addressType;
		return this;
	}

	/**
	 * Get addressType
	 * 
	 * @return addressType
	 **/
	@JsonProperty("addressType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adres tipini gösterir. A=ADNKS, E=Ev, I=Is, D=Diger")
	@Pattern( regexp = "^[AEID]$",  message = "Adres tipi yalnızca A, E, I veya D olabilir." )
	@NotNull
	public String getAddressType() {
		return addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public MatchIdentitiesServiceRequestMatchAddress cellTelephoneNumber(String cellTelephoneNumber) {
		this.cellTelephoneNumber = cellTelephoneNumber;
		return this;
	}

	/**
	 * Get cellTelephoneNumber
	 * 
	 * @return cellTelephoneNumber
	 **/
	@JsonProperty("cellTelephoneNumber")
	@Schema(description = "Cep telefonu numarası")
	@Pattern( regexp = "^[0-9]{1,15}$",  message = "Cep telefonu numarası yalnızca 1 ile 15 haneli rakamlardan oluşmalıdır." )
	public String getCellTelephoneNumber() {
		return cellTelephoneNumber;
	}

	public void setCellTelephoneNumber(String cellTelephoneNumber) {
		this.cellTelephoneNumber = cellTelephoneNumber;
	}

	public MatchIdentitiesServiceRequestMatchAddress emailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
		return this;
	}

	/**
	 * Get emailAddress
	 * 
	 * @return emailAddress
	 **/
	@JsonProperty("emailAddress")
	@Schema(description = "E-posta adresi ")
	@Pattern( regexp = "^.{0,50}$",  message = "E-posta adresi en fazla 50 karakter uzunluğunda olmalıdır." )
	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public MatchIdentitiesServiceRequestMatchAddress district(String district) {
		this.district = district;
		return this;
	}

	/**
	 * Get district
	 * 
	 * @return district
	 **/
	@JsonProperty("district")
	@Schema(description = "Semt")
	@Pattern(  regexp = "^.{1,20}$",  message = "Semt 1 ile 20 karakter arasında olmalıdır." )
	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public MatchIdentitiesServiceRequestMatchAddress ward(String ward) {
		this.ward = ward;
		return this;
	}

	/**
	 * Get ward
	 * 
	 * @return ward
	 **/
	@JsonProperty("ward")
	@Schema(description = "Mahalle")
	@Pattern(  regexp = "^.{1,50}$",  message = "Mahalle 1 ile 50 karakter arasında olmalıdır." )
	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public MatchIdentitiesServiceRequestMatchAddress address1(String address1) {
		this.address1 = address1;
		return this;
	}

	/**
	 * Get address1
	 * 
	 * @return address1
	 **/
	@JsonProperty("address1")
	@Schema(description = "Birinci adres bölümü")
	@Pattern( regexp = "^.{1,100}$", message = "Birinci adres bölümü 1 ile 100 karakter arasında olmalıdır." )
	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public MatchIdentitiesServiceRequestMatchAddress address2(String address2) {
		this.address2 = address2;
		return this;
	}

	/**
	 * Get address2
	 * 
	 * @return address2
	 **/
	@JsonProperty("address2")
	@Schema(description = "İkinci adres bölümü")
	@Pattern( regexp = "^.{1,100}$", message = "İkinci adres bölümü 1 ile 100 karakter arasında olmalıdır." )
	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public MatchIdentitiesServiceRequestMatchAddress address3(String address3) {
		this.address3 = address3;
		return this;
	}

	/**
	 * Get address3
	 * 
	 * @return address3
	 **/
	@JsonProperty("address3")
	@Schema(description = "Üçüncü adres bölümü")
	@Pattern( regexp = "^.{1,100}$", message = "Üçüncü adres bölümü 1 ile 100 karakter arasında olmalıdır." )
	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public MatchIdentitiesServiceRequestMatchAddress domesticAddress(
					MatchIdentitiesServiceRequestMatchDomesticAddress domesticAddress) {
		this.domesticAddress = domesticAddress;
		return this;
	}

	/**
	 * Get domesticAddress
	 * 
	 * @return domesticAddress
	 **/
	@JsonProperty("domesticAddress")
	@Schema(description = "Yerli Adres için İlave")
	@Valid
	public MatchIdentitiesServiceRequestMatchDomesticAddress getDomesticAddress() {
		return domesticAddress;
	}

	public void setDomesticAddress(MatchIdentitiesServiceRequestMatchDomesticAddress domesticAddress) {
		this.domesticAddress = domesticAddress;
	}

	public MatchIdentitiesServiceRequestMatchAddress foreignAddress(
					MatchIdentitiesServiceRequestMatchForeignAddress foreignAddress) {
		this.foreignAddress = foreignAddress;
		return this;
	}

	/**
	 * Get foreignAddress
	 * 
	 * @return foreignAddress
	 **/
	@JsonProperty("foreignAddress")
	@Schema(description = "Yabancı Adres için İlave")
	@Valid
	public MatchIdentitiesServiceRequestMatchForeignAddress getForeignAddress() {
		return foreignAddress;
	}

	public void setForeignAddress(MatchIdentitiesServiceRequestMatchForeignAddress foreignAddress) {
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
		MatchIdentitiesServiceRequestMatchAddress matchIdentitiesServiceRequestMatchAddress = (MatchIdentitiesServiceRequestMatchAddress) o;
		return Objects.equals(this.addressType, matchIdentitiesServiceRequestMatchAddress.addressType)
						&& Objects.equals(this.cellTelephoneNumber,
										matchIdentitiesServiceRequestMatchAddress.cellTelephoneNumber)
						&& Objects.equals(this.emailAddress, matchIdentitiesServiceRequestMatchAddress.emailAddress)
						&& Objects.equals(this.district, matchIdentitiesServiceRequestMatchAddress.district)
						&& Objects.equals(this.ward, matchIdentitiesServiceRequestMatchAddress.ward)
						&& Objects.equals(this.address1, matchIdentitiesServiceRequestMatchAddress.address1)
						&& Objects.equals(this.address2, matchIdentitiesServiceRequestMatchAddress.address2)
						&& Objects.equals(this.address3, matchIdentitiesServiceRequestMatchAddress.address3)
						&& Objects.equals(this.domesticAddress,
										matchIdentitiesServiceRequestMatchAddress.domesticAddress)
						&& Objects.equals(this.foreignAddress,
										matchIdentitiesServiceRequestMatchAddress.foreignAddress);
	}

	@Override
	public int hashCode() {
		return Objects.hash(addressType, cellTelephoneNumber, emailAddress, district, ward, address1, address2,
						address3, domesticAddress, foreignAddress);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchAddress {\n");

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
