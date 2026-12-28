/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */

package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.Valid;

/**
 * CreateInvestorServiceRequestIdInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestIdInfo {
	@JsonProperty("domesticReal")
	private CreateInvestorServiceRequestDomesticReal domesticReal = null;

	@JsonProperty("domesticLegal")
	private CreateInvestorServiceRequestdomesticLegal domesticLegal = null;

	@JsonProperty("trust")
	private CreateInvestorServiceRequestTrust trust = null;

	@JsonProperty("domesticFund")
	private CreateInvestorServiceRequestDomesticFund domesticFund = null;

	@JsonProperty("domesticOther")
	private CreateInvestorServiceRequestDomesticOther domesticOther = null;

	@JsonProperty("foreignReal")
	private CreateInvestorServiceRequestForeignReal foreignReal = null;

	@JsonProperty("foreignLegal")
	private CreateInvestorServiceRequestForeignLegal foreignLegal = null;

	@JsonProperty("foreignFund")
	private CreateInvestorServiceRequestForeignFund foreignFund = null;

	@JsonProperty("foreignOther")
	private CreateInvestorServiceRequestForeignOther foreignOther = null;

	public CreateInvestorServiceRequestIdInfo domesticReal(CreateInvestorServiceRequestDomesticReal domesticReal) {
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
	public CreateInvestorServiceRequestDomesticReal getDomesticReal() {
		return domesticReal;
	}

	public void setDomesticReal(CreateInvestorServiceRequestDomesticReal domesticReal) {
		this.domesticReal = domesticReal;
	}

	public CreateInvestorServiceRequestIdInfo domesticLegal(CreateInvestorServiceRequestdomesticLegal domesticLegal) {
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
	public CreateInvestorServiceRequestdomesticLegal getDomesticLegal() {
		return domesticLegal;
	}

	public void setDomesticLegal(CreateInvestorServiceRequestdomesticLegal domesticLegal) {
		this.domesticLegal = domesticLegal;
	}

	public CreateInvestorServiceRequestIdInfo trust(CreateInvestorServiceRequestTrust trust) {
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
	public CreateInvestorServiceRequestTrust getTrust() {
		return trust;
	}

	public void setTrust(CreateInvestorServiceRequestTrust trust) {
		this.trust = trust;
	}

	public CreateInvestorServiceRequestIdInfo domesticFund(CreateInvestorServiceRequestDomesticFund domesticFund) {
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
	public CreateInvestorServiceRequestDomesticFund getDomesticFund() {
		return domesticFund;
	}

	public void setDomesticFund(CreateInvestorServiceRequestDomesticFund domesticFund) {
		this.domesticFund = domesticFund;
	}

	public CreateInvestorServiceRequestIdInfo domesticOther(CreateInvestorServiceRequestDomesticOther domesticOther) {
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
	public CreateInvestorServiceRequestDomesticOther getDomesticOther() {
		return domesticOther;
	}

	public void setDomesticOther(CreateInvestorServiceRequestDomesticOther domesticOther) {
		this.domesticOther = domesticOther;
	}

	public CreateInvestorServiceRequestIdInfo foreignReal(CreateInvestorServiceRequestForeignReal foreignReal) {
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
	public CreateInvestorServiceRequestForeignReal getForeignReal() {
		return foreignReal;
	}

	public void setForeignReal(CreateInvestorServiceRequestForeignReal foreignReal) {
		this.foreignReal = foreignReal;
	}

	public CreateInvestorServiceRequestIdInfo foreignLegal(CreateInvestorServiceRequestForeignLegal foreignLegal) {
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
	public CreateInvestorServiceRequestForeignLegal getForeignLegal() {
		return foreignLegal;
	}

	public void setForeignLegal(CreateInvestorServiceRequestForeignLegal foreignLegal) {
		this.foreignLegal = foreignLegal;
	}

	public CreateInvestorServiceRequestIdInfo foreignFund(CreateInvestorServiceRequestForeignFund foreignFund) {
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
	public CreateInvestorServiceRequestForeignFund getForeignFund() {
		return foreignFund;
	}

	public void setForeignFund(CreateInvestorServiceRequestForeignFund foreignFund) {
		this.foreignFund = foreignFund;
	}

	public CreateInvestorServiceRequestIdInfo foreignOther(CreateInvestorServiceRequestForeignOther foreignOther) {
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
	public CreateInvestorServiceRequestForeignOther getForeignOther() {
		return foreignOther;
	}

	public void setForeignOther(CreateInvestorServiceRequestForeignOther foreignOther) {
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
		CreateInvestorServiceRequestIdInfo createInvestorServiceRequestIdInfo = (CreateInvestorServiceRequestIdInfo) o;
		return Objects.equals(this.domesticReal, createInvestorServiceRequestIdInfo.domesticReal)
						&& Objects.equals(this.domesticLegal, createInvestorServiceRequestIdInfo.domesticLegal)
						&& Objects.equals(this.trust, createInvestorServiceRequestIdInfo.trust)
						&& Objects.equals(this.domesticFund, createInvestorServiceRequestIdInfo.domesticFund)
						&& Objects.equals(this.domesticOther, createInvestorServiceRequestIdInfo.domesticOther)
						&& Objects.equals(this.foreignReal, createInvestorServiceRequestIdInfo.foreignReal)
						&& Objects.equals(this.foreignLegal, createInvestorServiceRequestIdInfo.foreignLegal)
						&& Objects.equals(this.foreignFund, createInvestorServiceRequestIdInfo.foreignFund)
						&& Objects.equals(this.foreignOther, createInvestorServiceRequestIdInfo.foreignOther);
	}

	@Override
	public int hashCode() {
		return Objects.hash(domesticReal, domesticLegal, trust, domesticFund, domesticOther, foreignReal, foreignLegal,
						foreignFund, foreignOther);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestIdInfo {\n");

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
