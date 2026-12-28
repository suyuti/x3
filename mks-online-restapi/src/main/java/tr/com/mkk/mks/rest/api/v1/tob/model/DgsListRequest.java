
package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * DgsListRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-11T12:23:23.816011700Z[GMT]")
public class DgsListRequest   {
  @JsonProperty("requestHeader")
  private RequestHeader requestHeader = null;

  @JsonProperty("dgsListInfo")
  private DgsListRequestDgsListInfo dgsListInfo = null;

  public DgsListRequest requestHeader(RequestHeader requestHeader) {
    this.requestHeader = requestHeader;
    return this;
  }

  /**
   * Get requestHeader
   * @return requestHeader
   **/
  @JsonProperty("requestHeader")
  @Schema(required = true, description = "")
  @NotNull
  @Valid
  public RequestHeader getRequestHeader() {
    return requestHeader;
  }

  public void setRequestHeader(RequestHeader requestHeader) {
    this.requestHeader = requestHeader;
  }

  public DgsListRequest dgsListInfo(DgsListRequestDgsListInfo dgsListInfo) {
    this.dgsListInfo = dgsListInfo;
    return this;
  }

  /**
   * Get dgsListInfo
   * @return dgsListInfo
   **/
  @JsonProperty("dgsListInfo")
  @Schema(required = true, description = "")
  @NotNull
  @Valid
  public DgsListRequestDgsListInfo getDgsListInfo() {
    return dgsListInfo;
  }

  public void setDgsListInfo(DgsListRequestDgsListInfo dgsListInfo) {
    this.dgsListInfo = dgsListInfo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DgsListRequest dgsListRequest = (DgsListRequest) o;
    return Objects.equals(this.requestHeader, dgsListRequest.requestHeader) &&
        Objects.equals(this.dgsListInfo, dgsListRequest.dgsListInfo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(requestHeader, dgsListInfo);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DgsListRequest {\n");
    
    sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
    sb.append("    dgsListInfo: ").append(toIndentedString(dgsListInfo)).append("\n");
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
