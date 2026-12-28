package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-09T09:40:48.082657240Z[GMT]")
public class OrgMarketNetAccTradeService {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("tradeInfo")
	private OrgMarketNetAccTradeInfo tradeInfo = null;

	public OrgMarketNetAccTradeService requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public OrgMarketNetAccTradeService orgMarketNetAccTradeInfo(OrgMarketNetAccTradeInfo tradeInfo) {
		this.tradeInfo = tradeInfo;
		return this;
	}

	/**
	 * Get tradeInfo
	 * 
	 * @return tradeInfo
	 **/
	@JsonProperty("tradeInfo")
	@Schema(description = "Organized Market Netted Account Based Receivable/Debit Order Transmission Info")
	@Valid
	public OrgMarketNetAccTradeInfo getTradeInfo() {
		return tradeInfo;
	}

	public void setTradeInfo(OrgMarketNetAccTradeInfo tradeInfo) {
		this.tradeInfo = tradeInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		
		OrgMarketNetAccTradeService tradeService = (OrgMarketNetAccTradeService) o;
		return Objects.equals(this.requestHeader, tradeService.requestHeader) && Objects.equals(this.tradeInfo, tradeService.tradeInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, tradeInfo);
	}

	@Override
	public String toString() {
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("class OrgMarketDebtPaymentService {\n");
		logBuilder.append("    requestHeader: ").append(ApiUtil.toIndentedString(requestHeader)).append("\n");
		logBuilder.append("    tradeInfo: ").append(ApiUtil.toIndentedString(tradeInfo)).append("\n");
		logBuilder.append("}");
		return logBuilder.toString();
	}
}