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
 * CreateInvestorServiceRequestForeignLegal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestForeignLegal {
	@JsonProperty("title")
	private String title = null;

	@JsonProperty("sectorCode")
	private String sectorCode = null;

	@JsonProperty("subSectorCode")
	private String subSectorCode = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("lei")
	private String lei = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	public CreateInvestorServiceRequestForeignLegal title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Yatırımcının Ünvanı veya işletme adı
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Ünvanı veya işletme adı ")
	@Size(min = 1, max = 100, message = "Ünvan veya işletme adı 1 ile 100 karakter arasında olmalıdır.")
	@NotNull(message = "may not be null")
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public CreateInvestorServiceRequestForeignLegal sectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
		return this;
	}

	/**
	 * Sektör Kodu
	 * 
	 * @return sectorCode
	 **/
	@JsonProperty("sectorCode")
	@Schema(description = "Sektör Kodu" )
	@Pattern(regexp = "^[0-9]{1,2}$", message = "must match ^[0-9]{1,2}$ ")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public CreateInvestorServiceRequestForeignLegal subSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
		return this;
	}

	/**
	 * Alt Sektör Kodu
	 * 
	 * @return subSectorCode
	 **/
	@JsonProperty("subSectorCode")
	@Schema(description = "Alt Sektör Kodu" )
	@Pattern(regexp = "^[1-9]{1}[0-9]{0,3}$", message = "must match ^[1-9]{1}[0-9]{0,3}$ ")
	public String getSubSectorCode() {
		return subSectorCode;
	}

	public void setSubSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
	}

	public CreateInvestorServiceRequestForeignLegal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Yatırımcının Vergi Kimlik Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası")
	@Pattern(regexp = "^[0-9]{10}$", message = "must match ^[0-9]{10}$ ")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public CreateInvestorServiceRequestForeignLegal taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Yatırımcının Vergi Dairesi
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi")
	@Size(min = 1, max = 50, message = "Vergi Dairesi adı 1 ile 50 karakter arasında olmalıdır.")
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public CreateInvestorServiceRequestForeignLegal lei(String lei) {
		this.lei = lei;
		return this;
	}

	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER) ")
	@Size(max = 20, message = "LEI numarası en fazla 20 karakter uzunluğunda olmalıdır.")
	public String getLei() {
		return lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	public CreateInvestorServiceRequestForeignLegal countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Yatırımcının uyruğu (Ülke Kodu)
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Pattern(regexp = "^[A-Z]{2}$", message = "must match ^[A-Z]{2}$")
	@Size(min = 2, max = 2, message = "Ülke Kodu 2 karakter uzunluğunda olmalıdır.")
	@NotNull(message = "may not be null")
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestForeignLegal createInvestorServiceRequestForeignLegal = (CreateInvestorServiceRequestForeignLegal) o;
		return Objects.equals(this.title, createInvestorServiceRequestForeignLegal.title)
						&& Objects.equals(this.sectorCode, createInvestorServiceRequestForeignLegal.sectorCode)
						&& Objects.equals(this.subSectorCode, createInvestorServiceRequestForeignLegal.subSectorCode)
						&& Objects.equals(this.taxIdentityNo, createInvestorServiceRequestForeignLegal.taxIdentityNo)
						&& Objects.equals(this.taxDepartment, createInvestorServiceRequestForeignLegal.taxDepartment)
						&& Objects.equals(this.lei, createInvestorServiceRequestForeignLegal.lei)
						&& Objects.equals(this.countryCode, createInvestorServiceRequestForeignLegal.countryCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, sectorCode, subSectorCode, taxIdentityNo, taxDepartment, lei, countryCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestForeignLegal {\n");

		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    sectorCode: ").append(toIndentedString(sectorCode)).append("\n");
		sb.append("    subSectorCode: ").append(toIndentedString(subSectorCode)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    lei: ").append(toIndentedString(lei)).append("\n");
		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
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
