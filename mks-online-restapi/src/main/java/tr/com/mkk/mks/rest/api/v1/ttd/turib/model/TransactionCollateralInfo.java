package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TransactionCollateralInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class TransactionCollateralInfo {
	
	@JsonProperty("plSendSubAccNo")
	private String plSendSubAccNo = null;

	@JsonProperty("plRcvSubAccNo")
	private String plRcvSubAccNo = null;

	@JsonProperty("plSendMemberCode")
	private String plSendMemberCode = null;

	@JsonProperty("plSendAccNo")
	private String plSendAccNo = null;

	@JsonProperty("plRef")
	private String plRef = null;

	@JsonProperty("plRcvMemberCode")
	private String plRcvMemberCode = null;

	@JsonProperty("plRcvAccNo")
	private String plRcvAccNo = null;

	@JsonProperty("plReason")
	private String plReason = null;

	public TransactionCollateralInfo plSendSubAccNo(String plSendSubAccNo) {
		this.plSendSubAccNo = plSendSubAccNo;
		return this;
	}

	/**
	 * Get plSendSubAccNo
	 * 
	 * @return plSendSubAccNo
	 **/
	@JsonProperty("plSendSubAccNo")
	@Schema(description = "")
	public String getPlSendSubAccNo() {
		return plSendSubAccNo;
	}

	public void setPlSendSubAccNo(String plSendSubAccNo) {
		this.plSendSubAccNo = plSendSubAccNo;
	}

	public TransactionCollateralInfo plRcvSubAccNo(String plRcvSubAccNo) {
		this.plRcvSubAccNo = plRcvSubAccNo;
		return this;
	}

	/**
	 * Get plRcvSubAccNo
	 * 
	 * @return plRcvSubAccNo
	 **/
	@JsonProperty("plRcvSubAccNo")
	@Schema(description = "")
	public String getPlRcvSubAccNo() {
		return plRcvSubAccNo;
	}

	public void setPlRcvSubAccNo(String plRcvSubAccNo) {
		this.plRcvSubAccNo = plRcvSubAccNo;
	}

	public TransactionCollateralInfo plSendMemberCode(String plSendMemberCode) {
		this.plSendMemberCode = plSendMemberCode;
		return this;
	}

	/**
	 * Get plSendMemberCode
	 * 
	 * @return plSendMemberCode
	 **/
	@JsonProperty("plSendMemberCode")
	@Schema(description = "")
	public String getPlSendMemberCode() {
		return plSendMemberCode;
	}

	public void setPlSendMemberCode(String plSendMemberCode) {
		this.plSendMemberCode = plSendMemberCode;
	}

	public TransactionCollateralInfo plSendAccNo(String plSendAccNo) {
		this.plSendAccNo = plSendAccNo;
		return this;
	}

	/**
	 * Get plSendAccNo
	 * 
	 * @return plSendAccNo
	 **/
	@JsonProperty("plSendAccNo")
	@Schema(description = "")
	public String getPlSendAccNo() {
		return plSendAccNo;
	}

	public void setPlSendAccNo(String plSendAccNo) {
		this.plSendAccNo = plSendAccNo;
	}

	public TransactionCollateralInfo plRef(String plRef) {
		this.plRef = plRef;
		return this;
	}

	/**
	 * Get plRef
	 * 
	 * @return plRef
	 **/
	@JsonProperty("plRef")
	@Schema(description = "")
	public String getPlRef() {
		return plRef;
	}

	public void setPlRef(String plRef) {
		this.plRef = plRef;
	}

	public TransactionCollateralInfo plRcvMemberCode(String plRcvMemberCode) {
		this.plRcvMemberCode = plRcvMemberCode;
		return this;
	}

	/**
	 * Get plRcvMemberCode
	 * 
	 * @return plRcvMemberCode
	 **/
	@JsonProperty("plRcvMemberCode")
	@Schema(description = "")
	public String getPlRcvMemberCode() {
		return plRcvMemberCode;
	}

	public void setPlRcvMemberCode(String plRcvMemberCode) {
		this.plRcvMemberCode = plRcvMemberCode;
	}

	public TransactionCollateralInfo plRcvAccNo(String plRcvAccNo) {
		this.plRcvAccNo = plRcvAccNo;
		return this;
	}

	/**
	 * Get plRcvAccNo
	 * 
	 * @return plRcvAccNo
	 **/
	@JsonProperty("plRcvAccNo")
	@Schema(description = "")
	public String getPlRcvAccNo() {
		return plRcvAccNo;
	}

	public void setPlRcvAccNo(String plRcvAccNo) {
		this.plRcvAccNo = plRcvAccNo;
	}

	public TransactionCollateralInfo plReason(String plReason) {
		this.plReason = plReason;
		return this;
	}

	/**
	 * Get plReason
	 * 
	 * @return plReason
	 **/
	@JsonProperty("plReason")
	@Schema(description = "")
	public String getPlReason() {
		return plReason;
	}

	public void setPlReason(String plReason) {
		this.plReason = plReason;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionCollateralInfo transactionCollateralInfo = (TransactionCollateralInfo) o;
		return Objects.equals(this.plSendSubAccNo, transactionCollateralInfo.plSendSubAccNo)
						&& Objects.equals(this.plRcvSubAccNo, transactionCollateralInfo.plRcvSubAccNo)
						&& Objects.equals(this.plSendMemberCode, transactionCollateralInfo.plSendMemberCode)
						&& Objects.equals(this.plSendAccNo, transactionCollateralInfo.plSendAccNo)
						&& Objects.equals(this.plRef, transactionCollateralInfo.plRef)
						&& Objects.equals(this.plRcvMemberCode, transactionCollateralInfo.plRcvMemberCode)
						&& Objects.equals(this.plRcvAccNo, transactionCollateralInfo.plRcvAccNo)
						&& Objects.equals(this.plReason, transactionCollateralInfo.plReason);
	}

	@Override
	public int hashCode() {
		return Objects.hash(plSendSubAccNo, plRcvSubAccNo, plSendMemberCode, plSendAccNo, plRef, plRcvMemberCode,
						plRcvAccNo, plReason);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionCollateralInfo {\n");

		sb.append("    plSendSubAccNo: ").append(toIndentedString(plSendSubAccNo)).append("\n");
		sb.append("    plRcvSubAccNo: ").append(toIndentedString(plRcvSubAccNo)).append("\n");
		sb.append("    plSendMemberCode: ").append(toIndentedString(plSendMemberCode)).append("\n");
		sb.append("    plSendAccNo: ").append(toIndentedString(plSendAccNo)).append("\n");
		sb.append("    plRef: ").append(toIndentedString(plRef)).append("\n");
		sb.append("    plRcvMemberCode: ").append(toIndentedString(plRcvMemberCode)).append("\n");
		sb.append("    plRcvAccNo: ").append(toIndentedString(plRcvAccNo)).append("\n");
		sb.append("    plReason: ").append(toIndentedString(plReason)).append("\n");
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
