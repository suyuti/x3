
package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;


public class SgkBalanceQueryRequest   {
  @JsonProperty("requestHeader")
  private RequestHeader requestHeader = null;

  @JsonProperty("balanceQueryInfo")
  private SgkBalanceQueryInfo balanceQueryInfo = null;

  public SgkBalanceQueryRequest requestHeader(RequestHeader requestHeader) {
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

public SgkBalanceQueryInfo getBalanceQueryInfo() {
	return balanceQueryInfo;
}

public void setBalanceQueryInfo(SgkBalanceQueryInfo balanceQueryInfo) {
	this.balanceQueryInfo = balanceQueryInfo;
}

@Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SgkBalanceQueryRequest sgkBalanceQueryRequest = (SgkBalanceQueryRequest) o;
    return Objects.equals(this.requestHeader, sgkBalanceQueryRequest.requestHeader) &&
        Objects.equals(this.balanceQueryInfo, sgkBalanceQueryRequest.balanceQueryInfo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(requestHeader, balanceQueryInfo);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SgkBalanceQueryRequest {\n");
    
    sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
    sb.append("    balanceQueryInfo: ").append(toIndentedString(balanceQueryInfo)).append("\n");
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
