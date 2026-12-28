
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestForeignFund
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestForeignFund {
	
	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("lei")
	private String lei = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	public UpdateInvestorServiceRequestForeignFund taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignFund taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignFund title(String title) {
		this.title = title;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignFund taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignFund lei(String lei) {
		this.lei = lei;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignFund countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}
	
	/**
	 * Vergi Mükellef Türü (L)imited&#x3D;Dar, (U)nlimited&#x3D;Tam
	 * 
	 * @return taxpayerType
	 **/
	@JsonProperty("taxpayerType")
	@Schema(description = "Vergi Mükellef Türü (L)imited=Dar, (U)nlimited=Tam")
	@Valid
	@Pattern(regexp = "^[LU]?$")
	public String getTaxpayerType() {
		return taxpayerType;
	}
	
	/**
	 * Yatırımcının Vergi Kimlik Numarası
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası")
	@Valid
	@Pattern(regexp = "[0-9]{10}")
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}
	
	/**
	 * Yatırımcının Ünvanı veya işletme adı
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "Yatırımcının Ünvanı veya işletme adı")
	@Valid
	@Pattern(regexp = "^.{1,100}$")
	public String getTitle() {
		return title;
	}
	
	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER)")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getTaxDepartment() {
		return taxDepartment;
	}
	
	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER)")
	@Valid
	@Size(max = 20)
	public String getLei() {
		return lei;
	}
	
	/**
	 * Yatırımcının uyruğu (Ülke Kodu)
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Valid
	@Pattern(regexp = "^[A-Z]{2}$")
	public String getCountryCode() {
		return countryCode;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public void setLei(String lei) {
		this.lei = lei;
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
		UpdateInvestorServiceRequestForeignFund updateInvestorServiceRequestForeignFund = (UpdateInvestorServiceRequestForeignFund) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestForeignFund.taxpayerType)
						&& Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestForeignFund.taxIdentityNo)
						&& Objects.equals(this.title, updateInvestorServiceRequestForeignFund.title)
						&& Objects.equals(this.taxDepartment, updateInvestorServiceRequestForeignFund.taxDepartment)
						&& Objects.equals(this.lei, updateInvestorServiceRequestForeignFund.lei)
						&& Objects.equals(this.countryCode, updateInvestorServiceRequestForeignFund.countryCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, taxIdentityNo, title, taxDepartment, lei, countryCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestForeignFund {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
