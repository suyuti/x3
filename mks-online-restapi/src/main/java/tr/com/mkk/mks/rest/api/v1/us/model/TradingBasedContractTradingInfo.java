package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * TradingBasedContractTradingInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-16T14:56:54.358289772Z[GMT]")
public class TradingBasedContractTradingInfo   {
  @JsonProperty("transactionDate")
  private String transactionDate = null;

  @JsonProperty("settlementDate")
  private String settlementDate = null;

  @JsonProperty("contractNo")
  private String contractNo = null;

  @JsonProperty("processTime")
  private String processTime = null;

  @JsonProperty("sellerMbrId")
  private String sellerMbrId = null;

  @JsonProperty("sellerAccNo")
  private String sellerAccNo = null;

  @JsonProperty("buyerMbrId")
  private String buyerMbrId = null;

  @JsonProperty("buyerAccNo")
  private String buyerAccNo = null;

  @JsonProperty("errorCodeDesc")
  private String errorCodeDesc = null;

  @JsonProperty("isin")
  private String isin = null;

  @JsonProperty("addDefCode")
  private String addDefCode = null;

  @JsonProperty("amount")
  private String amount = null;

  @JsonProperty("opStat")
  private String opStat = null;

  @JsonProperty("contractType")
  private String contractType = null;

  /**
   * Transaction date.
   * @return transactionDate
   **/
  @JsonProperty("transactionDate")
  @Schema(description = "Transaction date.")
  public String getTransactionDate() {
    return transactionDate;
  }

  public void setTransactionDate(String transactionDate) {
    this.transactionDate = transactionDate;
  }


  /**
   * Settlement date.
   * @return settlementDate
   **/
  @JsonProperty("settlementDate")
  @Schema(description = "Settlement date.")
  public String getSettlementDate() {
    return settlementDate;
  }

  public void setSettlementDate(String settlementDate) {
    this.settlementDate = settlementDate;
  }

  /**
   * Contract number.
   * @return contractNo
   **/
  @JsonProperty("contractNo")
  @Schema(description = "Contract number.")
  public String getContractNo() {
    return contractNo;
  }

  public void setContractNo(String contractNo) {
    this.contractNo = contractNo;
  }

  /**
   * Processing time.
   * @return processTime
   **/
  @JsonProperty("processTime")
  @Schema(description = "Processing time.")
  public String getProcessTime() {
    return processTime;
  }

  public void setProcessTime(String processTime) {
    this.processTime = processTime;
  }


  /**
   * Seller member ID.
   * @return sellerMbrId
   **/
  @JsonProperty("sellerMbrId")
  @Schema(description = "Seller member ID.")
  public String getSellerMbrId() {
    return sellerMbrId;
  }

  public void setSellerMbrId(String sellerMbrId) {
    this.sellerMbrId = sellerMbrId;
  }

  /**
   * Seller account number.
   * @return sellerAccNo
   **/
  @JsonProperty("sellerAccNo")
  @Schema(description = "Seller account number.")
  public String getSellerAccNo() {
    return sellerAccNo;
  }

  public void setSellerAccNo(String sellerAccNo) {
    this.sellerAccNo = sellerAccNo;
  }

  /**
   * Buyer member ID.
   * @return buyerMbrId
   **/
  @JsonProperty("buyerMbrId")
  @Schema(description = "Buyer member ID.")
  public String getBuyerMbrId() {
    return buyerMbrId;
  }

  public void setBuyerMbrId(String buyerMbrId) {
    this.buyerMbrId = buyerMbrId;
  }


  /**
   * Buyer account number.
   * @return buyerAccNo
   **/
  @JsonProperty("buyerAccNo")
  @Schema(description = "Buyer account number.")
  public String getBuyerAccNo() {
    return buyerAccNo;
  }

  public void setBuyerAccNo(String buyerAccNo) {
    this.buyerAccNo = buyerAccNo;
  }

  /**
   * Error description if any.
   * @return errorCodeDesc
   **/
  @JsonProperty("errorCodeDesc")
  @Schema(description = "Error description if any.")
  public String getErrorCodeDesc() {
    return errorCodeDesc;
  }

  public void setErrorCodeDesc(String errorCodeDesc) {
    this.errorCodeDesc = errorCodeDesc;
  }


  /**
   * Security code.
   * @return isin
   **/
  @JsonProperty("isin")
  @Schema(description = "Security code.")
  public String getIsin() {
    return isin;
  }

  public void setIsin(String isin) {
    this.isin = isin;
  }

  /**
   * Additional definition code.
   * @return addDefCode
   **/
  @JsonProperty("addDefCode")
  @Schema(description = "Additional definition code.")
  public String getAddDefCode() {
    return addDefCode;
  }

  public void setAddDefCode(String addDefCode) {
    this.addDefCode = addDefCode;
  }

  /**
   * Contract amount.
   * @return amount
   **/
  @JsonProperty("amount")
  @Schema(description = "Contract amount.")
  public String getAmount() {
    return amount;
  }

  public void setAmount(String amount) {
    this.amount = amount;
  }

  /**
   * Contract status.
   * @return opStat
   **/
  @JsonProperty("opStat")
  @Schema(description = "Contract status.")
  public String getOpStat() {
    return opStat;
  }

  public void setOpStat(String opStat) {
    this.opStat = opStat;
  }


  /**
   * Contract type (O: Organized, B: Bilateral, T: Default).
   * @return contractType
   **/
  @JsonProperty("contractType")
  @Schema(description = "Contract type (O: Organized, B: Bilateral, T: Default).")
  public String getContractType() {
    return contractType;
  }

  public void setContractType(String contractType) {
    this.contractType = contractType;
  }


  @Override
  public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    TradingBasedContractTradingInfo tradingInfo = (TradingBasedContractTradingInfo) o;
    return Objects.equals(this.transactionDate, tradingInfo.transactionDate) &&
        Objects.equals(this.settlementDate, tradingInfo.settlementDate) &&
        Objects.equals(this.contractNo, tradingInfo.contractNo) &&
        Objects.equals(this.processTime, tradingInfo.processTime) &&
        Objects.equals(this.sellerMbrId, tradingInfo.sellerMbrId) &&
        Objects.equals(this.sellerAccNo, tradingInfo.sellerAccNo) &&
        Objects.equals(this.buyerMbrId, tradingInfo.buyerMbrId) &&
        Objects.equals(this.buyerAccNo, tradingInfo.buyerAccNo) &&
        Objects.equals(this.errorCodeDesc, tradingInfo.errorCodeDesc) &&
        Objects.equals(this.isin, tradingInfo.isin) &&
        Objects.equals(this.addDefCode, tradingInfo.addDefCode) &&
        Objects.equals(this.amount, tradingInfo.amount) &&
        Objects.equals(this.opStat, tradingInfo.opStat) &&
        Objects.equals(this.contractType, tradingInfo.contractType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(transactionDate, settlementDate, contractNo, processTime, sellerMbrId, sellerAccNo, buyerMbrId, buyerAccNo, errorCodeDesc, isin, addDefCode, amount, opStat, contractType);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TradingBasedContractTradingInfo {\n");
    
    sb.append("    transactionDate: ").append(toIndentedString(transactionDate)).append("\n");
    sb.append("    settlementDate: ").append(toIndentedString(settlementDate)).append("\n");
    sb.append("    contractNo: ").append(toIndentedString(contractNo)).append("\n");
    sb.append("    processTime: ").append(toIndentedString(processTime)).append("\n");
    sb.append("    sellerMbrId: ").append(toIndentedString(sellerMbrId)).append("\n");
    sb.append("    sellerAccNo: ").append(toIndentedString(sellerAccNo)).append("\n");
    sb.append("    buyerMbrId: ").append(toIndentedString(buyerMbrId)).append("\n");
    sb.append("    buyerAccNo: ").append(toIndentedString(buyerAccNo)).append("\n");
    sb.append("    errorCodeDesc: ").append(toIndentedString(errorCodeDesc)).append("\n");
    sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
    sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    opStat: ").append(toIndentedString(opStat)).append("\n");
    sb.append("    contractType: ").append(toIndentedString(contractType)).append("\n");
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

