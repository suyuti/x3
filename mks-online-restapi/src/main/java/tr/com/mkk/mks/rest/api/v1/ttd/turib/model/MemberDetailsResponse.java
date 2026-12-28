package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class MemberDetailsResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("warehouseInfoList")
	private List<WarehouseInfo> warehouseInfoList = null;

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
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

	/**
	 * Get warehouseInfoList
	 * 
	 * @return warehouseInfoList
	 **/
	@JsonProperty("warehouseInfoList")
	@Schema(description = "")
	public List<WarehouseInfo> getWarehouseInfoList() {
		return warehouseInfoList;
	}

	public void setWarehouseInfoList(List<WarehouseInfo> warehouseInfoList) {
		this.warehouseInfoList = warehouseInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		MemberDetailsResponse memberDetailsResponse = (MemberDetailsResponse) o;
		return Objects.equals(this.responseHeader, memberDetailsResponse.responseHeader)
						&& Objects.equals(this.response, memberDetailsResponse.response)
						&& Objects.equals(this.warehouseInfoList, memberDetailsResponse.warehouseInfoList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, warehouseInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MemberDetailsResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    warehouseInfoList: ").append(toIndentedString(warehouseInfoList)).append("\n");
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
