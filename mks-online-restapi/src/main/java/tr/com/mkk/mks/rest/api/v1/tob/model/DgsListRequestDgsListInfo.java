
package tr.com.mkk.mks.rest.api.v1.tob.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.constraints.*;

/**
 * DgsListRequestDgsListInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-11T12:23:23.816011700Z[GMT]")
public class DgsListRequestDgsListInfo {
	@JsonProperty("identity")
	private String identity = null;

	@JsonProperty("taxNo")
	private String taxNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("secTypeDesc")
	private String secTypeDesc = null;

	public DgsListRequestDgsListInfo identity(String identity) {
		this.identity = identity;
		return this;
	}

	/**
	 * Get identity
	 * 
	 * @return identity
	 **/
	@JsonProperty("identity")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{10,11}$")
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
	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public DgsListRequestDgsListInfo isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "")
	@Pattern(regexp = "^[a-zA-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public DgsListRequestDgsListInfo secTypeDesc(String secTypeDesc) {
		this.secTypeDesc = secTypeDesc;
		return this;
	}

	/**
	 * Get secTypeDesc
	 * 
	 * @return secTypeDesc
	 **/
	@JsonProperty("secTypeDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "^.{1,50}$")
	public String getSecTypeDesc() {
		return secTypeDesc;
	}

	public void setSecTypeDesc(String secTypeDesc) {
		this.secTypeDesc = secTypeDesc;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		DgsListRequestDgsListInfo dgsListRequestDgsListInfo = (DgsListRequestDgsListInfo) o;
		return Objects.equals(this.identity, dgsListRequestDgsListInfo.identity)
						&& Objects.equals(this.taxNo, dgsListRequestDgsListInfo.taxNo)
						&& Objects.equals(this.isin, dgsListRequestDgsListInfo.isin)
						&& Objects.equals(this.secTypeDesc, dgsListRequestDgsListInfo.secTypeDesc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(identity, taxNo, isin, secTypeDesc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DgsListRequestDgsListInfo {\n");

		sb.append("    identity: ").append(toIndentedString(identity)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    secTypeDesc: ").append(toIndentedString(secTypeDesc)).append("\n");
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
