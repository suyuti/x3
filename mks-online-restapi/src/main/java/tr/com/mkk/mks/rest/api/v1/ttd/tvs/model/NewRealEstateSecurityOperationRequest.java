package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.tvs.model.RealEstateSecurity;

public class NewRealEstateSecurityOperationRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("realEstateSecurityList")
	private RealEstateSecurity realEstateSecurityList = null;

	public NewRealEstateSecurityOperationRequest requestHeader(RequestHeader requestHeader) {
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

	public NewRealEstateSecurityOperationRequest realEstateSecurityList( RealEstateSecurity realEstateSecurityList) {
		this.realEstateSecurityList = realEstateSecurityList;
		return this;
	}
	/**
	 * Get realEstateSecurityList
	 * 
	 * @return realEstateSecurityList
	 **/
	@JsonProperty("realEstateSecurityList")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RealEstateSecurity getRealEstateSecurityList() {
		return realEstateSecurityList;
	} 

	public void setRealEstateSecurityList( RealEstateSecurity realEstateSecurityList) {
		this.realEstateSecurityList = realEstateSecurityList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NewRealEstateSecurityOperationRequest newRealEstateSecurityOperationRequest = (NewRealEstateSecurityOperationRequest) o;
		return Objects.equals(this.requestHeader, newRealEstateSecurityOperationRequest.requestHeader)
						&& Objects.equals(this.realEstateSecurityList,
										newRealEstateSecurityOperationRequest.realEstateSecurityList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, realEstateSecurityList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NewRealEstateSecurityOperationRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    realEstateSecurityList: ").append(toIndentedString(realEstateSecurityList)).append("\n");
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
