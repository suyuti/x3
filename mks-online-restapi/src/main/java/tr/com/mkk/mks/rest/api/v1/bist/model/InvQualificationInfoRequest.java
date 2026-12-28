
package tr.com.mkk.mks.rest.api.v1.bist.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * InvQualificationInfoRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-05T11:36:12.158030073Z[GMT]")
public class InvQualificationInfoRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("queryType")
	private String queryType = null;

	@JsonProperty("queryValue")
	private String queryValue = null;

	public InvQualificationInfoRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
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

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public InvQualificationInfoRequest queryType(String queryType) {
		this.queryType = queryType;
		return this;
	}

	/**
	 * Sorgulama Tipi: 1 &#x3D; T.C./Yabancı Kimlik/Mavi Kart No 2 &#x3D; Vergi Kimlik No 3 &#x3D; Sicil No
	 * 
	 * @return queryType
	 **/
	@JsonProperty("queryType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = " Sorgulama Tipi:  1 = T.C./Yabancı Kimlik/Mavi Kart No  2 = Vergi Kimlik No   3 = Sicil No")
	@NotNull
	@Valid
	@Pattern(regexp = "^(1|2|3)$")
	public String getQueryType() {
		return queryType;
	}

	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	public InvQualificationInfoRequest queryValue(String queryValue) {
		this.queryValue = queryValue;
		return this;
	}

	/**
	 * Gönderilen queryType’a göre değer: - 1 → 11 haneli kimlik numarası - 2 → 10 haneli vergi kimlik numarası - 3 → 8
	 * haneli sicil numarası
	 * 
	 * @return queryValue
	 **/
	@JsonProperty("queryValue")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Gönderilen queryType’a göre değer:  - 1 → 11 haneli kimlik numarası - 2 → 10 haneli vergi kimlik numarası  - 3 → 8 haneli sicil numarası")
	@NotNull
	@Valid
	@Pattern(regexp = "^[0-9]{8,11}$")
	public String getQueryValue() {
		return queryValue;
	}

	public void setQueryValue(String queryValue) {
		this.queryValue = queryValue;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		InvQualificationInfoRequest invQualificationInfoRequest = (InvQualificationInfoRequest) o;
		return Objects.equals(this.requestHeader, invQualificationInfoRequest.requestHeader)
						&& Objects.equals(this.queryType, invQualificationInfoRequest.queryType)
						&& Objects.equals(this.queryValue, invQualificationInfoRequest.queryValue);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, queryType, queryValue);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InvQualificationInfoRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    queryType: ").append(toIndentedString(queryType)).append("\n");
		sb.append("    queryValue: ").append(toIndentedString(queryValue)).append("\n");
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
