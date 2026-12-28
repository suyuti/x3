/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestMatchDomesticLegal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchDomesticLegal {
	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("lei")
	private String lei = null;

	public MatchIdentitiesServiceRequestMatchDomesticLegal title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Get title
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Ünvanı veya işletme adı")
	@Pattern(regexp = "^.{1,100}$",  message = "Yatırımcının Ünvanı veya İşletme Adı 1 ile 100 karakter arasında olmalıdır." )
	@NotNull
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public MatchIdentitiesServiceRequestMatchDomesticLegal taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Vergi Kimlik Numarası")
	@Pattern( regexp = "^[0-9]{10}$",  message = "Vergi Kimlik Numarası 10 haneli rakamlardan oluşmalıdır." )
	@NotNull
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public MatchIdentitiesServiceRequestMatchDomesticLegal taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Get taxDepartment
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının Vergi Dairesi")
	@Pattern( regexp = "^.{1,50}$",  message = "Vergi Dairesi 1 ile 50 karakter arasında olmalıdır." )
	@NotNull
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public MatchIdentitiesServiceRequestMatchDomesticLegal lei(String lei) {
		this.lei = lei;
		return this;
	}

	/**
	 * Get lei
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (Legal Entity Identifier)")
	@Pattern( regexp = "^.{0,20}$", message = "LEI en fazla 20 karakter uzunluğunda olmalıdır." )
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
		MatchIdentitiesServiceRequestMatchDomesticLegal matchIdentitiesServiceRequestMatchDomesticLegal = (MatchIdentitiesServiceRequestMatchDomesticLegal) o;
		return Objects.equals(this.title, matchIdentitiesServiceRequestMatchDomesticLegal.title)
						&& Objects.equals(this.taxIdentityNo,
										matchIdentitiesServiceRequestMatchDomesticLegal.taxIdentityNo)
						&& Objects.equals(this.taxDepartment,
										matchIdentitiesServiceRequestMatchDomesticLegal.taxDepartment)
						&& Objects.equals(this.lei, matchIdentitiesServiceRequestMatchDomesticLegal.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, taxIdentityNo, taxDepartment, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchDomesticLegal {\n");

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
