/*
 * MKS OE OpenApi HESAPSIZ SİCİL Oluşturma (CreateInvestor, CreateInvestorResult) SERVİSİ
 *  skilic
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * CreateInvestorServiceRequestInvestor
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-18T13:41:47.640940199Z[GMT]")
public class CreateInvestorServiceRequestInvestor {
	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("taxPayerType")
	private String taxPayerType = null;

	@JsonProperty("idInfo")
	private CreateInvestorServiceRequestIdInfo idInfo = null;

	@JsonProperty("address")
	private CreateInvestorServiceRequestAddress address = null;

	public CreateInvestorServiceRequestInvestor memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Kimlik eşleştirilecek yatırımcının hesabının bulunduğu üye kodu")
	@Pattern(regexp = "[A-Z0-9]{3,8}", message = "must match [A-Z0-9]{3,8} ")
	@NotNull(message = "may not be null") 
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public CreateInvestorServiceRequestInvestor taxPayerType(String taxPayerType) {
		this.taxPayerType = taxPayerType;
		return this;
	}

	/**
	 * Get taxPayerType
	 * 
	 * @return taxPayerType
	 **/
	@JsonProperty("taxPayerType")
	@Schema(description = "Vergi Mükellef Türü (L)imited=Dar (U)nlimited=Tam ")
	@Pattern(regexp = "^[LU]$", message = "must match ^[LU]$ ")
	public String getTaxPayerType() {
		return taxPayerType;
	}

	public void setTaxPayerType(String taxPayerType) {
		this.taxPayerType = taxPayerType;
	}

	public CreateInvestorServiceRequestInvestor idInfo(CreateInvestorServiceRequestIdInfo idInfo) {
		this.idInfo = idInfo;
		return this;
	}

	/**
	 * Get idInfo
	 * 
	 * @return idInfo
	 **/
	@JsonProperty("idInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Bu alan zorunludur")
	@Valid
	@NotNull(message = "may not be null") 
	public CreateInvestorServiceRequestIdInfo getIdInfo() {
		return idInfo;
	}

	public void setIdInfo(CreateInvestorServiceRequestIdInfo idInfo) {
		this.idInfo = idInfo;
	}

	public CreateInvestorServiceRequestInvestor address(CreateInvestorServiceRequestAddress address) {
		this.address = address;
		return this;
	}

	/**
	 * Get address
	 * 
	 * @return address
	 **/
	@JsonProperty("address")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Bu alan zorunludur")
	@NotNull(message = "may not be null") 
	@Valid
	public CreateInvestorServiceRequestAddress getAddress() {
		return address;
	}

	public void setAddress(CreateInvestorServiceRequestAddress address) {
		this.address = address;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CreateInvestorServiceRequestInvestor createInvestorServiceRequestInvestor = (CreateInvestorServiceRequestInvestor) o;
		return Objects.equals(this.memberCode, createInvestorServiceRequestInvestor.memberCode)
						&& Objects.equals(this.taxPayerType, createInvestorServiceRequestInvestor.taxPayerType)
						&& Objects.equals(this.idInfo, createInvestorServiceRequestInvestor.idInfo)
						&& Objects.equals(this.address, createInvestorServiceRequestInvestor.address);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, taxPayerType, idInfo, address);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CreateInvestorServiceRequestInvestor {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    taxPayerType: ").append(toIndentedString(taxPayerType)).append("\n");
		sb.append("    idInfo: ").append(toIndentedString(idInfo)).append("\n");
		sb.append("    address: ").append(toIndentedString(address)).append("\n");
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
