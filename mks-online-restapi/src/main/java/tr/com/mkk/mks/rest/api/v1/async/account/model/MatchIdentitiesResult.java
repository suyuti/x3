package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * MatchIdentitiesResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-11T11:22:14.516148951Z[GMT]")
public class MatchIdentitiesResult {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("matchResult")
	private MatchResult matchResult = null;

	public MatchIdentitiesResult responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	public MatchIdentitiesResult matchResult(MatchResult matchResult) {
		this.matchResult = matchResult;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	/**
	 * Get matchResult
	 * 
	 * @return matchResult
	 **/
	@JsonProperty("matchResult")
	@Schema(description = "")
	public MatchResult getMatchResult() {
		return matchResult;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setMatchResult(MatchResult matchResult) {
		this.matchResult = matchResult;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MatchIdentitiesResult matchIdentitiesResult = (MatchIdentitiesResult) o;
		return Objects.equals(this.responseHeader, matchIdentitiesResult.responseHeader)
				&& Objects.equals(this.matchResult, matchIdentitiesResult.matchResult);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, matchResult);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesResult {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    matchResult: ").append(toIndentedString(matchResult)).append("\n");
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
