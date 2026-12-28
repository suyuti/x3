package tr.com.mkk.mks.rest.api.v1.ds.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class PysclDelReceivedRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("orderId")
	private String orderId = null;
	
	@JsonProperty("requestStat")
	private String requestStat = null;

	public PysclDelReceivedRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public PysclDelReceivedRequest orderId(String orderId) {
		this.orderId = orderId;
		return this;
	}
	
	public PysclDelReceivedRequest requestStat(String requestStat) {
		this.requestStat = requestStat;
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
	
	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[0-9]{1,15}$")
	public String getOrderId() {
		return orderId;
	}
	
	/**
	 * Get requestStat
	 * 
	 * @return requestStat
	 **/
	@JsonProperty("requestStat")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^OK$")
	public String getRequestStat() {
		return requestStat;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public void setRequestStat(String requestStat) {
		this.requestStat = requestStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		PysclDelReceivedRequest pysclDelReceivedRequest = (PysclDelReceivedRequest) o;
		return Objects.equals(this.requestHeader, pysclDelReceivedRequest.requestHeader)
				&& Objects.equals(this.orderId, pysclDelReceivedRequest.orderId)
				&& Objects.equals(this.requestStat, pysclDelReceivedRequest.requestStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, orderId, requestStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PysclDelReceivedRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    requestStat: ").append(toIndentedString(requestStat)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
