package tr.com.mkk.mks.rest.api.v1.bist.group.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class CodeQueryRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxNo")
	private String taxNo = null;

	@JsonProperty("shortCode")
	private String shortCode = null;

	@JsonProperty("longCode")
	private String longCode = null;
	
	public CodeQueryRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	public CodeQueryRequest title(String title) {
		this.title = title;
		return this;
	}
	
	public CodeQueryRequest taxNo(String taxNo) {
		this.taxNo = taxNo;
		return this;
	}
	
	public CodeQueryRequest shortCode(String shortCode) {
		this.shortCode = shortCode;
		return this;
	}
	
	public CodeQueryRequest longCode(String longCode) {
		this.longCode = longCode;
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
	 * 
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "")
	@Pattern(regexp = "^.{3,100}$")
	@Valid
	public String getTitle() {
		return title;
	}
	
	/**
	 * 
	 * 
	 * @return taxNo
	 **/
	@JsonProperty("taxNo")
	@Schema(description = "")
	@Pattern(regexp = "^[0-9]{10}$")
	@Valid
	public String getTaxNo() {
		return taxNo;
	}
	
	/**
	 * 
	 * 
	 * @return shortCode
	 **/
	@JsonProperty("shortCode")
	@Schema(description = "")
	@Pattern(regexp = "^.{1,100}$")
	@Valid
	public String getShortCode() {
		return shortCode;
	}
	
	/**
	 * 
	 * 
	 * @return longCode
	 **/
	@JsonProperty("longCode")
	@Schema(description = "")
	@Pattern(regexp = "^.{1,255}$")
	@Valid
	public String getLongCode() {
		return longCode;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}

	public void setLongCode(String longCode) {
		this.longCode = longCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CodeQueryRequest codeQueryRequest = (CodeQueryRequest) o;
		return Objects.equals(this.requestHeader, codeQueryRequest.requestHeader)
						&& Objects.equals(this.title, codeQueryRequest.title)
						&& Objects.equals(this.taxNo, codeQueryRequest.taxNo)
						&& Objects.equals(this.shortCode, codeQueryRequest.shortCode)
						&& Objects.equals(this.longCode, codeQueryRequest.longCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, title, taxNo, shortCode, longCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CodeQueryRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    shortCode: ").append(toIndentedString(shortCode)).append("\n");
		sb.append("    longCode: ").append(toIndentedString(longCode)).append("\n");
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
