package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

/**
 * GetTransactionDetailsResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class GetTransactionDetailsResponse {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("transactionDetailList")
	private TransactionDetailList transactionDetailList = null;

	public GetTransactionDetailsResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "")
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public GetTransactionDetailsResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(description = "")
	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public GetTransactionDetailsResponse transactionDetailList(TransactionDetailList transactionDetailList) {
		this.transactionDetailList = transactionDetailList;
		return this;
	}

	/**
	 * Get transactionDetailList
	 * 
	 * @return transactionDetailList
	 **/
	@JsonProperty("transactionDetailList")
	@Schema(description = "")
	public TransactionDetailList getTransactionDetailList() {
		return transactionDetailList;
	}

	public void setTransactionDetailList(TransactionDetailList transactionDetailList) {
		this.transactionDetailList = transactionDetailList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GetTransactionDetailsResponse getTransactionDetailsResponse = (GetTransactionDetailsResponse) o;
		return Objects.equals(this.responseHeader, getTransactionDetailsResponse.responseHeader)
						&& Objects.equals(this.response, getTransactionDetailsResponse.response)
						&& Objects.equals(this.transactionDetailList,
										getTransactionDetailsResponse.transactionDetailList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, transactionDetailList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GetTransactionDetailsResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    transactionDetailList: ").append(toIndentedString(transactionDetailList)).append("\n");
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
