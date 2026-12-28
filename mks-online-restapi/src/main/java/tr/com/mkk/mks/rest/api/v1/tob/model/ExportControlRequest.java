
package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ExportControlRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("identity")
	private String identity = null;

	@JsonProperty("taxNo")
	private String taxNo = null;

	@JsonProperty("elusExportReference")
	private String elusExportReference = null;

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

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	/**
	 * Get identity
	 * 
	 * @return identity
	 **/
	@JsonProperty("identity")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{10,11}$")
	@Valid
	public String getIdentity() {
		return identity;
	}

	public void setIdentity(String identity) {
		this.identity = identity;
	}

	/**
	 * Get taxNo
	 * 
	 * @return taxNo
	 **/
	@JsonProperty("taxNo")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{10}$")
	@Valid
	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	@JsonProperty("elusExportReference")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[a-zA-Z0-9]{1,255}$")
	public String getElusExportReference() {
		return elusExportReference;
	}

	public void setElusExportReference(String elusExportReference) {
		this.elusExportReference = elusExportReference;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ExportControlRequest exportControlRequest = (ExportControlRequest) o;
		return Objects.equals(this.requestHeader, exportControlRequest.requestHeader)
						&& Objects.equals(this.identity, exportControlRequest.identity)
						&& Objects.equals(this.taxNo, exportControlRequest.taxNo)
						&& Objects.equals(this.elusExportReference, exportControlRequest.elusExportReference);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, identity, taxNo, elusExportReference);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExportControlRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    identity: ").append(toIndentedString(identity)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    elusExportReference: ").append(toIndentedString(elusExportReference)).append("\n");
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

	@AssertTrue(message = "TC Kimlik Numarası ve Vergi numarası aynı anda gönderilemez veya her ikisi boş bırakılamaz.")
	@Schema(hidden = true)
	public boolean isTaxOrIdentityProvided() {
	    // Biri null ise diğeri null olmamalı mantığı
	    return (identity == null) != (taxNo == null);
	}
}
