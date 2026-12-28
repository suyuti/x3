package tr.com.mkk.mks.rest.api.v1.tvs.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class AccountListByMernisRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("identityNumber")
	private String identityNumber = null;

	public AccountListByMernisRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	public AccountListByMernisRequest identityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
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
	 * Get identityNumber
	 * 
	 * @return identityNumber
	 **/
	@JsonProperty("identityNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "^[0-9]{11}$")
	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;

	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccountListByMernisRequest accountListByMernisRequest = (AccountListByMernisRequest) o;
		return Objects.equals(this.requestHeader, accountListByMernisRequest.requestHeader)
				&& Objects.equals(this.identityNumber, accountListByMernisRequest.identityNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, identityNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountListByMernisRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    identityNumber: ").append(toIndentedString(identityNumber)).append("\n");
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
