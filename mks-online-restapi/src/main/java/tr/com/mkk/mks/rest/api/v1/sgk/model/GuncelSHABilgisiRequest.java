package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class GuncelSHABilgisiRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("hesapId")
	private String hesapId = null;

	@JsonProperty("hesapNo")
	private String hesapNo = null;

	@JsonProperty("hin")
	private String hin = null;

	@JsonProperty("sgkKod")
	private String sgkKod = null;

	public GuncelSHABilgisiRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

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

	public GuncelSHABilgisiRequest hesapId(String hesapId) {
		this.hesapId = hesapId;
		return this;
	}

	@JsonProperty("hesapId")
	@Schema(description = "")
	@Valid
	public String getHesapId() {
		return hesapId;
	}

	public void setHesapId(String hesapId) {
		this.hesapId = hesapId;
	}

	public GuncelSHABilgisiRequest hesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
		return this;
	}

	@JsonProperty("hesapNo")
	@Schema(description = "")
	@Valid
	public String getHesapNo() {
		return hesapNo;
	}

	public void setHesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
	}

	public GuncelSHABilgisiRequest hin(String hin) {
		this.hin = hin;
		return this;
	}

	@JsonProperty("hin")
	@Schema(description = "")
	@Pattern(regexp = "^[a-zA-Z0-9]{20}$")
	@Valid
	public String getHin() {
		return hin;
	}

	public void setHin(String hin) {
		this.hin = hin;
	}

	public GuncelSHABilgisiRequest sgkKod(String sgkKod) {
		this.sgkKod = sgkKod;
		return this;
	}

	@JsonProperty("sgkKod")
	@Schema(description = "")
	@Pattern(regexp = "^\\d{1,8}$")
	@Valid
	public String getSgkKod() {
		return sgkKod;
	}

	public void setSgkKod(String sgkKod) {
		this.sgkKod = sgkKod;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GuncelSHABilgisiRequest guncelSHABilgisiRequest = (GuncelSHABilgisiRequest) o;
		return Objects.equals(this.requestHeader, guncelSHABilgisiRequest.requestHeader)
				&& Objects.equals(this.hesapId, guncelSHABilgisiRequest.hesapId)
				&& Objects.equals(this.hesapNo, guncelSHABilgisiRequest.hesapNo)
				&& Objects.equals(this.hin, guncelSHABilgisiRequest.hin)
				&& Objects.equals(this.sgkKod, guncelSHABilgisiRequest.sgkKod);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, hesapId, hesapNo, hin, sgkKod);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GuncelSHABilgisiRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    hesapId: ").append(toIndentedString(hesapId)).append("\n");
		sb.append("    hesapNo: ").append(toIndentedString(hesapNo)).append("\n");
		sb.append("    hin: ").append(toIndentedString(hin)).append("\n");
		sb.append("    sgkKod: ").append(toIndentedString(sgkKod)).append("\n");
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
	
	@AssertTrue(message = "hin ve  sgkKod alanlarından en az biri dolu olmalıdır")
	@Schema(hidden = true)
	public boolean isSearchParamsProvided() {
		return StringUtils.isNotBlank(hin) || StringUtils.isNotBlank(sgkKod);
	}
}
