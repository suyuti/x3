package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class DistressTransactionQueryRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("registryNumber")
	private String registryNumber = null;
	
	@JsonProperty("accountNumber")
	private String accountNumber = null;
	
	@JsonProperty("processDate")
	private String processDate = null;
	
	@JsonProperty("processType")
	private String processType = null;
		
	public DistressTransactionQueryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public DistressTransactionQueryRequest registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}
	
	public DistressTransactionQueryRequest accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}
	
	public DistressTransactionQueryRequest processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}
	
	public DistressTransactionQueryRequest processType(String processType) {
		this.processType = processType;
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
	
	/**
	 * Get registryNumber
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[0-9]{8}$")
	public String getRegistryNumber() {
		return registryNumber;
	}
	
	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getAccountNumber() {
		return accountNumber;
	}
	
	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	@Pattern(regexp="^[0-9]{8}$")
	public String getProcessDate() {
		return processDate;
	}
	
	/**
	 * Get processType
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[GC]$")
	public String getProcessType() {
		return processType;
	}
	
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
		
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}
	
	public void setProcessType(String processType) {
		this.processType = processType;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		DistressTransactionQueryRequest distressTransactionQueryRequest = (DistressTransactionQueryRequest) o;
		return Objects.equals(this.requestHeader, distressTransactionQueryRequest.requestHeader)
						&& Objects.equals(this.registryNumber, distressTransactionQueryRequest.registryNumber)
						&& Objects.equals(this.accountNumber, distressTransactionQueryRequest.accountNumber)
						&& Objects.equals(this.processDate, distressTransactionQueryRequest.processDate)
						&& Objects.equals(this.processType, distressTransactionQueryRequest.processType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, registryNumber, accountNumber, processDate, processType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DistressTransactionQueryRequest {\n");
		
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");	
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
