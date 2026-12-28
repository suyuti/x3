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
public class PtpMarketCreditDistributionService {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("creditDistributionInfo")
	private PtpMarketCreditDistributionInfo creditDistributionInfo = null;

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
	
	public PtpMarketCreditDistributionService requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get creditDistributionInfo
	 * 
	 * @return creditDistributionInfo
	 **/
	@JsonProperty("creditDistributionInfo")
	@Schema(description = "Credit Distribution Info")
	@Valid
	public PtpMarketCreditDistributionService creditDistributionInfo(PtpMarketCreditDistributionInfo creditDistributionInfo) {
		this.creditDistributionInfo = creditDistributionInfo;
		return this;
	}


	public PtpMarketCreditDistributionInfo getCreditDistributionInfo() {
		return creditDistributionInfo;
	}

	public void setCreditDistributionInfo(PtpMarketCreditDistributionInfo creditDistributionInfo) {
		this.creditDistributionInfo = creditDistributionInfo;
	}
	


	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		
		PtpMarketCreditDistributionService tradeService = (PtpMarketCreditDistributionService) o;
		return Objects.equals(this.requestHeader, tradeService.requestHeader) && Objects.equals(this.creditDistributionInfo, tradeService.creditDistributionInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, creditDistributionInfo);
	}

	@Override
	public String toString() {
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("class OrgMarketDebtPaymentService {\n");
		logBuilder.append("    requestHeader: ").append(ApiUtil.toIndentedString(requestHeader)).append("\n");
		logBuilder.append("    creditDistributionInfo: ").append(ApiUtil.toIndentedString(creditDistributionInfo)).append("\n");
		logBuilder.append("}");
		return logBuilder.toString();
	}
}