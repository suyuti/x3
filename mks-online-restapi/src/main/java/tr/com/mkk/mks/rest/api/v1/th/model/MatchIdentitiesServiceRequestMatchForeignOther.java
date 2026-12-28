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
 * MatchIdentitiesServiceRequestMatchForeignOther
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchForeignOther {
	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;

	@JsonProperty("taxDepartment")
	private String taxDepartment = null;

	@JsonProperty("countryCode")
	private String countryCode = null;

	@JsonProperty("lei")
	private String lei = null;

	public MatchIdentitiesServiceRequestMatchForeignOther title(String title) {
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
	@Pattern(  regexp = "^.{1,100}$",  message = "Yatırımcının Ünvanı veya İşletme Adı 1 ile 100 karakter arasında olmalıdır." )
	@NotNull
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public MatchIdentitiesServiceRequestMatchForeignOther taxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
		return this;
	}

	/**
	 * Get taxIdentityNo
	 * 
	 * @return taxIdentityNo
	 **/
	@JsonProperty("taxIdentityNo")
	@Schema(description = "Yatırımcının Vergi Kimlik Numarası.")
	@Pattern( regexp = "^[0-9]{10}$",  message = "Vergi Kimlik Numarası 10 haneli rakamlardan oluşmalıdır." )
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public MatchIdentitiesServiceRequestMatchForeignOther taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Get taxDepartment
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi.")
	@Pattern( regexp = "^.{1,50}$",  message = "Vergi Dairesi 1 ile 50 karakter arasında olmalıdır." )
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public MatchIdentitiesServiceRequestMatchForeignOther countryCode(String countryCode) {
		this.countryCode = countryCode;
		return this;
	}

	/**
	 * Get countryCode
	 * 
	 * @return countryCode
	 **/
	@JsonProperty("countryCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının uyruğu (Ülke Kodu)")
	@Pattern(  regexp = "^[A-Z]{2}$", message = "Uyruğu alanı 2 büyük harften oluşmalı ve geçerli bir ISO ülke kodu olmalıdır." )
	@NotNull
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignOther lei(String lei) {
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
	@Pattern( regexp = "^.{0,20}$",  message = "LEI en fazla 20 karakter uzunluğunda olmalıdır." )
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
		MatchIdentitiesServiceRequestMatchForeignOther matchIdentitiesServiceRequestMatchForeignOther = (MatchIdentitiesServiceRequestMatchForeignOther) o;
		return Objects.equals(this.title, matchIdentitiesServiceRequestMatchForeignOther.title)
						&& Objects.equals(this.taxIdentityNo,
										matchIdentitiesServiceRequestMatchForeignOther.taxIdentityNo)
						&& Objects.equals(this.taxDepartment,
										matchIdentitiesServiceRequestMatchForeignOther.taxDepartment)
						&& Objects.equals(this.countryCode, matchIdentitiesServiceRequestMatchForeignOther.countryCode)
						&& Objects.equals(this.lei, matchIdentitiesServiceRequestMatchForeignOther.lei);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, taxIdentityNo, taxDepartment, countryCode, lei);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchForeignOther {\n");

		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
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
