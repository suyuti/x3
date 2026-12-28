package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class MembersInfoResponse {
	
	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("membersInfoList")
	private List<MembersInfo> membersInfoList = null;
	
	/**
	 * 
	 * @param responseHeader
	 * @return
	 */
	public MembersInfoResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	/**
	 * 
	 * @param response
	 * @return
	 */
	public MembersInfoResponse response(ResponseType response) {
		this.response = response;
		return this;
	}
	
	/**
	 * 
	 * @param membersInfoList
	 * @return
	 */
	public MembersInfoResponse membersInfoList(List<MembersInfo> membersInfoList) {
		this.membersInfoList = membersInfoList;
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
	 * Get membersInfoList
	 * 
	 * @return membersInfoList
	 **/
	@JsonProperty("membersInfoList")
	@Schema(description = "")
	public List<MembersInfo> getMembersInfoList() {
		return membersInfoList;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public void setMembersInfoList(List<MembersInfo> membersInfoList) {
		this.membersInfoList = membersInfoList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MembersInfoResponse getMembersResponse = (MembersInfoResponse) o;
		return Objects.equals(this.responseHeader, getMembersResponse.responseHeader)
						&& Objects.equals(this.response, getMembersResponse.response)
						&& Objects.equals(this.membersInfoList, getMembersResponse.membersInfoList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, membersInfoList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MembersInfoResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    membersInfoList: ").append(toIndentedString(membersInfoList)).append("\n");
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
