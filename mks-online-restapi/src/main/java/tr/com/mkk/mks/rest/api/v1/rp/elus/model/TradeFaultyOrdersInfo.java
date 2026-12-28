package tr.com.mkk.mks.rest.api.v1.rp.elus.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.constraints.*;

/**
 * TradeFaultyOrdersInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-21T13:59:33.433287607Z[GMT]")
public class TradeFaultyOrdersInfo   {
  @JsonProperty("memberCode")
  private String memberCode = null;

  @JsonProperty("isin")
  private String isin = null;

  @JsonProperty("addDefCode")
  private String addDefCode = null;

  @JsonProperty("accountNo")
  private String accountNo = null;

  @JsonProperty("amount")
  private String amount = null;

  @JsonProperty("transactionType")
  private String transactionType = null;

  @JsonProperty("exchDate")
  private String exchDate = null;

  @JsonProperty("errorCode")
  private String errorCode = null;

  @JsonProperty("errorCodeDesc")
  private String errorCodeDesc = null;

  public TradeFaultyOrdersInfo memberCode(String memberCode) {
    this.memberCode = memberCode;
    return this;
  }

  /**
   * Member code of the broker.
   * @return memberCode
   **/
  @JsonProperty("memberCode")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Member code of the broker.")
 @Pattern(regexp="^[A-Z0-9]{3,8}$")  
  public String getMemberCode() {
    return memberCode;
  }

  public void setMemberCode(String memberCode) {
    this.memberCode = memberCode;
  }

  public TradeFaultyOrdersInfo isin(String isin) {
    this.isin = isin;
    return this;
  }

  /**
   * ISIN code of the security.
   * @return isin
   **/
  @JsonProperty("isin")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "ISIN code of the security.")
 @Pattern(regexp="^[A-Z0-9]{12}$") 
  public String getIsin() {
    return isin;
  }

  public void setIsin(String isin) {
    this.isin = isin;
  }

  public TradeFaultyOrdersInfo addDefCode(String addDefCode) {
    this.addDefCode = addDefCode;
    return this;
  }

  /**
   * Additional definition code.
   * @return addDefCode
   **/
  @JsonProperty("addDefCode")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Additional definition code.")
 @Pattern(regexp="^[A-Z0-9]$")  public String getAddDefCode() {
    return addDefCode;
  }

  public void setAddDefCode(String addDefCode) {
    this.addDefCode = addDefCode;
  }

  public TradeFaultyOrdersInfo accountNo(String accountNo) {
    this.accountNo = accountNo;
    return this;
  }

  /**
   * Account number (optional).
   * @return accountNo
   **/
  @JsonProperty("accountNo")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED,description = "Account number (optional).")
 @Size(max=15)  
  public String getAccountNo() {
    return accountNo;
  }

  public void setAccountNo(String accountNo) {
    this.accountNo = accountNo;
  }

  public TradeFaultyOrdersInfo amount(String amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Amount of the transaction.
   * @return amount
   **/
  @JsonProperty("amount")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Amount of the transaction.")
  public String getAmount() {
    return amount;
  }

  public void setAmount(String amount) {
    this.amount = amount;
  }

  public TradeFaultyOrdersInfo transactionType(String transactionType) {
    this.transactionType = transactionType;
    return this;
  }

  /**
   * Transaction type (B: Buy, S: Sell).
   * @return transactionType
   **/
  @JsonProperty("transactionType")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Transaction type (B: Buy, S: Sell).")
  public String getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(String transactionType) {
    this.transactionType = transactionType;
  }

  public TradeFaultyOrdersInfo exchDate(String exchDate) {
    this.exchDate = exchDate;
    return this;
  }

  /**
   * Exchange date.
   * @return exchDate
   **/
  @JsonProperty("exchDate")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Exchange date.")
  public String getExchDate() {
    return exchDate;
  }

  public void setExchDate(String exchDate) {
    this.exchDate = exchDate;
  }

  public TradeFaultyOrdersInfo errorCode(String errorCode) {
    this.errorCode = errorCode;
    return this;
  }

  /**
   * Error code.
   * @return errorCode
   **/
  @JsonProperty("errorCode")
  @Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Error code.")
  public String getErrorCode() {
    return errorCode;
  }

  public void setErrorCode(String errorCode) {
    this.errorCode = errorCode;
  }

  public TradeFaultyOrdersInfo errorCodeDesc(String errorCodeDesc) {
    this.errorCodeDesc = errorCodeDesc;
    return this;
  }

  /**
   * Description of the error (optional).
   * @return errorCodeDesc
   **/
  @JsonProperty("errorCodeDesc")
  @Schema(description = "Description of the error (optional).")
  public String getErrorCodeDesc() {
    return errorCodeDesc;
  }

  public void setErrorCodeDesc(String errorCodeDesc) {
    this.errorCodeDesc = errorCodeDesc;
  }


  @Override
  public boolean equals(java.lang.Object o) {
	  if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    TradeFaultyOrdersInfo tradeFaultyOrdersInfo = (TradeFaultyOrdersInfo) o;
    return Objects.equals(this.memberCode, tradeFaultyOrdersInfo.memberCode) &&
        Objects.equals(this.isin, tradeFaultyOrdersInfo.isin) &&
        Objects.equals(this.addDefCode, tradeFaultyOrdersInfo.addDefCode) &&
        Objects.equals(this.accountNo, tradeFaultyOrdersInfo.accountNo) &&
        Objects.equals(this.amount, tradeFaultyOrdersInfo.amount) &&
        Objects.equals(this.transactionType, tradeFaultyOrdersInfo.transactionType) &&
        Objects.equals(this.exchDate, tradeFaultyOrdersInfo.exchDate) &&
        Objects.equals(this.errorCode, tradeFaultyOrdersInfo.errorCode) &&
        Objects.equals(this.errorCodeDesc, tradeFaultyOrdersInfo.errorCodeDesc);
  }

  @Override
  public int hashCode() {
    return Objects.hash(memberCode, isin, addDefCode, accountNo, amount, transactionType, exchDate, errorCode, errorCodeDesc);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TradeFaultyOrdersInfo {\n");
    
    sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
    sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
    sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
    sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    transactionType: ").append(toIndentedString(transactionType)).append("\n");
    sb.append("    exchDate: ").append(toIndentedString(exchDate)).append("\n");
    sb.append("    errorCode: ").append(toIndentedString(errorCode)).append("\n");
    sb.append("    errorCodeDesc: ").append(toIndentedString(errorCodeDesc)).append("\n");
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
