
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestdomesticLegal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestDomesticLegal {

	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("sectorCode")
	private String sectorCode = null;

	@JsonProperty("subSectorCode")
	private String subSectorCode = null;

	@JsonProperty("lei")
	private String lei = null;

	public UpdateInvestorServiceRequestDomesticLegal taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal title(String title) {
		this.title = title;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal sectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal subSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
		return this;
	}

	public UpdateInvestorServiceRequestDomesticLegal lei(String lei) {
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
	public String getTitle() {
		return title;
	}

	/**
	 * Sektör Kodu
	 * 
	 * @return sectorCode
	 **/
	@JsonProperty("sectorCode")
	@Schema(description = "Sektör Kodu")
	@Pattern(regexp = "^[0-9]{1,2}$")
	public String getSectorCode() {
		return sectorCode;
	}

	/**
	 * Alt Sektör Kodu
	 * 
	 * @return subSectorCode
	 **/
	@JsonProperty("subSectorCode")
	@Schema(description = "Alt Sektör Kodu")
	@Pattern(regexp = "^[1-9][0-9]{0,3}$")
	public String getSubSectorCode() {
		return subSectorCode;
	}

	/**
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER)")
	@Size(max = 20)
	public String getLei() {
		return lei;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public void setSubSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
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
		UpdateInvestorServiceRequestDomesticLegal updateInvestorServiceRequestdomesticLegal = (UpdateInvestorServiceRequestDomesticLegal) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestdomesticLegal.taxpayerType)
						&& Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestdomesticLegal.taxIdentityNo)
						&& Objects.equals(this.taxDepartment, updateInvestorServiceRequestdomesticLegal.taxDepartment)
						&& Objects.equals(this.title, updateInvestorServiceRequestdomesticLegal.title)
						&& Objects.equals(this.sectorCode, updateInvestorServiceRequestdomesticLegal.sectorCode)
						&& Objects.equals(this.subSectorCode, updateInvestorServiceRequestdomesticLegal.subSectorCode)
						&& Objects.equals(this.lei, updateInvestorServiceRequestdomesticLegal.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, taxIdentityNo, taxDepartment, title, sectorCode, subSectorCode, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestdomesticLegal {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    sectorCode: ").append(toIndentedString(sectorCode)).append("\n");
		sb.append("    subSectorCode: ").append(toIndentedString(subSectorCode)).append("\n");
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
