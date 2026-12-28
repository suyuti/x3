package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class ElusNotifyFirstDateOfIssueReturnResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("ecTuribNotifyFirstDateOfIssueInfoList")
	private List<EcTuribNotifyFirstDateOfIssueInfo> ecTuribNotifyFirstDateOfIssueInfoList = null;
	
	public ElusNotifyFirstDateOfIssueReturnResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	public ElusNotifyFirstDateOfIssueReturnResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	public ElusNotifyFirstDateOfIssueReturnResponse ecTuribNotifyFirstDateOfIssueInfoList(
			List<EcTuribNotifyFirstDateOfIssueInfo> ecTuribNotifyFirstDateOfIssueInfoList) {
		this.ecTuribNotifyFirstDateOfIssueInfoList = ecTuribNotifyFirstDateOfIssueInfoList;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Response Header")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}
	
	/**
	 * Get response
	 * 
	 * @return response
	 **/
	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "MKK Standard Response")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}
	
	/**
	 * Get ecTuribNotifyFirstDateOfIssueInfoList
	 * 
	 * @return ecTuribNotifyFirstDateOfIssueInfoList
	 **/
	@JsonProperty("ecTuribNotifyFirstDateOfIssueInfoList")
	@Schema(description = "")
	public List<EcTuribNotifyFirstDateOfIssueInfo> getEcTuribNotifyFirstDateOfIssueInfoList() {
		return ecTuribNotifyFirstDateOfIssueInfoList;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setEcTuribNotifyFirstDateOfIssueInfoList(
			List<EcTuribNotifyFirstDateOfIssueInfo> ecTuribNotifyFirstDateOfIssueInfoList) {
		this.ecTuribNotifyFirstDateOfIssueInfoList = ecTuribNotifyFirstDateOfIssueInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		ElusNotifyFirstDateOfIssueReturnResponse elusNotifyFirstDateOfIssueReturnResponse = (ElusNotifyFirstDateOfIssueReturnResponse) o;
		return Objects.equals(this.responseHeader, elusNotifyFirstDateOfIssueReturnResponse.responseHeader)
						&& Objects.equals(this.ecTuribNotifyFirstDateOfIssueInfoList,
										elusNotifyFirstDateOfIssueReturnResponse.ecTuribNotifyFirstDateOfIssueInfoList);

	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, ecTuribNotifyFirstDateOfIssueInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ElusNotifyFirstDateOfIssueReturnResponse {\n");
		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    ecTuribNotifyFirstDateOfIssueInfoList: ").append(toIndentedString(ecTuribNotifyFirstDateOfIssueInfoList))
						.append("\n");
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
