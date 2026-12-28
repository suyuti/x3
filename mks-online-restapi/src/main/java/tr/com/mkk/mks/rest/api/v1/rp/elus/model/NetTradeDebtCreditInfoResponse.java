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

public class NetTradeDebtCreditInfoResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;
    
	@JsonProperty("netTradeDebtCreditInfo")
	private List<NetTradeDebtCreditInfoItem> netTradeDebtCreditInfo = new ArrayList<>();
	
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

	@JsonProperty("netTradeDebtCreditInfo")
	@Schema(description = "")
	public List<NetTradeDebtCreditInfoItem> getNetTradeDebtCreditInfo() {
		return netTradeDebtCreditInfo;
	}

	public void setNetTradeDebtCreditInfo(List<NetTradeDebtCreditInfoItem> netTradeDebtCreditInfo) {
		this.netTradeDebtCreditInfo = netTradeDebtCreditInfo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(netTradeDebtCreditInfo, response, responseHeader);
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NetTradeDebtCreditInfoResponse other = (NetTradeDebtCreditInfoResponse) o;
		return Objects.equals(netTradeDebtCreditInfo, other.netTradeDebtCreditInfo)
						&& Objects.equals(response, other.response)
						&& Objects.equals(responseHeader, other.responseHeader);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("NetTradeDebtCreditInfoResponse [responseHeader=");
		builder.append(toIndentedString(responseHeader)).append("\n");
		builder.append(", response=");
		builder.append(toIndentedString(response)).append("\n");
		builder.append(", netTradeDebtCreditInfo=");
		builder.append(toIndentedString(netTradeDebtCreditInfo)).append("\n");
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
