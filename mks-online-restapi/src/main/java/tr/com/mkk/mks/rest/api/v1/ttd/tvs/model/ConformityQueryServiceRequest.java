package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-15T07:40:52.838255867Z[GMT]")
public class ConformityQueryServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("accountNo")
	private String accountNo = null;
	
	public ConformityQueryServiceRequest requestHeader(RequestHeader requestHeader) {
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
	
	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String mbrCode) {
		this.accountNo = mbrCode;
		
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ConformityQueryServiceRequest conformityQueryServiceRequest = (ConformityQueryServiceRequest) o;
		return Objects.equals(this.requestHeader, conformityQueryServiceRequest.requestHeader) &&
		        Objects.equals(this.accountNo, conformityQueryServiceRequest.accountNo);
	}
	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, accountNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PublicOfferingResultRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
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

