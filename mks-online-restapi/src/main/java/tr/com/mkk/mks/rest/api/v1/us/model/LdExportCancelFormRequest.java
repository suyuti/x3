package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class LdExportCancelFormRequest {

	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("formId")
	private String formId = null;

	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public LdExportCancelFormRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * 
	 * @param formId
	 * @return
	 */
	public LdExportCancelFormRequest formId(String formId) {
		this.formId = formId;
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
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	/**
	 * İptal form değeri
	 * 
	 * @return formId
	 **/
	@NotNull
	@Valid
	public String getFormId() {
		return formId;
	}

	/**
	 * 
	 * @param formId
	 */
	public void setFormId(String formId) {
		this.formId = formId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(formId, requestHeader);
	}

	@Override
	public boolean equals(Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		LdExportCancelFormRequest ldExportCancelFormRequest = (LdExportCancelFormRequest) obj;
		return Objects.equals(this.requestHeader, ldExportCancelFormRequest.requestHeader)
						&& Objects.equals(this.formId, ldExportCancelFormRequest.formId);

	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LdExportCancelFormRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    formId: ").append(toIndentedString(formId)).append("\n");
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
