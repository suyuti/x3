package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

import javax.validation.constraints.*;
import javax.validation.Valid;

public class ElusIsinDetailsChangesResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("isinDetailChangeInfoList")
	private List<IsinDetailChangeInfoItem> isinDetailChangeInfoList = new ArrayList<>();

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Response Header")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public List<IsinDetailChangeInfoItem> getIsinDetailChangeInfoList() {
		return isinDetailChangeInfoList;
	}

	public void setIsinDetailChangeInfoList(List<IsinDetailChangeInfoItem> isinDetailChangeInfoList) {
		this.isinDetailChangeInfoList = isinDetailChangeInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusIsinDetailsChangesResponse elusIsinDetailsChangesResponse = (ElusIsinDetailsChangesResponse) o;
		return Objects.equals(this.responseHeader, elusIsinDetailsChangesResponse.responseHeader) && Objects.equals(
						this.isinDetailChangeInfoList, elusIsinDetailsChangesResponse.isinDetailChangeInfoList);

	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, isinDetailChangeInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusIsinDetailsChangesResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    isinDetailChangeInfoList: ").append(toIndentedString(isinDetailChangeInfoList)).append("\n");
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
