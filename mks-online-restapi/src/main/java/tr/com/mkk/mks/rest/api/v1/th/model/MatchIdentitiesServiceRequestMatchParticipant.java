/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * MatchIdentitiesServiceRequestMatchParticipant
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchParticipant {
	@JsonProperty("domesticReal")
	private MatchIdentitiesServiceRequestMatchDomesticReal domesticReal = null;

	@JsonProperty("domesticLegal")
	private MatchIdentitiesServiceRequestMatchDomesticLegal domesticLegal = null;

	@JsonProperty("trust")
	private MatchIdentitiesServiceRequestMatchTrust trust = null;

	@JsonProperty("foreignLegal")
	private MatchIdentitiesServiceRequestMatchForeignLegal foreignLegal = null;

	@JsonProperty("foreignReal")
	private MatchIdentitiesServiceRequestMatchForeignReal foreignReal = null;

	@JsonProperty("domesticFund")
	private MatchIdentitiesServiceRequestMatchDomesticFund domesticFund = null;

	@JsonProperty("foreignFund")
	private MatchIdentitiesServiceRequestMatchForeignFund foreignFund = null;

	@JsonProperty("domesticOther")
	private MatchIdentitiesServiceRequestMatchDomesticOther domesticOther = null;

	@JsonProperty("foreignOther")
	private MatchIdentitiesServiceRequestMatchForeignOther foreignOther = null;

	public MatchIdentitiesServiceRequestMatchParticipant domesticReal(
					MatchIdentitiesServiceRequestMatchDomesticReal domesticReal) {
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
	public MatchIdentitiesServiceRequestMatchDomesticReal getDomesticReal() {
		return domesticReal;
	}

	public void setDomesticReal(MatchIdentitiesServiceRequestMatchDomesticReal domesticReal) {
		this.domesticReal = domesticReal;
	}

	public MatchIdentitiesServiceRequestMatchParticipant domesticLegal(
					MatchIdentitiesServiceRequestMatchDomesticLegal domesticLegal) {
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
	public MatchIdentitiesServiceRequestMatchDomesticLegal getDomesticLegal() {
		return domesticLegal;
	}

	public void setDomesticLegal(MatchIdentitiesServiceRequestMatchDomesticLegal domesticLegal) {
		this.domesticLegal = domesticLegal;
	}

	public MatchIdentitiesServiceRequestMatchParticipant trust(MatchIdentitiesServiceRequestMatchTrust trust) {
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
	public MatchIdentitiesServiceRequestMatchTrust getTrust() {
		return trust;
	}

	public void setTrust(MatchIdentitiesServiceRequestMatchTrust trust) {
		this.trust = trust;
	}

	public MatchIdentitiesServiceRequestMatchParticipant foreignLegal(
					MatchIdentitiesServiceRequestMatchForeignLegal foreignLegal) {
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
	public MatchIdentitiesServiceRequestMatchForeignLegal getForeignLegal() {
		return foreignLegal;
	}

	public void setForeignLegal(MatchIdentitiesServiceRequestMatchForeignLegal foreignLegal) {
		this.foreignLegal = foreignLegal;
	}

	public MatchIdentitiesServiceRequestMatchParticipant foreignReal(
					MatchIdentitiesServiceRequestMatchForeignReal foreignReal) {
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
	public MatchIdentitiesServiceRequestMatchForeignReal getForeignReal() {
		return foreignReal;
	}

	public void setForeignReal(MatchIdentitiesServiceRequestMatchForeignReal foreignReal) {
		this.foreignReal = foreignReal;
	}

	public MatchIdentitiesServiceRequestMatchParticipant domesticFund(
					MatchIdentitiesServiceRequestMatchDomesticFund domesticFund) {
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
	public MatchIdentitiesServiceRequestMatchDomesticFund getDomesticFund() {
		return domesticFund;
	}

	public void setDomesticFund(MatchIdentitiesServiceRequestMatchDomesticFund domesticFund) {
		this.domesticFund = domesticFund;
	}

	public MatchIdentitiesServiceRequestMatchParticipant foreignFund(
					MatchIdentitiesServiceRequestMatchForeignFund foreignFund) {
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
	public MatchIdentitiesServiceRequestMatchForeignFund getForeignFund() {
		return foreignFund;
	}

	public void setForeignFund(MatchIdentitiesServiceRequestMatchForeignFund foreignFund) {
		this.foreignFund = foreignFund;
	}

	public MatchIdentitiesServiceRequestMatchParticipant domesticOther(
					MatchIdentitiesServiceRequestMatchDomesticOther domesticOther) {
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
	public MatchIdentitiesServiceRequestMatchDomesticOther getDomesticOther() {
		return domesticOther;
	}

	public void setDomesticOther(MatchIdentitiesServiceRequestMatchDomesticOther domesticOther) {
		this.domesticOther = domesticOther;
	}

	public MatchIdentitiesServiceRequestMatchParticipant foreignOther(
					MatchIdentitiesServiceRequestMatchForeignOther foreignOther) {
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
	public MatchIdentitiesServiceRequestMatchForeignOther getForeignOther() {
		return foreignOther;
	}

	public void setForeignOther(MatchIdentitiesServiceRequestMatchForeignOther foreignOther) {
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
		MatchIdentitiesServiceRequestMatchParticipant matchIdentitiesServiceRequestMatchParticipant = (MatchIdentitiesServiceRequestMatchParticipant) o;
		return Objects.equals(this.domesticReal, matchIdentitiesServiceRequestMatchParticipant.domesticReal)
						&& Objects.equals(this.domesticLegal,
										matchIdentitiesServiceRequestMatchParticipant.domesticLegal)
						&& Objects.equals(this.trust, matchIdentitiesServiceRequestMatchParticipant.trust)
						&& Objects.equals(this.foreignLegal, matchIdentitiesServiceRequestMatchParticipant.foreignLegal)
						&& Objects.equals(this.foreignReal, matchIdentitiesServiceRequestMatchParticipant.foreignReal)
						&& Objects.equals(this.domesticFund, matchIdentitiesServiceRequestMatchParticipant.domesticFund)
						&& Objects.equals(this.foreignFund, matchIdentitiesServiceRequestMatchParticipant.foreignFund)
						&& Objects.equals(this.domesticOther,
										matchIdentitiesServiceRequestMatchParticipant.domesticOther)
						&& Objects.equals(this.foreignOther,
										matchIdentitiesServiceRequestMatchParticipant.foreignOther);
	}

	@Override
	public int hashCode() {
		return Objects.hash(domesticReal, domesticLegal, trust, foreignLegal, foreignReal, domesticFund, foreignFund,
						domesticOther, foreignOther);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchParticipant {\n");

		sb.append("    domesticReal: ").append(toIndentedString(domesticReal)).append("\n");
		sb.append("    domesticLegal: ").append(toIndentedString(domesticLegal)).append("\n");
		sb.append("    trust: ").append(toIndentedString(trust)).append("\n");
		sb.append("    foreignLegal: ").append(toIndentedString(foreignLegal)).append("\n");
		sb.append("    foreignReal: ").append(toIndentedString(foreignReal)).append("\n");
		sb.append("    domesticFund: ").append(toIndentedString(domesticFund)).append("\n");
		sb.append("    foreignFund: ").append(toIndentedString(foreignFund)).append("\n");
		sb.append("    domesticOther: ").append(toIndentedString(domesticOther)).append("\n");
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
