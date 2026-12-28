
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
 * UpdateInvestorServiceRequestForeignOther
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestForeignOther {
	
	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("lei")
	private String lei = null;

	public UpdateInvestorServiceRequestForeignOther taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignOther taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignOther title(String title) {
		this.title = title;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignOther taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignOther countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignOther lei(String lei) {
		this.lei = lei;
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
	 * Yatırımcının Vergi Dairesi
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi")
	@Valid
	@Pattern(regexp = "^.{1,50}$")
	public String getTaxDepartment() {
		return taxDepartment;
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

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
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
		UpdateInvestorServiceRequestForeignOther updateInvestorServiceRequestForeignOther = (UpdateInvestorServiceRequestForeignOther) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestForeignOther.taxpayerType)
						&& Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestForeignOther.taxIdentityNo)
						&& Objects.equals(this.title, updateInvestorServiceRequestForeignOther.title)
						&& Objects.equals(this.taxDepartment, updateInvestorServiceRequestForeignOther.taxDepartment)
						&& Objects.equals(this.countryCode, updateInvestorServiceRequestForeignOther.countryCode)
						&& Objects.equals(this.lei, updateInvestorServiceRequestForeignOther.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, taxIdentityNo, title, taxDepartment, countryCode, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestForeignOther {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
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
