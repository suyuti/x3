package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * TevCancelBlockageInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-20T07:57:15.165966913Z[GMT]")
public class TevCancelBlockageInfo {
	@JsonProperty("orderId")
	private String orderId = null;

	@JsonProperty("cancelOrderId")
	private String cancelOrderId = null;

	@JsonProperty("amount")
	private String amount = null;

	public TevCancelBlockageInfo orderId(String orderId) {
		this.orderId = orderId;
		return this;
	}

	/**
	 * İşlem Numarası (Unique id)
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İşlem Numarası (Unique id)")
	@NotNull
	@Pattern(regexp = "^[0-9]{1,50}$")
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public TevCancelBlockageInfo cancelOrderId(String cancelOrderId) {
		this.cancelOrderId = cancelOrderId;
		return this;
	}

	/**
	 * İptal İşlem Numarası (Unique id)
	 * 
	 * @return cancelOrderId
	 **/
	@JsonProperty("cancelOrderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İptal İşlem Numarası (Unique id)")
	@NotNull
	@Pattern(regexp = "^[0-9]{1,50}$")
	public String getCancelOrderId() {
		return cancelOrderId;
	}

	public void setCancelOrderId(String cancelOrderId) {
		this.cancelOrderId = cancelOrderId;
	}

	public TevCancelBlockageInfo amount(String amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * Adet
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adet")
	@NotNull
	@Pattern(regexp = "[0-9]{1,17}([.][0-9]{1,3})?")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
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
		TevCancelBlockageInfo tevCancelBlockageInfo = (TevCancelBlockageInfo) o;
		return Objects.equals(this.orderId, tevCancelBlockageInfo.orderId)
						&& Objects.equals(this.cancelOrderId, tevCancelBlockageInfo.cancelOrderId)
						&& Objects.equals(this.amount, tevCancelBlockageInfo.amount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(orderId, cancelOrderId, amount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TevCancelBlockageInfo {\n");

		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    cancelOrderId: ").append(toIndentedString(cancelOrderId)).append("\n");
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
