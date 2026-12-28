
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestTrust
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestTrust {
	
	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("lei")
	private String lei = null;

	public UpdateInvestorServiceRequestTrust taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}

	public UpdateInvestorServiceRequestTrust taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	public UpdateInvestorServiceRequestTrust taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	public UpdateInvestorServiceRequestTrust title(String title) {
		this.title = title;
		return this;
	}

	public UpdateInvestorServiceRequestTrust lei(String lei) {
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
	@Pattern(regexp = "^[LU]?$")
	@Valid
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
	@Pattern(regexp = "[0-9]{10}")
	@Valid
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	/**
	 * Yatırımcının Vergi Dairesi
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi")
	@Pattern(regexp = "^.{1,50}$")
	@Valid
	public String getTaxDepartment() {
		return taxDepartment;
	}

	/**
	 * Yatırımcının Ünvanı veya işletme adı
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "Yatırımcının Ünvanı veya işletme adı")
	@Pattern(regexp = "^.{1,100}$")
	@Valid
	public String getTitle() {
		return title;
	}

	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER)")
	@Pattern(regexp = "^.{0,20}$")
	@Valid
	public String getLei() {
		return lei;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public void setTitle(String title) {
		this.title = title;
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
		UpdateInvestorServiceRequestTrust updateInvestorServiceRequestTrust = (UpdateInvestorServiceRequestTrust) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestTrust.taxpayerType)
						&& Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestTrust.taxIdentityNo)
						&& Objects.equals(this.taxDepartment, updateInvestorServiceRequestTrust.taxDepartment)
						&& Objects.equals(this.title, updateInvestorServiceRequestTrust.title)
						&& Objects.equals(this.lei, updateInvestorServiceRequestTrust.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, taxIdentityNo, taxDepartment, title, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestTrust {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
