package tr.com.mkk.mks.rest.api.v1.ha.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;


@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class OrderResult {

	@JsonProperty("orderResultList")
	private List<OrderResultItem> orderResultList = null;

	public OrderResult orderResultList(List<OrderResultItem> orderResultList) {
		this.orderResultList = orderResultList;
		return this;
	}

	public OrderResult addOrderResultItem(OrderResultItem orderResultItem) {
		if (this.orderResultList == null) {
			this.orderResultList = new ArrayList<OrderResultItem>();
		}
		this.orderResultList.add(orderResultItem);
		return this;
	}

	
	/**
	 * Get orderResultList
	 * 
	 * @return orderResultList
	 **/
	@JsonProperty("orderResultList")
	@Schema(description = "")
	@Valid
	public List<OrderResultItem> getOrderResultList() {
		return orderResultList;
	}

	public void setOrderResultList(List<OrderResultItem> orderResultList) {
		this.orderResultList = orderResultList;
	}

	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		OrderResult orderResultListType = (OrderResult) o;
		return Objects.equals(this.orderResultList, orderResultListType.orderResultList);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(orderResultList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class OrderResultList {\n");

		sb.append("    orderResultList: ").append(toIndentedString(orderResultList)).append("\n");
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
