package tr.com.mkk.mks.rest.api.v1.rp.elus.model;


import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;

import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * TradingErrorOrderResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-21T13:59:33.433287607Z[GMT]")
public class TradeFaultyOrdersResponse   {
  @JsonProperty("responseHeader")
  private ResponseHeader responseHeader = null;

  @JsonProperty("response")
  private ResponseType response = null;

  @JsonProperty("isLastPage")
  private Boolean isLastPage = null;

  @JsonProperty("pageKey")
  private String pageKey = null;

  @JsonProperty("tradingErrorOrderInfos")
  private List<TradeFaultyOrdersInfo> tradingErrorOrderInfos = new ArrayList<TradeFaultyOrdersInfo>();

  public TradeFaultyOrdersResponse responseHeader(ResponseHeader responseHeader) {
    this.responseHeader = responseHeader;
    return this;
  }

  /**
   * Get responseHeader
   * @return responseHeader
   **/
  @JsonProperty("responseHeader")
  @Schema(description = "")
  @NotNull
  @Valid
  public ResponseHeader getResponseHeader() {
    return responseHeader;
  }

  public void setResponseHeader(ResponseHeader responseHeader) {
    this.responseHeader = responseHeader;
  }

  public TradeFaultyOrdersResponse response(ResponseType response) {
    this.response = response;
    return this;
  }

  /**
   * Get response
   * @return response
   **/
  @JsonProperty("response")
  @Schema(description = "")
  @NotNull
  @Valid
  public ResponseType getResponse() {
    return response;
  }

  public void setResponse(ResponseType response) {
    this.response = response;
  }

  public TradeFaultyOrdersResponse isLastPage(Boolean isLastPage) {
    this.isLastPage = isLastPage;
    return this;
  }

  /**
   * Indicates whether this is the last page of results.
   * @return isLastPage
   **/
  @JsonProperty("isLastPage")
  @Schema(description = "Indicates whether this is the last page of results.")
  public Boolean isIsLastPage() {
    return isLastPage;
  }

  public void setIsLastPage(Boolean isLastPage) {
    this.isLastPage = isLastPage;
  }

  public TradeFaultyOrdersResponse pageKey(String pageKey) {
    this.pageKey = pageKey;
    return this;
  }

  /**
   * Pagination key for the next request.
   * @return pageKey
   **/
  @JsonProperty("pageKey")
  @Schema(description = "Pagination key for the next request.")
  public String getPageKey() {
    return pageKey;
  }

  public void setPageKey(String pageKey) {
    this.pageKey = pageKey;
  }

  public TradeFaultyOrdersResponse tradingErrorOrderInfos(List<TradeFaultyOrdersInfo> tradingErrorOrderInfos) {
    this.tradingErrorOrderInfos = tradingErrorOrderInfos;
    return this;
  }

  public TradeFaultyOrdersResponse addTradingErrorOrderInfosItem(TradeFaultyOrdersInfo tradingErrorOrderInfosItem) {
    if (this.tradingErrorOrderInfos == null) {
      this.tradingErrorOrderInfos = new ArrayList<TradeFaultyOrdersInfo>();
    }
    this.tradingErrorOrderInfos.add(tradingErrorOrderInfosItem);
    return this;
  }

  /**
   * Get tradingErrorOrderInfos
   * @return tradingErrorOrderInfos
   **/
  @JsonProperty("tradingErrorOrderInfos")
  @Schema(description = "")
  public List<TradeFaultyOrdersInfo> getTradingErrorOrderInfos() {
    return tradingErrorOrderInfos;
  }

  public void setTradingErrorOrderInfos(List<TradeFaultyOrdersInfo> tradingErrorOrderInfos) {
    this.tradingErrorOrderInfos = tradingErrorOrderInfos;
  }


  @Override
  public boolean equals(java.lang.Object o) {
	  if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
    TradeFaultyOrdersResponse tradeFaultyOrdersResponse = (TradeFaultyOrdersResponse) o;
    return Objects.equals(this.responseHeader, tradeFaultyOrdersResponse.responseHeader) &&
        Objects.equals(this.response, tradeFaultyOrdersResponse.response) &&
        Objects.equals(this.isLastPage, tradeFaultyOrdersResponse.isLastPage) &&
        Objects.equals(this.pageKey, tradeFaultyOrdersResponse.pageKey) &&
        Objects.equals(this.tradingErrorOrderInfos, tradeFaultyOrdersResponse.tradingErrorOrderInfos);
  }

  @Override
  public int hashCode() {
    return Objects.hash(responseHeader, response, isLastPage, pageKey, tradingErrorOrderInfos);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TradeFaultyOrdersResponse {\n");
    
    sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
    sb.append("    response: ").append(toIndentedString(response)).append("\n");
    sb.append("    isLastPage: ").append(toIndentedString(isLastPage)).append("\n");
    sb.append("    pageKey: ").append(toIndentedString(pageKey)).append("\n");
    sb.append("    tradingErrorOrderInfos: ").append(toIndentedString(tradingErrorOrderInfos)).append("\n");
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
