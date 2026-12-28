package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TransactionDetail
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class TransactionDetail {
	
	@JsonProperty("collateralInfo")
	private TransactionCollateralInfo collateralInfo = null;

	@JsonProperty("instructionInfo")
	private TransactionInstructionInfo instructionInfo = null;

	public TransactionDetail collateralInfo(TransactionCollateralInfo collateralInfo) {
		this.collateralInfo = collateralInfo;
		return this;
	}

	/**
	 * Get collateralInfo
	 * 
	 * @return collateralInfo
	 **/
	@JsonProperty("collateralInfo")
	@Schema(description = "")
	public TransactionCollateralInfo getCollateralInfo() {
		return collateralInfo;
	}

	public void setCollateralInfo(TransactionCollateralInfo collateralInfo) {
		this.collateralInfo = collateralInfo;
	}

	public TransactionDetail instructionInfo(TransactionInstructionInfo instructionInfo) {
		this.instructionInfo = instructionInfo;
		return this;
	}

	/**
	 * Get instructionInfo
	 * 
	 * @return instructionInfo
	 **/
	@JsonProperty("instructionInfo")
	@Schema(description = "")
	public TransactionInstructionInfo getInstructionInfo() {
		return instructionInfo;
	}

	public void setInstructionInfo(TransactionInstructionInfo instructionInfo) {
		this.instructionInfo = instructionInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionDetail transactionDetail = (TransactionDetail) o;
		return Objects.equals(this.collateralInfo, transactionDetail.collateralInfo)
						&& Objects.equals(this.instructionInfo, transactionDetail.instructionInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(collateralInfo, instructionInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionDetail {\n");

		sb.append("    collateralInfo: ").append(toIndentedString(collateralInfo)).append("\n");
		sb.append("    instructionInfo: ").append(toIndentedString(instructionInfo)).append("\n");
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
