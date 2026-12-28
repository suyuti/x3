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
public class OrgMarketCreditDistributionService {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("creditDistributionInfo")
	private OrgMarketCreditDistributionInfo creditDistributionInfo = null;

	public OrgMarketCreditDistributionService requestHeader(RequestHeader requestHeader) {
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

	public OrgMarketCreditDistributionService orgMarketCreditDistributionInfo(OrgMarketCreditDistributionInfo creditDistributionInfo) {
		this.creditDistributionInfo = creditDistributionInfo;
		return this;
	}

	/**
	 * Get getCreditDistributionInfo
	 * 
	 * @return creditDistributionInfo
	 **/
	@JsonProperty("creditDistributionInfo")
	@Schema(description = "Organized Market Credit Distribution Info")
	@Valid
	public OrgMarketCreditDistributionInfo getCreditDistributionInfo() {
		return creditDistributionInfo;
	}

	public void setCreditDistributionInfo(OrgMarketCreditDistributionInfo creditDistributionInfo) {
		this.creditDistributionInfo = creditDistributionInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		
		OrgMarketCreditDistributionService creditDistributionService = (OrgMarketCreditDistributionService) o;
		
		return Objects.equals(this.requestHeader, creditDistributionService.requestHeader) 
				&& Objects.equals(this.creditDistributionInfo, creditDistributionService.creditDistributionInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, creditDistributionInfo);
	}

	@Override
	public String toString() {
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("class OrgMarketCreditDistributionService {\n");
		logBuilder.append("    requestHeader: ").append(ApiUtil.toIndentedString(requestHeader)).append("\n");
		logBuilder.append("    creditDistributionInfo: ").append(ApiUtil.toIndentedString(creditDistributionInfo)).append("\n");
		logBuilder.append("}");
		
		return logBuilder.toString();
	}

}
