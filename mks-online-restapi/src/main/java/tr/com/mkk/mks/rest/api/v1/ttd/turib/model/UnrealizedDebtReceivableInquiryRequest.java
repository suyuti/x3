package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-15T07:40:52.838255867Z[GMT]")
public class UnrealizedDebtReceivableInquiryRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("valorEndDate")
	private String valorEndDate = null;

	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public UnrealizedDebtReceivableInquiryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	/**
	 * 
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	/**
	 * 
	 * @param isin
	 * @return
	 */
	public UnrealizedDebtReceivableInquiryRequest isin(String isin) {
		this.isin = isin;
		return this;
	}

	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.NOT_REQUIRED, description = "Isin", example = "TRYACMD00028")
	public String getIsin() {
		return isin;
	}

	/**
	 * 
	 * @param isin
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * 
	 * @param valorEndDate
	 * @return
	 */
	public UnrealizedDebtReceivableInquiryRequest date(String valorEndDate) {
		this.valorEndDate = valorEndDate;
		return this;
	}

	@JsonProperty("valorEndDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, example = "20230101", description = "Valor Date")
	@Pattern(regexp = "[0-9]{8}", message = "valorEndDate validation failed !!")
	@NotNull
	public String getValorEndDate() {
		return valorEndDate;
	}

	/**
	 * 
	 * @param valorEndDate
	 */
	public void setValorEndDate(String valorEndDate) {
		this.valorEndDate = valorEndDate;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		UnrealizedDebtReceivableInquiryRequest unrealizedDebtReceivableInquiryRequest = (UnrealizedDebtReceivableInquiryRequest) o;

		return 	   Objects.equals(this.requestHeader, unrealizedDebtReceivableInquiryRequest.requestHeader)
				&& Objects.equals(this.isin, 		  unrealizedDebtReceivableInquiryRequest.isin)
				&& Objects.equals(this.valorEndDate,  unrealizedDebtReceivableInquiryRequest.valorEndDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, isin, valorEndDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class UnrealizedDebtReceivableInquiryRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    valorEndDate: ").append(toIndentedString(valorEndDate)).append("\n");
		sb.append("}");
		
		return sb.toString();
	}
	
	private String toIndentedString(java.lang.Object o) {
		if (o == null) 
			return "null";
		
		return o.toString().replace("\n", "\n    ");
	}
}
