package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * GetTransactionDetailsRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class GetTransactionDetailsRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("transactionDetailsInfo")
	private TransactionDetailsInfo transactionDetailsInfo = null;

	public GetTransactionDetailsRequest requestHeader(RequestHeader requestHeader) {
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

	public GetTransactionDetailsRequest transactionDetailsInfo(TransactionDetailsInfo transactionDetailsInfo) {
		this.transactionDetailsInfo = transactionDetailsInfo;
		return this;
	}

	/**
	 * Get transactionDetailsInfo
	 * 
	 * @return transactionDetailsInfo
	 **/
	@JsonProperty("transactionDetailsInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public TransactionDetailsInfo getTransactionDetailsInfo() {
		return transactionDetailsInfo;
	}

	public void setTransactionDetailsInfo(TransactionDetailsInfo transactionDetailsInfo) {
		this.transactionDetailsInfo = transactionDetailsInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GetTransactionDetailsRequest getTransactionDetailsRequest = (GetTransactionDetailsRequest) o;
		return Objects.equals(this.requestHeader, getTransactionDetailsRequest.requestHeader) && Objects
						.equals(this.transactionDetailsInfo, getTransactionDetailsRequest.transactionDetailsInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, transactionDetailsInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GetTransactionDetailsRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    transactionDetailsInfo: ").append(toIndentedString(transactionDetailsInfo)).append("\n");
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
