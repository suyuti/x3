package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class CreateContractInfo {

	@JsonProperty("contractNo")
	private String contractNo = null;

	@JsonProperty("settlementDate")
	private String settlementDate = null;

	@JsonProperty("transactionDate")
	private String transactionDate = null;

	@JsonProperty("sellerMemberId")
	private String sellerMemberId = null;

	@JsonProperty("sellerAccNo")
	private String sellerAccNo = null;

	@JsonProperty("buyerMemberId")
	private String buyerMemberId = null;

	@JsonProperty("buyerAccNo")
	private String buyerAccNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("contractType")
	private String contractType = null;

	@JsonProperty("contractNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[a-zA-Z0-9]{1,20}")
	@Valid
	public String getContractNo() {
		return contractNo;
	}

	@JsonProperty("settlementDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getSettlementDate() {
		return settlementDate;
	}

	@JsonProperty("transactionDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getTransactionDate() {
		return transactionDate;
	}

	@JsonProperty("sellerMemberId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getSellerMemberId() {
		return sellerMemberId;
	}

	@JsonProperty("sellerAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getSellerAccNo() {
		return sellerAccNo;
	}

	@JsonProperty("buyerMemberId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getBuyerMemberId() {
		return buyerMemberId;
	}

	@JsonProperty("buyerAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getBuyerAccNo() {
		return buyerAccNo;
	}

	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	@JsonProperty("addDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[a-zA-Z0-9]{1,9}")
	public String getAddDefCode() {
		return addDefCode;
	}

	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[0-9]{1,17}([.][0-9]{1,3})?")
	public String getAmount() {
		return amount;
	}

	@JsonProperty("contractType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp = "[O|B]")
	public String getContractType() {
		return contractType;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public void setSellerMemberId(String sellerMemberId) {
		this.sellerMemberId = sellerMemberId;
	}

	public void setSellerAccNo(String sellerAccNo) {
		this.sellerAccNo = sellerAccNo;
	}

	public void setBuyerMemberId(String buyerMemberId) {
		this.buyerMemberId = buyerMemberId;
	}

	public void setBuyerAccNo(String buyerAccNo) {
		this.buyerAccNo = buyerAccNo;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		CreateContractInfo createContractInfo = (CreateContractInfo) o;
		return Objects.equals(this.contractNo, createContractInfo.contractNo)
				&& Objects.equals(this.settlementDate, createContractInfo.settlementDate)
				&& Objects.equals(this.transactionDate, createContractInfo.transactionDate)
				&& Objects.equals(this.sellerMemberId, createContractInfo.sellerMemberId)
				&& Objects.equals(this.sellerAccNo, createContractInfo.sellerAccNo)
				&& Objects.equals(this.buyerMemberId, createContractInfo.buyerMemberId)
				&& Objects.equals(this.buyerAccNo, createContractInfo.buyerAccNo)
				&& Objects.equals(this.isin, createContractInfo.isin)
				&& Objects.equals(this.addDefCode, createContractInfo.addDefCode)
				&& Objects.equals(this.amount, createContractInfo.amount)
				&& Objects.equals(this.contractType, createContractInfo.contractType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(contractNo, settlementDate, transactionDate, sellerMemberId, sellerAccNo, buyerMemberId,
				buyerAccNo, isin, addDefCode, amount, contractType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class CreateContractInfo {\n");
		sb.append("    contractNo: ").append(toIndentedString(contractNo)).append("\n");
		sb.append("    settlementDate: ").append(toIndentedString(settlementDate)).append("\n");
		sb.append("    transactionDate: ").append(toIndentedString(transactionDate)).append("\n");
		sb.append("    sellerMemberId: ").append(toIndentedString(sellerMemberId)).append("\n");
		sb.append("    sellerAccNo: ").append(toIndentedString(sellerAccNo)).append("\n");
		sb.append("    buyerMemberId: ").append(toIndentedString(buyerMemberId)).append("\n");
		sb.append("    buyerAccNo: ").append(toIndentedString(buyerAccNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    contractType: ").append(toIndentedString(contractType)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}
}
