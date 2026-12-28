package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import java.math.BigDecimal;
import javax.validation.constraints.*;
import javax.validation.Valid;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-07-03T13:26:53.215317864Z[GMT]")
public class TransferTvsEcIsinsServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("amount")
	private BigDecimal amount = null;

	public TransferTvsEcIsinsServiceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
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

	public TransferTvsEcIsinsServiceRequest isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public TransferTvsEcIsinsServiceRequest addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}

	/**
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(max = 9)
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public TransferTvsEcIsinsServiceRequest amount(BigDecimal amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * Amount minimum: 1
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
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

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransferTvsEcIsinsServiceRequest transferTvsEcIsinsServiceRequest = (TransferTvsEcIsinsServiceRequest) o;
		return Objects.equals(this.requestHeader, transferTvsEcIsinsServiceRequest.requestHeader)
						&& Objects.equals(this.isin, transferTvsEcIsinsServiceRequest.isin)
						&& Objects.equals(this.addDefCode, transferTvsEcIsinsServiceRequest.addDefCode)
						&& Objects.equals(this.amount, transferTvsEcIsinsServiceRequest.amount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, isin, addDefCode, amount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransferTvsEcIsinsServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
