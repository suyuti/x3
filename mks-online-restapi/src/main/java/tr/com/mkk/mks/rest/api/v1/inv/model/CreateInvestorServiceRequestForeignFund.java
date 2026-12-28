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
 * CreateInvestorServiceRequestForeignFund
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestForeignFund   {
  @JsonProperty("title")
  private String title = null;

  @JsonProperty("taxIdentityNo")
  private String taxIdentityNo = null;

  @JsonProperty("taxDepartment")
  private String taxDepartment = null;

  @JsonProperty("lei")
  private String lei = null;

  @JsonProperty("countryCode")
  private String countryCode = null;

  public CreateInvestorServiceRequestForeignFund title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Yatırımcının Ünvanı veya işletme adı
   * @return title
   **/
  @JsonProperty("title")
  @Schema(requiredMode = RequiredMode.REQUIRED,  description = "Yatırımcının Ünvanı veya işletme adı")
  @Size(min = 1, max = 100, message = "Ünvan veya işletme adı 1 ile 100 karakter arasında olmalıdır.")
  @NotNull(message = "may not be null") 
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public CreateInvestorServiceRequestForeignFund taxIdentityNo(String taxIdentityNo) {
    this.taxIdentityNo = taxIdentityNo;
    return this;
  }

  /**
   * Yatırımcının Vergi Kimlik Numarası
   * @return taxIdentityNo
   **/
  @JsonProperty("taxIdentityNo")
  @Schema(description = "Yatırımcının Vergi Kimlik Numarası")
  @Pattern(regexp = "^[0-9]{10}$", message = "must match  ^[0-9]{10}$ ")
  public String getTaxIdentityNo() {
    return taxIdentityNo;
  }

  public void setTaxIdentityNo(String taxIdentityNo) {
    this.taxIdentityNo = taxIdentityNo;
  }

  public CreateInvestorServiceRequestForeignFund taxDepartment(String taxDepartment) {
    this.taxDepartment = taxDepartment;
    return this;
  }

  /**
   * Yatırımcının Vergi Dairesi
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

  public CreateInvestorServiceRequestForeignFund lei(String lei) {
    this.lei = lei;
    return this;
  }

  /**
   * LEI (LEGAL ENTITY IDENTIFIER)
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

  public CreateInvestorServiceRequestForeignFund countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Yatırımcının uyruğu (Ülke Kodu)
   * @return countryCode
   **/
  @JsonProperty("countryCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "Yatırımcının uyruğu (Ülke Kodu)")
  @Pattern(regexp = "^[A-Z]{2}$", message = "must match ^[A-Z]{2}$")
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
    CreateInvestorServiceRequestForeignFund createInvestorServiceRequestForeignFund = (CreateInvestorServiceRequestForeignFund) o;
    return Objects.equals(this.title, createInvestorServiceRequestForeignFund.title) &&
        Objects.equals(this.taxIdentityNo, createInvestorServiceRequestForeignFund.taxIdentityNo) &&
        Objects.equals(this.taxDepartment, createInvestorServiceRequestForeignFund.taxDepartment) &&
        Objects.equals(this.lei, createInvestorServiceRequestForeignFund.lei) &&
        Objects.equals(this.countryCode, createInvestorServiceRequestForeignFund.countryCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, taxIdentityNo, taxDepartment, lei, countryCode);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateInvestorServiceRequestForeignFund {\n");
    
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
    sb.append("    taxDepartment: ").append(toIndentedString(taxDepartment)).append("\n");
    sb.append("    lei: ").append(toIndentedString(lei)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
