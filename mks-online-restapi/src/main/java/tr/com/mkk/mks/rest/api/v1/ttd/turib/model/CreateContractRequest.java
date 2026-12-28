package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-16T10:40:52.838255867Z[GMT]")
public class CreateContractRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("createContractInfoList")
	private List<CreateContractInfo> createContractInfoList = null;

	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public CreateContractRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	/**
	 * 
	 * @param createContractInfoList
	 * @return
	 */
	public CreateContractRequest createContractInfoList(List<CreateContractInfo> createContractInfoList) {
		this.createContractInfoList = createContractInfoList;
		return this;
	}

	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Request Header")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}
	
	/**
	 * Get CreateContractInfoList
	 * 
	 * @return CreateContractInfoList
	 **/
	@JsonProperty("createContractInfoList")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	public List<CreateContractInfo> getCreateContractInfoList() {
		return createContractInfoList;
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
	 * @param createContractInfoList
	 */
	public void setCreateContractInfoList(List<CreateContractInfo> createContractInfoList) {
		this.createContractInfoList = createContractInfoList;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		CreateContractRequest createContractRequest = (CreateContractRequest) o;
		return Objects.equals(this.requestHeader, createContractRequest.requestHeader)
				&& Objects.equals(this.createContractInfoList,createContractRequest.createContractInfoList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, createContractInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("class CreateContractRequest {\n");
		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    createContractInfoList: ").append(toIndentedString(createContractInfoList)).append("\n");
		sb.append("}");
		
		return sb.toString();
	}
	
	private String toIndentedString(java.lang.Object o) {
		if (o == null) 
			return "null";
		
		return o.toString().replace("\n", "\n    ");
	}

}
