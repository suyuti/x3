package tr.com.mkk.mks.rest.api.v1.async.other.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

public class IncomingDepotTransferType {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;
	
	@JsonProperty("incomingDepotTransferInfo")
	private IncomingDepotTransferInfo incomingDepotTransferInfo = null;

	public IncomingDepotTransferType responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public IncomingDepotTransferType incomingDepotTransferInfo(IncomingDepotTransferInfo incomingDepotTransferInfo) {
		this.incomingDepotTransferInfo = incomingDepotTransferInfo;
		return this;
	}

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

	/**
	 * Get incomingDepotTransferInfo
	 * 
	 * @return incomingDepotTransferInfo
	 **/
	@JsonProperty("incomingDepotTransferInfo")
	@Schema(description = "")
	public IncomingDepotTransferInfo getIncomingDepotTransferInfo() {
		return incomingDepotTransferInfo;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setIncomingDepotTransferInfo(IncomingDepotTransferInfo incomingDepotTransferInfo) {
		this.incomingDepotTransferInfo = incomingDepotTransferInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		IncomingDepotTransferType incomingDepotTransferType = (IncomingDepotTransferType) o;
		return Objects.equals(this.responseHeader, incomingDepotTransferType.responseHeader)
				&& Objects.equals(this.incomingDepotTransferInfo, incomingDepotTransferType.incomingDepotTransferInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, incomingDepotTransferInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IncomingDepotTransferType {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    incomingDepotTransferInfo: ").append(toIndentedString(incomingDepotTransferInfo)).append("\n");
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