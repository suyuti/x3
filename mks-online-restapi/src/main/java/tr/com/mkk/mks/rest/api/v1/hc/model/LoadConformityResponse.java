package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class LoadConformityResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;
	
	@JsonProperty("response")
	private ResponseType response = null;
	
	@JsonProperty("loadConformityList")
	private List<LoadConformityInfo> loadConformityList = null;

	public LoadConformityResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	public LoadConformityResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	public LoadConformityResponse loadConformityList(List<LoadConformityInfo> loadConformityList) {
		this.loadConformityList = loadConformityList;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(description = "")
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}
	
	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(description = "")
	public ResponseType getResponse() {
		return response;
	}
	
	/**
	 * Get loadConformityList
	 * 
	 * @return loadConformityList
	 **/
	@JsonProperty("loadConformityList")
	@Schema(description = "")
	public List<LoadConformityInfo> getLoadConformityList() {
		return loadConformityList;
	}
	
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}
	
	public void setResponse(ResponseType response) {
		this.response = response;
	}
	
	public void setLoadConformityList(List<LoadConformityInfo> loadConformityList) {
		this.loadConformityList = loadConformityList;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		LoadConformityResponse loadConformityResponse = (LoadConformityResponse) o;
		return Objects.equals(this.responseHeader, loadConformityResponse.responseHeader)
				&& Objects.equals(this.response, loadConformityResponse.response)
				&& Objects.equals(this.loadConformityList, loadConformityResponse.loadConformityList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, loadConformityList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LoadConformityResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    loadConformityList: ").append(toIndentedString(loadConformityList)).append("\n");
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
