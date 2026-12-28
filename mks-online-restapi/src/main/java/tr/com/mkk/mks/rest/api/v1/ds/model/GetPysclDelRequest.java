package tr.com.mkk.mks.rest.api.v1.ds.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class GetPysclDelRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("requestDate")
	private String requestDate = null;
	
	@JsonProperty("requestStat")
	private String requestStat = null;

	public GetPysclDelRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public GetPysclDelRequest requestDate(String requestDate) {
		this.requestDate = requestDate;
		return this;
	}
	
	public GetPysclDelRequest requestStat(String requestStat) {
		this.requestStat = requestStat;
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
	 * Get requestDate
	 * 
	 * @return requestDate
	 **/
	@JsonProperty("requestDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^[0-9]{8}$")
	public String getRequestDate() {
		return requestDate;
	}
	
	/**
	 * Get requestStat
	 * 
	 * @return requestStat
	 **/
	@JsonProperty("requestStat")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp = "^(ON|OK|MI)$")
	public String getRequestStat() {
		return requestStat;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

	public void setRequestStat(String requestStat) {
		this.requestStat = requestStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		GetPysclDelRequest getPysclDelRequest = (GetPysclDelRequest) o;
		return Objects.equals(this.requestHeader, getPysclDelRequest.requestHeader)
				&& Objects.equals(this.requestDate, getPysclDelRequest.requestDate)
				&& Objects.equals(this.requestStat, getPysclDelRequest.requestStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, requestDate, requestStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GetPysclDelRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    requestDate: ").append(toIndentedString(requestDate)).append("\n");
		sb.append("    requestStat: ").append(toIndentedString(requestStat)).append("\n");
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
