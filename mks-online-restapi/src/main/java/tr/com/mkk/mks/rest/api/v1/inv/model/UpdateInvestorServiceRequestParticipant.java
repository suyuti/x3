
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestParticipant
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestParticipant {
	@JsonProperty("domesticReal")
	private UpdateInvestorServiceRequestDomesticReal domesticReal = null;

	@JsonProperty("domesticLegal")
	private UpdateInvestorServiceRequestDomesticLegal domesticLegal = null;

	@JsonProperty("trust")
	private UpdateInvestorServiceRequestTrust trust = null;

	@JsonProperty("domesticFund")
	private UpdateInvestorServiceRequestDomesticFund domesticFund = null;

	@JsonProperty("domesticOther")
	private UpdateInvestorServiceRequestDomesticOther domesticOther = null;

	@JsonProperty("foreignReal")
	private UpdateInvestorServiceRequestForeignReal foreignReal = null;

	@JsonProperty("foreignLegal")
	private UpdateInvestorServiceRequestForeignLegal foreignLegal = null;

	@JsonProperty("foreignFund")
	private UpdateInvestorServiceRequestForeignFund foreignFund = null;

	@JsonProperty("foreignOther")
	private UpdateInvestorServiceRequestForeignOther foreignOther = null;

	public UpdateInvestorServiceRequestParticipant domesticReal(UpdateInvestorServiceRequestDomesticReal domesticReal) {
		this.domesticReal = domesticReal;
		return this;
	}

	/**
	 * Get domesticReal
	 * 
	 * @return domesticReal
	 **/
	@JsonProperty("domesticReal")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestDomesticReal getDomesticReal() {
		return domesticReal;
	}

	public void setDomesticReal(UpdateInvestorServiceRequestDomesticReal domesticReal) {
		this.domesticReal = domesticReal;
	}

	public UpdateInvestorServiceRequestParticipant domesticLegal(
					UpdateInvestorServiceRequestDomesticLegal domesticLegal) {
		this.domesticLegal = domesticLegal;
		return this;
	}

	/**
	 * Get domesticLegal
	 * 
	 * @return domesticLegal
	 **/
	@JsonProperty("domesticLegal")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestDomesticLegal getDomesticLegal() {
		return domesticLegal;
	}

	public void setDomesticLegal(UpdateInvestorServiceRequestDomesticLegal domesticLegal) {
		this.domesticLegal = domesticLegal;
	}

	public UpdateInvestorServiceRequestParticipant trust(UpdateInvestorServiceRequestTrust trust) {
		this.trust = trust;
		return this;
	}

	/**
	 * Get trust
	 * 
	 * @return trust
	 **/
	@JsonProperty("trust")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestTrust getTrust() {
		return trust;
	}

	public void setTrust(UpdateInvestorServiceRequestTrust trust) {
		this.trust = trust;
	}

	public UpdateInvestorServiceRequestParticipant domesticFund(UpdateInvestorServiceRequestDomesticFund domesticFund) {
		this.domesticFund = domesticFund;
		return this;
	}

	/**
	 * Get domesticFund
	 * 
	 * @return domesticFund
	 **/
	@JsonProperty("domesticFund")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestDomesticFund getDomesticFund() {
		return domesticFund;
	}

	public void setDomesticFund(UpdateInvestorServiceRequestDomesticFund domesticFund) {
		this.domesticFund = domesticFund;
	}

	public UpdateInvestorServiceRequestParticipant domesticOther(
					UpdateInvestorServiceRequestDomesticOther domesticOther) {
		this.domesticOther = domesticOther;
		return this;
	}

	/**
	 * Get domesticOther
	 * 
	 * @return domesticOther
	 **/
	@JsonProperty("domesticOther")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestDomesticOther getDomesticOther() {
		return domesticOther;
	}

	public void setDomesticOther(UpdateInvestorServiceRequestDomesticOther domesticOther) {
		this.domesticOther = domesticOther;
	}

	public UpdateInvestorServiceRequestParticipant foreignReal(UpdateInvestorServiceRequestForeignReal foreignReal) {
		this.foreignReal = foreignReal;
		return this;
	}

	/**
	 * Get foreignReal
	 * 
	 * @return foreignReal
	 **/
	@JsonProperty("foreignReal")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestForeignReal getForeignReal() {
		return foreignReal;
	}

	public void setForeignReal(UpdateInvestorServiceRequestForeignReal foreignReal) {
		this.foreignReal = foreignReal;
	}

	public UpdateInvestorServiceRequestParticipant foreignLegal(UpdateInvestorServiceRequestForeignLegal foreignLegal) {
		this.foreignLegal = foreignLegal;
		return this;
	}

	/**
	 * Get foreignLegal
	 * 
	 * @return foreignLegal
	 **/
	@JsonProperty("foreignLegal")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestForeignLegal getForeignLegal() {
		return foreignLegal;
	}

	public void setForeignLegal(UpdateInvestorServiceRequestForeignLegal foreignLegal) {
		this.foreignLegal = foreignLegal;
	}

	public UpdateInvestorServiceRequestParticipant foreignFund(UpdateInvestorServiceRequestForeignFund foreignFund) {
		this.foreignFund = foreignFund;
		return this;
	}

	/**
	 * Get foreignFund
	 * 
	 * @return foreignFund
	 **/
	@JsonProperty("foreignFund")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestForeignFund getForeignFund() {
		return foreignFund;
	}

	public void setForeignFund(UpdateInvestorServiceRequestForeignFund foreignFund) {
		this.foreignFund = foreignFund;
	}

	public UpdateInvestorServiceRequestParticipant foreignOther(UpdateInvestorServiceRequestForeignOther foreignOther) {
		this.foreignOther = foreignOther;
		return this;
	}

	/**
	 * Get foreignOther
	 * 
	 * @return foreignOther
	 **/
	@JsonProperty("foreignOther")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestForeignOther getForeignOther() {
		return foreignOther;
	}

	public void setForeignOther(UpdateInvestorServiceRequestForeignOther foreignOther) {
		this.foreignOther = foreignOther;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateInvestorServiceRequestParticipant updateInvestorServiceRequestParticipant = (UpdateInvestorServiceRequestParticipant) o;
		return Objects.equals(this.domesticReal, updateInvestorServiceRequestParticipant.domesticReal)
						&& Objects.equals(this.domesticLegal, updateInvestorServiceRequestParticipant.domesticLegal)
						&& Objects.equals(this.trust, updateInvestorServiceRequestParticipant.trust)
						&& Objects.equals(this.domesticFund, updateInvestorServiceRequestParticipant.domesticFund)
						&& Objects.equals(this.domesticOther, updateInvestorServiceRequestParticipant.domesticOther)
						&& Objects.equals(this.foreignReal, updateInvestorServiceRequestParticipant.foreignReal)
						&& Objects.equals(this.foreignLegal, updateInvestorServiceRequestParticipant.foreignLegal)
						&& Objects.equals(this.foreignFund, updateInvestorServiceRequestParticipant.foreignFund)
						&& Objects.equals(this.foreignOther, updateInvestorServiceRequestParticipant.foreignOther);
	}

	@Override
	public int hashCode() {
		return Objects.hash(domesticReal, domesticLegal, trust, domesticFund, domesticOther, foreignReal, foreignLegal,
						foreignFund, foreignOther);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestParticipant {\n");

		sb.append("    domesticReal: ").append(toIndentedString(domesticReal)).append("\n");
		sb.append("    domesticLegal: ").append(toIndentedString(domesticLegal)).append("\n");
		sb.append("    trust: ").append(toIndentedString(trust)).append("\n");
		sb.append("    domesticFund: ").append(toIndentedString(domesticFund)).append("\n");
		sb.append("    domesticOther: ").append(toIndentedString(domesticOther)).append("\n");
		sb.append("    foreignReal: ").append(toIndentedString(foreignReal)).append("\n");
		sb.append("    foreignLegal: ").append(toIndentedString(foreignLegal)).append("\n");
		sb.append("    foreignFund: ").append(toIndentedString(foreignFund)).append("\n");
		sb.append("    foreignOther: ").append(toIndentedString(foreignOther)).append("\n");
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
