package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class CancelContractRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("contractNo")
	private String contractNo = null;

	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public CancelContractRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	/**
	 * 
	 * @param contractNo
	 * @return
	 */
	public CancelContractRequest contractNo(String contractNo) {
		this.contractNo = contractNo;
		return this;
	}

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}
	
	@JsonProperty("contractNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Sözleşme Numarası")
	@NotNull
	@Valid
	@Pattern(regexp = "^[a-zA-Z0-9]{1,20}$")
	public String getContractNo() {
		return contractNo;
	}

	/**
	 * 
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}
	
	/**
	 * 
	 * @param contractNo
	 */
	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		CancelContractRequest cancelContractRequest = (CancelContractRequest) o;
		return Objects.equals(this.requestHeader, cancelContractRequest.requestHeader)
				&& Objects.equals(this.contractNo, cancelContractRequest.contractNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, contractNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class CancelContractRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    contractNo: ").append(toIndentedString(contractNo)).append("\n");
		sb.append("}");
		
		return sb.toString();
	}
	
	private String toIndentedString(java.lang.Object o) {
		if (o == null) 
			return "null";
		
		return o.toString().replace("\n", "\n    ");
	}
}
