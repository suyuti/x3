package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

import java.util.ArrayList;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;


public class TobTransactionListResponse   {

  private ResponseHeader responseHeader = null;
  private ResponseType response = null;
  private List<TobTransactionListItem> transactionList = new ArrayList<>();
  private String mernis;
  private String secType;
  private String taxNo;
  private String nameSurnameTitle;

  public String getMernis() {
	return mernis;
}

public void setMernis(String mernis) {
	this.mernis = mernis;
}

public String getSecType() {
	return secType;
}

public void setSecType(String secType) {
	this.secType = secType;
}

public String getTaxNo() {
	return taxNo;
}

public void setTaxNo(String taxNo) {
	this.taxNo = taxNo;
}

public String getNameSurnameTitle() {
	return nameSurnameTitle;
}

public void setNameSurnameTitle(String nameSurnameTitle) {
	this.nameSurnameTitle = nameSurnameTitle;
}

public TobTransactionListResponse responseHeader(ResponseHeader responseHeader) {
    this.responseHeader = responseHeader;
    return this;
  }

  /**
   * Get responseHeader
   * @return responseHeader
   **/
  @JsonProperty("responseHeader")
  @Schema(required = true, description = "")
  @NotNull
  @Valid
  public ResponseHeader getResponseHeader() {
    return responseHeader;
  }

  public void setResponseHeader(ResponseHeader responseHeader) {
    this.responseHeader = responseHeader;
  }

  public TobTransactionListResponse response(ResponseType response) {
    this.response = response;
    return this;
  }

  /**
   * Get response
   * @return response
   **/
  @JsonProperty("response")
  @Schema(requiredMode = RequiredMode.REQUIRED, description = "")
  @NotNull
  @Valid
  public ResponseType getResponse() {
    return response;
  }

  public void setResponse(ResponseType response) {
    this.response = response;
  }


  public TobTransactionListResponse addTransactionListItem(TobTransactionListItem transactionListItem) {
    this.transactionList.add(transactionListItem);
    return this;
  }


  public List<TobTransactionListItem> getTransactionList() {
	return transactionList;
}

public void setTransactionList(List<TobTransactionListItem> transactionList) {
	this.transactionList = transactionList;
}

@Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TobTransactionListResponse tobTransactionListResponse = (TobTransactionListResponse) o;
    return Objects.equals(this.responseHeader, tobTransactionListResponse.responseHeader) &&
        Objects.equals(this.response, tobTransactionListResponse.response) &&
        Objects.equals(this.transactionList, tobTransactionListResponse.transactionList);
  }

  @Override
  public int hashCode() {
    return Objects.hash(responseHeader, response, transactionList);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TobTransactionListResponse {\n");
    
    sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
    sb.append("    response: ").append(toIndentedString(response)).append("\n");
    sb.append("    transactionList: ").append(toIndentedString(transactionList)).append("\n");
    sb.append("    mernis: ").append(toIndentedString(mernis)).append("\n");
    sb.append("    secType: ").append(toIndentedString(secType)).append("\n");
    sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
    sb.append("    nameSurnameTitle: ").append(toIndentedString(nameSurnameTitle)).append("\n");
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
