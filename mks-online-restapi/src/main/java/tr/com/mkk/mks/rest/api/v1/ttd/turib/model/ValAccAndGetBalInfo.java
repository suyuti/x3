package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * ValAccAndGetBalInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-14T17:41:15.131865004Z[GMT]")
public class ValAccAndGetBalInfo   {
  @JsonProperty("memberCode")
  private String memberCode = null;

  @JsonProperty("isin")
  private String isin = null;

  @JsonProperty("accountNo")
  private String accountNo = null;

  @JsonProperty("addDefCode")
  private String addDefCode = null;

  @JsonProperty("market")
  private String market = null;

  public ValAccAndGetBalInfo memberCode(String memberCode) {
    this.memberCode = memberCode;
    return this;
  }

  /**
   * Get memberCode
   * @return memberCode
   **/
  @JsonProperty("memberCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
 @Pattern(regexp="^[A-Z0-9]{3,8}$")  public String getMemberCode() {
    return memberCode;
  }

  public void setMemberCode(String memberCode) {
    this.memberCode = memberCode;
  }

  public ValAccAndGetBalInfo isin(String isin) {
    this.isin = isin;
    return this;
  }

  /**
   * Get isin
   * @return isin
   **/
  @JsonProperty("isin")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
 @Pattern(regexp="^[A-Z0-9]{12}$")  public String getIsin() {
    return isin;
  }

  public void setIsin(String isin) {
    this.isin = isin;
  }

  public ValAccAndGetBalInfo accountNo(String accountNo) {
    this.accountNo = accountNo;
    return this;
  }

  /**
   * Get accountNo
   * @return accountNo
   **/
  @JsonProperty("accountNo")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
 @Pattern(regexp="^[A-Z0-9]{1,15}$")  public String getAccountNo() {
    return accountNo;
  }

  public void setAccountNo(String accountNo) {
    this.accountNo = accountNo;
  }

  public ValAccAndGetBalInfo addDefCode(String addDefCode) {
    this.addDefCode = addDefCode;
    return this;
  }

  /**
   * Get addDefCode
   * @return addDefCode
   **/
  @JsonProperty("addDefCode")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
 @Pattern(regexp="^[a-zA-Z0-9]{1,9}$")  public String getAddDefCode() {
    return addDefCode;
  }

  public void setAddDefCode(String addDefCode) {
    this.addDefCode = addDefCode;
  }

  public ValAccAndGetBalInfo market(String market) {
    this.market = market;
    return this;
  }

  /**
   * Get market
   * @return market
   **/
  @JsonProperty("market")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
 @Pattern(regexp="^(S|T)$")  public String getMarket() {
    return market;
  }

  public void setMarket(String market) {
    this.market = market;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ValAccAndGetBalInfo valAccAndGetBalInfo = (ValAccAndGetBalInfo) o;
    return Objects.equals(this.memberCode, valAccAndGetBalInfo.memberCode) &&
        Objects.equals(this.isin, valAccAndGetBalInfo.isin) &&
        Objects.equals(this.accountNo, valAccAndGetBalInfo.accountNo) &&
        Objects.equals(this.addDefCode, valAccAndGetBalInfo.addDefCode) &&
        Objects.equals(this.market, valAccAndGetBalInfo.market);
  }

  @Override
  public int hashCode() {
    return Objects.hash(memberCode, isin, accountNo, addDefCode, market);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ValAccAndGetBalInfo {\n");
    
    sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
    sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
    sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
    sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
    sb.append("    market: ").append(toIndentedString(market)).append("\n");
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
