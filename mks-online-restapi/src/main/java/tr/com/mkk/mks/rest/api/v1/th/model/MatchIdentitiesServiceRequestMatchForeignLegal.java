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
 * MatchIdentitiesServiceRequestMatchForeignLegal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchForeignLegal {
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

	public MatchIdentitiesServiceRequestMatchForeignLegal title(String title) {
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
	@Pattern( regexp = "^.{1,100}$",  message = "Yatırımcının Ünvanı veya İşletme Adı 1 ile 100 karakter arasında olmalıdır." )
	@NotNull
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal sectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
		return this;
	}

	/**
	 * Get sectorCode
	 * 
	 * @return sectorCode
	 **/
	@JsonProperty("sectorCode")
	@Schema(description = "Sektör Kodu")
	@Pattern( regexp = "^[0-9]{1,2}$",  message = "Sektör Kodu 1 veya 2 haneli rakamlardan oluşmalıdır." )
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal subSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
		return this;
	}

	/**
	 * Get subSectorCode
	 * 
	 * @return subSectorCode
	 **/
	@JsonProperty("subSectorCode")
	@Schema(description = "Alt Sektör Kodu")
	@Pattern( regexp = "^[1-9]{1}[0-9]{0,3}$",  message = "Alt Sektör Kodu 1 ile başlayıp toplamda 1-4 haneli bir rakam olmalıdır." )
	public String getSubSectorCode() {
		return subSectorCode;
	}

	public void setSubSectorCode(String subSectorCode) {
		this.subSectorCode = subSectorCode;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal taxIdentityNo(String taxIdentityNo) {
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
	@Pattern(  regexp = "^[0-9]{10}$",  message = "Vergi Kimlik Numarası 10 haneli rakamlardan oluşmalıdır." )
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal taxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
		return this;
	}

	/**
	 * Get taxDepartment
	 * 
	 * @return taxDepartment
	 **/
	@JsonProperty("taxDepartment")
	@Schema(description = "Yatırımcının Vergi Dairesi. Not: Vergi numarası dolu ise Zorunlu ")
	@Pattern( regexp = "^.{1,50}$", message = "Vergi Dairesi 1 ile 50 karakter arasında olmalıdır." )
	public String getTaxDepartment() {
		return taxDepartment;
	}

	public void setTaxDepartment(String taxDepartment) {
		this.taxDepartment = taxDepartment;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal lei(String lei) {
		this.lei = lei;
		return this;
	}

	/**
	 * Get lei
	 * 
	 * @return lei
	 **/
	@JsonProperty("lei")
	@Schema(description = "LEI (Legal Entity Identıfıer)")
	@Pattern( regexp = "^.{0,20}$",  message = "LEI en fazla 20 karakter uzunluğunda olmalıdır." )
	public String getLei() {
		return lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	public MatchIdentitiesServiceRequestMatchForeignLegal countryCode(String countryCode) {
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
	@Pattern(  regexp = "^[A-Z]{2}$",  message = "Uyruğu alanı 2 büyük harften oluşmalı ve geçerli bir ISO ülke kodu olmalıdır." )
	@NotNull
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
		MatchIdentitiesServiceRequestMatchForeignLegal matchIdentitiesServiceRequestMatchForeignLegal = (MatchIdentitiesServiceRequestMatchForeignLegal) o;
		return Objects.equals(this.title, matchIdentitiesServiceRequestMatchForeignLegal.title)
						&& Objects.equals(this.sectorCode, matchIdentitiesServiceRequestMatchForeignLegal.sectorCode)
						&& Objects.equals(this.subSectorCode,
										matchIdentitiesServiceRequestMatchForeignLegal.subSectorCode)
						&& Objects.equals(this.taxIdentityNo,
										matchIdentitiesServiceRequestMatchForeignLegal.taxIdentityNo)
						&& Objects.equals(this.taxDepartment,
										matchIdentitiesServiceRequestMatchForeignLegal.taxDepartment)
						&& Objects.equals(this.lei, matchIdentitiesServiceRequestMatchForeignLegal.lei)
						&& Objects.equals(this.countryCode, matchIdentitiesServiceRequestMatchForeignLegal.countryCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, sectorCode, subSectorCode, taxIdentityNo, taxDepartment, lei, countryCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchForeignLegal {\n");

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
