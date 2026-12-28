package tr.com.mkk.mks.rest.api.v1.ha.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;


public class OrderResultItem {

	@JsonProperty("orderSeqNo")
	private String orderSeqNo = null;

	@JsonProperty("errorCode")
	private String errorCode = null;

	@JsonProperty("errorDesc")
	private String errorDesc = null;

	public OrderResultItem orderSeqNo(String orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
		return this;
	}
	
	
	/**
	 * Get orderSeqNo
	 * 
	 * @return orderSeqNo
	 **/
	@JsonProperty("orderSeqNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "([0-9]{1,20})")
	public String getOrderSeqNo() {
		return orderSeqNo;
	}

	public void setOrderSeqNo(String orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
	}

	public OrderResultItem errorCode(String errorCode) {
		this.errorCode = errorCode;
		return this;
	}
	
	
	/**
	 * Get errorCode
	 * 
	 * @return errorCode
	 **/
	@JsonProperty("errorCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public OrderResultItem errorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
		return this;
	}

	
	/**
	 * Get errorDesc
	 * 
	 * @return errorDesc
	 **/
	@JsonProperty("errorDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "(.){1,3000}")
	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OrderResultItem orderResultList  = (OrderResultItem) o;
		return Objects.equals(this.orderSeqNo, orderResultList.orderSeqNo) &&
		        Objects.equals(this.errorCode, orderResultList.errorCode) &&
		        Objects.equals(this.errorDesc, orderResultList.errorDesc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(orderSeqNo, errorCode, errorDesc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class OrderResultItem {\n");

		sb.append("    orderSeqNo: ").append(toIndentedString(orderSeqNo)).append("\n");
		sb.append("    errorCode: ").append(toIndentedString(errorCode)).append("\n");
		sb.append("    errorDesc: ").append(toIndentedString(errorDesc)).append("\n");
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
