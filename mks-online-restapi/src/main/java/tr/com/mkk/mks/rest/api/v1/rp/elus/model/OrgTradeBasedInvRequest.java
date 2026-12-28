package tr.com.mkk.mks.rest.api.v1.rp.elus.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class OrgTradeBasedInvRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("exchDate")
	private String exchDate = null;
	
	@JsonProperty("accountNo")
	private String accountNo = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("netDcFlag")
	private String netDcFlag = null;
	
	@JsonProperty("showItemsHaveBalance")
	private Boolean showItemsHaveBalance = false;

	
	@JsonProperty("requestHeader")
	@Schema(description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	@JsonProperty("exchDate")
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	@NotNull
	public String getExchDate() {
		return exchDate;
	}

	public void setExchDate(String exchDate) {
		this.exchDate = exchDate;
	}

	@JsonProperty("accountNo")
	@Schema( description = "Hesap Numarası")
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	@Size(min = 1, max = 15)
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	
	@JsonProperty("isin")
	@Schema(description = "")
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	@JsonProperty("netDcFlag")
	@Schema(description = "Debit or credit flag (D: Debit/Sale, C: Credit/Purchase).")
	public String getNetDcFlag() {
		return netDcFlag;
	}

	public void setNetDcFlag(String netDcFlag) {
		this.netDcFlag = netDcFlag;
	}

	@JsonProperty("showItemsHaveBalance")
	public Boolean getShowItemsHaveBalance() {
		return showItemsHaveBalance;
	}
	
	public void setShowItemsHaveBalance(Boolean showItemsHaveBalance) {
		this.showItemsHaveBalance = showItemsHaveBalance;
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNo, exchDate, showItemsHaveBalance, isin, netDcFlag, requestHeader);
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OrgTradeBasedInvRequest other = (OrgTradeBasedInvRequest)o;
		return Objects.equals(accountNo, other.accountNo) && Objects.equals(exchDate, other.exchDate)
						&& Objects.equals(showItemsHaveBalance, other.showItemsHaveBalance) && Objects.equals(isin, other.isin)
						&& Objects.equals(netDcFlag, other.netDcFlag)
						&& Objects.equals(requestHeader, other.requestHeader);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("OrgTradeBasedInvRequest [requestHeader=");
		builder.append(requestHeader);
		builder.append(", exchDate=");
		builder.append(exchDate);
		builder.append(", accountNo=");
		builder.append(accountNo);
		builder.append(", isin=");
		builder.append(isin);
		builder.append(", netDcFlag=");
		builder.append(netDcFlag);
		builder.append(", showItemsHaveBalance=");
		builder.append(showItemsHaveBalance);
		builder.append("]");
		return builder.toString();
	}

}
