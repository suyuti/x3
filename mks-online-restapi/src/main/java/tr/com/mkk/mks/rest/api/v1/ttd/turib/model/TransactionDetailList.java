package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TransactionDetailList
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class TransactionDetailList {
	
	@JsonProperty("transactionDetail")
	private List<TransactionDetail> transactionDetail = new ArrayList<TransactionDetail>();

	public TransactionDetailList transactionDetail(List<TransactionDetail> transactionDetail) {
		this.transactionDetail = transactionDetail;
		return this;
	}

	public TransactionDetailList addTransactionDetailItem(TransactionDetail transactionDetailItem) {
		this.transactionDetail.add(transactionDetailItem);
		return this;
	}

	/**
	 * Get transactionDetail
	 * 
	 * @return transactionDetail
	 **/
	@JsonProperty("transactionDetail")
	@Schema(description = "")
	public List<TransactionDetail> getTransactionDetail() {
		return transactionDetail;
	}

	public void setTransactionDetail(List<TransactionDetail> transactionDetail) {
		this.transactionDetail = transactionDetail;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionDetailList transactionDetailList = (TransactionDetailList) o;
		return Objects.equals(this.transactionDetail, transactionDetailList.transactionDetail);
	}

	@Override
	public int hashCode() {
		return Objects.hash(transactionDetail);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionDetailList {\n");

		sb.append("    transactionDetail: ").append(toIndentedString(transactionDetail)).append("\n");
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
