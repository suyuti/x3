package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * UpdateAddressServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-26T23:12:05.295867766Z[GMT]")
public class UpdateAddressServiceRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("registryNumber")
	private String registryNumber = null;

	@JsonProperty("address")
	private UpdateAddressServiceRequestAddress address = null;

	public UpdateAddressServiceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public UpdateAddressServiceRequest memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	@Valid
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public UpdateAddressServiceRequest registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}

	/**
	 * Get registryNumber
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[0-9]{8}")
	@Valid
	public String getRegistryNumber() {
		return registryNumber;
	}

	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	public UpdateAddressServiceRequest address(UpdateAddressServiceRequestAddress address) {
		this.address = address;
		return this;
	}

	/**
	 * Get address
	 * 
	 * @return address
	 **/
	@JsonProperty("address")
	@Schema(description = "")
	@NotNull
	@Valid
	public UpdateAddressServiceRequestAddress getAddress() {
		return address;
	}

	public void setAddress(UpdateAddressServiceRequestAddress address) {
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
		UpdateAddressServiceRequest updateAddressServiceRequest = (UpdateAddressServiceRequest) o;
		return Objects.equals(this.requestHeader, updateAddressServiceRequest.requestHeader)
						&& Objects.equals(this.memberCode, updateAddressServiceRequest.memberCode)
						&& Objects.equals(this.registryNumber, updateAddressServiceRequest.registryNumber)
						&& Objects.equals(this.address, updateAddressServiceRequest.address);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, memberCode, registryNumber, address);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateAddressServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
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
