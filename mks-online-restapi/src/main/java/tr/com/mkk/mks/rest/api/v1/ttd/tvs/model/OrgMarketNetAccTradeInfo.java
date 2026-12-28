package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.GsonBuilder;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-09T09:40:48.082657240Z[GMT]")
public class OrgMarketNetAccTradeInfo {
	
	@JsonProperty("orderId")
	private Long orderId = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("amount")
	private BigDecimal amount = null;

	@JsonProperty("totalCount")
	private Long totalCount = null;

	@JsonProperty("dcFlag")
	private String dcFlag = null;

	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Order ID", example = "1")
	@NotNull
	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	
	public OrgMarketNetAccTradeInfo orderId(Long orderId) {
		this.orderId = orderId;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Member Code", example = "TCZ")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*", message = "memberCode validation failed !!")
	@Size(min = 3, max = 8)
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}
	
	public OrgMarketNetAccTradeInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Investor Account No", example = "300784")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*", message = "accountNo validation failed !!")
	@Size(min = 1, max = 15)
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	
	public OrgMarketNetAccTradeInfo accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}
	
	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Isin Code", example = "TRXTRKLD1234")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public OrgMarketNetAccTradeInfo isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	
	/**
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Additional Definition Code", example = "A")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*", message = "addDefCode validation failed !!")
	@Size(min = 1, max = 9)
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}
	
	public OrgMarketNetAccTradeInfo addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}
	
	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Amount")
	@NotNull
	@Valid
	@DecimalMin("1")
	@Digits(integer = 20, fraction = 0, message = "ELÜS için küsurat işlem yapılamaz.")
	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	public OrgMarketNetAccTradeInfo amount(BigDecimal amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * Get totalCount
	 * 
	 * @return totalCount
	 **/
	@JsonProperty("totalCount")
	@Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Total Order Count", example = "100")	
	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	
	public OrgMarketNetAccTradeInfo totalCount(Long totalCount) {
		this.totalCount = totalCount;
		return this;
	}

	/**
	 * Get dcFlag
	 * 
	 * @return dcFlag
	 **/
	@JsonProperty("dcFlag")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Debit/Credit Flag", example = "D")
	@NotNull
	@Pattern(regexp = "[D|C]", message = "dcFlag validation failed !!")
	public String getDcFlag() {
		return dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) 
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		OrgMarketNetAccTradeInfo secInfo = (OrgMarketNetAccTradeInfo) o;
		return  Objects.equals(this.orderId		, secInfo.orderId) 		&&
		        Objects.equals(this.memberCode	, secInfo.memberCode) 	&&
		        Objects.equals(this.accountNo	, secInfo.accountNo) 	&&
		        Objects.equals(this.isin		, secInfo.isin) 		&&
		        Objects.equals(this.addDefCode	, secInfo.addDefCode) 	&&
		        Objects.equals(this.amount		, secInfo.amount) 		&&
		        Objects.equals(this.totalCount	, secInfo.totalCount) 	&&
		        Objects.equals(this.dcFlag		, secInfo.dcFlag);
	}

	@Override
	public int hashCode() {
		return Objects.hash(orderId, memberCode, accountNo, isin, addDefCode, amount, totalCount, dcFlag);
	}

	@Override
	public String toString() {
		return String.format("class %s:%n%s", this.getClass().getSimpleName(), new GsonBuilder().setPrettyPrinting().create().toJson(this));
	}
	
}