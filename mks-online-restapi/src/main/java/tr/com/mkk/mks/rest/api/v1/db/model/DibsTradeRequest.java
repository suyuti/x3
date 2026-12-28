package tr.com.mkk.mks.rest.api.v1.db.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class DibsTradeRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("memberCode")
	private String memberCode = null;
	
	@JsonProperty("tradeAccNo")
	private String tradeAccNo = null;
	
	@JsonProperty("investorAccNo")
	private String investorAccNo = null;
		
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("tradeType")
	private String tradeType = null;
	
	@JsonProperty("processType")
	private String processType = null;
	
	@JsonProperty("amount")
	private String amount = null;
	
	@JsonProperty("explanation")
	private String explanation = null;

	/**
	 *	Get requestHeader
	 * 
	 * @return requestHeader
	 */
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

	/**
	 * Get memberCode
	 * @return
	 */
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	@NotNull
	@Valid
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	
	/**
	 * Get tradeAccNo
	 * @return
	 */
	@JsonProperty("tradeAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 1, max = 15)
	@NotNull
	@Valid
	public String getTradeAccNo() {
		return tradeAccNo;
	}

	public void setTradeAccNo(String tradeAccNo) {
		this.tradeAccNo = tradeAccNo;
	}

	/**
	 * Get investorAccNo
	 * @return
	 */
	@JsonProperty("investorAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	@NotNull
	@Valid
	public String getInvestorAccNo() {
		return investorAccNo;
	}

	public void setInvestorAccNo(String investorAccNo) {
		this.investorAccNo = investorAccNo;
	}

	
	/**
	 * Get isin
	 * @return
	 */
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp = "[A-Z0-9]{12}")
	@NotNull
	@Valid
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * Get tradeType
	 * @return
	 */
	@JsonProperty("tradeType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^[BS]{1}$")
	public String getTradeType() {
		return tradeType;
	}

	public void setTradeType(String tradeType) {
		this.tradeType = tradeType;
	}

	/**
	 * Get processType
	 * @return
	 */
	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^[BPI]{1}$")
	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	/**
	 * Get amount
	 * @return
	 */
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "^[0-9]{1,18}$")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}


	/**
	 * Get explanation
	 * @return
	 */
	@JsonProperty("explanation")
	@Schema(description = "")
	@Pattern(regexp="^.{1,100}$")
	public String getExplanation() {
		return explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}
	
	 @Override
	  public boolean equals(java.lang.Object o) {
			if (Objects.equals(this, o)) {
				return true;
			}
			if (o == null || !Objects.equals(getClass(), o.getClass())) {
				return false;
			}
			DibsTradeRequest dibsTradeRequest = (DibsTradeRequest) o;
	    return Objects.equals(this.requestHeader, dibsTradeRequest.requestHeader) &&
	        Objects.equals(this.memberCode, dibsTradeRequest.memberCode) &&
	        Objects.equals(this.tradeAccNo, dibsTradeRequest.tradeAccNo) &&
	        Objects.equals(this.investorAccNo, dibsTradeRequest.investorAccNo) &&
	        Objects.equals(this.isin, dibsTradeRequest.isin) &&
	        Objects.equals(this.tradeType, dibsTradeRequest.tradeType) &&
	        Objects.equals(this.processType, dibsTradeRequest.processType) &&
	        Objects.equals(this.amount, dibsTradeRequest.amount) &&
	        Objects.equals(this.explanation, dibsTradeRequest.explanation);
	  }

	  @Override
	  public int hashCode() {
	    return Objects.hash(requestHeader, memberCode, tradeAccNo, investorAccNo, isin, tradeType, processType, amount, explanation);
	  }


	  @Override
	  public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("class DibsTradeRequest {\n");
	    
	    sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
	    sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
	    sb.append("    tradeAccNo: ").append(toIndentedString(tradeAccNo)).append("\n");
	    sb.append("    investorAccNo: ").append(toIndentedString(investorAccNo)).append("\n");
	    sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
	    sb.append("    tradeType: ").append(toIndentedString(tradeType)).append("\n");
	    sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
	    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
	    sb.append("    explanation: ").append(toIndentedString(explanation)).append("\n");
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

