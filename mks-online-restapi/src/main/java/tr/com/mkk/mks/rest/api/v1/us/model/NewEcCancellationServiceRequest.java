package tr.com.mkk.mks.rest.api.v1.us.model;


import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * NewEcCancellationServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T10:41:25.832548980Z[GMT]")
public class NewEcCancellationServiceRequest   {
  @JsonProperty("requestHeader")
  private RequestHeader requestHeader = null;

  @JsonProperty("depositMernisTaxNo")
  private String depositMernisTaxNo = null;

  @JsonProperty("instCode")
  private String instCode = null;

  @JsonProperty("invsAccNo")
  private String invsAccNo = null;

  @JsonProperty("lwMemberCode")
  private String lwMemberCode = null;

  @JsonProperty("lwBranchCode")
  private String lwBranchCode = null;

  @JsonProperty("isin")
  private String isin = null;

  @JsonProperty("custodyType")
  private String custodyType = null;

  @JsonProperty("amount")
  private String amount = null;

  @JsonProperty("secAddDefCode")
  private String secAddDefCode = null;

  public NewEcCancellationServiceRequest requestHeader(RequestHeader requestHeader) {
    this.requestHeader = requestHeader;
    return this;
  }

  /**
   * Get requestHeader
   * @return requestHeader
   **/
  @JsonProperty("requestHeader")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
  @Valid
  public RequestHeader getRequestHeader() {
    return requestHeader;
  }

  public void setRequestHeader(RequestHeader requestHeader) {
    this.requestHeader = requestHeader;
  }

  public NewEcCancellationServiceRequest depositMernisTaxNo(String depositMernisTaxNo) {
    this.depositMernisTaxNo = depositMernisTaxNo;
    return this;
  }

  /**
   * Müşteri Vergi/TC Kimlik Numarası
   * @return depositMernisTaxNo
   **/
  @JsonProperty("depositMernisTaxNo")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "Müşteri Vergi/TC Kimlik Numarası")
  @Pattern(regexp = "^[0-9]{10,11}$")
  @NotNull
  public String getDepositMernisTaxNo() {
    return depositMernisTaxNo;
  }

  public void setDepositMernisTaxNo(String depositMernisTaxNo) {
    this.depositMernisTaxNo = depositMernisTaxNo;
  }

  public NewEcCancellationServiceRequest instCode(String instCode) {
    this.instCode = instCode;
    return this;
  }

  /**
   * AK Kodu
   * @return instCode
   **/
  @JsonProperty("instCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "AK Kodu")
  @Pattern(regexp = "^[A-Z0-9]{3,8}$")
  @NotNull
  public String getInstCode() {
    return instCode;
  }

  public void setInstCode(String instCode) {
    this.instCode = instCode;
  }

  public NewEcCancellationServiceRequest invsAccNo(String invsAccNo) {
    this.invsAccNo = invsAccNo;
    return this;
  }

  /**
   * AK Hesap No
   * @return invsAccNo
   **/
  @JsonProperty("invsAccNo")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "AK Hesap No")
  @Pattern(regexp = "^[A-Z0-9]{1,15}$")
  @NotNull
  public String getInvsAccNo() {
    return invsAccNo;
  }

  public void setInvsAccNo(String invsAccNo) {
    this.invsAccNo = invsAccNo;
  }

  public NewEcCancellationServiceRequest lwMemberCode(String lwMemberCode) {
    this.lwMemberCode = lwMemberCode;
    return this;
  }

  /**
   * LD Üye Kodu
   * @return lwMemberCode
   **/
  @JsonProperty("lwMemberCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "LD Üye Kodu")
  @Pattern(regexp = "^[A-Z0-9]{3,8}$")
  @NotNull
  public String getLwMemberCode() {
    return lwMemberCode;
  }

  public void setLwMemberCode(String lwMemberCode) {
    this.lwMemberCode = lwMemberCode;
  }

  public NewEcCancellationServiceRequest lwBranchCode(String lwBranchCode) {
    this.lwBranchCode = lwBranchCode;
    return this;
  }

  /**
   * LD Şube Kodu
   * @return lwBranchCode
   **/
  @JsonProperty("lwBranchCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "LD Şube Kodu")
  @Pattern(regexp = "^[A-Z0-9]{1,15}$")
  @NotNull
  public String getLwBranchCode() {
    return lwBranchCode;
  }

  public void setLwBranchCode(String lwBranchCode) {
    this.lwBranchCode = lwBranchCode;
  }

  public NewEcCancellationServiceRequest isin(String isin) {
    this.isin = isin;
    return this;
  }

  /**
   * ISIN
   * @return isin
   **/
  @JsonProperty("isin")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "ISIN")
  @Pattern(regexp = "^[A-Z0-9]{12}$")
  @NotNull
  public String getIsin() {
    return isin;
  }

  public void setIsin(String isin) {
    this.isin = isin;
  }

  public NewEcCancellationServiceRequest custodyType(String custodyType) {
    this.custodyType = custodyType;
    return this;
  }

  /**
   * Depolama Türü
   * @return custodyType
   **/
  @JsonProperty("custodyType")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "Depolama Türü")
  @Pattern(regexp = "^[AKZ]$")
  @NotNull
  public String getCustodyType() {
    return custodyType;
  }

  public void setCustodyType(String custodyType) {
    this.custodyType = custodyType;
  }

  public NewEcCancellationServiceRequest amount(String amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Adet
   * @return amount
   **/
  @JsonProperty("amount")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "Adet")
  @Pattern( regexp = "^[0-9]{1,17}(\\.[0-9]{1,3})?$" )
  @NotNull
  public String getAmount() {
    return amount;
  }

  public void setAmount(String amount) {
    this.amount = amount;
  }

  public NewEcCancellationServiceRequest secAddDefCode(String secAddDefCode) {
    this.secAddDefCode = secAddDefCode;
    return this;
  }

  /**
   * Ek Tanım
   * @return secAddDefCode
   **/
  @JsonProperty("secAddDefCode")
  @Schema(description = "Ek Tanım")
  @Pattern(regexp = "^[A-Za-z0-9]{1,9}$")
  public String getSecAddDefCode() {
    return secAddDefCode;
  }

  public void setSecAddDefCode(String secAddDefCode) {
    this.secAddDefCode = secAddDefCode;
  }


  @Override
  public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    NewEcCancellationServiceRequest newEcCancellationServiceRequest = (NewEcCancellationServiceRequest) o;
    return Objects.equals(this.requestHeader, newEcCancellationServiceRequest.requestHeader) &&
        Objects.equals(this.depositMernisTaxNo, newEcCancellationServiceRequest.depositMernisTaxNo) &&
        Objects.equals(this.instCode, newEcCancellationServiceRequest.instCode) &&
        Objects.equals(this.invsAccNo, newEcCancellationServiceRequest.invsAccNo) &&
        Objects.equals(this.lwMemberCode, newEcCancellationServiceRequest.lwMemberCode) &&
        Objects.equals(this.lwBranchCode, newEcCancellationServiceRequest.lwBranchCode) &&
        Objects.equals(this.isin, newEcCancellationServiceRequest.isin) &&
        Objects.equals(this.custodyType, newEcCancellationServiceRequest.custodyType) &&
        Objects.equals(this.amount, newEcCancellationServiceRequest.amount) &&
        Objects.equals(this.secAddDefCode, newEcCancellationServiceRequest.secAddDefCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(requestHeader, depositMernisTaxNo, instCode, invsAccNo, lwMemberCode, lwBranchCode, isin, custodyType, amount, secAddDefCode);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NewEcCancellationServiceRequest {\n");
    
    sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
    sb.append("    depositMernisTaxNo: ").append(toIndentedString(depositMernisTaxNo)).append("\n");
    sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
    sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
    sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
    sb.append("    lwBranchCode: ").append(toIndentedString(lwBranchCode)).append("\n");
    sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
    sb.append("    custodyType: ").append(toIndentedString(custodyType)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    secAddDefCode: ").append(toIndentedString(secAddDefCode)).append("\n");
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
