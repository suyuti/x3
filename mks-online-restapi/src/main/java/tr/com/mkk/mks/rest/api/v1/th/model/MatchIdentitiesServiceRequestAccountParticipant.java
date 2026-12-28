/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestAccountParticipant
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestAccountParticipant {
	@JsonProperty("customerId")
	private String customerId = null;

	@JsonProperty("registryNumber")
	private String registryNumber = null;

	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("partnershipRatio")
	private String partnershipRatio = null;

	@JsonProperty("participant")
	private MatchIdentitiesServiceRequestMatchParticipant participant = null;

	@JsonProperty("address")
	private MatchIdentitiesServiceRequestMatchAddress address = null;

	public MatchIdentitiesServiceRequestAccountParticipant customerId(String customerId) {
		this.customerId = customerId;
		return this;
	}

	/**
	 * Get customerId
	 * 
	 * @return customerId
	 **/
	@JsonProperty("customerId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Kimlik eşleştirme işlemi yapılacak yatırımcıya gönderen üye tarafından verilen id ")
	@Pattern(regexp = "^[0-9]{1,20}$", message = "Kimlik eşleştirme id'si yalnızca 1 ile 20 haneli rakamlardan oluşmalıdır." )
	@NotNull
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public MatchIdentitiesServiceRequestAccountParticipant registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}

	/**
	 * Get registryNumber
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(description = "MKK Sicil Numarası")
	@Pattern( regexp = "^[0-9]{8}$",  message = "MKK Sicil Numarası tam 8 haneli rakamlardan oluşmalıdır." )
	public String getRegistryNumber() {
		return registryNumber;
	}

	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	public MatchIdentitiesServiceRequestAccountParticipant taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}

	/**
	 * Get taxpayerType
	 * 
	 * @return taxpayerType
	 **/
	@JsonProperty("taxpayerType")
	@Schema(description = "Vergi Mükellef Türü (L)imited=Dar,  (U)nlimited=Tam")
	@Pattern( regexp = "^[LU]$", message = "Vergi Mükellef Türü yalnızca L (Limited/Dar) veya U (Unlimited/Tam) olabilir." )
	public String getTaxpayerType() {
		return taxpayerType;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public MatchIdentitiesServiceRequestAccountParticipant partnershipRatio(String partnershipRatio) {
		this.partnershipRatio = partnershipRatio;
		return this;
	}

	/**
	 * Get partnershipRatio
	 * 
	 * @return partnershipRatio
	 **/
	@JsonProperty("partnershipRatio")
	@Schema(  requiredMode = RequiredMode.REQUIRED, description = "Hesap ortaklık oranı. Not: Müşterek hesaplar için zorunludur. Tekil hesaplar için 100 olmak zorundadır.", minimum = "0.01",  maximum = "100" )
	@Digits(integer = 3, fraction = 2, message = "Hesap ortaklık oranı en fazla 3 basamaklı tam sayı ve 2 basamak ondalık içermelidir.")
	@DecimalMin(value = "0.01", inclusive = true, message = "Hesap ortaklık oranı en az 0.01 olmalıdır.")
	@DecimalMax(value = "100", inclusive = true, message = "Hesap ortaklık oranı en fazla 100 olmalıdır.")
	@NotNull
	public String getPartnershipRatio() {
		return partnershipRatio;
	}

	public void setPartnershipRatio(String partnershipRatio) {
		this.partnershipRatio = partnershipRatio;
	}

	public MatchIdentitiesServiceRequestAccountParticipant participant(
					MatchIdentitiesServiceRequestMatchParticipant participant) {
		this.participant = participant;
		return this;
	}

	/**
	 * Get participant
	 * 
	 * @return participant
	 **/
	@JsonProperty("participant")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public MatchIdentitiesServiceRequestMatchParticipant getParticipant() {
		return participant;
	}

	public void setParticipant(MatchIdentitiesServiceRequestMatchParticipant participant) {
		this.participant = participant;
	}

	public MatchIdentitiesServiceRequestAccountParticipant address(MatchIdentitiesServiceRequestMatchAddress address) {
		this.address = address;
		return this;
	}

	/**
	 * Get address
	 * 
	 * @return address
	 **/
	@JsonProperty("address")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public MatchIdentitiesServiceRequestMatchAddress getAddress() {
		return address;
	}

	public void setAddress(MatchIdentitiesServiceRequestMatchAddress address) {
		this.address = address;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MatchIdentitiesServiceRequestAccountParticipant matchIdentitiesServiceRequestAccountParticipant = (MatchIdentitiesServiceRequestAccountParticipant) o;
		return Objects.equals(this.customerId, matchIdentitiesServiceRequestAccountParticipant.customerId)
						&& Objects.equals(this.registryNumber,
										matchIdentitiesServiceRequestAccountParticipant.registryNumber)
						&& Objects.equals(this.taxpayerType,
										matchIdentitiesServiceRequestAccountParticipant.taxpayerType)
						&& Objects.equals(this.partnershipRatio,
										matchIdentitiesServiceRequestAccountParticipant.partnershipRatio)
						&& Objects.equals(this.participant, matchIdentitiesServiceRequestAccountParticipant.participant)
						&& Objects.equals(this.address, matchIdentitiesServiceRequestAccountParticipant.address);
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId, registryNumber, taxpayerType, partnershipRatio, participant, address);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestAccountParticipant {\n");

		sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    partnershipRatio: ").append(toIndentedString(partnershipRatio)).append("\n");
		sb.append("    participant: ").append(toIndentedString(participant)).append("\n");
		sb.append("    address: ").append(toIndentedString(address)).append("\n");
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
