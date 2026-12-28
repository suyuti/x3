
package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;


public class TobTransactionListRequest   {
  @JsonProperty("requestHeader")
  private RequestHeader requestHeader = null;

  @JsonProperty("transactionListInfo")
  private TransactionListInfo transactionListInfo = null;

  public TobTransactionListRequest requestHeader(RequestHeader requestHeader) {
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

  public TobTransactionListRequest transactionListInfo(TransactionListInfo transactionListInfo) {
    this.transactionListInfo = transactionListInfo;
    return this;
  }


  @JsonProperty("transactionListInfo")
  @NotNull
  @Valid
  public TransactionListInfo getTransactionListInfo() {
	return transactionListInfo;
}

public void setTransactionListInfo(TransactionListInfo transactionListInfo) {
	this.transactionListInfo = transactionListInfo;
}

@Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TobTransactionListRequest tobTransactionListRequest = (TobTransactionListRequest) o;
    return Objects.equals(this.requestHeader, tobTransactionListRequest.requestHeader) &&
        Objects.equals(this.transactionListInfo, tobTransactionListRequest.transactionListInfo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(requestHeader, transactionListInfo);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TobTransactionListRequest {\n");
    
    sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
    sb.append("    transactionListInfo: ").append(toIndentedString(transactionListInfo)).append("\n");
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
