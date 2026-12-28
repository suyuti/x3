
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
 * UpdateInvestorServiceRequestForeignLegal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestForeignLegal {
	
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

	@JsonProperty("sectorCode")
	private String sectorCode = null;

	@JsonProperty("subSectorCode")
	private String subSectorCode = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	public UpdateInvestorServiceRequestForeignLegal taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal title(String title) {
		this.title = title;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal lei(String lei) {
		this.lei = lei;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal sectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal subSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignLegal countryCode(String countryCode) {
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
	 * LEI (LEGAL ENTITY IDENTIFIER)
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (LEGAL ENTITY IDENTIFIER) ")
	@Pattern(regexp = "^.{0,20}$")
	@Valid
	public String getLei() {
		return lei;
	}
	
	/**
	 * Sektör Kodu
	 * 
	 * @return sectorCode
	 **/
	@JsonProperty("sectorCode")
	@Schema(description = "Sektör Kodu")
	@Pattern(regexp = "^[0-9]{1,2}$")
	@Valid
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
	@Pattern(regexp = "^[1-9]{1}[0-9]{0,3}$")
	@Valid
	public String getSubSectorCode() {
		return subSectorCode;
	}

	/**
	 * Yatırımcının uyruğu (Ülke Kodu)
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Pattern(regexp = "^[A-Z]{2}$")
	@Valid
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

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public void setSubSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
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
		UpdateInvestorServiceRequestForeignLegal updateInvestorServiceRequestForeignLegal = (UpdateInvestorServiceRequestForeignLegal) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestForeignLegal.taxpayerType)
						&& Objects.equals(this.taxIdentityNo, updateInvestorServiceRequestForeignLegal.taxIdentityNo)
						&& Objects.equals(this.title, updateInvestorServiceRequestForeignLegal.title)
						&& Objects.equals(this.taxDepartment, updateInvestorServiceRequestForeignLegal.taxDepartment)
						&& Objects.equals(this.lei, updateInvestorServiceRequestForeignLegal.lei)
						&& Objects.equals(this.sectorCode, updateInvestorServiceRequestForeignLegal.sectorCode)
						&& Objects.equals(this.subSectorCode, updateInvestorServiceRequestForeignLegal.subSectorCode)
						&& Objects.equals(this.countryCode, updateInvestorServiceRequestForeignLegal.countryCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, taxIdentityNo, title, taxDepartment, lei, sectorCode, subSectorCode,
						countryCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestForeignLegal {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
		sb.append("    lei: ").append(toIndentedString(lei)).append("\n");
		sb.append("    sectorCode: ").append(toIndentedString(sectorCode)).append("\n");
		sb.append("    subSectorCode: ").append(toIndentedString(subSectorCode)).append("\n");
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
