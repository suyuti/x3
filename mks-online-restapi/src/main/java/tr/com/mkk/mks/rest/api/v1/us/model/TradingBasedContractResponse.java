package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

import java.util.ArrayList;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * TradingBasedContractResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-16T14:56:54.358289772Z[GMT]")
public class TradingBasedContractResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("tradingInfos")
	private List<TradingBasedContractTradingInfo> tradingInfos = new ArrayList<TradingBasedContractTradingInfo>();

	public TradingBasedContractResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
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

	public TradingBasedContractResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * Get responseInfo
	 * 
	 * @return responseInfo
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

	public TradingBasedContractResponse tradingInfos(List<TradingBasedContractTradingInfo> tradingInfos) {
		this.tradingInfos = tradingInfos;
		return this;
	}

	public TradingBasedContractResponse addTradingInfosItem(TradingBasedContractTradingInfo tradingInfosItem) {
		if (this.tradingInfos == null) {
			this.tradingInfos = new ArrayList<TradingBasedContractTradingInfo>();
		}
		this.tradingInfos.add(tradingInfosItem);
		return this;
	}

	/**
	 * Get tradingInfos
	 * 
	 * @return tradingInfos
	 **/
	@JsonProperty("tradingInfos")
	@Schema(description = "")
	public List<TradingBasedContractTradingInfo> getTradingInfos() {
		return tradingInfos;
	}

	public void setTradingInfos(List<TradingBasedContractTradingInfo> tradingInfos) {
		this.tradingInfos = tradingInfos;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		 if (Objects.equals(this, o)) {
			return true;
		}
		 if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TradingBasedContractResponse tradingBasedContractResponse = (TradingBasedContractResponse) o;
		return Objects.equals(this.responseHeader, tradingBasedContractResponse.responseHeader)
						&& Objects.equals(this.response, tradingBasedContractResponse.response)
						&& Objects.equals(this.tradingInfos, tradingBasedContractResponse.tradingInfos);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, tradingInfos);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TradingBasedContractResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    responseInfo: ").append(toIndentedString(response)).append("\n");
		sb.append("    tradingInfos: ").append(toIndentedString(tradingInfos)).append("\n");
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
