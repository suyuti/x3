package tr.com.mkk.mks.rest.api.v1.rp.elus.model;

import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * TradeFaultyOrdersRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-21T13:59:33.433287607Z[GMT]")
public class TradeFaultyOrdersRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("pageKey")
	private String pageKey = null;

	@JsonProperty("tranStartDate")
	private String tranStartDate = null;

	@JsonProperty("tranEndDate")
	private String tranEndDate = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("dcFlag")
	private String dcFlag = null;

	public TradeFaultyOrdersRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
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

	public TradeFaultyOrdersRequest pageKey(String pageKey) {
		this.pageKey = pageKey;
		return this;
	}

	/**
	 * Pagination key. Empty for the first page. For subsequent pages, use the &#x60;pageKey&#x60; from the previous
	 * response.
	 * 
	 * @return pageKey
	 **/
	@JsonProperty("pageKey")
	@Schema(description = "Pagination key. Empty for the first page. For subsequent pages, use the `pageKey` from the previous response.")
	@Size(max = 256)
	public String getPageKey() {
		return pageKey;
	}

	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}

	public TradeFaultyOrdersRequest tranStartDate(String tranStartDate) {
		this.tranStartDate = tranStartDate;
		return this;
	}

	/**
	 * Start date of the transaction in YYYYMMDD format.
	 * 
	 * @return tranStartDate
	 **/
	@JsonProperty("tranStartDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Start date of the transaction in YYYYMMDD format.")
	@NotNull
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getTranStartDate() {
		return tranStartDate;
	}

	public void setTranStartDate(String tranStartDate) {
		this.tranStartDate = tranStartDate;
	}

	public TradeFaultyOrdersRequest tranEndDate(String tranEndDate) {
		this.tranEndDate = tranEndDate;
		return this;
	}

	/**
	 * End date of the transaction in YYYYMMDD format.
	 * 
	 * @return tranEndDate
	 **/
	@JsonProperty("tranEndDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "End date of the transaction in YYYYMMDD format.")
	@NotNull
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getTranEndDate() {
		return tranEndDate;
	}

	public void setTranEndDate(String tranEndDate) {
		this.tranEndDate = tranEndDate;
	}

	public TradeFaultyOrdersRequest isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * ISIN code of the security.
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "ISIN code of the security.")
	@Pattern(regexp = "^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * Debit or credit flag (D: Debit/Sale, C: Credit/Purchase).
	 * 
	 * @return dcFlag
	 **/
	@JsonProperty("dcFlag")
	@Schema(description = "Debit or credit flag (D: Debit/Sale, C: Credit/Purchase).")
	public String getDcFlag() {
		return dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		TradeFaultyOrdersRequest tradeFaultyOrdersRequest = (TradeFaultyOrdersRequest) o;
		return Objects.equals(this.requestHeader, tradeFaultyOrdersRequest.requestHeader)
						&& Objects.equals(this.pageKey, tradeFaultyOrdersRequest.pageKey)
						&& Objects.equals(this.tranStartDate, tradeFaultyOrdersRequest.tranStartDate)
						&& Objects.equals(this.tranEndDate, tradeFaultyOrdersRequest.tranEndDate)
						&& Objects.equals(this.isin, tradeFaultyOrdersRequest.isin)
						&& Objects.equals(this.dcFlag, tradeFaultyOrdersRequest.dcFlag);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, pageKey, tranStartDate, tranEndDate, isin, dcFlag);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TradeFaultyOrdersRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    pageKey: ").append(toIndentedString(pageKey)).append("\n");
		sb.append("    tranStartDate: ").append(toIndentedString(tranStartDate)).append("\n");
		sb.append("    tranEndDate: ").append(toIndentedString(tranEndDate)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    dcFlag: ").append(toIndentedString(dcFlag)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}