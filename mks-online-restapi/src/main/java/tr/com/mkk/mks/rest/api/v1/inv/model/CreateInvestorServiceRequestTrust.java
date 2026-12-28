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
 * CreateInvestorServiceRequestTrust
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestTrust {
	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("lei")
	private String lei = null;

	public CreateInvestorServiceRequestTrust title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Yatırımcının Ünvanı veya işletme adı
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Ünvanı veya işletme adı")
	@Size(min = 1, max = 100, message = "Ünvan veya işletme adı 1 ile 100 karakter arasında olmalıdır.")
	@NotNull
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public CreateInvestorServiceRequestTrust taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Yatırımcının Vergi Kimlik Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Vergi Kimlik Numarası", pattern = "^[0-9]{10}$")
	@Pattern(regexp = "^[0-9]{10}$", message = "must match ^[0-9]{10}$ ")
	@NotNull(message = "may not be null") 
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public CreateInvestorServiceRequestTrust taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Yatırımcının Vergi Dairesi
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Vergi Dairesi")
	@Size(min = 1, max = 50, message = "Vergi Dairesi adı 1 ile 50 karakter arasında olmalıdır.")
	@NotNull(message = "may not be null") 
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public CreateInvestorServiceRequestTrust lei(String lei) {
		this.lei = lei;
		return this;
	}

	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER)")
	@Size(max = 20, message = "LEI numarası en fazla 20 karakter uzunluğunda olmalıdır.")
	public String getLei() {
		return lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestTrust createInvestorServiceRequestTrust = (CreateInvestorServiceRequestTrust) o;
		return Objects.equals(this.title, createInvestorServiceRequestTrust.title)
						&& Objects.equals(this.taxIdentityNo, createInvestorServiceRequestTrust.taxIdentityNo)
						&& Objects.equals(this.taxDepartment, createInvestorServiceRequestTrust.taxDepartment)
						&& Objects.equals(this.lei, createInvestorServiceRequestTrust.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, taxIdentityNo, taxDepartment, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestTrust {\n");

		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    lei: ").append(toIndentedString(lei)).append("\n");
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
