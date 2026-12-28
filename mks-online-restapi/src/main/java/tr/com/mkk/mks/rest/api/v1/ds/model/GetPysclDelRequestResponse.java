package tr.com.mkk.mks.rest.api.v1.ds.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class GetPysclDelRequestResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("requestInformationList")
	private List<RequestInformation> requestInformationList = null;

	@JsonProperty("requestDate")
	private String requestDate = null;

	@JsonProperty("requestCount")
	private String requestCount = null;

	public GetPysclDelRequestResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public GetPysclDelRequestResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	public GetPysclDelRequestResponse requestInformationList(List<RequestInformation> requestInformationList) {
		this.requestInformationList = requestInformationList;
		return this;
	}

	public GetPysclDelRequestResponse requestDate(String requestDate) {
		this.requestDate = requestDate;
		return this;
	}

	public GetPysclDelRequestResponse requestCount(String requestCount) {
		this.requestCount = requestCount;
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
	 * Get requestInformationList
	 * 
	 * @return List<requestInformation>
	 **/
	@JsonProperty("requestInformationList")
	@Schema(description = "")
	public List<RequestInformation> getRequestInformationList() {
		return requestInformationList;
	}

	/**
	 * Get requestDate
	 * 
	 * @return requestDate
	 **/
	@JsonProperty("requestDate")
	@Schema(description = "")
	public String getRequestDate() {
		return requestDate;
	}

	/**
	 * Get requestCount
	 * 
	 * @return requestCount
	 **/
	@JsonProperty("requestCount")
	@Schema(description = "")
	public String getRequestCount() {
		return requestCount;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setRequestInformationList(List<RequestInformation> requestInformationList) {
		this.requestInformationList = requestInformationList;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

	public void setRequestCount(String requestCount) {
		this.requestCount = requestCount;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GetPysclDelRequestResponse getPysclDelRequestResponse = (GetPysclDelRequestResponse) o;
		return Objects.equals(this.responseHeader, getPysclDelRequestResponse.responseHeader)
				&& Objects.equals(this.response, getPysclDelRequestResponse.response)
				&& Objects.equals(this.requestInformationList, getPysclDelRequestResponse.requestInformationList)
				&& Objects.equals(this.requestDate, getPysclDelRequestResponse.requestDate)
				&& Objects.equals(this.requestCount, getPysclDelRequestResponse.requestCount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, requestInformationList, requestDate, requestCount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GetPysclDelRequestResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    requestInformationList: ").append(toIndentedString(requestInformationList)).append("\n");
		sb.append("    requestDate: ").append(toIndentedString(requestDate)).append("\n");
		sb.append("    requestCount: ").append(toIndentedString(requestCount)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
