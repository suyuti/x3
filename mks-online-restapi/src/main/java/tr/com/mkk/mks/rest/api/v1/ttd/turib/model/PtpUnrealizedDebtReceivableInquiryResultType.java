package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * ptp Unrealized Debt Receivable Inquiry Result List
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-01-30T07:33:00.234929720Z[GMT]")
public class PtpUnrealizedDebtReceivableInquiryResultType {

	@JsonProperty("contractNo")
	private String contractNo = null;

	@JsonProperty("agreementDate")
	private String agreementDate = null;

	public PtpUnrealizedDebtReceivableInquiryResultType contractNo(String contractNo) {
		this.contractNo = contractNo;
		return this;
	}

	/**
	 * Get contractNo
	 * 
	 * @return contractNo
	 **/
	@JsonProperty("contractNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "contract No", example = "23712391")
	@NotNull
	@Pattern(regexp = "[a-zA-Z0-9]{1,20}", message = "contractNo validation failed !!")
	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public PtpUnrealizedDebtReceivableInquiryResultType agreementDate(String agreementDate) {
		this.agreementDate = agreementDate;
		return this;
	}

	/**
	 * Get agreementDate
	 * 
	 * @return agreementDate
	 **/
	@JsonProperty("agreementDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	@NotNull
	public String getAgreementDate() {
		return agreementDate;
	}

	public void setAgreementDate(String agreementDate) {
		this.agreementDate = agreementDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		PtpUnrealizedDebtReceivableInquiryResultType ptpUnrealizedDebtReceivableInquiryResultType = (PtpUnrealizedDebtReceivableInquiryResultType) o;
		return Objects.equals(this.contractNo, ptpUnrealizedDebtReceivableInquiryResultType.contractNo)
				&& Objects.equals(this.agreementDate, ptpUnrealizedDebtReceivableInquiryResultType.agreementDate);

	}

	@Override
	public int hashCode() {
		return Objects.hash(contractNo, agreementDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class PtpUnrealizedDebtReceivableInquiryResultType {\n");
		sb.append("    contractNo: ").append(toIndentedString(contractNo)).append("\n");
		sb.append("    agreementDate: ").append(toIndentedString(agreementDate)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}

}
