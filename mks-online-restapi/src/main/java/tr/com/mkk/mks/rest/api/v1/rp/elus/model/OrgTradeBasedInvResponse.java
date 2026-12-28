package tr.com.mkk.mks.rest.api.v1.rp.elus.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class OrgTradeBasedInvResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	private List<OrgMarketTradingInfo> orgMarketTradingInfo = new ArrayList<>();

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

	/**
	 * Get response
	 * 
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

	@JsonProperty("orgMarketTradingInfo")
	@Schema(description = "")
	public List<OrgMarketTradingInfo> getOrgMarketTradingInfo() {
		return orgMarketTradingInfo;
	}

	public void setOrgMarketTradingInfo(List<OrgMarketTradingInfo> orgMarketTradingInfo) {
		this.orgMarketTradingInfo = orgMarketTradingInfo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(orgMarketTradingInfo, response, responseHeader);
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OrgTradeBasedInvResponse other = (OrgTradeBasedInvResponse) o;
		return Objects.equals(orgMarketTradingInfo, other.orgMarketTradingInfo)
						&& Objects.equals(response, other.response)
						&& Objects.equals(responseHeader, other.responseHeader);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("OrgTradeBasedInvResponse [responseHeader=");
		builder.append(toIndentedString(responseHeader)).append("\n");
		builder.append(", response=");
		builder.append(toIndentedString(response)).append("\n");
		builder.append(", orgMarketTradingInfo=");
		builder.append(toIndentedString(orgMarketTradingInfo)).append("\n");
		builder.append("]");
		return builder.toString();
	}
	
	  private String toIndentedString(java.lang.Object o) {
		    if (o == null) {
		      return "null";
		    }
		    return o.toString().replace("\n", "\n    ");
		  }
}
