
package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * SgkBalanceQueryInfo
 */
public class SgkBalanceQueryInfo {
	@JsonProperty("identityNumber")
	private String identityNumber = null;
	
	@JsonProperty("taxIdentityNo")
	private String taxIdentityNo = null;


	@JsonProperty("identityNumber")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{11}$")
	@Valid
	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	@JsonProperty("taxIdentityNo")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{10}$")
	@Valid
	public String getTaxIdentityNo() {
		return taxIdentityNo;
	}

	public void setTaxIdentityNo(String taxIdentityNo) {
		this.taxIdentityNo = taxIdentityNo;
	}


	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		SgkBalanceQueryInfo sgkBalanceQueryInfo = (SgkBalanceQueryInfo) o;
		return Objects.equals(this.identityNumber, sgkBalanceQueryInfo.identityNumber)
						&& Objects.equals(this.taxIdentityNo, sgkBalanceQueryInfo.taxIdentityNo);

	}

	@Override
	public int hashCode() {
		return Objects.hash(identityNumber, taxIdentityNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SgkBalanceQueryInfo {\n");

		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
		sb.append("    taxIdentityNo: ").append(toIndentedString(taxIdentityNo)).append("\n");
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
